# Selenium Amazon Automation Framework

A modular, Page Object Model (POM) based Selenium test automation framework for verifying key user flows on Amazon.in (India). Built using Java, TestNG, Maven, and ExtentReports.

---

## Prerequisites

To run this framework, ensure you have the following installed on your system:
* **JDK 11+** (Java Development Kit)
* **Maven 3.6+**
* **Google Chrome** (required for the verified default configuration)
* *(Optional)* **Microsoft Edge** or **Mozilla Firefox**
  * *Note on Edge:* Requires internet access to `msedgedriver.azureedge.net` for automatic driver downloading via WebDriverManager.
  * *Note on Firefox:* Requires Firefox to be installed in its standard OS location so `geckodriver` can automatically locate the binary.

---

## Project Structure

```text
Selenium_basic/
├── pom.xml                                      # Maven project configuration
├── README.md                                    # Documentation
├── test-output/                                 # Report outputs
│   ├── ExtentReports/                           # HTML test execution reports
│   └── screenshots/                             # Error screenshots for failed assertions
├── src/
│   ├── main/java/com/amazon/test/
│   │   ├── config/
│   │   │   └── ConfigReader.java                # Reads config.properties configurations
│   │   ├── pages/
│   │   │   ├── BasePage.java                    # Common interactions/wrappers & explicit waits
│   │   │   ├── HomePage.java                    # Homepage POM
│   │   │   ├── LoginPage.java                   # Sign-in/Login POM (email and password entry)
│   │   │   ├── SearchResultsPage.java           # Search listing page POM
│   │   │   ├── ProductDetailPage.java           # Product page POM
│   │   │   └── CartPage.java                    # Cart page POM
│   │   └── utils/
│   │       └── DriverFactory.java               # Instantiates and manages WebDriver instance
│   └── test/
│       ├── java/com/amazon/test/
│       │   ├── tests/
│       │   │   ├── BaseTest.java                # Test lifecycle hooks & ExtentReports setup
│       │   │   ├── HomeSearchProductTests.java  # Home page, Search and PDP tests
│       │   │   └── CartLoginTests.java          # Cart operations and Login flow tests
│       │   └── utils/
│       │       └── TestDataReader.java          # Reads testdata.properties values
│       └── resources/
│           ├── config.properties                # Global framework configuration keys
│           └── testdata.properties              # Test cases input data keys
```

---

## Setup & Verification

1. Download or clone this repository to your local workspace.
2. Open a terminal/shell in the project root directory.
3. Run the following command to verify dependencies download and compilation:
   ```bash
   mvn clean compile
   ```
   A successful build confirms your project structure is correct and all dependencies are resolved.

---

## Configuration (`config.properties`)

The file `src/test/resources/config.properties` governs framework execution. You can tweak browser and execution options without modifying code or recompiling:

* **`url`**: Target web address (default: `https://www.amazon.in/`).
* **`browser`**: Target browser for execution (supports `chrome`, `edge`, or `firefox`).
* **`implicitWait`**: Default Selenium implicit wait timeout in seconds.
* **`explicitWait`**: WebDriver explicit wait timeout in seconds.
* **`headless`**: Runs the browser headlessly when set to `true`, and headed when set to `false`.

---

## Running Tests

Execute the following command to run all test suites:
```bash
mvn test
```
TestNG/Surefire automatically detects and runs all test classes in the `src/test/java/com/amazon/test/tests` directory.

---

## Expected Results

When the test run completes, you will see a build failure output. **This is expected and correct by design**:

* **Total Tests Run**: 12
* **Passes**: 10
* **Failures**: 2 (Deliberately failing test cases)

### The 2 Intentional Failures:
1. **`HomeSearchProductTests.testIntentionalFailure_HomePageTitleMismatch`**: Asserting the homepage title matches an obviously wrong literal string.
2. **`CartLoginTests.testIntentionalFailure_WrongCartSubtotal`**: Asserting that the cart subtotal is an incorrect value (`₹0.00`) instead of the actual price of the added item.

*These failure scenarios exist to fulfill the assignment requirement of demonstrating and verifying the automated screenshot capture and report logging mechanism upon assertion failures.*

---

## Reports and Screenshots

Following test execution, results are generated in the `test-output` directory:

1. **ExtentReports**: Found at `test-output/ExtentReports/ExtentReport_<timestamp>.html`. Open this file in any web browser to view the step-by-step log details, status (PASS/FAIL), and embedded failure screenshots.
2. **Screenshots**: Located in `test-output/screenshots/`. In the event of a test failure, a screenshot is automatically captured. The file naming format is derived directly from the test method name and the custom assertion error message.

---

## Login Flow Constraint

The `LoginPage` and its corresponding test class `CartLoginTests` deliberately stop at the password entry step. **Under no circumstances does the framework click the final Sign-In submit button**. 

*Reason:* Submitting the sign-in form (even with fake/invalid test credentials) triggers Amazon's device-verification / One-Time Password (OTP) request challenge flow. To avoid account blocks and bypass manual CAPTCHA/OTP triggers, the flow is intentionally bounded to stop at the password entry validation.

---

## Environment & Run Limitations

* **Chrome**: Fully tested and verified in both headed and headless modes across multiple runs.
* **Edge**: During testing, Edge driver downloads were blocked by a DNS resolution failure to Microsoft's driver host (`msedgedriver.azureedge.net`). This is a sandboxed environment/network limitation; the Edge code path in `DriverFactory` is structurally identical to Chrome's.
* **Firefox**: Blocked on the verification environment because Mozilla Firefox was not pre-installed on the host system.
