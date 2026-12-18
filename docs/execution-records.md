# Execution Records – Module T4: Admin Employee Management & Search

**Tester:** Desmond Yak Teik Jun (304294)  
**Features:** FEAT-09 Admin: Add & Edit Employee (TC-43 – TC-45), FEAT-10 Admin: Search Employee (TC-46 – TC-59)

Manual results come from the recorded execution in the Test Case Design document; confirm them when you re-run each case and fill in the date. Fill in the automated results only after the scripts have actually been run.

## 1. Manual Test Execution Record

Precondition for all cases: logged in as Admin (test account EMP104). Evidence files go in `evidence/manual/`.

| TC ID | Test Data | Expected Result | Actual Result | Status | Execution Date | Evidence | Defect ID |
|---|---|---|---|---|---|---|---|
| TC-43 | First Name: Tan, Middle Name: Xiao, Last Name: Ming, Birthday: 03/02/1998, Gender: Male, Email: xiaoming@gmail.com, Mobile No: 0111234567, Adhar No: 985023329833, Country: Malaysia, State: Kedah, City: Kulim, Residential Address: 123, Jalan Sini Sana, Permanent Address: 23, Kampung Baru, Role: Doctor, Qualification: MBBS, Specialization: Cardiologist | Operation succeeds; confirmation message is displayed; new Employee ID is generated | Operation succeeds; confirmation message is displayed; new Employee ID is generated | Pass | [dd/mm/yyyy] | EV-TC43.png | – |
| TC-44 | Email: (blank); other fields as TC-43 | Form submission is halted; "Please fill out this field" is displayed | Form submission is halted; "Please fill out this field" is displayed | Pass | [dd/mm/yyyy] | EV-TC44.png | – |
| TC-45 | Mobile No: 002\*%!@#%; other fields as TC-43 | System rejects the input with a user-friendly validation message; no HTTP 400 crash | System returns an HTTP 400 Bad Request error; no user-friendly validation message | Fail | [dd/mm/yyyy] | EV-TC45.png | DEF-03 |
| TC-46 | Employee ID: EMP101 | Full profile details of EMP101 are displayed | The employee's information is displayed | Pass | [dd/mm/yyyy] | EV-TC46.png | – |
| TC-47 | Employee ID: HUHU231 | "No unique employee found... Verify your Credentials." is displayed | "No unique employee found... Verify your Credentials." is displayed | Pass | [dd/mm/yyyy] | EV-TC47.png | – |
| TC-48 | Employee ID: (blank) | Search is halted; "Please fill out this field" is displayed | "Please fill out this field" is displayed | Pass | [dd/mm/yyyy] | EV-TC48.png | – |
| TC-49 | Employee ID: EMP109 | "No unique employee found... Verify your Credentials." is displayed | "No unique employee found... Verify your Credentials." is displayed | Pass | [dd/mm/yyyy] | EV-TC49.png | – |
| TC-50 | First Name: riddhi, Last Name: pawar | Matching employee profile is displayed | Matching employee profile is displayed | Pass | [dd/mm/yyyy] | EV-TC50.png | – |
| TC-51 | First Name: (blank), Last Name: (blank) | Search is halted; "Please fill out this field" is displayed | "Please fill out this field" is displayed | Pass | [dd/mm/yyyy] | EV-TC51.png | – |
| TC-52 | First Name: riddhi, Last Name: (blank) | Search is halted; "Please fill out this field" is displayed | "Please fill out this field" is displayed | Pass | [dd/mm/yyyy] | EV-TC52.png | – |
| TC-53 | Mobile No: 0118734 (7 digits) | Search is halted; "Please lengthen this text to 10 characters or more" is displayed | Search is halted; "Please lengthen this text to 10 characters or more" is displayed | Pass | [dd/mm/yyyy] | EV-TC53.png | – |
| TC-54 | Mobile No: 1234567890 | Matching employee profile is displayed | Matching employee profile is displayed | Pass | [dd/mm/yyyy] | EV-TC54.png | – |
| TC-55 | Mobile No: 9495&$&@\* | "No unique employee found... Verify your Credentials." is displayed | "No unique employee found... Verify your Credentials." is displayed | Pass | [dd/mm/yyyy] | EV-TC55.png | – |
| TC-56 | Mobile No: (blank) | Search is halted; "Please fill out this field" is displayed | "Please fill out this field" is displayed | Pass | [dd/mm/yyyy] | EV-TC56.png | – |
| TC-57 | Adhar No: 920385967123 | Matching employee record is displayed | Matching employee record is displayed | Pass | [dd/mm/yyyy] | EV-TC57.png | – |
| TC-58 | Adhar No: 93847293@!&\* | "No unique employee found... Verify your Credentials." is displayed | "No unique employee found... Verify your Credentials." is displayed | Pass | [dd/mm/yyyy] | EV-TC58.png | – |
| TC-59 | Adhar No: (blank) | Search is halted; "Please fill out this field" is displayed | "Please fill out this field" is displayed | Pass | [dd/mm/yyyy] | EV-TC59.png | – |

