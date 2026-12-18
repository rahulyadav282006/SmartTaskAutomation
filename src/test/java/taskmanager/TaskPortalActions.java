package taskmanager;

import java.io.File;
import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskPortalActions {

    WebDriver driver;
    public boolean isCheckboxVerified = false;

    // 1. MANAGE & WAIT
    public void launchAndManageBrowser() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public String openLocalPortal() {
        String url = new File("src/main/resources/task-portal.html").toURI().toString();
        driver.get(url);
        return driver.getTitle();
    }

    // 2. NEGATIVE LOGIN (WRONG CREDENTIALS)
    public String attemptWrongLogin(String wrongUser, String wrongPass) throws InterruptedException {
        WebElement user = driver.findElement(By.id("username"));
        WebElement pass = driver.findElement(By.id("password"));

        user.clear();
        user.sendKeys(wrongUser);
        Thread.sleep(500);

        pass.clear();
        pass.sendKeys(wrongPass);
        Thread.sleep(500);

        driver.findElement(By.id("loginBtn")).click();
        Thread.sleep(800);

        return driver.findElement(By.id("status")).getText();
    }

    // 3. TEXT & KEYS (OVERWRITE WRONG CREDENTIALS WITH VALID ONES)
    public String enterCredentialsWithKeys(String username, String password) throws InterruptedException {
        WebElement user = driver.findElement(By.id("username"));
        user.sendKeys(Keys.CONTROL, "a");
        user.sendKeys(username);
        user.sendKeys(Keys.TAB);

        WebElement pass = driver.findElement(By.id("password"));
        pass.sendKeys(Keys.CONTROL, "a");
        pass.sendKeys(password);
        Thread.sleep(600);

        return user.getAttribute("value");
    }

    // 4. CHECKBOX & CLICK
    public boolean selectRememberMeCheckbox() throws InterruptedException {
        WebElement checkbox = driver.findElement(By.id("rememberMe"));
        checkbox.click();
        Thread.sleep(600);
        return checkbox.isSelected();
    }

    // 5. BUTTON & CLICK (VALID LOGIN)
    public String clickLoginButton() throws InterruptedException {
        driver.findElement(By.id("loginBtn")).click();
        Thread.sleep(800);
        return driver.findElement(By.id("status")).getText();
    }

    // 6. NAVIGATION (LOGIN -> ACTIVE TASK DASHBOARD)
    public String navigateToActiveDashboard(String dashboardUrl) throws InterruptedException {
        driver.navigate().to(dashboardUrl);
        String visitedUrl = driver.getCurrentUrl();
        Thread.sleep(1000);

        driver.navigate().back();    // Back to Login
        Thread.sleep(800);
        driver.navigate().forward(); // Forward to Active Task Dashboard
        Thread.sleep(800);
        driver.navigate().refresh(); // Refresh Dashboard
        Thread.sleep(1000);

        return visitedUrl;
    }

    // 7. WINDOWS HANDLING (DASHBOARD -> NEW TAB WEB FORM)
    public String openTaskFormInNewTab() throws InterruptedException {
        String dashboardWindow = driver.getWindowHandle();
        driver.findElement(By.id("addTaskLink")).click();
        Thread.sleep(1500);

        for (String win : driver.getWindowHandles()) {
            if (!win.equals(dashboardWindow)) {
                driver.switchTo().window(win);
            }
        }
        return driver.getCurrentUrl();
    }


    // 8. LIVE FORM SUBMISSION
    public String submitTaskForm(String taskName) throws InterruptedException {
        WebElement taskInput = driver.findElement(By.id("my-text-id"));
        taskInput.sendKeys(taskName);
        Thread.sleep(800);

        WebElement taskCheckbox = driver.findElement(By.id("my-check-2"));
        taskCheckbox.click();
        isCheckboxVerified = taskCheckbox.isSelected();
        Thread.sleep(800);

        driver.findElement(By.tagName("button")).click();
        Thread.sleep(1000);

        return driver.findElement(By.id("message")).getText();
    }

    // CLOSE BROWSER
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
