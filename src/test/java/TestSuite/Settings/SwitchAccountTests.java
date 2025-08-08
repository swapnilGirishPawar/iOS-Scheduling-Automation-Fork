package TestSuite.Settings;

import BaseClass.Hooks;
import Pages.Login.LoginPage;
import Pages.Settings.SettingsPage;
import Pages.Settings.SwitchAccountPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class SwitchAccountTests extends CommonUtils {
    private SwitchAccountPage switchAccountPage;
    private SettingsPage settingsPage;
    private LoginPage loginPage;

    @BeforeClass(alwaysRun = true)
    public void setup() throws Exception {
        switchAccountPage = new SwitchAccountPage(Hooks.getDriver());
        settingsPage = new SettingsPage(Hooks.getDriver());
        loginPage = new LoginPage(Hooks.getDriver());
        test = extent.createTest("Switch Account Tests");
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
        if (method.getName().equals("switchAccountLoginFlow")) {
            settingsPage.validateCurrentSession();
        }
    }

    @Test(enabled = true, priority = 1, description = "Verify Switch Account Login Flow", groups = {"regression"})
    public void switchAccountLoginFlow() throws Throwable {
        if (accountType.equals("normal") || accountType.equals("NA")) {
            loginPage.loginWithSwitchAccount();
        } else {
            settingsPage.clickSettings();
            settingsPage.verifyLogout();
            loginPage.loginWithSwitchAccount();
        }
    }

    @Test(enabled = true, priority = 2, description = "Verify Switch Account navigation Flow", groups = {"regression"})
    public void switchAccountNavigation() throws Exception {
        settingsPage.clickSettings();
        if (settingsPage.isSwitchAccount()) {
            passMessage("Switch Account Option is available.");
            settingsPage.clickSwitchAccount();
            if (switchAccountPage.isSwitchAccountPageTitle() && switchAccountPage.isSwitchButton()) {
                passMessage("Navigate to Switch Account Page is successful.");
                switchAccountPage.clickBackButton();
            }
        }
    }
    @Test(enabled = true, priority = 3, description = "Verify switching to different account", groups = {"regression"}, dependsOnMethods = "switchAccountNavigation")
    public void switchAccountDifferentAccount() throws Throwable {
        settingsPage.clickSwitchAccount();
        switchAccountPage.secondaryAccountShouldMatchCountOfAccounts();
        switchAccountPage.switchToSecondaryAccount();
        switchAccountPage.clickSwitchButton();
        switchAccountPage.switchedAccountValidation();
    }

}
