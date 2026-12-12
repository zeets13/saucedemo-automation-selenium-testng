# SauceDemo Automation Framework

A test automation framework built using **Selenium WebDriver, Java, TestNG and Gradle**. This project automates key user workflows of the [SauceDemo](https://www.saucedemo.com/) application using the Page Object Model (POM) design pattern.

## Tech Stack

- **Java 21** – Programming language
- **Selenium WebDriver 4.54.0** – Browser automation
- **TestNG 7.12.0** – Test execution and test management
- **Gradle** – Build and dependency management
- **Allure Reports** – Test reporting
- **Log4j2** – Logging
- **IntelliJ IDEA** – IDE
- **Google Chrome** – Browser

## Automated Test Scenarios

### 1. Login
- Verify login page.
- Verify successful login with valid credentials.
- Verify login failure with invalid credentials.
- Validate required field errors.


### 2. Cart
- Verify cart page.
- Verify added products.
- Remove products from cart.
- Navigate to checkout.

### 3. Checkout
- Verify checkout information page.
- Submit valid checkout information.
- Validate empty First Name.
- Validate empty Last Name.
- Validate empty Postal Code.
- Complete the checkout process.
- Verify order confirmation.


This framework follows the **Page Object Model (POM)** design pattern.
Each application page has a separate class containing its web elements and related actions. Test classes interact with these page objects instead of directly interacting with locators.


## Prerequisites

To run the project, you need:

- Java JDK 21
- IntelliJ IDEA
- Google Chrome
- Git


## Setup Instructions

### 1. Clone the repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### 2. Open the project

Open the cloned project folder in IntelliJ IDEA and allow Gradle to synchronize the dependencies.

### 3. Configure Java

Set the project SDK and Gradle JVM to Java 21.

In IntelliJ IDEA:

`Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JVM`

Select JDK 21.

### 4. Configure application properties

Update `config.properties` with the required application settings.

Example:

```properties
browser=chrome
baseURL=https://www.saucedemo.com/
implicitWait=10
```

## Running Tests

### Run the complete test suite

```bash
.\gradlew.bat clean test
```

### Run tests using TestNG XML

The TestNG suite is configured in:

```text
src/test/resources/testng.xml
```


### View test results

After execution, Gradle test reports are available at:

```text
build/reports/tests/test/index.html
```

## Allure Reporting

This framework uses Allure for detailed test execution reports.

### Generate Allure report

First, execute the tests:

```bash
.\gradlew.bat clean test
```

Then generate the report:

```bash
.\gradlew.bat allureReport
```

### Open Allure report

```bash
.\gradlew.bat allureServe
```

Allure reports provide test execution details, including passed, failed, and skipped tests, along with attached screenshots when configured.

## Logging and Screenshots

- Log4j2 is used to record test execution activities.
- Screenshots are captured when a test fails.
- Screenshots are saved locally in the `screenshots/` directory.
- Failure screenshots are attached to Allure reports when configured.


## Test Application

[https://www.saucedemo.com/](https://www.saucedemo.com/)
