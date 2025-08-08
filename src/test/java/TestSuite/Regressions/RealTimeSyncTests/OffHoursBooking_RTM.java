package TestSuite.Regressions.RealTimeSyncTests;

import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import Pages.Settings.SettingsPage;

import java.lang.reflect.Method;

import static API.OffHoursDoubleBookingManager.*;

public class OffHoursBooking_RTM extends CommonUtils {
    private SettingsPage settingsPage;
    private Pages.Calendar.CalendarPreferencePage calendarPreferencePage;
    private CalendarPage calendarPage;

    @BeforeClass
    public void setup() throws Throwable {
        test = extent.createTest("Off Hours Booking - RTM");
        process = "Off Hours Booking";
        AppiumDriver driver = Hooks.getDriver();
        settingsPage = new SettingsPage(driver);
        calendarPreferencePage = new Pages.Calendar.CalendarPreferencePage(driver);
        calendarPage = new CalendarPage(driver);
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
        rtm = true;
    }

    @AfterMethod
    public static void end(ITestResult result) {
        testStatus(result);
    }

    @AfterClass
    public void teardown() throws Throwable {
        rtm = false;
    }

    @Test(enabled = true, priority = 1, description = "Disable Off Hours Booking")
    public void disablingOffHoursBooking() throws Throwable {
        disableOffHoursBooking();
        logInfo("\uD83D\uDE80 Disabling Off Hours Booking from API");
        Thread.sleep(2000);
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.validateToggleStatus(calendarPreferencePage.enableOffHoursBooking,"disable");
        calendarPreferencePage.clickOnBack();
        calendarPage.tapOnCalendar();
    }

    @Test(enabled = true, priority = 2, description = "Enable Off Hours Booking")
    public void enablingOffHoursBooking() throws Throwable {
        enableOffHoursBooking();
        logInfo("\uD83D\uDE80 Enabling Off Hours Booking from API");
        Thread.sleep(2000);
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.validateToggleStatus(calendarPreferencePage.enableOffHoursBooking,"enable");
        calendarPreferencePage.clickOnBack();
        calendarPage.tapOnCalendar();
    }

}
