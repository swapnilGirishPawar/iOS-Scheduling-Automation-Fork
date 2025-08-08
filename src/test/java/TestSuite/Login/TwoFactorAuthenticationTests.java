package TestSuite.Login;

import API.StaffServiceManager;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Login.LoginPage;
import Pages.Login.TwoFactorAuthenticationPage;
import Utils.CommonUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

import static API.StaffServiceManager.checkAndEnableUserLevelTwoFactorAuthentication;

public class TwoFactorAuthenticationTests extends CommonUtils {
    private LoginPage loginPage;
    private CalendarPage calendarPage;
    private TwoFactorAuthenticationPage twoFactorAuthenticationPage;
    private StaffServiceManager staffServiceManager;
    static boolean isMFAEnabled = false;

    @BeforeClass
    public void setup() throws Throwable {
        loginPage = new LoginPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        twoFactorAuthenticationPage = new TwoFactorAuthenticationPage(Hooks.getDriver());
        test = extent.createTest("2FA Login Flow");
        staffServiceManager = StaffServiceManager.getInstance();

    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 0, description = "Check 2FA status and Enable 2FA for the user account if it is Disable")
    public void enableTwoFactorAuthentication() throws Throwable {
        isMFAEnabled = staffServiceManager.checkTwoFactorAuthenticationStatus();
        if (!isMFAEnabled) {
            node.info("2FA is not enabled for the user account. Enabling it now...");
            checkAndEnableUserLevelTwoFactorAuthentication();
            isMFAEnabled = staffServiceManager.checkTwoFactorAuthenticationStatus();
            if(isMFAEnabled){
                passMessage("2FA is enabled for the user account.");
            } else {
                failMessage("2FA is not enabled for the user account.");
            }
        }
        Assert.assertTrue(isMFAEnabled, "2FA is not enabled.");
    }

    @Test(enabled = true, priority = 1, description = "Verify the login process for accounts using two-factor authentication, confirming the display of the MFA prompt.", dependsOnMethods = "enableTwoFactorAuthentication")
    public void verifyTwoFactorAuthenticationPage() throws Throwable {
        loginPage.clickContinueWithEmail();
        loginPage.enter2FAEnabledAccountEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        twoFactorAuthenticationPage.verifyMfaPageOpened();
    }

    @Test(enabled = true, priority = 2, description = "Verify that providing a wrong OTP during the 2FA process results in the display of a clear error message.", dependsOnMethods = "verifyTwoFactorAuthenticationPage")
    public void verifyInvalidTwoFactorAuthenticationOtpFlow() throws Throwable {
        twoFactorAuthenticationPage.enterWrongOtp();
        twoFactorAuthenticationPage.clickOnEnter();
        twoFactorAuthenticationPage.verifyErrorMessage();
        twoFactorAuthenticationPage.clearOtpField();
    }

    @Test(enabled = true, priority = 3, description = "Verify that providing a valid OTP during the 2FA process results in landing on calendar page successfully.", dependsOnMethods = "verifyTwoFactorAuthenticationPage")
    public void verifyValidTwoFactorAuthenticationOtpFlow() throws Throwable {
        twoFactorAuthenticationPage.enterValidOTP();
        twoFactorAuthenticationPage.clickOnEnter();
        if (isDisplayStatus(calendarPage.calendar, "calendar page tab") && isDisplayStatus(calendarPage.globalPlusButton, "Global Plus Button")) {
            passMessage("2FA OTP entered successfully and landed on calendar page");
        } else {
            failMessage("2FA OTP not entered successfully and not landed on calendar page");
        }
    }
}
