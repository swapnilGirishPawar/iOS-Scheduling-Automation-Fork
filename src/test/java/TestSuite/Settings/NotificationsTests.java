package TestSuite.Settings;

import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Settings.NotificationsPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Method;


public class NotificationsTests extends CommonUtils {
    private NotificationsPage notificationsPage;
    private SettingsPage settingsPage;
    private CalendarPage calendarPage;

    @BeforeClass(alwaysRun = true)
    public void setup() throws Throwable {
        notificationsPage = new NotificationsPage(Hooks.getDriver());
        settingsPage = new SettingsPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        test = extent.createTest("Notifications Page");
        platform = Config.getInstance().getPlatform();
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify the Notification Page when no internet connection is available.", groups = {"webviews", "regression"})
    public void VerifyNotificationsPageWithNoInternet() throws IOException, InterruptedException {
        settingsPage.clickSettings();
        CommonUtils.disableInternet();
        settingsPage.clickNotifications();
        if (notificationsPage.NotificationsPageNotLoading()) {
            passMessage("Notifications page is not loading as 'Your Notifications Section' is not displayed");
        } else if (notificationsPage.verifyNotificationsPage()) {
            failMessage("Notifications page is displayed");
        }
        CommonUtils.enableInternet();
        notificationsPage.clickOnBackButton();
        calendarPage.tapOnCalendar();

    }

    @Test(enabled = true, priority = 2, description = "Verify Notifications Page is loading", groups = {"webviews", "regression","smoke"})
    public void VerifyNotificationsPageIsLoading() throws Throwable {
        settingsPage.clickSettings();
        settingsPage.clickNotifications();
        notificationsPage.verifyNotificationsPage();
        notificationsPage.clickOnBackButton();
        calendarPage.tapOnCalendar();
    }

    @Test(enabled = true, priority = 3, description = "Verify Notifications values updating properly", groups = {"webviews", "regression","smoke"})
    public void VerifyNotificationsValuesUpdating() throws Throwable {
        settingsPage.clickSettings();
        settingsPage.clickNotifications();
        String NotificationVal = null;
        if (notificationsPage.verifyNotificationsPage()) {
            // random updates the notifications values
            if (notificationsPage.getCurrentNotificationsValue().equalsIgnoreCase("None")) {
                notificationsPage.selectAll();
                NotificationVal = "All";
            } else if (notificationsPage.getCurrentNotificationsValue().equalsIgnoreCase("All")) {
                notificationsPage.selectFocusMode();
                NotificationVal = "Focus Mode";
            } else {
                notificationsPage.selectNone();
                NotificationVal = "None";
            }
        } else {
            failMessage("Notifications page is not displayed");
            notificationsPage.clickOnBackButton();
        }
        notificationsPage.clickOnSaveButton();
        notificationsPage.clickOnBackButton();
        settingsPage.clickNotifications();
        Thread.sleep(1000);
        if (notificationsPage.getCurrentNotificationsValue().equalsIgnoreCase(NotificationVal)) {
            passMessage("Notifications value is successfully updated to " + NotificationVal);
        } else {
            failMessage("Notifications value is not updated to " + NotificationVal);
        }
        notificationsPage.clickOnBackButton();
        calendarPage.tapOnCalendar();
    }
}
