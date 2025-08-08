package TestSuite.Calendar;

import BaseClass.Config;
import BaseClass.Hooks;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.Calendar.*;
import java.lang.reflect.Method;

public class AppointmentCRUDTests extends CommonUtils {

    private SummaryPage summaryPage;
    private OverviewPage overviewPage;
    private SelectServicePage selectServicePage;
    private CalendarPage calendarPage;
    private SelectGuestPage selectGuestPage;
    private SelectCalenderPage selectCalendarPage;
    private SelectDateAndTimePage selectDateAndTimePage;
    private HamburgerMenuPage hamburgerMenuPage;
    private CommonUtils commonUtils;
    String platform;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        AppiumDriver driver = Hooks.getDriver();
        summaryPage = new SummaryPage(driver);
        overviewPage = new OverviewPage(driver);
        selectServicePage = new SelectServicePage(driver);
        calendarPage = new CalendarPage(driver);
        selectGuestPage = new SelectGuestPage(driver);
        selectCalendarPage = new SelectCalenderPage(driver);
        selectDateAndTimePage = new SelectDateAndTimePage(driver);
        hamburgerMenuPage = new HamburgerMenuPage(driver);
        platform = Config.getInstance().getPlatform();
    }

    @AfterClass
    public void tearDown() {
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        appointmentType = "service";
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
    }

    @Test(enabled = true, priority = 1, description = "Create Appointment", groups = {"developer", "smoke"})
    public void createServiceAppointment() throws InterruptedException {
        process = "create";
        test = extent.createTest(message("Agenda - Service Appointment CRUD"));
        node = test.createNode(message("Create Service Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        calendarPage.tapOnGlobalPlusService();
        selectServicePage.selectService("create");
        selectCalendarPage.selectStaffCalendar("create");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("create");
        summaryPage.addNotes();
        summaryPage.addLabel("create");
        summaryPage.getSummaryPageDetails("Appointment");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        if(platform.equalsIgnoreCase("Android")) {
            calendarPage.verifyLabelInAllThreeViews(selectGuestPage.customerName1, calendarPage.getAppointmentName());
        }else {
            calendarPage.verifyLabelInAllThreeViews(selectGuestPage.customerName1, summaryPage.appointmentName.getText());
        }
        calendarPage.clickOnAppointment(selectGuestPage.customerName1);
        overviewPage.validateAppointmentDetails("appointment", "customerName"); // customerName is a variable
    }

    @Test(enabled = true, priority = 2, description = "Edit Appointment", dependsOnMethods = "createServiceAppointment", groups = {"developer", "smoke"})
    public void editServiceAppointment() throws Throwable {
        process = "edit";
        node = test.createNode(message("Edit Service Appointment"));
        overviewPage.clickOnEditButton();
        selectCalendarPage.selectStaffCalendar("edit");
        selectDateAndTimePage.selectSlot(); //need to add the select slot method
        selectServicePage.selectService("edit");
        selectDateAndTimePage.selectSlot();  //need to add the select slot method
        selectGuestPage.selectGuest("edit");
        summaryPage.addNotes();
        summaryPage.addCost("edit");
        summaryPage.addLabel("edit");
        summaryPage.getSummaryPageDetails("Appointment");
        summaryPage.validateSummaryDetails();
        summaryPage.clickSavebutton();
        overviewPage.openAppointmentOverview(selectGuestPage.customerName1);
        overviewPage.validateAppointmentDetails("appointment", "customerName");
    }

    @Test(enabled = true, priority = 3, description = "Delete Appointment", dependsOnMethods = "editServiceAppointment", groups = {"developer", "smoke"})
    public void deleteServiceAppointment() throws Throwable {
        process = "delete";
        node = test.createNode(message("Delete Service Appointment"));
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectGuestPage.customerName1);
        hamburgerMenuPage.switchToMyCalendar();
    }

    @Test(enabled = true, priority = 4, description = "Create Appointment from 3-Day View")
    public void createServiceAppointment_3DayView() throws InterruptedException {
        process = "create";
        test = extent.createTest(message("3-Day view - Service Appointment CRUD"));
        node = test.createNode(message("Create Service Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickThreeDay();
        calendarPage.selectSlotInCalendar(process);
        calendarPage.clickOnService();
        selectServicePage.selectService("create");
        selectGuestPage.selectGuest("create");
        summaryPage.addNotes();
        summaryPage.addLabel("create");
        summaryPage.getSummaryPageDetails("Appointment");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        calendarPage.clickOnAppointment(selectGuestPage.customerName1);
        overviewPage.validateAppointmentDetails("Appointment", "customerName"); // customerName is a variable
    }

    @Test(enabled = true, priority = 5, description = "Edit Appointment from 3-Day View", dependsOnMethods = "createServiceAppointment_3DayView")
    public void editServiceAppointment_3DayView() throws InterruptedException {
        process = "edit";
        node = test.createNode(message("Edit Service Appointment"));
        overviewPage.clickOnEditButton();
        selectCalendarPage.selectStaffCalendar("edit");
        selectDateAndTimePage.selectSlot();
        selectServicePage.selectService("edit");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("edit");
        summaryPage.addNotes();
        summaryPage.addCost("edit");
        summaryPage.addLabel("edit");
        summaryPage.getSummaryPageDetails("Appointment");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        overviewPage.validateAppointmentDetails("Appointment", "customerName");
    }

    @Test(enabled = true, priority = 6, description = "Delete Appointment from 3-Day View", dependsOnMethods = "editServiceAppointment_3DayView")
    public void deleteServiceAppointment_3DayView() {
        process = "delete";
        node = test.createNode(message("Delete Service Appointment"));
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectGuestPage.customerName1);
    }

    @Test(enabled = true, priority = 7, description = "Create Appointment from Day View")
    public void createServiceAppointment_DayView() throws InterruptedException {
        process = "create";
        test = extent.createTest(message("Day view - Service Appointment CRUD"));
        node = test.createNode(message("Create Service Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickDay();
        calendarPage.selectSlotInCalendar(process);
        calendarPage.clickOnService();
        selectServicePage.selectService("create");
        selectGuestPage.selectGuest("create");
        summaryPage.addNotes();
        summaryPage.addLabel("create");
        summaryPage.getSummaryPageDetails("Appointment");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        calendarPage.clickOnAppointment(selectGuestPage.customerName1);
        overviewPage.validateAppointmentDetails("appointment", "customerName"); // customerName is a variable
    }

    @Test(enabled = true, priority = 8, description = "Edit Appointment from Day View", dependsOnMethods = "createServiceAppointment_DayView")
    public void editServiceAppointment_DayView() throws InterruptedException {
        process = "edit";
        node = test.createNode(message("Edit Service Appointment"));
        overviewPage.clickOnEditButton();
        selectCalendarPage.selectStaffCalendar("edit");
        selectDateAndTimePage.selectSlot();
        selectServicePage.selectService("edit");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("edit");
        summaryPage.addNotes();
        summaryPage.addCost("edit");
        summaryPage.addLabel("edit");
        summaryPage.getSummaryPageDetails("Appointment");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        overviewPage.validateAppointmentDetails("Appointment", "customerName");
    }

    @Test(enabled = true, priority = 9, description = "Delete Appointment from Day View", dependsOnMethods = "editServiceAppointment_DayView")
    public void deleteServiceAppointment_DayView() {
        process = "delete";
        node = test.createNode(message("Delete Service Appointment"));
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectGuestPage.customerName1);
    }

}