Summary: 17 executed, 16 Pass, 1 Fail (TC-45 → DEF-03).

## 2. Automation Record

| Item | Details |
|---|---|
| Tool and Version | Selenium WebDriver 4.13.0, JUnit Jupiter (JUnit 5) 5.10.2, Java JDK 8 (Amazon Corretto 8), Maven |
| Browser | Google Chrome (latest stable, driver managed by Selenium Manager) |
| Environment | Windows [version], Eclipse IDE [version], MySQL 8.0 (`hospitaldb`), Apache Tomcat local server (`http://localhost:8080/HospitalManagement/`) |
| Test file | `src/test/java/AdminEmployeeTest.java` |

**Run instructions**

1. Start MySQL 8.0 with `hospitaldb` (baseline employee EMP101 must exist; Tan Xiao Ming must **not** exist yet).
2. Run the HospitalManagement web app on Tomcat in Eclipse.
3. In Eclipse: right-click `AdminEmployeeTest.java` → Run As → JUnit Test (or right-click the project → Run As → Maven test, or `mvn test`).
4. Screenshots are saved to `screenshots/AUTO-LOG-10.png` – `AUTO-LOG-12.png`; the JUnit/Surefire log is in `target/surefire-reports/`.
5. After the run, delete employee Tan Xiao Ming to restore the baseline database.

**Known limitations**

- Scripts need the local server and baseline database records; AUTO-10 adds a record that must be removed before re-running.
- Locators (placeholder text, labels and menu link text) depend on the current pages and must be updated if the pages change.
- Browser validation pop-ups ("Please fill out this field", "Please lengthen this text…") are checked through the field's `validationMessage` property, not visually.
- TC-45 (DEF-03) is not automated because the system currently returns an HTTP 400 error.

## 3. Automated Test Execution Record

| Script / Test ID | Mapped TC ID | Test Data | Execution Date | Result | Log / Screenshot | Repository Path |
|---|---|---|---|---|---|---|
| AUTO-10 | TC-43 | First Name: Tan, Middle Name: Xiao, Last Name: Ming, Role: Doctor, Mobile: 0111234567, Adhar: 985023329833 (all other fields as TC-43) | [dd/mm/yyyy] | [Pass / Fail] | screenshots/AUTO-LOG-10.png | src/test/java/AdminEmployeeTest.java |
| AUTO-11 | TC-46 | Employee ID: EMP101 | [dd/mm/yyyy] | [Pass / Fail] | screenshots/AUTO-LOG-11.png | src/test/java/AdminEmployeeTest.java |
| AUTO-12 | TC-53 | Mobile No: 0118734 (7 digits) | [dd/mm/yyyy] | [Pass / Fail] | screenshots/AUTO-LOG-12.png | src/test/java/AdminEmployeeTest.java |
