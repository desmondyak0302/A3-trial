# Hospital Management System – Admin Module Automated Tests (trial)

Module T4: Admin Employee Management & Search
Selenium WebDriver 4.25.0 + JUnit 5.10.2, Java 17, Maven.

## Test scripts

| Script | TC | Test data | File |
|---|---|---|---|
| AUTO-10 | TC-43 | Name: Tan Xiao Ming, Role: Doctor, Mobile: 0111234567, Adhar: 985023329833 | AdminEmployeeTest |
| AUTO-11 | TC-46 | Employee ID: EMP101 | AdminEmployeeTest |
| AUTO-12 | TC-53 | Mobile No: 0118734 (7 digits) | AdminEmployeeTest |

## How to run

1. Start MySQL 8.0 with `hospitaldb` (baseline employee EMP101 must exist).
2. Run the HospitalManagement web app on `http://localhost:8080/HospitalManagement_war/`.
3. In `BaseTest.java`, check `BASE_URL` and fill in the admin username and password.
4. Run the tests:
   - VS Code: Testing sidebar (flask icon) → run `AdminEmployeeTest`
   - IntelliJ: right-click `AdminEmployeeTest` → Run
   - Terminal: `mvn test`
5. Screenshots are saved in `screenshots/AUTO-LOG-10.png` to `AUTO-LOG-12.png`.

## Before the first real run

Lines marked `// TODO check:` use guessed link and field names. Open the page in Chrome,
right-click the field → Inspect, and replace the `name` / `href` with the real one.

## After running

AUTO-10 adds employee Tan Xiao Ming. Delete it to restore the baseline database.
