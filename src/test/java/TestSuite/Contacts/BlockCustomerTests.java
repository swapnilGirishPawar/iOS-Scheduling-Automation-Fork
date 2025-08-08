package TestSuite.Contacts;

import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Calendar.OverviewPage;
import Pages.Contacts.ContactOverviewPage;
import Pages.Contacts.ContactSummaryPage;
import Pages.Settings.PremiumPlansPage;
import Utils.CommonUtils;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.*;

import java.lang.reflect.Method;

import static API.AccountManager.isPremiumAccount;


public class BlockCustomerTests extends CommonUtils {
    private ContactSummaryPage contactSummaryPage;
    private ContactOverviewPage contactOverviewPage;
    private CalendarPage calendarPage;
    private PremiumPlansPage premiumPlansPage;
    public boolean isPremium;


    @BeforeClass
    public void setup() throws Throwable {
        test = extent.createTest("Block Customer Tests");
        calendarPage = new CalendarPage(Hooks.getDriver());
        contactSummaryPage = new ContactSummaryPage(Hooks.getDriver());
        contactOverviewPage = new ContactOverviewPage(Hooks.getDriver());
        premiumPlansPage = new PremiumPlansPage(Hooks.getDriver());
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify Account is premium or not")
    public void premiumCheck() throws Throwable {
        if (isPremiumAccount()) {
            isPremium = true;
            passMessage("Account is premium, proceeding with premium account testcases");
            Assert.assertTrue(true);
        } else {
            isPremium = false;
            passMessage("Account is not premium, proceeding with free account testcases");
        }
    }

    @Test(enabled = true, priority = 2, description = "Verify premium popup content in block customer flow")
    public void verifyPremiumPageFromBlockCustomerInFreeAccount() throws Throwable { // free account
        if (isPremium) {
            skipMessage("Skipping: Only for Free Accounts");
            throw new SkipException("Skipping: Only for Free Accounts");
        }
        calendarPage.tapOnCalendar();
        contactSummaryPage.clickCustomersTab();
        contactSummaryPage.clickOnFirstCustomer();
        contactOverviewPage.clickThreeDot();
        contactOverviewPage.clickBlockCustomer();
        contactOverviewPage.verifyPremiumPopupContent();
        contactOverviewPage.clickCrossButton();
    }

    @Test(enabled = true, priority = 3, description = "Verify premium page navigation from block customer flow", dependsOnMethods = "verifyPremiumPageFromBlockCustomerInFreeAccount")
    public void verifyPremiumPageNavigationFromBlockCustomerInFreeAccount() throws Throwable { // free account
        if (isPremium) {
            skipMessage("Skipping: Only for Free Accounts");
            throw new SkipException("Skipping: Only for Free Accounts");
        }
        contactOverviewPage.clickThreeDot();
        contactOverviewPage.clickBlockCustomer();
        contactOverviewPage.clickOnUpgradeNowButton();
        premiumPlansPage.verifyPremiumPlansPage();
        premiumPlansPage.clickCrossButton();
        contactOverviewPage.tapOnContactBackButton();
    }

    @Test(enabled = true, priority = 4, description = "Verify Block Customer flow", dependsOnMethods = "premiumCheck")
    public void verifyBlockCustomer() throws Throwable { // premium account
        if (!isPremium) {
            skipMessage("Skipping: Only for Premium Accounts");
            throw new SkipException("Skipping: Only for Premium Accounts");
        }
        calendarPage.tapOnCalendar();
        contactSummaryPage.clickCustomersTab();
        contactSummaryPage.clickOnFirstCustomer();
        contactOverviewPage.clickThreeDot();
        contactOverviewPage.clickBlockCustomer();
        contactOverviewPage.clickBlockConfirmation();
        contactOverviewPage.verifyBlockedCustomerTagOnOverviewPage();
        contactOverviewPage.verifyBlockedCustomerTagInAppointmentCreationFlow();
    }

    @Test(enabled = true, priority = 5, description = "Verify Unblock Customer flow", dependsOnMethods = "premiumCheck")
    public void verifyUnBlockCustomer() throws InterruptedException { // premium account
        if (!isPremium) {
            skipMessage("Skipping: Only for Premium Accounts");
            throw new SkipException("Skipping: Only for Premium Accounts");
        }
        contactOverviewPage.clickThreeDot();
        contactOverviewPage.clockUnblockCustomer();
        contactOverviewPage.clickUnblockConfirmation();
        contactOverviewPage.verifyUnblockedCustomerTagOnOverviewPage();
        contactOverviewPage.verifyBlockedCustomerTagNotShowingInAppointmentCreationFlow();
        contactOverviewPage.tapOnContactBackButton();
        calendarPage.tapOnCalendar();
    }
}


