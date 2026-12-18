import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

/** AUTO-10 to AUTO-12: add employee (TC-43), search employee (TC-46), mobile length (TC-53). */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AdminEmployeeTest extends BaseTest {

    @BeforeEach
    void loginAsAdmin() {
        login("Admin", ADMIN_ID, ADMIN_PASS);
        waitForText("Welcome");
    }

    @Test @Order(1)
    @DisplayName("AUTO-10 / TC-43: Admin adds a new Doctor employee with valid data")
    void auto10_addEmployeeValid() {
        // TODO check: link and field names on the add employee form
        clickLink("addEmployee");
        type(By.name("name"), "Tan Xiao Ming");
        select(By.name("role"), "Doctor");
        type(By.name("mobile"), "0111234567");
        type(By.name("adhar"), "985023329833");
        clickSubmit();

        waitForText("Successfully");
        screenshot("AUTO-LOG-10.png");

        assertTrue(pageContainsAny("Successfully"), "Employee should be added");
        // NOTE: delete this test employee afterwards to restore the baseline database
    }

    @Test @Order(2)
    @DisplayName("AUTO-11 / TC-46: Admin searches employee EMP101")
    void auto11_searchEmployee() {
        clickLink("searchEmployee");
        type(By.name("employeeId"), "EMP101");
        clickSubmit();

        waitForText("EMP101");
        screenshot("AUTO-LOG-11.png");

        assertTrue(pageContainsAny("EMP101"), "Employee EMP101 should appear in the search result");
    }

    @Test @Order(3)
    @DisplayName("AUTO-12 / TC-53: 7-digit mobile number is rejected")
    void auto12_mobileBelowMinLength() {
        clickLink("addEmployee");
        WebElement mobile = driver.findElement(By.name("mobile"));
        mobile.clear();
        mobile.sendKeys("0118734");           // 7 digits
        clickSubmit();

        System.out.println("TC-53 validation message: " + validationMessage(mobile));
        screenshot("AUTO-LOG-12.png");

        assertFalse(isValid(mobile), "A 7-digit mobile number should fail validation");
    }
}
