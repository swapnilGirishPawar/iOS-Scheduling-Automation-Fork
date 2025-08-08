package TestSuite.Contacts;

import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Calendar.OverviewPage;
import Pages.Contacts.ContactOverviewPage;
import Pages.Contacts.ContactSummaryPage;
import Utils.CommonUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class CustomerCRUDTests extends CommonUtils {
    private ContactSummaryPage contactSummaryPage;
    private ContactOverviewPage contactOverviewPage;
    private OverviewPage overviewPage;
    private CalendarPage calendarPage;

    @BeforeClass
    public void setup(){
        contactType = "Customer";
        contactSummaryPage = new ContactSummaryPage(Hooks.getDriver());
        contactOverviewPage = new ContactOverviewPage(Hooks.getDriver());
        overviewPage = new OverviewPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        test = extent.createTest("Customer CRUD");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @AfterMethod
    public static void end(ITestResult result) {
        testStatus(result);
    }

    @Test(priority = 1, enabled = true, description = "Create Customer")
    public void customerCreate() throws InterruptedException {
        process = "Create";
        contactSummaryPage.clickCustomersTab();
        contactSummaryPage.clickAddNewCustomer();
        contactSummaryPage.clickAddManually();
        contactSummaryPage.enterCustomerName();
        contactSummaryPage.addPhoneNumber("Create");
        contactSummaryPage.enterEmail();
        contactSummaryPage.enterCompanyName();
        contactSummaryPage.selectCountry("Create");
        contactSummaryPage.enterAddress();
        contactSummaryPage.enterCity();
        contactSummaryPage.enterState();
        contactSummaryPage.enterPinCode("Create");
        contactSummaryPage.enterNotes();
        contactSummaryPage.addFields("Create");
        contactSummaryPage.getContactSummaryPageDetails("Customer", "Create");
        contactSummaryPage.clickSave();
        contactSummaryPage.clickBack();
        contactSummaryPage.customerSearch();
        Thread.sleep(2000);
        contactSummaryPage.clickcustomerName();
        contactOverviewPage.validateContactDetails(contactType);
        // Storing the details of the customer create flow in the hashmap: customerSummaryPageDetail
    }

    @Test(priority = 2, enabled = true, description = "Edit Customer")
    public void customerEdit() throws InterruptedException {
        process = "Edit";
        contactSummaryPage.clickEdit();
        contactSummaryPage.enterCustomerName();
        contactSummaryPage.addPhoneNumber("Edit");
        contactSummaryPage.enterEmail();
        contactSummaryPage.enterCompanyName();
        contactSummaryPage.selectCountry("Edit");
        contactSummaryPage.enterAddress();
        contactSummaryPage.enterCity();
        contactSummaryPage.enterState();
        contactSummaryPage.enterPinCode("Edit");
        contactSummaryPage.addFields("Edit");
        contactSummaryPage.enterNotes();
        contactSummaryPage.getContactSummaryPageDetails("Customer", "Edit");
        contactSummaryPage.clickSave();
        Thread.sleep(5000);
        contactSummaryPage.clickBack();
        contactSummaryPage.customerSearch();
        Thread.sleep(2000);
        contactSummaryPage.clickcustomerName();
        contactOverviewPage.validateContactDetails(contactType);
        // Storing the details of the customer create flow in the hashmap: customerSummaryPageDetail
    }

    @Test(priority = 3, enabled = true, description = "Delete Customer")
    public void customerDelete() throws InterruptedException {
        contactOverviewPage.clickThreeDot();
        contactOverviewPage.clickDelete(contactType);
        contactOverviewPage.clickDeleteInformation();
        contactSummaryPage.customerSearch();
        contactOverviewPage.customerDeleteValidation(contactType);
        contactOverviewPage.clickCancel();
        calendarPage.tapOnCalendar();

    }

}
