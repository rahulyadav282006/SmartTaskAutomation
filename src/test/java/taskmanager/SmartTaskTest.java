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
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SmartTaskTest {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        // Suppress unnecessary Selenium warning logs
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();

        // 1. MANAGE & WAIT: Maximize window, clear cookies, and set implicit wait
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void testLoginTextCheckboxKeysAndButton() throws InterruptedException {
        // Load the local Smart Task Manager login page
        String url = new File("src/main/resources/task-portal.html").toURI().toString();
        driver.get(url);
        Assert.assertEquals(driver.getTitle(), "Smart Task Manager - Login");
        Thread.sleep(1000);

        // 2. TEXT & KEYS: Enter text, overwrite using Ctrl+A, and press TAB
        WebElement user = driver.findElement(By.id("username"));
        user.sendKeys("wronguser");
        Thread.sleep(800);
        user.sendKeys(Keys.CONTROL, "a");
        user.sendKeys("raj@tasks.com");
        user.sendKeys(Keys.TAB);

        WebElement pass = driver.findElement(By.id("password"));
        pass.sendKeys("Task@123");
        Thread.sleep(800);

        // 3. CHECKBOX & CLICK: Select and verify the Remember Me checkbox
        WebElement checkbox = driver.findElement(By.id("rememberMe"));
        checkbox.click();
        Assert.assertTrue(checkbox.isSelected());
        Thread.sleep(800);

        // 4. BUTTON & CLICK: Click the login button and verify confirmation text
        driver.findElement(By.id("loginBtn")).click();
        Thread.sleep(800);

        String status = driver.findElement(By.id("status")).getText();
        Assert.assertEquals(status, "Login successful");
    }

    @Test(priority = 2)
    public void testWindowsSwitchToTaskBoard() throws InterruptedException {
        // 5. WINDOWS: Save main window handle, open new tab, and switch to it
        String mainWindow = driver.getWindowHandle();
        driver.findElement(By.id("portalLink")).click();
        Thread.sleep(1500);

        for (String win : driver.getWindowHandles()) {
            if (!win.equals(mainWindow)) {
                driver.switchTo().window(win);
            }
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("web-form.html"));
        Thread.sleep(1500);
    }

    @Test(priority = 3)
    public void testNavigationAndLiveTaskEntry() throws InterruptedException {
        // 6. NAVIGATION: Perform to(), back(), forward(), and refresh()
        driver.navigate().to("https://selenium.dev");
        Assert.assertTrue(driver.getCurrentUrl().contains("selenium.dev"));
        Thread.sleep(1000);

        driver.navigate().back();
        Thread.sleep(1000);
        driver.navigate().forward();
        Thread.sleep(1000);
        driver.navigate().back();
        Thread.sleep(1000);
        driver.navigate().refresh();
        Thread.sleep(1500);

        // Enter a task in the text input field
        WebElement taskInput = driver.findElement(By.id("my-text-id"));
        taskInput.sendKeys("Complete Selenium TestNG Project");
        Thread.sleep(1000);

        // Select the task checkbox
        WebElement taskCheckbox = driver.findElement(By.id("my-check-2"));
        taskCheckbox.click();
        Assert.assertTrue(taskCheckbox.isSelected());
        Thread.sleep(1000);

        // Click the submit button and verify confirmation message
        driver.findElement(By.tagName("button")).click();
        String message = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(message, "Received!");
        Thread.sleep(1500);
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        // Close all browser windows and end the WebDriver session
        Thread.sleep(1000);
        driver.quit();
    }
}
