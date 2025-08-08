package TestSuite.Regressions.RealTimeSyncTests;

import BaseClass.Hooks;
import Pages.Calendar.SelectGuestPage;
import Pages.Contacts.ContactOverviewPage;
import Pages.Contacts.ContactsPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public class CustomerRealTimeSyncTests extends CommonUtils {
    private ContactOverviewPage contactOverviewPage;
    private SelectGuestPage selectGuestPage;
    private ContactsPage contactsPage;
    private String contactName;

    @BeforeClass
    public void setup() throws Throwable {
        AppiumDriver driver = Hooks.getDriver();
        contactOverviewPage = new ContactOverviewPage(driver);
        selectGuestPage = new SelectGuestPage(driver);
        contactsPage = new ContactsPage(driver);

    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        contactType = "customer";
        rtm = true;
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
    }
    public void createCustomer() throws Throwable{
        test = extent.createTest("Create Customer - RTM");
        node = test.createNode("Create Customer");
        //add customer create from api
        contactName = summaryPageDetail.get("Customer Name");
        //Ensure the customer name is fetched from the API properly
        contactsPage.clickCustomersTab();
        selectGuestPage.clickSearch();
        selectGuestPage.enterContactName(contactName);
        selectGuestPage.clickSearchedContact();
        contactOverviewPage.getContactOverviewPageDetails(contactType);
    }

    @AfterMethod
    public static void end(ITestResult result) {
        testStatus(result);
    }

    @AfterClass
    public void teardown() throws Throwable {
        rtm = false;
    }

}