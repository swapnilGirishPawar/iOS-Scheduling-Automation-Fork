package TestSuite.Calendar;

import BaseClass.Hooks;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import Pages.Calendar.*;

import java.lang.reflect.Method;

public class ClassAppointmentCRUDTests extends CommonUtils {

    private SummaryPage summaryPage;
    private OverviewPage overviewPage;
    private CalendarPage calendarPage;
    private SelectGuestPage selectGuestPage;
    private SelectCalenderPage selectCalendarPage;
    private SelectServicePage selectServicePage;
    private SelectDateAndTimePage selectDateAndTimePage;
    private HamburgerMenuPage hamburgerMenuPage;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        AppiumDriver driver = Hooks.getDriver();
        summaryPage = new SummaryPage(driver);
        overviewPage = new OverviewPage(driver);
        calendarPage = new CalendarPage(driver);
        selectGuestPage = new SelectGuestPage(driver);
        selectCalendarPage = new SelectCalenderPage(driver);
        selectServicePage = new SelectServicePage(driver);
        selectDateAndTimePage = new SelectDateAndTimePage(driver);
        hamburgerMenuPage = new HamburgerMenuPage(driver);
    }

    @AfterClass
    public void tearDown() {
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        appointmentType = "class";
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
    }

    @Test(enabled = true, priority = 1, description = "Create Class Appointment", groups = {"developer", "smoke"})
    public void createClassAppointment() throws InterruptedException {
        process = "create";
        test = extent.createTest(message("Agenda - Class Appointment CRUD"));
        node = test.createNode(message("Create Class Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        calendarPage.tapOnGlobalPlusClass();
        selectServicePage.selectService("create");
        selectCalendarPage.selectStaffCalendar("create");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("create");
        summaryPage.addNotes();
        summaryPage.addLabel("create");
        summaryPage.getSummaryPageDetails("Class");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        calendarPage.clickOnAppointment(selectServicePage.className);
        overviewPage.validateAppointmentDetails("Class", "customerName");
    }

    @Test(enabled = true, priority = 2, description = "Edit Class Appointment", dependsOnMethods = "createClassAppointment", groups = {"developer", "smoke"})
    public void editClassAppointment() throws InterruptedException {
        process = "edit";
        node = test.createNode(message("Edit Class Appointment"));
        overviewPage.clickOnEditButton();
        selectCalendarPage.selectStaffCalendar("edit");
        selectDateAndTimePage.selectSlot();  //need to add the select slot method
        selectServicePage.selectService("edit");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("edit");
        summaryPage.addNotes();
        summaryPage.addCost("edit");
        summaryPage.addLabel("edit");
        summaryPage.getSummaryPageDetails("Class");
        summaryPage.validateSummaryDetails();
        summaryPage.clickSavebutton();
        overviewPage.openAppointmentOverview(selectServicePage.className);
        overviewPage.validateAppointmentDetails("Class", "customerName");
    }

    @Test(enabled = true, priority = 3, description = "Delete Class Appointment", dependsOnMethods = "editClassAppointment", groups = {"developer", "smoke"})
    public void deleteClassAppointment() throws Throwable {
        process = "delete";
        node = test.createNode(message("Delete Class Appointment"));
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectServicePage.className);
        hamburgerMenuPage.switchToMyCalendar();
    }

    @Test(enabled = true, priority = 4, description = "Create Class Appointment from 3-Day View")
    public void createClassAppointment_3DayView() throws InterruptedException {
        process = "create";
        test = extent.createTest(message("3-Day - Class Appointment CRUD"));
        node = test.createNode(message("Create Class Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickThreeDay();
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickMyCalendar();
        Thread.sleep(2000);
        calendarPage.selectSlotInCalendar(process);
        calendarPage.clickOnClass();
        selectServicePage.selectService("create");
        selectGuestPage.selectGuest("create");
        summaryPage.addNotes();
        summaryPage.addLabel("create");
        summaryPage.getSummaryPageDetails("Class");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        if(platform.equalsIgnoreCase("Android")) {
            calendarPage.clickOnAppointmentFrom3Day(process);
        } else {
            calendarPage.clickOnAppointment(selectServicePage.className);
        }
        overviewPage.validateAppointmentDetails("Class", "customerName");
    }

    @Test(enabled = true, priority = 5, description = "Edit Class Appointment from 3-Day View", dependsOnMethods = "createClassAppointment_3DayView")
    public void editClassAppointment_3DayView() throws InterruptedException {
        process = "edit";
        node = test.createNode(message("Edit Class Appointment"));
        overviewPage.clickOnEditButton();
        selectCalendarPage.selectStaffCalendar("edit");
        selectDateAndTimePage.selectSlot();//need to add the select slot method
        selectServicePage.selectService("edit");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("edit");
        summaryPage.addNotes();
        summaryPage.addCost("edit");
        summaryPage.addLabel("edit");
        summaryPage.getSummaryPageDetails("Class");
        summaryPage.validateSummaryDetails();
        summaryPage.clickSavebutton();
        if(platform.equalsIgnoreCase("Android")) {
            calendarPage.clickOnAppointmentFrom3Day(process);
        }
        overviewPage.validateAppointmentDetails("Class", "customerName");
    }

    @Test(enabled = true, priority = 6, description = "Delete Class Appointment from 3-Day View", dependsOnMethods = "editClassAppointment_3DayView")
    public void deleteClassAppointment_3DayView() {
        process = "delete";
        node = test.createNode(message("Delete Class Appointment"));
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectServicePage.className);
    }

    @Test(enabled = true, priority = 7, description = "Create Class Appointment from Day View")
    public void createClassAppointment_DayView() throws InterruptedException {
        process = "create";
        test = extent.createTest(message("Day - Class Appointment CRUD"));
        node = test.createNode(message("Create Class Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickDay();
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickMyCalendar();
        Thread.sleep(2000);
        calendarPage.selectSlotInCalendar(process);
        calendarPage.clickOnClass();
        selectServicePage.selectService("create");
        selectGuestPage.selectGuest("create");
        summaryPage.addNotes();
        summaryPage.addLabel("create");
        summaryPage.getSummaryPageDetails("Class");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        if(platform.equalsIgnoreCase("Android")) {
            calendarPage.clickOnAppointmentFrom3Day(process);
        } else {
            calendarPage.clickOnAppointment(selectServicePage.className);
        }
        overviewPage.validateAppointmentDetails("Class", "customerName");
    }

    @Test(enabled = true, priority = 8, description = "Edit Class Appointment from Day View", dependsOnMethods = "createClassAppointment_DayView")
    public void editClassAppointment_DayView() throws InterruptedException {
        process = "edit";
        node = test.createNode(message("Edit Class Appointment"));
        overviewPage.clickOnEditButton();
        selectCalendarPage.selectStaffCalendar("edit");
        selectDateAndTimePage.selectSlot();//need to add the select slot method
        selectServicePage.selectService("edit");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("edit");
        summaryPage.addNotes();
        summaryPage.addCost("edit");
        summaryPage.addLabel("edit");
        summaryPage.getSummaryPageDetails("Class");
        summaryPage.validateSummaryDetails();
        summaryPage.clickSavebutton();
        if(platform.equalsIgnoreCase("Android")) {
            calendarPage.clickOnAppointmentFrom3Day(process);
        }
        overviewPage.validateAppointmentDetails("Class", "customerName");
    }

    @Test(enabled = true, priority = 9, description = "Delete Class Appointment from Day View", dependsOnMethods = "editClassAppointment_DayView")
    public void deleteClassAppointment_DayView() {
        process = "delete";
        node = test.createNode(message("Delete Class Appointment"));
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectServicePage.className);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        testStatus(result);
    }

}
