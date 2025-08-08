package TestSuite.Regressions.RealTimeSyncTests;

import BaseClass.Hooks;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import Pages.Settings.SettingsPage;
import Pages.Calendar.CalendarPage;

import java.lang.reflect.Method;

import static API.OffHoursDoubleBookingManager.*;

public class DoubleBooking_RTM extends CommonUtils {
    private SettingsPage settingsPage;
    private Pages.Calendar.CalendarPreferencePage calendarPreferencePage;
    private CalendarPage calendarPage;

    @BeforeClass
    public void setup() throws Throwable {
        test = extent.createTest("Double Booking - RTM");
        process = "Double Booking";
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

    @Test(enabled = true, priority = 3, description = "Disable Double Booking")
    public void disablingDoubleBooking() throws Throwable {
        disableDoubleBooking();
        logInfo("\uD83D\uDE80 Disabling Double Booking from API");
        Thread.sleep(2000);
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.validateToggleStatus(calendarPreferencePage.enableDoubleBooking,"disable");
        calendarPreferencePage.clickOnBack();
        calendarPage.tapOnCalendar();
    }

    @Test(enabled = true, priority = 4, description = "Enable Double Booking")
    public void enablingDoubleBooking() throws Throwable {
        enableDoubleBooking();
        logInfo("\uD83D\uDE80️ Enabling Double Booking from API");
        Thread.sleep(2000);
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.validateToggleStatus(calendarPreferencePage.enableDoubleBooking,"enable");
        calendarPreferencePage.clickOnBack();
        calendarPage.tapOnCalendar();
    }

}
