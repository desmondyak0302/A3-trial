import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.nio.file.*;

/**
 * Module T4: Admin Employee Management & Search (Desmond Yak Teik Jun, 304294)
 * AUTO-10 / TC-43  Add Employee with complete valid data        (FEAT-09)
 * AUTO-11 / TC-46  Search Employee by valid Employee ID EMP101   (FEAT-10)
 * AUTO-12 / TC-53  Search Employee by 7-digit Mobile No          (FEAT-10)
 *
 * Before running: replace every CHANGE_ME with the real value from your pages
 * (right-click the field in Chrome -> Inspect -> copy its name="..." / href="...").
 */
public class AdminEmployeeTest {

    private static final String BASE_URL = "http://localhost:8080/HospitalManagement_war/"; // CHANGE_ME if your URL differs
    private WebDriver driver;

    // Runs BEFORE every test: open Chrome and log in as Admin
    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);

        driver.findElement(By.cssSelector("form[action='login.html'] button[type='submit']")).click();
        Thread.sleep(1000);

        new Select(driver.findElement(By.name("role"))).selectByVisibleText("Administrator"); // CHANGE_ME: text shown in the Role list
        driver.findElement(By.name("username")).sendKeys("EMP104");           // Admin test account
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("EMP104");                                           // Admin test account
        submitFormOf(password);
        Thread.sleep(1000);
    }

    // AUTO-10 / TC-43: Admin registers a new Doctor with complete valid data
    @Test
    public void testTC43_AddEmployeeValid() throws Exception {
        driver.findElement(By.cssSelector("a[href='addEmployee.html']")).click();   // CHANGE_ME
        Thread.sleep(1000);

        driver.findElement(By.name("firstName")).sendKeys("Tan");                    // CHANGE_ME
        driver.findElement(By.name("lastName")).sendKeys("Xiao Ming");               // CHANGE_ME
        driver.findElement(By.name("birthdate")).sendKeys("03021998");               // CHANGE_ME (date box: type digits dd mm yyyy)
        new Select(driver.findElement(By.name("gender"))).selectByVisibleText("Male"); // CHANGE_ME
        driver.findElement(By.name("email")).sendKeys("xiaoming@gmail.com");         // CHANGE_ME
        driver.findElement(By.name("mobile")).sendKeys("0111234567");                // CHANGE_ME
        driver.findElement(By.name("adhar")).sendKeys("985023329833");               // CHANGE_ME
        driver.findElement(By.name("country")).sendKeys("Malaysia");                 // CHANGE_ME
        driver.findElement(By.name("state")).sendKeys("Kedah");                      // CHANGE_ME
        driver.findElement(By.name("city")).sendKeys("Kulim");                       // CHANGE_ME
        driver.findElement(By.name("residentialAddress")).sendKeys("123, Jalan Sini Sana"); // CHANGE_ME
        driver.findElement(By.name("permanentAddress")).sendKeys("23, Kampung Baru");       // CHANGE_ME
        new Select(driver.findElement(By.name("role"))).selectByVisibleText("Doctor");      // CHANGE_ME
        driver.findElement(By.name("qualification")).sendKeys("MBBS");               // CHANGE_ME
        WebElement specialization = driver.findElement(By.name("specialization"));   // CHANGE_ME
        specialization.sendKeys("Cardiologist");
        submitFormOf(specialization);
        Thread.sleep(1500);

        String bodyText = driver.findElement(By.tagName("body")).getText();
        System.out.println("TC-43 Body Text: " + bodyText);
        screenshot("AUTO-LOG-10.png");

        Assertions.assertTrue(bodyText.contains("Successfully"),
                "Employee should be added and a confirmation message displayed");
    }

    // AUTO-11 / TC-46: Search employee by valid Employee ID EMP101
    @Test
    public void testTC46_SearchEmployee() throws Exception {
        driver.findElement(By.cssSelector("a[href='searchEmployee.html']")).click(); // CHANGE_ME
        Thread.sleep(1000);

        WebElement employeeId = driver.findElement(By.name("employeeId"));         // CHANGE_ME
        employeeId.sendKeys("EMP101");
        submitFormOf(employeeId);
        Thread.sleep(1500);

        String bodyText = driver.findElement(By.tagName("body")).getText();
        System.out.println("TC-46 Body Text: " + bodyText);
        screenshot("AUTO-LOG-11.png");

        Assertions.assertTrue(bodyText.contains("EMP101"),
                "Full profile details of EMP101 should be displayed");
    }

    // AUTO-12 / TC-53: Search Employee by a 7-digit Mobile No must be blocked
    @Test
    public void testTC53_MobileTooShort() throws Exception {
        driver.findElement(By.cssSelector("a[href='searchEmployee.html']")).click(); // CHANGE_ME
        Thread.sleep(1000);

        WebElement mobile = driver.findElement(By.name("mobile"));                 // CHANGE_ME
        mobile.sendKeys("0118734");   // 7 digits
        submitFormOf(mobile);
        Thread.sleep(1000);

        String validationMsg = mobile.getDomProperty("validationMessage");
        System.out.println("TC-53 Validation Message: " + validationMsg);
        screenshot("AUTO-LOG-12.png");

        Assertions.assertTrue(validationMsg.startsWith("Please lengthen this text to 10 characters or more"),
                "7-digit mobile number should be blocked with the length message");
        Assertions.assertTrue(driver.getCurrentUrl().contains("searchEmployee"),     // CHANGE_ME: part of the search page URL
                "Search should be halted (still on the Search Employee page)");
    }

    // Clicks the Submit/Search button of the SAME form as this field
    // (the Search Employee page has a separate form and button for each search type)
    private void submitFormOf(WebElement field) {
        field.findElement(By.xpath("./ancestor::form//*[@type='submit']")).click();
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
