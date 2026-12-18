# Execution Records – Module T4: Admin Employee Management & Search

**Tester:** Desmond Yak Teik Jun (304294)  
**Features:** FEAT-09 Admin: Add & Edit Employee (TC-43 – TC-45), FEAT-10 Admin: Search Employee (TC-46 – TC-59)

Manual results come from the recorded execution in the Test Case Design document; confirm them when you re-run each case and fill in the date. Fill in the automated results only after the scripts have actually been run.

## 1. Manual Test Execution Record

13 standard columns. Evidence files: `evidence/manual/EVD-TC43.png` – `EVD-TC59.png`. The TC-45 HTTP 400 screenshot is also given to Tan Xuan Jie for DEF-03.

| Test Case ID | Feature ID | Technique | Test Objective | Precondition | Test Data | Steps | Expected Result | Actual Result | Status | Tester | Date | Evidence Reference |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC-43 | FEAT-09 | EP | All Fields: Verifying that the Admin can register a new Doctor with complete valid data | Logged in as Admin (EMP104); on the Add Employee page | First Name: Tan, Middle Name: Xiao, Last Name: Ming; Birthday: 03/02/1998; Gender: Male; Email: xiaoming@gmail.com; Mobile No: 0111234567; Adhar No: 985023329833; Country: Malaysia; State: Kedah; City: Kulim; Residential Address: 123, Jalan Sini Sana; Permanent Address: 23, Kampung Baru; Role: Doctor; Qualification: MBBS; Specialization: Cardiologist | 1. Go to the Add Employee page 2. Fill in all required demographic, address and role fields with valid data 3. Click 'Submit' | Operation succeeds; Confirmation message is displayed; New Employee ID is generated | Operation succeeds; Confirmation message is displayed; New Employee ID is generated | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-43.png |
| TC-44 | FEAT-09 | EP | Mandatory Fields: Verifying the acceptance of blank input | Logged in as Admin (EMP104); on the Add Employee page | Email: (blank); Other fields: same valid data as TC-43 | 1. Go to the Add Employee page 2. Fill in all other required fields with valid data 3. Leave the mandatory field (Email) blank 4. Click 'Submit' | Form submission is halted; Message "Please fill out this field" is displayed | Form submission is halted; Message "Please fill out this field" is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-44.png |
| TC-45 | FEAT-09 | Error Guessing | Mobile No: Verifying the acceptance of special characters (backend numeric validation) | Logged in as Admin (EMP104); on the Add Employee page | Mobile No: 002\*%!@#%, other fields the same valid data as TC-43  | 1. Go to the Add Employee page 2. Fill in all other required fields with valid data 3. Enter special characters in Mobile No 4. Click 'Submit' | System rejects the input with a user-friendly validation message; No HTTP 400 crash | System returns an HTTP 400 Bad Request error; No user-friendly validation message is displayed | Fail (DEF-03) | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-45.png |
| TC-46 | FEAT-10 | EP | Employee ID: Verifying the acceptance of a valid Employee ID | Logged in as Admin (EMP104); on the Search Employee page | Employee ID: EMP101 | 1. Go to the Search Employee page 2. Enter EMP101 in the Employee ID field 3. Click 'Search' | Full profile details of EMP101 are displayed | The employee's information is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-46.png |
| TC-47 | FEAT-10 | EP | Employee ID: Verifying the acceptance of an invalid Employee ID format | Logged in as Admin (EMP104); on the Search Employee page | Employee ID: HUHU231 | 1. Go to the Search Employee page 2. Enter HUHU231 in the Employee ID field 3. Click 'Search' | Error "No unique employee found... Verify your Credentials." is displayed | Error "No unique employee found... Verify your Credentials." is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-47.png |
| TC-48 | FEAT-10 | EP | Employee ID: Verifying the acceptance of blank input | Logged in as Admin (EMP104); on the Search Employee page | Employee ID: (blank) | 1. Go to the Search Employee page 2. Leave the Employee ID field blank 3. Click 'Search' | Search is halted; Error "Please fill out this field" is displayed | Error "Please fill out this field" is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-48.png |
| TC-49 | FEAT-10 | EP | Employee ID: Verifying the acceptance of a non-existent Employee ID | Logged in as Admin (EMP104); on the Search Employee page | Employee ID: EMP109 | 1. Go to the Search Employee page 2. Enter EMP109 in the Employee ID field 3. Click 'Search' | Error "No unique employee found... Verify your Credentials." is displayed | Error "No unique employee found... Verify your Credentials." is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-49.png |
| TC-50 | FEAT-10 | EP | First & Last Name: Verifying the acceptance of a valid first and last name | Logged in as Admin (EMP104); on the Search Employee page | First Name: riddhi; Last Name: pawar | 1. Go to the Search Employee page 2. Enter riddhi in First Name and pawar in Last Name 3. Click 'Search' | Matching employee profile is displayed | Matching employee profile is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-50.png |
| TC-51 | FEAT-10 | EP | First & Last Name: Verifying the acceptance of blank input in both fields | Logged in as Admin (EMP104); on the Search Employee page | First Name: (blank); Last Name: (blank) | 1. Go to the Search Employee page 2. Leave First Name and Last Name blank 3. Click 'Search' | Search is halted; Error "Please fill out this field" is displayed | Error "Please fill out this field" is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-51.png |
| TC-52 | FEAT-10 | EP | First & Last Name: Verifying the acceptance of First Name only | Logged in as Admin (EMP104); on the Search Employee page | First Name: riddhi; Last Name: (blank) | 1. Go to the Search Employee page 2. Enter riddhi in First Name 3. Leave Last Name blank 4. Click 'Search' | Search is halted; Error "Please fill out this field" is displayed | Error "Please fill out this field" is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-52.png |
| TC-53 | FEAT-10 | EP | Mobile No: Verifying the acceptance of a value below the required length of 10 digits (invalid length partition) | Logged in as Admin (EMP104); on the Search Employee page | Mobile No: 0118734 (7 digits) | 1. Go to the Search Employee page 2. Enter a 7-digit number in Mobile No 3. Click 'Search' | Search is halted; Message "Please lengthen this text to 10 characters or more" is displayed | Search is halted; Message "Please lengthen this text to 10 characters or more" is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-53.png |
| TC-54 | FEAT-10 | EP | Mobile No: Verifying the acceptance of a valid 10-digit mobile number (valid length partition) | Logged in as Admin (EMP104); on the Search Employee page | Mobile No: 1234567890 | 1. Go to the Search Employee page 2. Enter 1234567890 in Mobile No 3. Click 'Search' | Matching employee profile is displayed | Matching employee profile is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-54.png |
| TC-55 | FEAT-10 | Error Guessing | Mobile No: Verifying the acceptance of special characters | Logged in as Admin (EMP104); on the Search Employee page | Mobile No: 9495&$&@\* | 1. Go to the Search Employee page 2. Enter special characters in Mobile No 3. Click 'Search' | Error "No unique employee found... Verify your Credentials." is displayed | Error "No unique employee found... Verify your Credentials." is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-55.png |
| TC-56 | FEAT-10 | EP | Mobile No: Verifying the acceptance of blank input | Logged in as Admin (EMP104); on the Search Employee page | Mobile No: (blank) | 1. Go to the Search Employee page 2. Leave Mobile No blank 3. Click 'Search' | Search is halted; Error "Please fill out this field" is displayed | Error "Please fill out this field" is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-56.png |
| TC-57 | FEAT-10 | EP | Adhar No: Verifying the acceptance of a valid 12-digit Adhar Number | Logged in as Admin (EMP104); on the Search Employee page | Adhar No: 920385967123 | 1. Go to the Search Employee page 2. Enter 920385967123 in Adhar No 3. Click 'Search' | Matching employee record is displayed | Matching employee record is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-57.png |
| TC-58 | FEAT-10 | Error Guessing | Adhar No: Verifying the acceptance of invalid characters | Logged in as Admin (EMP104); on the Search Employee page | Adhar No: 93847293@!&\* | 1. Go to the Search Employee page 2. Enter invalid characters in Adhar No 3. Click 'Search' | Error "No unique employee found... Verify your Credentials." is displayed | Error "No unique employee found... Verify your Credentials." is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-58.png |
| TC-59 | FEAT-10 | EP | Adhar No: Verifying the acceptance of blank input | Logged in as Admin (EMP104); on the Search Employee page | Adhar No: (blank) | 1. Go to the Search Employee page 2. Leave Adhar No blank 3. Click 'Search' | Search is halted; Error "Please fill out this field" is displayed | Error "Please fill out this field" is displayed | Pass | Desmond Yak Teik Jun | [dd/mm/yyyy] | EVD-TC-59.png |

Summary: 17 executed, 16 Pass, 1 Fail (TC-45 → DEF-03). Pass rate 94.1%.

## 2. Automation Record

| Item | Details |
|---|---|
| Tool and Version | Selenium WebDriver 4.25.0, JUnit Jupiter (JUnit 5) 5.10.2, Java JDK 17, Maven |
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
