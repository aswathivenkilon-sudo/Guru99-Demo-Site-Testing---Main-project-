# Guru99 Demo Site – Manual & Automation Testing

A QA project testing the [Guru99 demo site](https://demo.guru99.com/test/newtours/): test planning, test case design and execution, requirement traceability, defect reporting, and sign-off, plus Selenium automation.

**Tested by:** Aswathi V | **Reviewed by:** Greeshma | **Duration:** May – June 2026

## Tools and Technologies

| Area | Tools |
|---|---|
| Automation | Selenium WebDriver, Java, TestNG |
| IDE | Eclipse |
| Test documentation | Excel, Word |
| Browser / OS | Chrome on Windows |

## Scope

Ten modules of the demo site were tested: Home Page, Selenium Page, Insurance Project, Agile Project, Bank Project, Security Project, Telecom Project, Payment Gateway Project, New Tours and SEO.

Testing covered functional checks, UI elements, input validation, and navigation and redirects.

Out of scope: performance, security, database/backend, API testing and live payment processing.

## Results

| Metric | Count |
|---|---|
| Test cases executed | 168 |
| Passed | 129 |
| Failed | 39 |
| Defects logged | 39 (6 Critical, 21 Major, 12 Minor) |

| Feature | Test cases | Defects |
|---|---|---|
| Home Page | 9 | 2 |
| Selenium Page | 20 | 2 |
| Insurance Project | 20 | 3 |
| Agile Project | 9 | 2 |
| Bank Project | 39 | 8 |
| Security Project | 14 | 2 |
| Telecom Project | 29 | 10 |
| Payment Gateway Project | 11 | 1 |
| New Tours | 13 | 7 |
| SEO | 4 | 2 |

## Repository Contents

- `src/test/java/` – Selenium WebDriver + TestNG automation scripts, one package per feature (HomePage, SeleniumPage, InsurancePage, AgilePage, BankProject, SecurityProject, TelecomPage, PaymentGatewayProject, NewTours, SEO)
- `testng.xml` – TestNG suite configuration
- `pom.xml` – Maven project configuration and dependencies
- `Test_Plan_Document.docx` – objectives, scope, environment, schedule, risks
- `Test_Summary_Report.docx` – metrics, defect summary, conclusion
- `Test_Signoff_Document.docx` – completion approval
- `Main_Project.xlsx` – test cases, RTM, defect report, test report

## How to Run the Automation Tests

1. Install Java (JDK), Eclipse IDE and Google Chrome.
2. Clone or download this repository and import it into Eclipse as a Maven project.
3. Let Maven download the dependencies from `pom.xml`.
4. Right-click `testng.xml` and choose **Run As → TestNG Suite**.

## What This Project Demonstrates

- Writing a test plan, summary report and sign-off document
- Designing test cases with preconditions, steps, test data and expected results
- Mapping requirements to test cases in a Requirement Traceability Matrix
- Logging defects with severity, priority and status
- Automating browser tests with Selenium WebDriver and TestNG

## Contact

Aswathi V | aswathivenkilon@gmail.com | Kerala, India
