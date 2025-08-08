package TestSuite.Contacts;

import API.StaffServiceManager;
import BaseClass.Hooks;
import Pages.Contacts.ContactsTimeOffPage;
import Utils.CommonUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class ContactsTimeOffTests extends CommonUtils {
    ContactsTimeOffPage contactsTimeOffPage;
    StaffServiceManager staffServiceManager;

    @BeforeClass
    public void setup() throws Throwable {
        contactsTimeOffPage = new ContactsTimeOffPage(Hooks.getDriver());
        staffServiceManager = StaffServiceManager.getInstance();
        test = extent.createTest("Customer CRUD");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
        if (method.getName().equals("testDeleteTimeOff") || method.getName().equals("testEditTimeOff")) {
            if (contactsTimeOffPage.timeOffType == null) {
                contactsTimeOffPage.timeOffType = "FullDay";
                contactsTimeOffPage.timeOffTitle = staffServiceManager.createException("FullDay");
            }
        }
    }

    @AfterMethod
    public static void end(ITestResult result) {
        testStatus(result);
    }

    @Test(enabled = true, priority = 1, description = "Verify All Day time off creation")
    public void testCreateTimeOff() throws Throwable {
        contactsTimeOffPage.navigateToTimeOffFromCalendarPage();
        contactsTimeOffPage.createTimeOff();
        contactsTimeOffPage.validateTimeOffAfterCreation();
    }

    @Test(enabled = true, priority = 3, description = "Verify time off deletion")
    public void testDeleteTimeOff() throws Throwable {
        contactsTimeOffPage.navigateThroughCalendarAndCustomer();
        contactsTimeOffPage.deleteTimeOff();
        contactsTimeOffPage.validateTimeOffAfterDeletion();
    }

    // Iteration 2 ->
    @Test(enabled = false, priority = 2, description = "Verify AllDay time off edit to durational time off")
    public void testEditTimeOff() throws Throwable {
//        contactsTimeOffPage.navigateToTimeOffFromCalendarPage();
//        contactsTimeOffPage.editTimeOff();
//        contactsTimeOffPage.validateTimeOffAfterEdit();
    }
}
