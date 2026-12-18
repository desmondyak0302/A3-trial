import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.*;
import java.time.Duration;

/**
 * Shared setup for all automated tests.
 * Opens Chrome, provides login + helper methods, and saves screenshots
 * into the /screenshots folder (AUTO-LOG-xx.png).
 *
 * >>> Change the values below if your local setup is different. <<<
 */
public abstract class BaseTest {

    // ---------- Environment ----------
    protected static final String BASE_URL = "http://localhost:8080/HospitalManagement_war/";

    // ---------- Admin account ----------
    // TODO: fill in the real admin login used in your system
    protected static final String ADMIN_ID = "ADMIN_ID_HERE";
    protected static final String ADMIN_PASS = "ADMIN_PASSWORD_HERE";

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    void openBrowser() {
        driver = new ChromeDriver();          // Selenium Manager downloads the right ChromeDriver
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) driver.quit();
    }

    // ---------- Helpers ----------

    /**
     * Same login flow as the group's other scripts:
     * open the home page, click the button that leads to login.html,
     * then pick a role, type username + password and submit.
     */
    protected void login(String role, String username, String password) {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("form[action='login.html'] button[type='submit']"))).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("role")));
        new Select(driver.findElement(By.name("role"))).selectByVisibleText(role);
        type(By.name("username"), username);
        type(By.name("password"), password);
        clickSubmit();
    }

    /** Clears a field and types new text into it. */
    protected void type(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    /** Clicks the submit button of the form currently on screen. */
    protected void clickSubmit() {
        driver.findElement(By.xpath("//button[@type='submit'] | //input[@type='submit']")).click();
    }

    /** Clicks a link by its href, e.g. clickLink("editView.html"). */
    protected void clickLink(String href) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href*='" + href + "']"))).click();
    }

    /** Selects an option from a dropdown by its visible text. */
    protected void select(By locator, String visibleText) {
        new Select(driver.findElement(locator)).selectByVisibleText(visibleText);
    }

    /** Waits until the page shows any one of the given texts, then returns the page text. */
    protected String waitForText(String... options) {
        try {
            wait.until(d -> {
                String body = d.findElement(By.tagName("body")).getText();
                for (String o : options) if (body.contains(o)) return true;
                return false;
            });
        } catch (TimeoutException ignored) {
            // fall through: the assertion in the test will report the failure
        }
        return bodyText();
    }

    protected String bodyText() {
        return driver.findElement(By.tagName("body")).getText();
    }

    /** True if any of the given texts is on the page. */
    protected boolean pageContainsAny(String... options) {
        String body = bodyText();
        for (String o : options) if (body.contains(o)) return true;
        return false;
    }

    /** The browser's HTML5 validation message for a field ("" if the field is valid). */
    protected String validationMessage(WebElement field) {
        return (String) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].validationMessage;", field);
    }

    /** Whether a field passes the browser's HTML5 validation (required, pattern, minlength...). */
    protected boolean isValid(WebElement field) {
        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", field);
    }

    /** Saves a screenshot to screenshots/fileName. */
    protected void screenshot(String fileName) {
        try {
            Path src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Files.createDirectories(Path.of("screenshots"));
            Files.copy(src, Path.of("screenshots", fileName), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Saved screenshots/" + fileName);
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }
}
