# Smart Task Manager — Selenium WebDriver & TestNG Automation Suite

An end-to-end automated testing project built with **Java 17**, **Maven**, **Selenium WebDriver**, and **TestNG**. It validates a custom local Task Manager login portal (`task-portal.html`) and transitions seamlessly into live browser form and navigation testing.

## 🚀 Features & Selenium Concepts Covered
- **Manage & Wait:** `window().maximize()`, `deleteAllCookies()`, `implicitlyWait(Duration.ofSeconds(10))`
- **Text & Keys:** `sendKeys()`, `Keys.CONTROL + "a"` (overwrite), `Keys.TAB`, `getText()`
- **Checkbox & Click:** `click()`, `isSelected()` verification
- **Button & Click:** Login and form submission actions
- **Windows Handling:** `getWindowHandle()`, `getWindowHandles()`, `switchTo().window()`
- **Navigation:** `navigate().to()`, `back()`, `forward()`, `refresh()`

## 📁 Project Structure
```text
SmartTaskAutomation/
├── src/
│   ├── main/resources/
│   │   └── task-portal.html         # Custom Task Manager Login UI
│   └── test/
│       ├── java/taskmanager/
│       │   └── SmartTaskTest.java   # Main TestNG + Selenium Test Suite
│       └── resources/
│           └── testng.xml           # TestNG Suite Configuration
├── .gitignore
├── pom.xml                          # Maven Dependencies (Java 17, Selenium, TestNG)
└── README.md
```

## ▶️ How to Run
1. Clone the repository and import it into **Eclipse IDE** (`File -> Import -> Maven -> Existing Maven Projects`).
2. Right-click `pom.xml` -> **Run As -> Maven test**.
3. Open `target/surefire-reports/emailable-report.html` to view the TestNG HTML execution report.
