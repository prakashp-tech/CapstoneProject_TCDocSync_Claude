import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Headed Selenium coverage for SCRUM-42 (AC-1 to AC-5). Headed Google Chrome only. */
public final class LoginAutomationScrum42 {
  private static final String APP_URL =
      System.getProperty("scrum42.app.url", "http://127.0.0.1:5173/");
  private static final String USERNAME = "user@123";
  private static final String PASSWORD = "12345";
  private static final String SUCCESS = "Valid user - Please Proceed to Login. Greetings!!!";
  private static final String OLD_SUCCESS = "Valid user - Please Proceed to Login";
  private static final String OLD_USERNAME = "capstone_test_user";
  private static final String OLD_PASSWORD = "DemoOnly-7x!42";

  private LoginAutomationScrum42() {}

  private static void login(WebDriver driver, String username, String password) {
    WebElement u = driver.findElement(By.id("username"));
    WebElement p = driver.findElement(By.id("password"));
    // WebElement.clear() does not update React controlled-input state; select-all + delete does.
    u.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"),
        org.openqa.selenium.Keys.BACK_SPACE);
    p.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"),
        org.openqa.selenium.Keys.BACK_SPACE);
    u.sendKeys(username);
    p.sendKeys(password);
    driver.findElement(By.cssSelector("button[type='submit']")).click();
  }

  private static List<WebElement> statuses(WebDriver driver) {
    return driver.findElements(By.cssSelector("[role='status']"));
  }

  private static void check(boolean condition, String message) {
    if (!condition) throw new AssertionError(message);
  }

  public static void main(String[] args) throws InterruptedException {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--start-maximized");

    WebDriver driver = null;
    try {
      driver = new ChromeDriver(options);
      driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
      driver.get(APP_URL);

      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      wait.until(d -> d.findElement(By.id("username")).isDisplayed()
          && d.findElement(By.id("password")).isDisplayed());

      // AC-1: exact message for the valid pair.
      login(driver, USERNAME, PASSWORD);
      wait.until(d -> {
        List<WebElement> s = statuses(d);
        return s.size() == 1 && SUCCESS.equals(s.get(0).getText());
      });
      WebElement status = statuses(driver).get(0);
      check(SUCCESS.equals(status.getText()), "AC-1 text mismatch: <" + status.getText() + ">");
      System.out.println("AC-1 PASS | exact text: " + status.getText());

      // AC-4: message is below the Login button and inside the card (form).
      WebElement button = driver.findElement(By.cssSelector("button[type='submit']"));
      int buttonBottom = button.getRect().getY() + button.getRect().getHeight();
      check(status.getRect().getY() >= buttonBottom, "AC-4 status is not below the Login button");
      WebElement form = driver.findElement(By.cssSelector("form"));
      check(!form.findElements(By.cssSelector("[role='status']")).isEmpty(),
          "AC-4 status is not inside the form card");
      System.out.println("AC-4 PASS | status is below the Login button, inside the form");

      // AC-3: old standalone message absent; only the new one is on the page.
      for (WebElement s : statuses(driver)) {
        check(!OLD_SUCCESS.equals(s.getText()), "AC-3 old standalone message is displayed");
      }
      System.out.println("AC-3 PASS | old standalone message not displayed");

      // AC-2: persists with no action.
      Thread.sleep(5000);
      List<WebElement> after = statuses(driver);
      check(after.size() == 1 && SUCCESS.equals(after.get(0).getText()),
          "AC-2 message did not persist after wait");
      System.out.println("AC-2 PASS | message still visible after 5s with no action");

      // TC-04 (added in Phase 08): field edits do not clear the message.
      WebElement uField = driver.findElement(By.id("username"));
      uField.sendKeys("x");
      uField.sendKeys(org.openqa.selenium.Keys.BACK_SPACE);
      List<WebElement> afterEdit = statuses(driver);
      check(afterEdit.size() == 1 && SUCCESS.equals(afterEdit.get(0).getText()),
          "TC-04 message cleared by field edit");
      System.out.println("TC-04 PASS | message still visible after field edit");

      // TC-19 (added in Phase 08): success then success shows the message exactly once.
      login(driver, USERNAME, PASSWORD);
      wait.until(d -> {
        List<WebElement> s = statuses(d);
        return s.size() == 1 && SUCCESS.equals(s.get(0).getText());
      });
      System.out.println("TC-19 PASS | second valid login shows the exact message once");

      // TC-18 (added in Phase 08): success then failed login clears the message.
      login(driver, USERNAME, "bad");
      check(statuses(driver).isEmpty(), "TC-18 message still shown after failed login");
      System.out.println("TC-18 PASS | message cleared after failed login");

      // AC-5: invalid pairs and the old pair show no message.
      String[][] invalid = {
          {USERNAME + " ", PASSWORD},
          {USERNAME, PASSWORD + " "},
          {"", PASSWORD},
          {USERNAME, ""},
          {"wrong", PASSWORD},
          {USERNAME, "wrong"},
          {"wrong", "wrong"},
          {"", ""},
          {OLD_USERNAME, OLD_PASSWORD},
          {"USER@123", PASSWORD},
          {" user@123", PASSWORD},
      };
      for (String[] pair : invalid) {
        login(driver, pair[0], pair[1]);
        check(statuses(driver).isEmpty(),
            "AC-5 message shown for <" + pair[0] + "> / <" + pair[1] + ">");
      }
      System.out.println("AC-5 PASS | invalid pairs and old pair show no message");

      RemoteWebDriver remote = (RemoteWebDriver) driver;
      Object chrome = remote.getCapabilities().getCapability("chrome");
      System.out.println("BROWSER | " + remote.getCapabilities().getBrowserName() + " "
          + remote.getCapabilities().getBrowserVersion()
          + " | chrome capability: " + chrome
          + " | launch option: --start-maximized; no headless option");
    } finally {
      if (driver != null) driver.quit();
    }
  }
}
