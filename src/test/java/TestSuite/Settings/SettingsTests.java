package TestSuite.Settings;

import BaseClass.Hooks;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class SettingsTests extends CommonUtils {
    private SettingsPage settingsPage;
    private AppiumDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setup() throws Exception {
        settingsPage = new SettingsPage(Hooks.getDriver());
        test = extent.createTest("Settings page");
    }
    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify Logout",groups = {"regression"})
    public void verifyLogout() {
        settingsPage.clickSettings();
        settingsPage.clickLogOut();
        settingsPage.clickYesLogOut();
        settingsPage.verifyLogoutSuccess();
    }
}
