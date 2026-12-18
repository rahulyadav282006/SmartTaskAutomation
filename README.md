# Smart Task Manager — Selenium WebDriver & TestNG Automation Suite

An end-to-end automated testing project built with **Java 17**, **Maven**, **Selenium WebDriver**, and **TestNG**. Designed using a **Page Object / Separation of Concerns architecture**, it separates Selenium WebDriver browser actions from TestNG test execution and assertions across a **7-test prioritized suite**.

## 🚀 Features & Selenium Concepts Covered
- **Manage & Wait:** `window().maximize()`, `deleteAllCookies()`, `implicitlyWait(Duration.ofSeconds(10))`
- **Text & Keys:** `sendKeys()`, `Keys.CONTROL + "a"` (overwrite), `Keys.TAB`, `getText()`, `getAttribute("value")`
- **Checkbox & Click:** `click()`, `isSelected()` verification
- **Button & Click:** Login and form submission actions
- **Windows Handling:** `getWindowHandle()`, `getWindowHandles()`, `switchTo().window()`
- **Navigation:** `navigate().to()`, `back()`, `forward()`, `refresh()`
- **TestNG Suite & Console Reporting:** `@BeforeClass`, `@AfterClass`, `@Test(priority = 1..7)`, `Assert`, and structured console pass logs

## 📁 Project Structure
```text
SmartTaskAutomation/
├── src/
│   ├── main/resources/
│   │   └── task-portal.html             # Custom Task Manager Login UI
│   └── test/
│       ├── java/taskmanager/
│       │   ├── TaskPortalActions.java   # Selenium WebDriver Actions & Locators
│       │   └── SmartTaskTest.java       # TestNG Suite (7 Prioritized Test Cases & Assertions)
│       └── resources/
│           └── testng.xml               # TestNG Suite Configuration
├── .gitignore
├── pom.xml                              # Maven Dependencies (Java 17, Selenium, TestNG)
└── README.md
```

## 🧪 Test Cases Covered (`SmartTaskTest.java`)
1. **`test1_PortalLaunchAndManage`** — Maximizes browser, clears cookies, loads `task-portal.html`, and verifies page title.
2. **`test2_TextAndKeyboardKeys`** — Enters text, overwrites input using `Keys.CONTROL + "a"`, and navigates fields via `Keys.TAB`.
3. **`test3_CheckboxSelection`** — Clicks the "Remember Me" checkbox and verifies selection state.
4. **`test4_LoginButtonClick`** — Submits login credentials and verifies the `"Login successful"` status message.
5. **`test5_MultipleWindowsHandling`** — Opens the live task board in a new tab and switches WebDriver focus using `getWindowHandles()`.
6. **`test6_BrowserNavigation`** — Executes `navigate().to()`, `back()`, `forward()`, and `refresh()` browser history controls.
7. **`test7_LiveTaskFormSubmission`** — Enters a task, checks the form checkbox, submits the form, and validates the `"Received!"` confirmation.

## ▶️ How to Run
1. Clone the repository and import it into **Eclipse IDE** (`File -> Import -> Maven -> Existing Maven Projects`).
2. Right-click `pom.xml` -> **Run As -> Maven test** (or right-click `SmartTaskTest.java` -> **Run As -> TestNG Test**).
3. View real-time test pass logs in the console, or open `target/surefire-reports/emailable-report.html` for the TestNG HTML execution report.
