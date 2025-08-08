package TestSuite.Settings;

import BaseClass.Hooks;
import Pages.Settings.IntegrationPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.lang.reflect.Method;


public class IntegrationsTests extends CommonUtils {
    IntegrationPage integrationPage;
    SettingsPage settingsPage;
    private String platform;

    @BeforeClass(alwaysRun = true)
    @Parameters({"platform"})
    public void setup(String platform) throws Throwable {
        this.platform = platform;
        integrationPage = new IntegrationPage(Hooks.getDriver());
        settingsPage = new SettingsPage(Hooks.getDriver());
        test = extent.createTest("Integration Page ");
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify the Integration Page when no internet connection is available.", groups = {"webviews", "regression"})
    public void VerifyIntegrationPageWithNoInternet() throws Throwable {
        if (platform.equalsIgnoreCase("iOS")) {
            settingsPage.clickSettings();
            CommonUtils.disableNetwork();
            settingsPage.clickIntegrations();
            integrationPage.verifyIntegrationPageNotLoading();
            CommonUtils.enableNetwork();
            integrationPage.clickOnBackButton();
        } else {
            node.info("This test is not applicable for Android");
            logTrace("This test is not applicable for Android");
        }
    }

    @Test(enabled = true, priority = 2, description = "Verify Integration Page is loading", groups = {"webviews", "regression","smoke"})
    public void VerifyIntegrationPageIsLoading() throws Throwable {
        settingsPage.clickSettings();
        settingsPage.clickIntegrations();
        integrationPage.verifyIntegrationPage();
        integrationPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 3, description = "Verify Zoom Integration Page", dependsOnMethods = "VerifyIntegrationPageIsLoading", groups = {"webviews", "regression","smoke"})
    public void VerifyZoomIntegrationPage() throws Throwable {
        settingsPage.clickIntegrations();
        integrationPage.clickOnZoomIntegration();
        integrationPage.verifyIntegrationDetailsPage("Zoom");
        integrationPage.backToIntegrationPage();
    }

    @Test(enabled = true, priority = 4, description = "Verify Google Meet Integration Page", dependsOnMethods = "VerifyIntegrationPageIsLoading", groups = {"webviews", "regression","smoke"})
    public void VerifyGoogleMeetIntegrationPage() throws Throwable {
        integrationPage.clickOnGoogleMeetIntegration();
        integrationPage.verifyIntegrationDetailsPage("Google Meet");
        integrationPage.backToIntegrationPage();
    }

    @Test(enabled = true, priority = 5, description = "Verify Facebook Integration Page", dependsOnMethods = "VerifyIntegrationPageIsLoading", groups = {"webviews", "regression","smoke"})
    public void VerifyFacebookIntegrationPage() throws Throwable {
        integrationPage.clickOnFacebookIntegration();
        integrationPage.verifyIntegrationDetailsPage("Facebook");
        integrationPage.backToIntegrationPage();
    }

    @Test(enabled = true, priority = 6, description = "Verify Stripe Integration Page", dependsOnMethods = "VerifyIntegrationPageIsLoading", groups = {"webviews", "regression","smoke"})
    public void VerifyStripeIntegrationPage() throws Throwable {
        integrationPage.clickOnStripeIntegration();
        integrationPage.verifyIntegrationDetailsPage("Stripe");
        integrationPage.backToIntegrationPage();
    }

    @Test(enabled = true, priority = 7, description = "Verify Square Integration Page", dependsOnMethods = "VerifyIntegrationPageIsLoading", groups = {"webviews", "regression","smoke"})
    public void VerifySquareIntegrationPage() throws Throwable {
        integrationPage.clickOnSquareIntegration();
        integrationPage.verifyIntegrationDetailsPage("Square");
        integrationPage.backToIntegrationPage();
        integrationPage.clickOnBackButton();
    }
}
