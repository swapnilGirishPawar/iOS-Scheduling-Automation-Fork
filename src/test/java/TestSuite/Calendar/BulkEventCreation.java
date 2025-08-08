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
import java.time.LocalDate;

public class BulkEventCreation extends CommonUtils {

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


    @Test(enabled = true, priority = 1, description = "Create Appointment")
    public void createEventInAgenda() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - Agenda"));
        node = test.createNode(message("Create Event"));
        String numberOfEvents = bulkBookingDetails("numberOfEvents");
        String eventCreationDate = bulkBookingDetails("eventCreationDate");
        String eventCreationTime = bulkBookingDetails("eventCreationTime");
        String eventNames = bulkBookingDetails("eventNames");
        eventServiceManager.createBulkEvents(Integer.parseInt(numberOfEvents), eventCreationDate, eventCreationTime, eventNames, "loggedinstaff");
    }

    @Test(enabled = false, priority = 2, description = "Edit Appointment")
    public void editEventInAgenda() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - Agenda"));
        node = test.createNode(message("Edit Event"));
        String numberOfEvents = bulkBookingDetails("numberOfEvents");
        String eventCreationDate = bulkBookingDetails("eventCreationDate");
        String eventCreationTime = bulkBookingDetails("eventCreationTime");
        String eventNames = bulkBookingDetails("eventNames");
        eventServiceManager.editBulkEvents(Integer.parseInt(numberOfEvents), eventCreationDate, eventCreationTime, eventNames, "loggedinstaff");
    }

    @Test(enabled = false, priority = 3, description = "Delete Appointment")
    public void deleteServiceAppointment() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - Agenda"));
        node = test.createNode(message("Delete Event"));
        String numberOfEvents = bulkBookingDetails("numberOfEvents");
        eventServiceManager.deleteBulkEvents(Integer.parseInt(numberOfEvents));
    }

    @Test(enabled = false, priority = 4, description = "Create Appointment")
    public void createEventInAgendaForOtherStaff() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - Agenda"));
        node = test.createNode(message("Create Event"));
        String numberOfEvents = bulkBookingDetails("numberOfEvents");
        String eventCreationDate = bulkBookingDetails("eventCreationDate");
        String eventCreationTime = bulkBookingDetails("eventCreationTime");
        String eventNames = bulkBookingDetails("eventNames");
        eventServiceManager.createBulkEvents(Integer.parseInt(numberOfEvents), eventCreationDate, eventCreationTime, eventNames, "otherstaff");
    }

    @Test(enabled = false, priority = 5, description = "Edit Appointment")
    public void editEventInAgendaForOtherStaff() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - Agenda"));
        node = test.createNode(message("Edit Event"));
        String numberOfEvents = bulkBookingDetails("numberOfEvents");
        String eventCreationDate = bulkBookingDetails("eventCreationDate");
        String eventCreationTime = bulkBookingDetails("eventCreationTime");
        String eventNames = bulkBookingDetails("eventNames");
        eventServiceManager.editBulkEvents(Integer.parseInt(numberOfEvents), eventCreationDate, eventCreationTime, eventNames, "otherstaff");
    }


    @Test(enabled = false, priority = 6, description = "Delete Appointment")
    public void deleteServiceAppointmentForOtherStaff() throws Throwable {
        test = extent.createTest(message("Event CRUD RTM sync - Agenda"));
        node = test.createNode(message("Delete Event"));
        String numberOfEvents = bulkBookingDetails("numberOfEvents");
        eventServiceManager.deleteBulkEvents(Integer.parseInt(numberOfEvents));
    }


}
