package RegressionSuite;

import BaseClass.Hooks;
import Pages.Calendar.*;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class SmallPlusButton extends CommonUtils {

    private SummaryPage summaryPage;
    private OverviewPage overviewPage;
    private SelectServicePage selectServicePage;
    private CalendarPage calendarPage;
    private SelectGuestPage selectGuestPage;
    private SelectCalenderPage selectCalendarPage;
    private SelectDateAndTimePage selectDateAndTimePage;
    private HamburgerMenuPage hamburgerMenuPage;

    @BeforeClass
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
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        appointmentType = "service";
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        testStatus(result);
    }

    @Test(enabled = true, priority = 1, description = "Small plus - Create Appointment")
    public void createServiceAppointment() throws InterruptedException {
        process = "create";
        appointmentType = "service";
        test = extent.createTest(message("Small plus button(Agenda) - Service Appointment"));
        node = test.createNode(message("Small plus button - Create Service Appointment"));
        calendarPage.tapOnSmallPlusButton();
        calendarPage.tapOnService();
        selectServicePage.selectService("create");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("create");
        summaryPage.addNotes();
        summaryPage.addLabel("create");
        summaryPage.getSummaryPageDetails("Appointment");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        calendarPage.clickOnAppointment(selectGuestPage.customerName1);
        overviewPage.validateAppointmentDetails("appointment", "customerName"); // customerName is a variable
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectGuestPage.customerName1);
    }

    @Test(enabled = true, priority = 2, description = "Edit Appointment", dependsOnMethods = "createServiceAppointment")
    public void editServiceAppointment() throws Throwable {
        process = "edit";
        node = test.createNode(message("Small plus button - Edit Service Appointment"));
        overviewPage.clickOnEditButton();
        selectCalendarPage.selectStaffCalendar("edit");
        selectDateAndTimePage.selectSlot(); //need to add the select slot method
        selectServicePage.selectService("edit");
        selectDateAndTimePage.selectSlot();  //need to add the select slot method
        selectGuestPage.selectGuest("edit");
        summaryPage.addNotes();
        summaryPage.addLabel("edit");
        summaryPage.getSummaryPageDetails("Appointment");
        summaryPage.validateSummaryDetails();
        summaryPage.clickSavebutton();
        overviewPage.openAppointmentOverview(selectGuestPage.customerName1);
        overviewPage.validateAppointmentDetails("appointment", "customerName");
    }

    @Test(enabled = true, priority = 3, description = "Delete Appointment", dependsOnMethods = "editServiceAppointment")
    public void deleteServiceAppointment() throws Throwable {
        process = "delete";
        node = test.createNode(message("Small plus button - Delete Service Appointment"));
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectGuestPage.customerName1);
        hamburgerMenuPage.switchToMyCalendar();
    }
    @Test(enabled = true, priority = 4, description = "small plus - Create Class Appointment")
    public void createClassAppointment() throws InterruptedException {
        process = "create";
        appointmentType = "class";
        test = extent.createTest(message("Small plus button(Agenda) - Class Appointment"));
        node = test.createNode(message("Small plus button - Create Class Appointment"));
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        calendarPage.tapOnSmallPlusButton();
        calendarPage.tapOnClass();
        selectServicePage.selectService("create");
        selectDateAndTimePage.selectSlot();
        selectGuestPage.selectGuest("create");
        summaryPage.addNotes();
        summaryPage.addLabel("create");
        summaryPage.getSummaryPageDetails("Class");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        calendarPage.clickOnAppointment(selectServicePage.className);
        overviewPage.validateAppointmentDetails("Class", "customerName");
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectServicePage.className);
    }

    @Test(enabled = true, priority = 5, description = "Edit Class Appointment", dependsOnMethods = "createClassAppointment")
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
        summaryPage.addLabel("edit");
        summaryPage.getSummaryPageDetails("Class");
        summaryPage.validateSummaryDetails();
        summaryPage.clickSavebutton();
        overviewPage.openAppointmentOverview(selectServicePage.className);
        overviewPage.validateAppointmentDetails("Class", "customerName");
    }

    @Test(enabled = true, priority = 6, description = "Delete Class Appointment", dependsOnMethods = "editClassAppointment")
    public void deleteClassAppointment() throws Throwable {
        process = "delete";
        node = test.createNode(message("Delete Class Appointment"));
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
        calendarPage.validateAppointmentDeleted(selectServicePage.className);
        hamburgerMenuPage.switchToMyCalendar();
    }

}
