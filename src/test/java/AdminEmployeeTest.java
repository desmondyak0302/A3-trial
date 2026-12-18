import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.nio.file.*;

/**
 * Module T4: Admin Employee Management & Search (Desmond Yak Teik Jun)
 * AUTO-10 / TC-43, AUTO-11 / TC-46, AUTO-12 / TC-53
 *
 * Before running: replace every CHANGE_ME with the real value from your pages
 * (right-click the field in Chrome -> Inspect -> copy its name="..." / href="...").
 */
public class AdminEmployeeTest {

    private static final String BASE_URL = "http://localhost:8080/HospitalManagement_war/";
    private WebDriver driver;

    // Runs BEFORE every test: open Chrome and log in as Admin
    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);

        driver.findElement(By.cssSelector("form[action='login.html'] button[type='submit']")).click();
        Thread.sleep(1000);

        new Select(driver.findElement(By.name("role"))).selectByVisibleText("Admin");
        driver.findElement(By.name("username")).sendKeys("ADMIN_USERNAME");   // CHANGE_ME
        driver.findElement(By.name("password")).sendKeys("ADMIN_PASSWORD");   // CHANGE_ME
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(1000);
    }

    // AUTO-10 / TC-43: Add employee with valid data
    @Test
    public void testTC43_AddEmployeeValid() throws Exception {
        driver.findElement(By.cssSelector("a[href='addEmployee.html']")).click();   // CHANGE_ME
        Thread.sleep(1000);

        driver.findElement(By.name("name")).sendKeys("Tan Xiao Ming");             // CHANGE_ME
        new Select(driver.findElement(By.name("role"))).selectByVisibleText("Doctor"); // CHANGE_ME
        driver.findElement(By.name("mobile")).sendKeys("0111234567");              // CHANGE_ME
        driver.findElement(By.name("adhar")).sendKeys("985023329833");             // CHANGE_ME
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(1500);

        String bodyText = driver.findElement(By.tagName("body")).getText();
        System.out.println("TC-43 Body Text: " + bodyText);
        screenshot("AUTO-LOG-10.png");

        Assertions.assertTrue(bodyText.contains("Successfully"),
                "Employee should be added successfully");
    }

    // AUTO-11 / TC-46: Search employee EMP101
    @Test
    public void testTC46_SearchEmployee() throws Exception {
        driver.findElement(By.cssSelector("a[href='searchEmployee.html']")).click(); // CHANGE_ME
        Thread.sleep(1000);

        driver.findElement(By.name("employeeId")).sendKeys("EMP101");              // CHANGE_ME
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(1500);

        String bodyText = driver.findElement(By.tagName("body")).getText();
        System.out.println("TC-46 Body Text: " + bodyText);
        screenshot("AUTO-LOG-11.png");

        Assertions.assertTrue(bodyText.contains("EMP101"),
                "EMP101 should appear in the search result");
    }

    // AUTO-12 / TC-53: Mobile number with only 7 digits must be rejected
    @Test
    public void testTC53_MobileTooShort() throws Exception {
        driver.findElement(By.cssSelector("a[href='addEmployee.html']")).click();   // CHANGE_ME
        Thread.sleep(1000);

        WebElement mobile = driver.findElement(By.name("mobile"));                 // CHANGE_ME
        mobile.clear();
        mobile.sendKeys("0118734");   // 7 digits
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(1000);

        String validationMsg = mobile.getAttribute("validationMessage");
        System.out.println("TC-53 Validation Message: " + validationMsg);
        screenshot("AUTO-LOG-12.png");

        Assertions.assertFalse(validationMsg.isEmpty(),
                "7-digit mobile number should be blocked");
    }

    // Saves a picture of the screen into the screenshots folder
    private void screenshot(String fileName) throws Exception {
        Path src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
        Files.createDirectories(Path.of("screenshots"));
        Files.copy(src, Path.of("screenshots", fileName), StandardCopyOption.REPLACE_EXISTING);
    }

    // Runs AFTER every test: close Chrome
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
