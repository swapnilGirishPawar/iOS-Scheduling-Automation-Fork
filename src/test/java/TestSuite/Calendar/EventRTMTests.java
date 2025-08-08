package TestSuite.Calendar;
import API.AppointmentServiceManager;
import API.EventManager;
import BaseClass.Hooks;
import Pages.Calendar.*;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class EventRTMTests extends CommonUtils {

    private SummaryPage summaryPage;
    private OverviewPage overviewPage;
    private SelectServicePage selectServicePage;
    private CalendarPage calendarPage;
    private SelectGuestPage selectGuestPage;
    private SelectCalenderPage selectCalendarPage;
    private SelectDateAndTimePage selectDateAndTimePage;
    private HamburgerMenuPage hamburgerMenuPage;
    private EventManager eventServiceManager;
    private AppointmentServiceManager appointmentServiceManager;
    private String bookingId;
    private String id;
    private String guestName;
    private String calendarName;
    private String eventName;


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
        eventServiceManager = EventManager.getInstance();
        appointmentServiceManager = AppointmentServiceManager.getInstance();
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        appointmentType = "event";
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
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
    }

    @Test(enabled = true, priority = 1, description = "Create Appointment", groups = {"developer", "regression"})
    public void createEventInAgenda() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - Agenda"));
        node = test.createNode(message("Create Event"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        summaryPageDetail = eventServiceManager.createEvent();
        eventName = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(summaryPageDetail.get("Name"));
        overviewPage.validateAppointmentDetails(appointmentType, "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 2, description = "Edit Appointment", dependsOnMethods = "createEventInAgenda", groups = {"developer", "regression"})
    public void editEventInAgenda() throws Throwable {
        node = test.createNode(message("Edit Event"));
        summaryPageDetail = eventServiceManager.editEvent();
        eventName = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(summaryPageDetail.get("Name"));
        overviewPage.validateAppointmentDetails(appointmentType, "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 3, description = "Delete Appointment", dependsOnMethods = "editEventInAgenda", groups = {"developer", "regression"})
    public void deleteServiceAppointment() throws Throwable {
        node = test.createNode(message("Delete Event"));
        eventServiceManager.sendDeleteRequest(eventServiceManager.eventId);
        Thread.sleep(3000);
        calendarPage.validateAppointmentDeleted(eventName);
    }


    @Test(enabled = true, priority = 4, description = "Create Appointment")
    public void createEventIn3Day() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - 3 day"));
        node = test.createNode(message("Create Event"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickThreeDay();
        summaryPageDetail = eventServiceManager.createEvent();
        eventName = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(eventName);
        overviewPage.validateAppointmentDetails(appointmentType, "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 5, description = "Edit Appointment", dependsOnMethods = "createEventIn3Day")
    public void editEventInAgenda3Day() throws Throwable {
        node = test.createNode(message("Edit Event"));
        summaryPageDetail = eventServiceManager.editEvent();
        eventName = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(eventName);
        overviewPage.validateAppointmentDetails(appointmentType, "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 6, description = "Delete Appointment", dependsOnMethods = "editEventInAgenda3Day")
    public void deleteEventIn3Day() throws Throwable {
        node = test.createNode(message("Delete Event"));
        appointmentServiceManager.deleteAppointment(eventServiceManager.eventId);
        Thread.sleep(3000);
        calendarPage.validateAppointmentDeleted(eventName);
    }

    @Test(enabled = true, priority = 7, description = "Create Appointment")
    public void createEventInDayView() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - day view"));
        node = test.createNode(message("Create Event"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickDay();
        summaryPageDetail = eventServiceManager.createEvent();
        eventName = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(eventName);
        overviewPage.validateAppointmentDetails(appointmentType, "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 8, description = "Edit Appointment", dependsOnMethods = "createEventInDayView")
    public void editEventInDayView() throws Throwable {
        node = test.createNode(message("Edit Event"));
        summaryPageDetail = eventServiceManager.editEvent();
        eventName = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(eventName);
        overviewPage.validateAppointmentDetails(appointmentType, "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 9, description = "Delete Appointment", dependsOnMethods = "editEventInDayView")
    public void deleteEventInDayView() throws Throwable {
        node = test.createNode(message("Delete Event"));
        appointmentServiceManager.deleteAppointment(eventServiceManager.eventId);
        Thread.sleep(3000);
        calendarPage.validateAppointmentDeleted(eventName);
    }

}
