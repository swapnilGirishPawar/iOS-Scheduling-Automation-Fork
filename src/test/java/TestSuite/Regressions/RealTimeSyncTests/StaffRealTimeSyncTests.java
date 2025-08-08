package TestSuite.Regressions.RealTimeSyncTests;

import API.StaffServiceManager;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Calendar.OverviewPage;
import Pages.Contacts.ContactOverviewPage;
import Pages.Contacts.ContactSummaryPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class StaffRealTimeSyncTests extends CommonUtils {
    private ContactSummaryPage contactSummaryPage;
    private ContactOverviewPage contactOverviewPage;
    private OverviewPage overviewPage;
    private CalendarPage calendarPage;
    SettingsPage settingsPage;
    StaffServiceManager staffServiceManager;

    @BeforeClass
    public void setup() throws Throwable {
        contactType = "Staff";
        contactSummaryPage = new ContactSummaryPage(Hooks.getDriver());
        contactOverviewPage = new ContactOverviewPage(Hooks.getDriver());
        overviewPage = new OverviewPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        settingsPage = new SettingsPage(Hooks.getDriver());
        staffServiceManager = StaffServiceManager.getInstance();
        test = extent.createTest("Staff CRUD - RTM");
    }

    @BeforeMethod
    public void setupReportNode(Method method) throws InterruptedException {
        node = test.createNode(method.getAnnotation(Test.class).description());
        if(method.getName().equals("staffEdit") || method.getName().equals("staffDelete") ){
            staffServiceManager.createStaff("NO_ACCESS");
            settingsPage.clickSettings();
            settingsPage.clickYourTeam();
            contactSummaryPage.searchCustomer(ContactSummaryPage.createdCustomerName);
            contactSummaryPage.clickcustomerName();
        }
    }

    @AfterMethod
    public static void end(ITestResult result) {
        testStatus(result);
    }

    @Test(priority = 1, enabled = true, description = "Edit Staff")
    public void staffEdit() throws InterruptedException {
        process = "Edit";
        contactSummaryPage.clickEdit();
        contactSummaryPage.enterCustomerName();
        contactSummaryPage.enterDesignation();
        contactSummaryPage.addPhoneNumber(process);
        contactSummaryPage.enterAboutMe();
        contactSummaryPage.addFields("Create");
        contactSummaryPage.getContactSummaryPageDetails(contactType, process);
        contactSummaryPage.clickSave();
        contactSummaryPage.clickBack();
        contactSummaryPage.customerSearch();
        contactSummaryPage.clickcustomerName();
        contactOverviewPage.validateContactDetails(contactType);
        contactOverviewPage.tapOnContactBackButton();
        contactSummaryPage.clickOnCancel();
        contactSummaryPage.clickBack();
        calendarPage.tapOnCalendar();
        // Storing the details of the customer create flow in the hashmap: customerSummaryPageDetail
    }

    @Test(priority = 2, enabled = true, description = "Delete Customer")
    public void staffDelete() throws InterruptedException {
        contactOverviewPage.clickThreeDot();
        contactOverviewPage.clickDelete(contactType);
        contactOverviewPage.clickDeleteConfirm();
        contactSummaryPage.customerSearch();
        contactOverviewPage.customerDeleteValidation(contactType);
        contactOverviewPage.clickCancel();
        contactSummaryPage.clickBack();
        calendarPage.tapOnCalendar();

    }

}
