package TestSuite.Services;

import BaseClass.Hooks;
import Pages.Services.EasyShareServicesPage;
import Utils.CommonUtils;
import org.testng.ITestResult;
import org.testng.annotations.*;
import Pages.Calendar.CalendarPage;


import java.io.IOException;
import java.lang.reflect.Method;

public class ServicesTests extends CommonUtils {
    CalendarPage calendarPage;
    EasyShareServicesPage easyShareServicesPage;
    String platform;

    @BeforeClass
    @Parameters({"platform"})
    public void setup(String platform) throws Throwable {
        this.platform = platform;
        calendarPage = new CalendarPage(Hooks.getDriver());
        easyShareServicesPage = new EasyShareServicesPage(Hooks.getDriver());
        test = extent.createTest("Refer A Friend Page ");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @AfterMethod
    public static void end(ITestResult result) {
        testStatus(result);
    }

    @Test(enabled = true, priority = 1, description = "Verify the Services Tab when no internet connection is available.")
    public void VerifyServicesTabWithNoInternet() throws IOException, InterruptedException {
        if (platform.equalsIgnoreCase("iOS")) {
            calendarPage.tapOnCalendar();
            CommonUtils.disableNetwork();
            easyShareServicesPage.clickOnService();
            easyShareServicesPage.verifyServicesTabNotLoading();
            CommonUtils.enableNetwork();
            calendarPage.tapOnCalendar();
        } else {
            node.info("This test is not applicable for Android");
            logTrace("This test is not applicable for Android");

        }
    }

    @Test(enabled = true, priority = 2, description = "Verify the Services Tab is loading properly.")
    public void VerifyServicesTabIsLoading() {
        easyShareServicesPage.clickOnService();
        easyShareServicesPage.verifyServicesTabLoading();
        calendarPage.tapOnCalendar();

    }

    @Test(enabled = true, priority = 3, description = "Verify the New Service Creation Page Flow.")
    public void VerifyNewServiceCreationPage() {
        easyShareServicesPage.clickOnService();
        easyShareServicesPage.clickOnAddButton();
        easyShareServicesPage.validateBottomSheetOpened();
        easyShareServicesPage.clickOnBottomSheetService();
        easyShareServicesPage.verifyPageTitle("Service");
        easyShareServicesPage.clickOnBackButton();
        calendarPage.tapOnCalendar();

    }

    @Test(enabled = true, priority = 4, description = "Verify the New Class Creation Page Flow.")
    public void VerifyNewClassCreationPage() {
        easyShareServicesPage.clickOnService();
        easyShareServicesPage.clickOnAddButton();
        easyShareServicesPage.validateBottomSheetOpened();
        easyShareServicesPage.clickOnBottomSheetClass();
        easyShareServicesPage.verifyPageTitle("Class");
        easyShareServicesPage.clickOnBackButton();
        calendarPage.tapOnCalendar();
    }
}
