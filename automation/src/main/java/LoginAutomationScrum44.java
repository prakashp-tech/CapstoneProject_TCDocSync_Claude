import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Headed Selenium coverage for SCRUM-44 (FT-01..FT-19). Headed Google Chrome only. */
public final class LoginAutomationScrum44 {
  private static final String APP_URL =
      System.getProperty("scrum44.app.url", "http://127.0.0.1:5173/");
  private static final Path EVIDENCE = Path.of(System.getProperty("scrum44.evidence.dir",
      "evidence/scrum-44"));
  private static final String MOCK_USER = "demo@example.test";
  private static final String MOCK_PASS = "DemoPass123!";
  private static final String OLD_USER = "user@123";
  private static final String OLD_PASS = "12345";
  private static final String MOCK_MSG =
      "Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!";
  private static final String OLD_MSG = "Valid user - Please Proceed to Login. Greetings!!!";

  private static WebDriver driver;
  private static WebDriverWait wait;
  private static final List<String> results = new ArrayList<>();
  private static int failures = 0;

  private LoginAutomationScrum44() {}

  private static void freshPage() {
    driver.get(APP_URL);
    wait.until(d -> d.findElement(By.id("username")).isDisplayed()
        && d.findElement(By.id("password")).isDisplayed());
  }

  private static void typeInto(WebElement el, String value) {
    // WebElement.clear() does not update React controlled state; select-all + delete does.
    el.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
    if (!value.isEmpty()) el.sendKeys(value);
  }

  private static void fill(String u, String p) {
    typeInto(driver.findElement(By.id("username")), u);
    typeInto(driver.findElement(By.id("password")), p);
  }

  private static void click() {
    driver.findElement(By.cssSelector("button[type='submit']")).click();
  }

  private static void login(String u, String p) {
    fill(u, p);
    click();
  }

  private static List<WebElement> statuses() {
    return driver.findElements(By.cssSelector("[role='status']"));
  }

  private static void check(boolean condition, String message) {
    if (!condition) throw new AssertionError(message);
  }

  private static void expectSingle(String text) {
    wait.until(d -> {
      List<WebElement> s = statuses();
      return s.size() == 1 && text.equals(s.get(0).getText());
    });
    check(statuses().size() == 1, "expected exactly one status element");
  }

  private static void expectNone() throws InterruptedException {
    Thread.sleep(400); // give React a moment to (not) render; absence cannot be awaited.
    check(statuses().isEmpty(), "status element present: <"
        + (statuses().isEmpty() ? "" : statuses().get(0).getText()) + ">");
  }

  private static void shot(String name) {
    try {
      Files.createDirectories(EVIDENCE);
      byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
      Files.write(EVIDENCE.resolve(name + ".png"), png);
    } catch (Exception e) {
      System.out.println("SCREENSHOT FAILED " + name + ": " + e);
    }
  }

  private static void run(String id, Callable<Void> body) {
    try {
      freshPage();
      body.call();
      shot(id);
      results.add(id + " PASS");
      System.out.println(id + " PASS");
    } catch (Throwable t) {
      failures++;
      shot(id + "-FAIL");
      results.add(id + " FAIL | " + t);
      System.out.println(id + " FAIL | " + t);
    }
  }

  private static void noMessageCase(String id, String u, String p) {
    run(id, () -> {
      login(u, p);
      expectNone();
      return null;
    });
  }

