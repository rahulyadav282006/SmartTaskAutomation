package taskmanager;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SmartTaskTest {

    TaskPortalActions seleniumActions = new TaskPortalActions();

    @BeforeClass
    public void setUp() {
        System.out.println("=== Starting Smart Task Manager Test Suite ===");
        seleniumActions.launchAndManageBrowser();
    }

    @Test(priority = 1)
    public void test1_PortalLaunchAndManage() {
        String title = seleniumActions.openLocalPortal();
        Assert.assertEquals(title, "Smart Task Manager - Login");
        System.out.println("[PASS] Test 1: Portal Launch & Manage Verified");
    }

    @Test(priority = 2)
    public void test2_WrongLoginAttempt() throws InterruptedException {
        String errorStatus = seleniumActions.attemptWrongLogin("wronguser", "Wrong@123");
        Assert.assertFalse(errorStatus.isEmpty(), "Error message should be displayed for invalid login");
        Assert.assertNotEquals(errorStatus, "Login successful");
        System.out.println("[PASS] Test 2: Wrong Login Rejected Verified -> Message: " + errorStatus);
    }

    @Test(priority = 3)
    public void test3_TextAndKeyboardKeys() throws InterruptedException {
        String enteredUser = seleniumActions.enterCredentialsWithKeys("raj@tasks.com", "Task@123");
        Assert.assertEquals(enteredUser, "raj@tasks.com");
        System.out.println("[PASS] Test 3: Text Input & Keyboard Keys (Ctrl+A, TAB) Verified");
    }

    @Test(priority = 4)
    public void test4_CheckboxSelection() throws InterruptedException {
        boolean isChecked = seleniumActions.selectRememberMeCheckbox();
        Assert.assertTrue(isChecked);
        System.out.println("[PASS] Test 4: Checkbox Selection Verified");
    }

    @Test(priority = 5)
    public void test5_LoginButtonClick() throws InterruptedException {
        String status = seleniumActions.clickLoginButton();
        Assert.assertEquals(status, "Login successful");
        System.out.println("[PASS] Test 5: Valid Login Button & Confirmation Text Verified");
    }

    @Test(priority = 6)
    public void test6_BrowserNavigationToDashboard() throws InterruptedException {
        String dashboardUrl = new java.io.File("src/main/resources/task-dashboard.html").toURI().toString();
        String visitedUrl = seleniumActions.navigateToActiveDashboard(dashboardUrl);
        Assert.assertTrue(visitedUrl.contains("task-dashboard.html"));
        System.out.println("[PASS] Test 6: Navigation (Login <-> Active Task Dashboard) Verified");
    }

    @Test(priority = 7)
    public void test7_MultipleWindowsToTaskForm() throws InterruptedException {
        String newTabUrl = seleniumActions.openTaskFormInNewTab();
        Assert.assertTrue(newTabUrl.contains("web-form.html"));
        System.out.println("[PASS] Test 7: Window Switch (Dashboard -> Web Form) Verified");
    }



    @Test(priority = 8)
    public void test8_LiveTaskFormSubmission() throws InterruptedException {
        String confirmationMsg = seleniumActions.submitTaskForm("Complete Selenium TestNG Project");
        Assert.assertTrue(seleniumActions.isCheckboxVerified);
        Assert.assertEquals(confirmationMsg, "Received!");
        System.out.println("[PASS] Test 8: Live Task Form Submission Verified");
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(1000);
        seleniumActions.closeBrowser();
        System.out.println("=== All 8 Test Cases Executed Successfully ===");
    }
}
