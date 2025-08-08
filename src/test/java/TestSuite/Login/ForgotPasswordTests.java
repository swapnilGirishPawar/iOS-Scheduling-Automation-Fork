package TestSuite.Login;

import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Login.LoginPage;
import Pages.Login.ForgotPasswordPage;
import Utils.CommonUtils;
import org.testng.Assert;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.util.Objects;

import static API.AccountManager.resetPassword;


public class ForgotPasswordTests extends CommonUtils {
    private LoginPage loginPage;
    private ForgotPasswordPage forgotPasswordPage;
    private CalendarPage calendarPage;

    @BeforeClass(alwaysRun = true)
    @Parameters({"platform"})
    public void setup(String platform) throws Throwable {
        this.platform = platform;
        loginPage = new LoginPage(Hooks.getDriver());
        forgotPasswordPage = new ForgotPasswordPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        test = extent.createTest("Login");
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify navigation to Forgot Password page from Login page")
    public void testNavigateToForgotPasswordPage() {
        loginPage.clickContinueWithEmail();
        if (loginPage.forgotPassword.isDisplayed()) {
            loginPage.clickForgotPassword();
            Assert.assertTrue(forgotPasswordPage.forgotPasswordPageTitle.isDisplayed(), "Forgot Password page title is not displayed");
            Assert.assertTrue(forgotPasswordPage.emailInput.isDisplayed(), "Forgot Password page - email field is not displayed");
            passMessage("Forgot Password option is displayed on the Login page and navigated to Forgot Password page successfully");
        } else {
            failMessage("Forgot Password option is not displayed on the Login page");
        }
    }

    @Test(enabled = true, priority = 2, description = "Verify sending reset link for empty email", dependsOnMethods = "testNavigateToForgotPasswordPage")
    public void testSendResetLinkButtonWithEmptyEmail() {
        if (platform.equalsIgnoreCase("iOS")) {
            forgotPasswordPage.tapSendResetLinkButton();
            Assert.assertTrue(forgotPasswordPage.emailErrorMessage.isDisplayed(), "Empty email error message is not displayed");
            if (Objects.equals(getText(forgotPasswordPage.emailErrorMessage, "Email Field")[1], "This field is required")) {
                passMessage("Empty email error message is displayed when trying to send reset link with empty email");
            } else {
                failMessage("Empty email error message is not displayed as expected");
            }
        } else {
            skipMessage("Empty email error message is not available for Android platform");
        }
    }

    @Test(priority = 3, description = "Verify sending reset link for wrong email", dependsOnMethods = "testNavigateToForgotPasswordPage")
    public void testSendResetLinkButtonWithWrongEmail() {
        forgotPasswordPage.enterEmail("WrongEmailInput");
        forgotPasswordPage.tapSendResetLinkButton();
        Assert.assertTrue(forgotPasswordPage.emailErrorMessage.isDisplayed(), "Wrong email error message is not displayed");
        if (platform.equalsIgnoreCase("iOS")) {
            if (Objects.equals(getText(forgotPasswordPage.emailErrorMessage, "Email Field")[1], "Please enter a valid email address")) {
                passMessage("Wrong email error message is displayed when trying to send reset link with wrong email");
            } else {
                failMessage("Wrong email error message is not displayed as expected");
            }
        } else {
            if (Objects.equals(getText(forgotPasswordPage.emailErrorMessage, "Email Field")[1], "Enter a valid email address")) {
                passMessage("Wrong email error message is displayed when trying to send reset link with wrong email");
            } else {
                failMessage("Wrong email error message is not displayed as expected");
            }
        }
    }

    @Test(priority = 4, description = "Verify sending reset link for valid email", dependsOnMethods = "testNavigateToForgotPasswordPage")
    public void testSendResetLinkButtonWithValidEmail() {
        try {
            forgotPasswordPage.enterEmail(ReadProperties("username", LocatorPropertiesFile3));
            forgotPasswordPage.tapSendResetLinkButton();
            if (platform.equalsIgnoreCase("iOS")) {
                forgotPasswordPage.isSuccessMessage();
                Thread.sleep(3000); // wait for success message to appear, mandatory for iOS
            } else if (isNotDisplayStatus(forgotPasswordPage.emailErrorMessage, "Email Error Message")) {
                passMessage("Success message is displayed when trying to send reset link with valid email");
            } else {
                failMessage("Success message is not displayed when trying to send reset link with valid email");
            }
            deviceBackButton();
            loginPage.tapBackButton();
        } catch (InterruptedException e) {
            failMessage("Test interrupted: " + e.getMessage());
        }
    }

    @Test(priority = 5, description = "Verify updating to new password using reset link", dependsOnMethods = "testNavigateToForgotPasswordPage")
    public void testUpdatePasswordUsingResetLink() throws Throwable {
        resetPassword();
    }

    @Test(priority = 6, description = "Verify login with new password after reset", dependsOnMethods = "testUpdatePasswordUsingResetLink")
    public void testLoginWithNewPassword() throws Throwable {
        loginPage.clickContinueWithEmail();
        loginPage.enterEmail();
        loginPage.enterUpdatedPassword();
        loginPage.clickLoginButton();
        calendarPage.tapOnCalendar();
        if (isDisplayStatus(calendarPage.calendar, "Calendar Page")) {
            passMessage("User logged in successfully with new password");
        } else {
            failMessage("User failed to log in with new password");
        }
    }
}