  public static void main(String[] args) {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--start-maximized");

    try {
      driver = new ChromeDriver(options);
      driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
      wait = new WebDriverWait(driver, Duration.ofSeconds(10));

      RemoteWebDriver remote = (RemoteWebDriver) driver;
      System.out.println("BROWSER | " + remote.getCapabilities().getBrowserName() + " "
          + remote.getCapabilities().getBrowserVersion() + " | chrome capability: "
          + remote.getCapabilities().getCapability("chrome")
          + " | launch option: --start-maximized; no headless option | url: " + APP_URL);

      run("FT-01", () -> {
        login(MOCK_USER, MOCK_PASS);
        expectSingle(MOCK_MSG);
        return null;
      });

      run("FT-02", () -> {
        login(MOCK_USER, MOCK_PASS);
        expectSingle(MOCK_MSG);
        String t = statuses().get(0).getText();
        check(MOCK_MSG.equals(t), "text mismatch <" + t + ">");
        check(!t.contains("…"), "contains U+2026");
        check(t.endsWith("Buddy...!!!") && !t.endsWith("Buddy....!!!"), "period count wrong");
        return null;
      });

      run("FT-03", () -> {
        login(MOCK_USER, MOCK_PASS);
        expectSingle(MOCK_MSG);
        WebElement s = statuses().get(0);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'})", s);
        check(s.isDisplayed(), "not displayed");
        Rectangle r = s.getRect();
        check(r.getWidth() > 0 && r.getHeight() > 0, "zero size");
        String css = String.valueOf(((JavascriptExecutor) driver).executeScript(
            "var c=getComputedStyle(arguments[0]);return c.display+'|'+c.visibility+'|'+c.opacity;", s));
        String[] parts = css.split("\\|");
        check(!"none".equals(parts[0]) && "visible".equals(parts[1]) && !"0".equals(parts[2]),
            "hidden by CSS: " + css);
        boolean inViewport = (Boolean) ((JavascriptExecutor) driver).executeScript(
            "var b=arguments[0].getBoundingClientRect();return b.top>=0&&b.left>=0&&"
                + "b.bottom<=window.innerHeight&&b.right<=window.innerWidth;", s);
        check(inViewport, "not within viewport");
        return null;
      });

      run("FT-04", () -> {
        check(statuses().isEmpty(), "status present on load");
        fill(MOCK_USER, MOCK_PASS);
        Thread.sleep(500);
        check(statuses().isEmpty(), "status present before clicking Login");
        return null;
      });

      run("FT-05", () -> {
        login(MOCK_USER, MOCK_PASS);
        expectSingle(MOCK_MSG);
        WebElement button = driver.findElement(By.cssSelector("button[type='submit']"));
        WebElement s = statuses().get(0);
        Object sibling = ((JavascriptExecutor) driver).executeScript(
            "return arguments[0].nextElementSibling===arguments[1] && arguments[0].form===arguments[1].closest('form');",
            button, s);
        check(Boolean.TRUE.equals(sibling), "status is not the button's next sibling in the form");
        Rectangle br = button.getRect();
        Rectangle sr = s.getRect();
        check(sr.getY() >= br.getY() + br.getHeight(), "status top is above button bottom");
        return null;
      });

      run("FT-06", () -> {
        login(OLD_USER, OLD_PASS);
        expectSingle(OLD_MSG);
        login(MOCK_USER, MOCK_PASS);
        expectSingle(MOCK_MSG);
        check(!driver.findElement(By.tagName("body")).getText().contains(OLD_MSG)
            || MOCK_MSG.contains(OLD_MSG), "old message still present");
        check(!driver.findElement(By.tagName("body")).getText().contains("Greetings!!!"),
            "old message text present");
        return null;
      });

      run("FT-07", () -> {
        login(MOCK_USER, MOCK_PASS);
        expectSingle(MOCK_MSG);
        click();
        expectSingle(MOCK_MSG);
        login(OLD_USER, OLD_PASS);
        expectSingle(OLD_MSG);
        check(!driver.findElement(By.tagName("body")).getText().contains("Welcome In Buddy"),
            "mock message still present");
        return null;
      });

      run("FT-08", () -> {
        String before = driver.getCurrentUrl();
        String title = driver.getTitle();
        login(MOCK_USER, MOCK_PASS);
        expectSingle(MOCK_MSG);
        Thread.sleep(3000);
        check(before.equals(driver.getCurrentUrl()), "URL changed: " + driver.getCurrentUrl());
        check(title.equals(driver.getTitle()), "title changed");
        check(driver.findElement(By.id("username")).isDisplayed()
            && driver.findElement(By.id("password")).isDisplayed()
            && driver.findElement(By.cssSelector("button[type='submit']")).isDisplayed(),
            "login form not displayed");
        expectSingle(MOCK_MSG);
        return null;
      });

      run("FT-09", () -> {
        login(OLD_USER, OLD_PASS);
        expectSingle(OLD_MSG);
        check(!driver.findElement(By.tagName("body")).getText().contains("Buddy"),
            "mock message shown");
        return null;
      });

      noMessageCase("FT-10", "", "");
      noMessageCase("FT-11", MOCK_USER, "");
      noMessageCase("FT-12", "", MOCK_PASS);
      noMessageCase("FT-13", MOCK_USER, "WrongPass123!");
      noMessageCase("FT-14", "other@example.test", MOCK_PASS);
      noMessageCase("FT-15", "Demo@example.test", MOCK_PASS);
      noMessageCase("FT-16", MOCK_USER, "demopass123!");

      run("FT-17", () -> {
        login(MOCK_USER + " ", MOCK_PASS);
        expectNone();
        login(MOCK_USER, MOCK_PASS + " ");
        expectNone();
        return null;
      });

      noMessageCase("FT-18", OLD_USER, "00000");

      run("FT-19", () -> {
        login(MOCK_USER, MOCK_PASS);
        expectSingle(MOCK_MSG);
        login(MOCK_USER, "WrongPass123!");
        expectNone();
        return null;
      });
    } finally {
      if (driver != null) driver.quit();
    }

    System.out.println("---- SUMMARY ----");
    results.forEach(System.out::println);
    System.out.println("TOTAL " + results.size() + " | FAILED " + failures);
    if (failures > 0) {
      throw new AssertionError(failures + " SCRUM-44 case(s) failed");
    }
  }
}
