package TestSuite.OfflineSyncTests;

import API.AppointmentServiceManager;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Calendar.HamburgerMenuPage;
import Pages.Calendar.OverviewPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class ThreeDayViewSyncTests extends CommonUtils {

    private OverviewPage overviewPage;
    private CalendarPage calendarPage;
    private AppointmentServiceManager appointmentServiceManager;
    private static HamburgerMenuPage hamburgerMenuPage;
    private String id;
    private String guestName;

    @BeforeClass
    public void setup() throws Throwable {
        AppiumDriver driver = Hooks.getDriver();
        overviewPage = new OverviewPage(driver);
        calendarPage = new CalendarPage(driver);
        hamburgerMenuPage = new HamburgerMenuPage(driver);
        appointmentServiceManager = AppointmentServiceManager.getInstance();

    }

    @AfterClass
    public static void end() {
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickThreeDay();
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        appointmentType = "service";
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
    }

    @Test(enabled = true, priority = 1, description = "Offline sync - Create Appointment in 3Day view")
    public void createAppointmentIn3DayView() throws Throwable {
        test = extent.createTest("Offline-sync -Appointment in 3Day view");
        node = test.createNode("Offline sync - Create Appointment in 3Day view");
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickThreeDay();
        closeApp();
        summaryPageDetail = appointmentServiceManager.createAppointment();
        id = summaryPageDetail.get("id");
        guestName = summaryPageDetail.get("Guest Name1");
        disableNetwork();
        openApp();
        Thread.sleep(3000);
        enableNetwork();
        calendarPage.clickOnAppointment(summaryPageDetail.get("Guest Name1"));
        passMessage("🚀"+" Appointment synced successfully");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 2, description = "Offline sync - Delete Appointment in Week view")
    public void deleteAppointmentIn3DayView() throws Throwable {
        node = test.createNode("Offline sync - Delete Appointment in Week view");
        appointmentServiceManager.deleteAppointment(id);
        calendarPage.validateAppointmentDeleted(guestName);
    }


}
