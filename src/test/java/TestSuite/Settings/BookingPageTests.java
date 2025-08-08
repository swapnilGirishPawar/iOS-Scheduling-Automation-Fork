package TestSuite.Settings;

import BaseClass.Hooks;
import Pages.Settings.BookingPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Method;

public class BookingPageTests extends CommonUtils {
    private SettingsPage settingsPage;
    private BookingPage BookingPage;
    private AppiumDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setup() throws Exception {
        settingsPage = new SettingsPage(Hooks.getDriver());
        BookingPage= new BookingPage(Hooks.getDriver());
        test = extent.createTest("Booking page");
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify Booking page with internet", groups = {"webviews", "regression","smoke"})
    public void verifyBookingPage() {
        settingsPage.clickSettings();
        settingsPage.clickBookingPage();
        BookingPage.verifyBookingpageLoaded();
        BookingPage.clickBackbutton();
        BookingPage.clickOnCalendar();
    }

    @Test(enabled = true, priority = 2, description = "Verify Booking page without internet", groups = {"webviews", "regression"})
    public void verifyBookingPageWithNoInternet() throws IOException, InterruptedException {
        CommonUtils.disableInternet();
        settingsPage.clickSettings();
        settingsPage.clickBookingPage();
        BookingPage.noNetworkPage();
        BookingPage.clickBackbutton();
        BookingPage.clickOnCalendar();
        CommonUtils.enableInternet();
    }


}
