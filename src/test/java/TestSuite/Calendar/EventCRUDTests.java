package TestSuite.Calendar;

import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Calendar.OverviewPage;
import Pages.Calendar.SelectCalenderPage;
import Pages.Calendar.SummaryPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class EventCRUDTests extends CommonUtils {

    private SummaryPage summaryPage;
    private OverviewPage overviewPage;
    private CalendarPage calendarPage;
    private SelectCalenderPage selectCalendarPage;

    @BeforeClass(alwaysRun = true)
    public void setup(){
        AppiumDriver driver = Hooks.getDriver();
        summaryPage = new SummaryPage(driver);
        overviewPage = new OverviewPage(driver);
        calendarPage = new CalendarPage(driver);
        test = extent.createTest("Event CRUD");
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        appointmentType = "event";
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Create Event", groups = {"developer", "smoke"})
    public void createAppointment() throws InterruptedException {
        calendarPage.tapOnGlobalPlusEvent();
        summaryPage.enterAppointmentName();
        summaryPage.addNotes();
        summaryPage.getSummaryPageDetails("event");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        calendarPage.clickOnAppointment(summaryPage.eventName);
        overviewPage.validateAppointmentDetails("event", "title"); // title is a variable
    }

    @Test(enabled = true, priority = 2, description = "Edit Event", dependsOnMethods = "createAppointment", groups = {"developer", "smoke"})
    public void editAppointment() throws InterruptedException {
        overviewPage.clickOnEditButton();
        selectCalendarPage.selectStaffCalendar("edit");
        summaryPage.enterAppointmentName();
        summaryPage.addNotes();
        summaryPage.getSummaryPageDetails("event");
        summaryPage.validateSummaryDetails();
        summaryPage.clickOnCreateSaveButton();
        overviewPage.validateAppointmentDetails("event", "title"); // title is a variable
    }

    @Test(enabled = true, priority = 3, description = "Delete Event", dependsOnMethods = "createAppointment", groups = {"developer", "smoke"})
    public void deleteAppointment() {
        overviewPage.clickOnMoreButton();
        overviewPage.clickOnDeleteButton();
        overviewPage.clickOnDeleteConfirmationButton();
    }

}
