import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Headed Selenium coverage for SCRUM-41 FT-AC01-01. */
public final class LoginAutomationScrum41 {
  private static final String APP_URL =
      System.getProperty("scrum41.app.url", "http://127.0.0.1:5173/");
  private static final String USERNAME = "capstone_test_user";
  private static final String PASSWORD = "DemoOnly-7x!42";
  private static final String SUCCESS = "Valid user - Please Proceed to Login";

  private LoginAutomationScrum41() {}

  public static void main(String[] args) {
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
      driver.findElement(By.id("username")).sendKeys(USERNAME);
      driver.findElement(By.id("password")).sendKeys(PASSWORD);
      driver.findElement(By.cssSelector("button[type='submit']")).click();

      wait.until(d -> {
        List<WebElement> statuses = d.findElements(By.cssSelector("[role='status']"));
        return statuses.size() == 1 && SUCCESS.equals(statuses.get(0).getText());
      });
      List<WebElement> statuses = driver.findElements(By.cssSelector("[role='status']"));
      if (statuses.size() != 1) {
        throw new AssertionError("Expected exactly one [role='status']; found " + statuses.size());
      }
      String actualText = statuses.get(0).getText();
      if (!SUCCESS.equals(actualText)) {
        throw new AssertionError("Expected exact status text <" + SUCCESS + "> but got <"
            + actualText + ">");
      }

      RemoteWebDriver remote = (RemoteWebDriver) driver;
      Object chrome = remote.getCapabilities().getCapability("chrome");
      System.out.println("BROWSER | " + remote.getCapabilities().getBrowserName() + " "
          + remote.getCapabilities().getBrowserVersion()
          + " | chrome capability: " + chrome
          + " | launch option: --start-maximized; no headless option");
      System.out.println("FT-AC01-01 PASS | exactly one [role='status']; exact text: " + actualText);
    } finally {
      if (driver != null) driver.quit();
    }
  }
}

