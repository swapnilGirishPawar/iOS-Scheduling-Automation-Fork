package TestSuite.Settings;

import BaseClass.Hooks;
import Pages.Settings.BookingPage;
import Pages.Settings.ReviewsPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Method;

public class ReviewsTests extends CommonUtils {

    private SettingsPage settingsPage;
    private ReviewsPage reviewsPage;
    private AppiumDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setup() throws Exception {
        settingsPage = new SettingsPage(Hooks.getDriver());
        reviewsPage = new ReviewsPage(Hooks.getDriver());
        test = extent.createTest("Reviews page");
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify Reviews page with internet", groups = {"webviews", "regression","smoke"})
    public void verifyReviewsPage() {
        settingsPage.clickSettings();
        settingsPage.clickReviews();
        reviewsPage.verifyReviewsPageLoaded();
        reviewsPage.clickBackButton();
        reviewsPage.clickOnCalendar();
    }

    @Test(enabled = true, priority = 2, description = "Verify Reviews page without internet", groups = {"webviews", "regression"})
    public void verifyReviewsPageWithNoInternet() throws IOException, InterruptedException {
        settingsPage.clickSettings();
        CommonUtils.disableInternet();
        settingsPage.clickReviews();
        reviewsPage.noNetworkPage();
        deviceBackButton();
        deviceBackButton();
        reviewsPage.clickOnCalendar();
        CommonUtils.enableInternet();
    }
}
