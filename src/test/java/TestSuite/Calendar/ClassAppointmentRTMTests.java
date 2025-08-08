package TestSuite.Calendar;

import API.AppointmentServiceManager;
import BaseClass.Hooks;
import Pages.Calendar.*;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class ClassAppointmentRTMTests extends CommonUtils {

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
    private String className;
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

    @Test(enabled = true, priority = 1, description = "Create Class Appointment", groups = {"developer", "smoke"})
    public void createClassAppointment() throws Throwable {
        test = extent.createTest(message("Class Appointment CRUD - RTM"));
        node = test.createNode(message("Create Class Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        summaryPageDetail = appointmentServiceManager.createClass();
        yourCalendarName = summaryPageDetail.get("Calendar Name");
        bookingId = summaryPageDetail.get("Booking ID");
        id = summaryPageDetail.get("id");
        summaryPageDetail.remove("id");
        calendarPage.clickOnAppointment(summaryPageDetail.get("Name"));
        overviewPage.validateAppointmentDetails("Class", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 2, description = "Edit Class Appointment", dependsOnMethods = "createClassAppointment", groups = {"developer", "smoke"})
    public void editClassAppointment() throws Throwable {
        node = test.createNode(message("Edit Class Appointment"));
        summaryPageDetail = appointmentServiceManager.editClass(id);
        calendarName = summaryPageDetail.get("Calendar Name");
        hamburgerMenuPage.switchStaffCalendar(calendarName);
        summaryPageDetail.remove("id");
        className = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(className);
        overviewPage.clickOnOverView();
        overviewPage.validateAppointmentDetails("Class", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 3, description = "Delete Class Appointment", dependsOnMethods = "editClassAppointment", groups = {"developer", "smoke"})
    public void deleteClassAppointment() throws Throwable {
        node = test.createNode(message("Delete Class Appointment"));
        appointmentServiceManager.deleteClass(id);
        calendarPage.validateAppointmentDeleted(className);
    }

    @Test(enabled = true, priority = 4, description = "Create Class Appointment from 3-Day View")
    public void createClassAppointment_3DayView() throws Throwable {
        test = extent.createTest(message("3-Day View - Class Appointment CRUD"));
        node = test.createNode(message("Create Class Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickThreeDay();
        summaryPageDetail = appointmentServiceManager.createClass();
        yourCalendarName = summaryPageDetail.get("Calendar Name");
        bookingId = summaryPageDetail.get("Booking ID");
        id = summaryPageDetail.get("id");
        summaryPageDetail.remove("id");
        calendarPage.clickOnAppointment(summaryPageDetail.get("Name"));
        overviewPage.validateAppointmentDetails("Class", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 5, description = "Edit Class Appointment from 3-Day View", dependsOnMethods = "createClassAppointment_3DayView")
    public void editClassAppointment_3DayView() throws Throwable {
        node = test.createNode(message("Edit Class Appointment"));
        summaryPageDetail = appointmentServiceManager.editClass(id);
        calendarName = summaryPageDetail.get("Calendar Name");
        hamburgerMenuPage.switchStaffCalendar(calendarName);
        summaryPageDetail.remove("id");
        className = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(className);
        overviewPage.clickOnOverView();
        overviewPage.validateAppointmentDetails("Class", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 6, description = "Delete Class Appointment from 3-Day View", dependsOnMethods = "editClassAppointment_3DayView")
    public void deleteClassAppointment_3DayView() throws Throwable {
        node = test.createNode(message("Delete Class Appointment"));
        appointmentServiceManager.deleteClass(id);
        calendarPage.validateAppointmentDeleted(className);
    }

    @Test(enabled = true, priority = 7, description = "Create Class Appointment from Day View")
    public void createClassAppointment_DayView() throws Throwable {
        test = extent.createTest(message("Day View - Class Appointment CRUD"));
        node = test.createNode(message("Create Class Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickDay();
        summaryPageDetail = appointmentServiceManager.createClass();
        yourCalendarName = summaryPageDetail.get("Calendar Name");
        bookingId = summaryPageDetail.get("Booking ID");
        id = summaryPageDetail.get("id");
        summaryPageDetail.remove("id");
        calendarPage.clickOnAppointment(summaryPageDetail.get("Name"));
        overviewPage.validateAppointmentDetails("Class", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 8, description = "Edit Class Appointment from Day View", dependsOnMethods = "createClassAppointment_DayView")
    public void editClassAppointment_DayView() throws Throwable {
        node = test.createNode(message("Edit Class Appointment"));
        summaryPageDetail = appointmentServiceManager.editClass(id);
        calendarName = summaryPageDetail.get("Calendar Name");
        hamburgerMenuPage.switchStaffCalendar(calendarName);
        summaryPageDetail.remove("id");
        className = summaryPageDetail.get("Name");
        calendarPage.clickOnAppointment(className);
        overviewPage.clickOnOverView();
        overviewPage.validateAppointmentDetails("Class", "customerName");
        overviewPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 9, description = "Delete Class Appointment from Day View", dependsOnMethods = "editClassAppointment_DayView")
    public void deleteClassAppointment_DayView() throws Throwable {
        node = test.createNode(message("Delete Class Appointment"));
        appointmentServiceManager.deleteClass(id);
        calendarPage.validateAppointmentDeleted(className);
    }




}
