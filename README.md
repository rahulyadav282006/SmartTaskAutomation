# Smart Task Manager — Selenium WebDriver & TestNG Automation Suite

An end-to-end automated web testing project built with **Core Java (JDK 17)**, **Selenium WebDriver (4.13.0)**, **TestNG (7.5)**, and **Apache Maven**.

The suite automates a complete, connected user journey across three screens:
1. **Local Login Portal (`src/main/resources/task-portal.html`)** — Tests negative login rejection, keyboard shortcuts (`Ctrl+A`, `Keys.TAB`), checkbox selection, and valid authentication.
2. **Local Active Task Dashboard (`src/main/resources/task-dashboard.html`)** — Validates browser history navigation (`navigate().to()`, `back()`, `forward()`, `refresh()`) and launches the task creation form in a new tab.
3. **Live Task Creation Form (`https://www.selenium.dev/selenium/web/web-form.html`)** — Validates multi-tab window switching (`getWindowHandle()`, `getWindowHandles()`, `switchTo().window()`), task entry, checkbox selection, and form submission.

---

## Selenium & TestNG Concepts Covered

| Concept | Selenium / TestNG API Used | Implementation in Suite |
| :--- | :--- | :--- |
| **Manage & Waits** | `manage().window().maximize()`, `deleteAllCookies()`, `implicitlyWait()` | `@BeforeClass setUp()` initializes Chrome, clears cookies, maximizes viewport, and sets a 10s implicit wait. |
| **Text Input & Read** | `sendKeys()`, `getText()`, `getAttribute("value")` | Enters wrong/valid credentials, enters task titles, and asserts `#status` and `#message` banners. |
| **Keyboard Keys** | `Keys.CONTROL + "a"`, `Keys.TAB` | Overwrites invalid login credentials with valid credentials (`raj@tasks.com` / `Task@123`). |
| **Checkbox & Click** | `click()`, `isSelected()` | Selects and verifies `#rememberMe` on the login page and `#my-check-2` on the live task form. |
| **Button & Click** | `findElement(By.id("loginBtn"))`, `By.tagName("button")` | Triggers both negative and positive login validation and submits the live task form. |
| **Navigation** | `navigate().to()`, `back()`, `forward()`, `refresh()` | Navigates between `task-portal.html` and `task-dashboard.html` and verifies browser history transitions. |
| **Windows** | `getWindowHandle()`, `getWindowHandles()`, `switchTo().window()` | Switches WebDriver focus from `task-dashboard.html` to the newly opened `web-form.html` tab. |
| **TestNG Framework** | `@BeforeClass`, `@Test(priority = 1..8)`, `@AfterClass`, `Assert` | Executes 8 prioritized test cases sequentially and generates HTML/XML reports via Maven Surefire. |

---

## Project Structure

```text
SmartTaskAutomation/
├── pom.xml                                  # Maven dependencies (Selenium 4.13.0, TestNG 7.5, SLF4J NOP 1.7.36)
├── README.md                                # Project overview, architecture, and execution instructions
├── .gitignore                               # Excludes target/, test-output/, and IDE metadata
├── src/
│   ├── main/
│   │   └── resources/
│   │       ├── task-portal.html             # Local Smart Task Manager Login UI
│   │       └── task-dashboard.html          # Local Active Task Dashboard UI
│   └── test/
│       ├── java/
│       │   └── taskmanager/
│       │       ├── TaskPortalActions.java   # Reusable Selenium WebDriver browser actions
│       │       └── SmartTaskTest.java       # TestNG test class with 8 prioritized assertions
│       └── resources/
│           └── testng.xml                   # TestNG suite configuration
└── target/
    └── surefire-reports/
        └── emailable-report.html            # Generated TestNG HTML execution report
```

---

## Automated Test Cases (8/8 Passing)

| Test ID | Test Method (`SmartTaskTest`) | Action Method (`TaskPortalActions`) | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| **TC01** | `test1_PortalLaunchAndManage` | `launchAndManageBrowser()`, `openLocalPortal()` | Page title equals `"Smart Task Manager - Login"`. | PASS |
| **TC02** | `test2_WrongLoginAttempt` | `attemptWrongLogin("wronguser", "Wrong@123")` | Login rejected; status displays `"Invalid credentials"`. | PASS |
| **TC03** | `test3_TextAndKeyboardKeys` | `enterCredentialsWithKeys("raj@tasks.com", "Task@123")` | `Ctrl+A` overwrites fields; username equals `"raj@tasks.com"`. | PASS |
| **TC04** | `test4_CheckboxSelection` | `selectRememberMeCheckbox()` | `#rememberMe` checkbox `isSelected()` returns `true`. | PASS |
| **TC05** | `test5_LoginButtonClick` | `clickLoginButton()` | Status banner displays `"Login successful"`. | PASS |
| **TC06** | `test6_BrowserNavigationToDashboard` | `navigateToActiveDashboard(dashboardUrl)` | Visits `task-dashboard.html`, runs `back()`, `forward()`, `refresh()`. | PASS |
| **TC07** | `test7_MultipleWindowsToTaskForm` | `openTaskFormInNewTab()` | Clicks `#addTaskLink` and switches to `web-form.html` tab. | PASS |
| **TC08** | `test8_LiveTaskFormSubmission` | `submitTaskForm("Complete Selenium TestNG Project")` | Checkbox verified and confirmation reads `"Received!"`. | PASS |

---

## Prerequisites & Execution

### Prerequisites
* **Java Development Kit (JDK 17)**
* **Apache Maven (3.6+)**
* **Google Chrome** (managed automatically by Selenium Manager)

### Run via Command Line
```bash
mvn clean test
```

### Run via Eclipse IDE
1. Import via **File -> Import -> Maven -> Existing Maven Projects**.
2. Right-click `SmartTaskAutomation` -> **Run As -> Maven test**.
3. Confirm console output shows:
   `Tests run: 8, Failures: 0, Errors: 0, Skipped: 0 — BUILD SUCCESS`
4. View the HTML report at `target/surefire-reports/emailable-report.html