import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

/** AUTO-04 to AUTO-06: doctor credentials (TC-21), personal details (TC-22), consultation (TC-25). */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DoctorClinicalTest extends BaseTest {

    @BeforeEach
    void loginAsDoctor() {
        login("Doctor", DOCTOR_ID, DOCTOR_PASS);
        waitForText("Welcome");
    }

    @Test @Order(1)
    @DisplayName("AUTO-04 / TC-21: Password with 7 characters is rejected (min 8)")
    void auto04_passwordBelowMinLength() {
        clickLink("editView.html");

        type(By.name("username"), "1111");
        type(By.name("password"), "zheng03");       // 7 characters
        type(By.name("passwordAgain"), "zheng03");
        clickSubmit();

        WebElement pass = driver.findElement(By.name("password"));
        String msg = validationMessage(pass);
        System.out.println("TC-21 validation message: " + msg);
        screenshot("AUTO-LOG-04.png");

        assertFalse(isValid(pass), "A 7-character password should fail validation");
        assertTrue(msg.contains("8"), "Message should mention the 8-character minimum");
    }

    @Test @Order(2)
    @DisplayName("AUTO-05 / TC-22: Doctor updates personal details with valid data")
    void auto05_updatePersonalDetails() {
        clickLink("personalInfo.html");
        driver.findElement(By.cssSelector(
                "form[action='editPersonalDetailsView.html'] button[type='submit']")).click();

        // TODO check: field names on the edit personal details form
        type(By.name("name"), "Wong Zheng Quan");
        type(By.name("city"), "Lunas");
        type(By.name("mobile"), "115353495");
        clickSubmit();

        waitForText("Successfully", "Wong Zheng Quan");
        screenshot("AUTO-LOG-05.png");

        assertTrue(pageContainsAny("Successfully", "Lunas"),
                "Personal details should be saved");
    }

    @Test @Order(3)
    @DisplayName("AUTO-06 / TC-25: Doctor records observation, diagnosis and prescription")
    void auto06_recordConsultation() {
        // TODO check: link and field names on the consultation / treatment page
        clickLink("consultation");
        type(By.name("patientId"), "P106");
        type(By.name("observation"), "High fever 38.5C");
        type(By.name("diagnosis"), "Viral Fever");
        type(By.name("prescription"), "Paracetamol 500mg TDS");
        clickSubmit();

        waitForText("Successfully");
        screenshot("AUTO-LOG-06.png");

        assertTrue(pageContainsAny("Successfully", "Viral Fever"),
                "Consultation record should be saved");
    }
}
