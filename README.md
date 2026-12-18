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
2. Run the HospitalManagement web app on `http://localhost:8080/HospitalManagement/`.
3. Log in details are already in the script (Admin EMP104).
4. Run the tests:
   - Eclipse: File → Import → Maven → Existing Maven Projects (this folder), then right-click `AdminEmployeeTest.java` → Run As → JUnit Test
   - Terminal: `mvn test`
5. Screenshots are saved in `screenshots/AUTO-LOG-10.png` to `AUTO-LOG-12.png`.

## Execution records

Manual execution record (TC-43 – TC-59), automation record and automated execution record (AUTO-10 – AUTO-12): see [docs/execution-records.md](docs/execution-records.md).

## How the fields are found

The script finds each field by its placeholder text (e.g. `Enter Email`, `10 digit`) or by the label above it (e.g. `Gender`, `Role`). If a page changes, update those texts in `AdminEmployeeTest.java`.

## After running

AUTO-10 adds employee Tan Xiao Ming. Delete it to restore the baseline database.
