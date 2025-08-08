package TestSuite.Calendar;

import API.AppointmentServiceManager;
import BaseClass.Hooks;
import Pages.Calendar.*;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class AppointmentRTMTests extends CommonUtils {

    private SummaryPage summaryPage;
    private OverviewPage overviewPage;
    private SelectServicePage selectServicePage;
    private CalendarPage calendarPage;
    private SelectGuestPage selectGuestPage;
    private SelectCalenderPage selectCalendarPage;
    private SelectDateAndTimePage selectDateAndTimePage;
    private HamburgerMenuPage hamburgerMenuPage;
    private AppointmentServiceManager appointmentServiceManager;
    private String bookingId;
    private String id;
    private String guestName;
    private String calendarName;
    private String yourCalendarName;

    @BeforeClass
    public void setup() throws Throwable {
        AppiumDriver driver = Hooks.getDriver();
        summaryPage = new SummaryPage(driver);
        overviewPage = new OverviewPage(driver);
        selectServicePage = new SelectServicePage(driver);
        calendarPage = new CalendarPage(driver);
        selectGuestPage = new SelectGuestPage(driver);
        selectCalendarPage = new SelectCalenderPage(driver);
        selectDateAndTimePage = new SelectDateAndTimePage(driver);
        hamburgerMenuPage = new HamburgerMenuPage(driver);
        appointmentServiceManager = AppointmentServiceManager.getInstance();
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        appointmentType = "service";
        rtm = true;
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
    }

    @AfterMethod
    public static void end(ITestResult result) {
        testStatus(result);
    }

    @AfterClass
    public void teardown() throws Throwable {
        rtm = false;
        hamburgerMenuPage.switchStaffCalendar(yourCalendarName);
    }

    @Test(enabled = true, priority = 1, description = "Create Appointment", groups = {"developer", "smoke"})
    public void createServiceAppointment() throws Throwable {
        test = extent.createTest(message("Service Appointment CRUD - RTM"));
        node = test.createNode(message("Create Service Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        summaryPageDetail = appointmentServiceManager.createAppointment();
        yourCalendarName = summaryPageDetail.get("Calendar Name");
        bookingId = summaryPageDetail.get("Booking ID");
        id = summaryPageDetail.get("id");
        summaryPageDetail.remove("id");
        calendarPage.clickOnAppointment(summaryPageDetail.get("Guest Name1"));
        overviewPage.validateAppointmentDetails("appointment", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 2, description = "Edit Appointment", dependsOnMethods = "createServiceAppointment", groups = {"developer", "smoke"})
    public void editServiceAppointment() throws Throwable {
        node = test.createNode(message("Edit Service Appointment"));
        summaryPageDetail = appointmentServiceManager.editAppointment(bookingId);
        calendarName = summaryPageDetail.get("Calendar Name");
        hamburgerMenuPage.switchStaffCalendar(calendarName);
        calendarPage.clickOnAppointment(summaryPageDetail.get("Guest Name1"));
        guestName = summaryPageDetail.get("Guest Name1");
        summaryPageDetail.remove("id");
        overviewPage.clickOnOverView();
        overviewPage.validateAppointmentDetails("appointment", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 3, description = "Delete Appointment", dependsOnMethods = "editServiceAppointment", groups = {"developer", "smoke"})
    public void deleteServiceAppointment() throws Throwable {
        node = test.createNode(message("Delete Service Appointment"));
        appointmentServiceManager.deleteAppointment(id);
        calendarPage.validateAppointmentDeleted(guestName);
    }

    @Test(enabled = true, priority = 4, description = "Create Appointment from 3-Day View")
    public void createServiceAppointment_3DayView() throws Throwable {
        test = extent.createTest(message("3-Day View - Service Appointment CRUD"));
        node = test.createNode(message("Create Service Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickThreeDay();
        summaryPageDetail = appointmentServiceManager.createAppointment();
        yourCalendarName = summaryPageDetail.get("Calendar Name");
        bookingId = summaryPageDetail.get("Booking ID");
        id = summaryPageDetail.get("id");
        summaryPageDetail.remove("id");
        calendarPage.clickOnAppointment(summaryPageDetail.get("Guest Name1"));
        overviewPage.validateAppointmentDetails("appointment", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 5, description = "Edit Appointment from 3-Day View", dependsOnMethods = "createServiceAppointment_3DayView")
    public void editServiceAppointment_3DayView() throws Throwable {
        node = test.createNode(message("Edit Service Appointment"));
        summaryPageDetail = appointmentServiceManager.editAppointment(bookingId);
        calendarName = summaryPageDetail.get("Calendar Name");
        hamburgerMenuPage.switchStaffCalendar(calendarName);
        calendarPage.clickOnAppointment(summaryPageDetail.get("Guest Name1"));
        guestName = summaryPageDetail.get("Guest Name1");
        summaryPageDetail.remove("id");
        overviewPage.clickOnOverView();
        overviewPage.validateAppointmentDetails("appointment", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 6, description = "Delete Appointment from 3-Day View", dependsOnMethods = "editServiceAppointment_3DayView")
    public void deleteServiceAppointment_3DayView() throws Throwable {
        node = test.createNode(message("Delete Service Appointment"));
        appointmentServiceManager.deleteAppointment(id);
        calendarPage.validateAppointmentDeleted(guestName);
    }

    @Test(enabled = true, priority = 7, description = "Create Appointment from Day View")
    public void createServiceAppointment_DayView() throws Throwable {
        test = extent.createTest(message("Day View - Service Appointment CRUD"));
        node = test.createNode(message("Create Service Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickDay();
        summaryPageDetail = appointmentServiceManager.createAppointment();
        yourCalendarName = summaryPageDetail.get("Calendar Name");
        bookingId = summaryPageDetail.get("Booking ID");
        id = summaryPageDetail.get("id");
        summaryPageDetail.remove("id");
        calendarPage.clickOnAppointment(summaryPageDetail.get("Guest Name1"));
        overviewPage.validateAppointmentDetails("appointment", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 8, description = "Edit Appointment from Day View", dependsOnMethods = "createServiceAppointment_DayView")
    public void editServiceAppointment_DayView() throws Throwable {
        node = test.createNode(message("Edit Service Appointment"));
        summaryPageDetail = appointmentServiceManager.editAppointment(bookingId);
        calendarName = summaryPageDetail.get("Calendar Name");
        hamburgerMenuPage.switchStaffCalendar(calendarName);
        calendarPage.clickOnAppointment(summaryPageDetail.get("Guest Name1"));
        guestName = summaryPageDetail.get("Guest Name1");
        summaryPageDetail.remove("id");
        overviewPage.clickOnOverView();
        overviewPage.validateAppointmentDetails("appointment", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 9, description = "Delete Appointment from Day View", dependsOnMethods = "editServiceAppointment_DayView")
    public void deleteServiceAppointment_DayView() throws Throwable {
        node = test.createNode(message("Delete Service Appointment"));
        appointmentServiceManager.deleteAppointment(id);
        calendarPage.validateAppointmentDeleted(guestName);
    }

}
