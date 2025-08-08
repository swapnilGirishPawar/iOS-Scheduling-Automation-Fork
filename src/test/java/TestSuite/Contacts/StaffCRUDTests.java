package TestSuite.Contacts;

import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Contacts.ContactOverviewPage;
import Pages.Contacts.ContactSummaryPage;
import Pages.Contacts.ContactsServiceSelectionPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class StaffCRUDTests extends CommonUtils {
    private ContactSummaryPage contactSummaryPage;
    private ContactOverviewPage contactOverviewPage;
    private CalendarPage calendarPage;
    private SettingsPage settingsPage;
    private ContactsServiceSelectionPage contactsServiceSelectionPage;


    @BeforeClass
    public void setup() {
        contactType = "Staff";
        contactSummaryPage = new ContactSummaryPage(Hooks.getDriver());
        contactOverviewPage = new ContactOverviewPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        settingsPage = new SettingsPage(Hooks.getDriver());
        contactsServiceSelectionPage = new ContactsServiceSelectionPage(Hooks.getDriver());
        test = extent.createTest("Staff CRUD");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @AfterMethod
    public static void end(ITestResult result) {
        testStatus(result);
    }

    @Test(priority = 1, enabled = true, description = "Create Staff")
    public void staffCreate() throws InterruptedException {
        process = "Create";
        settingsPage.clickSettings();
        settingsPage.clickYourTeam();
        contactSummaryPage.clickAddTeamMember();
        contactSummaryPage.clickAddManually();
        contactSummaryPage.enterFullName();
        contactSummaryPage.clickReturnButton();
        contactSummaryPage.enterEmail();
        contactSummaryPage.clickReturnButton();
        contactSummaryPage.clickPermissionDropdown();
        contactSummaryPage.selectPermissionType();
        contactSummaryPage.getContactSummaryPageDetails(contactType, process);
        contactSummaryPage.clickAdd();
        contactSummaryPage.customerSearch();
        contactSummaryPage.clickcustomerName();
        contactOverviewPage.validateContactDetails(contactType);
    }

    @Test(priority = 2, enabled = true, description = "Edit Staff")
    public void staffEdit() throws InterruptedException {
        process = "Edit";
        contactSummaryPage.clickEdit();
        contactSummaryPage.enterCustomerName();
        contactSummaryPage.enterDesignation();
        contactSummaryPage.addPhoneNumber(process);
        contactSummaryPage.enterAboutMe();
        contactSummaryPage.addFields("Create");
        contactSummaryPage.updateWorkingHours();
        contactSummaryPage.getContactSummaryPageDetails(contactType, process);
        contactSummaryPage.clickSave();
        contactSummaryPage.clickBack();
        contactSummaryPage.customerSearch();
        contactSummaryPage.clickcustomerName();

        contactOverviewPage.validateContactDetails(contactType);
        contactOverviewPage.validateStaffOverviewWorkingHours();

        // Storing the details of the customer create flow in the hashmap: customerSummaryPageDetail
    }

    @Test(priority = 3, enabled = true, description = "Assign Services to staff", dependsOnMethods = "staffEdit")
    public void assignServicesToStaff() {
        contactOverviewPage.tapOnServices();
        if (contactsServiceSelectionPage.selectServices()) {
            contactsServiceSelectionPage.clickSaveButton();
            passMessage("Assigned Services to staff");
        } else {
            contactsServiceSelectionPage.clickBackButton();
            failMessage("No services available to assign to staff");
        }
    }

    @Test(priority = 4, enabled = true, description = "Unassign Services to staff", dependsOnMethods = "assignServicesToStaff")
    public void unassignServicesToStaff() {
        contactOverviewPage.tapOnServices();
        if (contactsServiceSelectionPage.unSelectFirstService()) {
            passMessage("Unassigned Services to staff");
        } else {
            failMessage("Failed to unassign Services to staff");
        }
    }

    @Test(priority = 5, enabled = true, description = "Delete Customer")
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