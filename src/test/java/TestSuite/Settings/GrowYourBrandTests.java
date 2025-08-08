package TestSuite.Settings;

import BaseClass.Hooks;
import Pages.Settings.BookingPage;
import Pages.Settings.GrowYourBrandPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Method;

public class GrowYourBrandTests extends CommonUtils {

    private SettingsPage settingsPage;
    private GrowYourBrandPage growYourBrandPage;
    private BookingPage bookingPage;

    @BeforeClass(alwaysRun = true)
    public void setup() throws Exception {
        settingsPage = new SettingsPage(Hooks.getDriver());
        growYourBrandPage = new GrowYourBrandPage(Hooks.getDriver());
        bookingPage = new BookingPage(Hooks.getDriver());
        test = extent.createTest("GYB Page");
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify GYB page with internet", groups = {"webviews", "regression","smoke"})
    public void verifyGYBwithInternet(){
        settingsPage.clickSettings();
        settingsPage.clickYourBrand();
        growYourBrandPage.verifyYourBrandPageloaded();
        growYourBrandPage.clickBackButton();
        growYourBrandPage.clickCalendar();
    }

    @Test(enabled = true, priority = 2, description = "Verify GYB page without internet", groups = {"webviews", "regression"})
    public void verifyGYBwithoutInternet() throws IOException, InterruptedException {
        CommonUtils.disableInternet();
        settingsPage.clickSettings();
        settingsPage.clickYourBrand();
        growYourBrandPage.noNetworkPage();
        deviceBackButton();
        deviceBackButton();
        growYourBrandPage.clickCalendar();
        CommonUtils.enableInternet();

    }

}
