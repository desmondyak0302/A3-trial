import org.junit.jupiter.api.*;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

/** AUTO-01 to AUTO-03: login (TC-01, TC-02) and doctor patient search (TC-14). */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AuthAndDoctorSearchTest extends BaseTest {

    @Test @Order(1)
    @DisplayName("AUTO-01 / TC-01: Receptionist logs in with valid credentials")
    void auto01_receptionistValidLogin() {
        login("Receptionist", RECEPTIONIST_ID, RECEPTIONIST_PASS);

        waitForText("Welcome", RECEPTIONIST_ID);
        screenshot("AUTO-LOG-01.png");

        assertFalse(driver.getCurrentUrl().endsWith("login.html"),
                "Should leave the login page after a valid login");
        assertTrue(pageContainsAny("Welcome", RECEPTIONIST_ID),
                "Receptionist home page should be shown");
    }

    @Test @Order(2)
    @DisplayName("AUTO-02 / TC-02: Receptionist credentials rejected under Doctor role")
    void auto02_wrongRoleRejected() {
        login("Doctor", RECEPTIONIST_ID, RECEPTIONIST_PASS);

        waitForText("Invalid", "invalid", "incorrect", "Login");
        screenshot("AUTO-LOG-02.png");

        assertFalse(pageContainsAny("Welcome " + RECEPTIONIST_ID),
                "Receptionist account must not get into the Doctor portal");
    }

    @Test @Order(3)
    @DisplayName("AUTO-03 / TC-14: Doctor searches patient P106")
    void auto03_doctorSearchPatient() {
        login("Doctor", DOCTOR_ID, DOCTOR_PASS);
        waitForText("Welcome");

        // TODO check: link and field names on the doctor's patient search page
        clickLink("searchPatient");
        type(By.name("patientId"), "P106");
        clickSubmit();

        waitForText("P106");
        screenshot("AUTO-LOG-03.png");

        assertTrue(pageContainsAny("P106"), "Patient P106 should appear in the search result");
    }
}
