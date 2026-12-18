import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

/** AUTO-07 to AUTO-09: patient registration (TC-30, TC-31) and patient search (TC-40). */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReceptionistTest extends BaseTest {

    @BeforeEach
    void loginAsReceptionist() {
        login("Receptionist", RECEPTIONIST_ID, RECEPTIONIST_PASS);
        waitForText("Welcome");
    }

    @Test @Order(1)
    @DisplayName("AUTO-07 / TC-30: Register a new patient with valid data")
    void auto07_registerPatientValid() {
        // TODO check: link and field names on the patient registration form
        clickLink("addPatient");
        type(By.name("firstName"), "Tan");
        type(By.name("lastName"), "Kit Fah");
        type(By.name("dob"), "15/08/1996");
        type(By.name("mobile"), "0127587936");
        type(By.name("adhar"), "123456789012");
        clickSubmit();

        waitForText("Successfully");
        screenshot("AUTO-LOG-07.png");

        assertTrue(pageContainsAny("Successfully"), "Patient should be registered");
        // NOTE: delete this test patient afterwards to restore the baseline database
    }

    @Test @Order(2)
    @DisplayName("AUTO-08 / TC-31: Blank first name and mobile are blocked")
    void auto08_registerPatientBlankRequired() {
        clickLink("addPatient");
        WebElement firstName = driver.findElement(By.name("firstName"));
        WebElement mobile = driver.findElement(By.name("mobile"));
        firstName.clear();
        mobile.clear();
        clickSubmit();

        System.out.println("First name message: " + validationMessage(firstName));
        System.out.println("Mobile message: " + validationMessage(mobile));
        screenshot("AUTO-LOG-08.png");

        assertFalse(isValid(firstName), "Blank first name should be rejected");
        assertFalse(isValid(mobile), "Blank mobile number should be rejected");
    }

    @Test @Order(3)
    @DisplayName("AUTO-09 / TC-40: Receptionist searches patient P106")
    void auto09_searchPatient() {
        clickLink("searchPatient");
        type(By.name("patientId"), "P106");
        clickSubmit();

        waitForText("P106");
        screenshot("AUTO-LOG-09.png");

        assertTrue(pageContainsAny("P106"), "Patient P106 should appear in the search result");
    }
}
