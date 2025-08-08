package TestSuite.Calendar;

import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Calendar.SelectServicePage;
import Pages.Contacts.ContactSummaryPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class GlobalPlusTests extends CommonUtils {
    SelectServicePage selectServicePage;
    ContactSummaryPage contactSummaryPage;
    CalendarPage calendarPage;
    private String platform;

    @BeforeClass
    @Parameters({"platform"})
    public void setup(String platform) throws Throwable {
        this.platform = platform;
        selectServicePage = new SelectServicePage(Hooks.getDriver());
        contactSummaryPage = new ContactSummaryPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        test = extent.createTest("Global Plus ");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Verify Global Plus Bottom Sheet", groups = {"developer", "regression"})
    public void VerifyGlobalPlusBottomSheet() throws Throwable {
        calendarPage.tapOnGlobalPlusButton();
        calendarPage.validateBottomSheetOpened();
        calendarPage.tapOnGlobalPlusClose();
    }

    @Test(enabled = true, priority = 2, description = "Verify Global Plus Service", groups = {"developer", "regression"})
    public void VerifyGlobalPlusService() throws Throwable {
        calendarPage.tapOnGlobalPlusService();
        calendarPage.verifyPageTitle("Service");
        if (platform.equalsIgnoreCase("iOS")) {
            selectServicePage.clickClose();
        } else if (platform.equalsIgnoreCase("Android")) {
            selectServicePage.clickBack();
        }

    }

    @Test(enabled = true, priority = 3, description = "Verify Global Plus Class", groups = {"developer", "regression"})
    public void VerifyGlobalPlusClass() throws Throwable {
        calendarPage.tapOnGlobalPlusClass();
        calendarPage.verifyPageTitle("Class");
        if (platform.equalsIgnoreCase("iOS")) {
            selectServicePage.clickClose();
        } else if (platform.equalsIgnoreCase("Android")) {
            selectServicePage.clickBack();
        }
    }

    @Test(enabled = true, priority = 4, description = "Verify Global Plus Event", groups = {"developer", "regression"})
    public void VerifyGlobalPlusEvent() throws Throwable {
        calendarPage.tapOnGlobalPlusEvent();
        calendarPage.verifyPageTitle("Event");
        selectServicePage.clickClose();
    }

    @Test(enabled = true, priority = 5, description = "Verify Global Plus Customer", groups = {"developer", "regression"})
    public void VerifyGlobalAddCustomer() throws Throwable {
        calendarPage.tapOnGlobalPlusButton();
        calendarPage.tapOnGlobalPlusAddCustomer();
        if (platform.equalsIgnoreCase("iOS")) {
            calendarPage.tapOnAddManuallyButton();
        }
        calendarPage.verifyPageTitle("Customer");
        selectServicePage.clickClose();
    }

    @Test(enabled = true, priority = 6, description = "Verify Global Plus Team Member", groups = {"developer", "regression"})
    public void VerifyGlobalAddTeamMember() throws Throwable {
        calendarPage.tapOnGlobalPlusButton();
        calendarPage.tapOnGlobalPlusAddTeamMember();
        if (platform.equalsIgnoreCase("iOS")) {
            if (isDisplayStatus(calendarPage.addManuallyButton, "Add Manually Button") && isDisplayStatus(calendarPage.importFromContactsButton, "import From Contacts Button")) {
                calendarPage.tapOnAddManuallyButton();
            }
            calendarPage.verifyPageTitle("Staff");
            contactSummaryPage.tapOnBackArrowButton();
        } else if (platform.equalsIgnoreCase("Android")) {
            calendarPage.verifyPageTitle("Staff");
            selectServicePage.clickBack();
        }
    }

    @Test(enabled = true, priority = 7, description = "Verify Global Plus Share Booking Page", groups = {"developer", "regression"})
    public void VerifyGlobalShareBookingPage() throws Throwable {
        calendarPage.tapOnGlobalPlusButton();
        calendarPage.tapOnGlobalPlusShareBookingPage();
        calendarPage.verifyPageTitle("bookingPage");
        if (platform.equalsIgnoreCase("iOS")) {
            calendarPage.clickOnCopyLinkButton();
        } else calendarPage.nativeBackButton();
    }

}
