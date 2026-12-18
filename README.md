# Hospital Management System – Automated Tests (trial)

Selenium WebDriver 4.25.0 + JUnit 5.10.2, Java 17, Maven.

## Test scripts

| Script | TC | File |
|---|---|---|
| AUTO-01 | TC-01 | AuthAndDoctorSearchTest |
| AUTO-02 | TC-02 | AuthAndDoctorSearchTest |
| AUTO-03 | TC-14 | AuthAndDoctorSearchTest |
| AUTO-04 | TC-21 | DoctorClinicalTest |
| AUTO-05 | TC-22 | DoctorClinicalTest |
| AUTO-06 | TC-25 | DoctorClinicalTest |
| AUTO-07 | TC-30 | ReceptionistTest |
| AUTO-08 | TC-31 | ReceptionistTest |
| AUTO-09 | TC-40 | ReceptionistTest |
| AUTO-10 | TC-43 | AdminEmployeeTest |
| AUTO-11 | TC-46 | AdminEmployeeTest |
| AUTO-12 | TC-53 | AdminEmployeeTest |

## How to run

1. Start MySQL 8.0 with `hospitaldb` (baseline accounts EMP101, EMP105, EMP110, patient P106).
2. Run the HospitalManagement web app on `http://localhost:8080/HospitalManagement/`.
3. In `BaseTest.java`, check `BASE_URL` and the login accounts (fill in the admin login).
4. Run `mvn test`, or right-click `src/test/java` → Run 'All Tests' in IntelliJ.
5. Screenshots are saved in `screenshots/AUTO-LOG-xx.png`.

## Before the first real run

Lines marked `// TODO check:` use guessed link and field names. Open the page in Chrome,
right-click the field → Inspect, and replace the `name` / `href` with the real one.

## After running

AUTO-07 and AUTO-10 add a new patient and employee. Delete them to restore the baseline database.
