package TestSuite.Calendar;

import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.*;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.util.Objects;


public class QuickPaymentTests extends CommonUtils {

    private CalendarPage calendarPage;
    private QuickPaymentPage quickPaymentPage;
    private TakePaymentPage takePaymentPage;
    String platform;
    public boolean isPaymentIntegrationActive;
    String Amount = "0";

    @BeforeClass
    @Parameters({"platform"})
    public void setup() throws Throwable {
        platform = Config.getInstance().getPlatform();
        AppiumDriver driver = Hooks.getDriver();
        calendarPage = new CalendarPage(driver);
        quickPaymentPage = new QuickPaymentPage(driver);
        takePaymentPage = new TakePaymentPage(driver);
        test = extent.createTest("Quick Payment");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(priority = 0, enabled = true, description = "Verify Quick Payment option appears in Global Plus menu", groups = {"developer", "regression", "quick-payment"})
    public void verifyQuickPaymentInGlobalPlusMenu() throws Throwable {

        calendarPage.tapOnCalendar();

        calendarPage.tapOnGlobalPlusButton();
        calendarPage.validateBottomSheetOpened();
        isPaymentIntegrationActive = calendarPage.isQuickPaymentIntegrationActive();
        calendarPage.tapOnGlobalPlusClose();
    }

    @Test(priority = 1, enabled = true, description = "Verify Payment-Integration Activation from Quick Payment page", groups = {"developer", "regression", "quick-payment"}, dependsOnMethods = "verifyQuickPaymentInGlobalPlusMenu")
    public void activateTheCashPaymentFromGlobalPlusButtonQuickPayment() throws Throwable {
        if (isPaymentIntegrationActive) {
            skipMessage("Skipping: as there is already active payment option");
            throw new SkipException("Skipping: as there is already active payment option");
        } else {
            calendarPage.tapOnCalendar();
            calendarPage.tapOnGlobalPlusButton();
            if (calendarPage.isQuickPaymentConnectButtonDisplayed()) {
                calendarPage.tapOnQuickPaymentConnectButton();
                takePaymentPage.clickCashPayment();
                takePaymentPage.clickActivateCashRegister();
                if (isNotDisplayStatus(takePaymentPage.activateCashRegister, "activate Cash Register Button")) {
                    takePaymentPage.clickPaymentBack();
                    takePaymentPage.clickOnCrossButton();
                    passMessage("Cash Integration activated successfully");
                    isPaymentIntegrationActive = true;
                } else {
                    failMessage("Cash Integration activation failed");
                }
            }
        }
    }

    @Test(priority = 2, enabled = true, description = "Verify navigation to Quick Payment page from Global Plus menu", groups = {"developer", "regression", "quick-payment"})
    public void verifyQuickPaymentPageNavigation() throws Throwable {
        calendarPage.tapOnCalendar();

        calendarPage.tapOnGlobalPlusButton();
        calendarPage.clickOnQuickPayment();
        quickPaymentPage.validateQuickPaymentVisibility();
        quickPaymentPage.verifyPageElements();
    }

    @Test(priority = 3, enabled = true, description = "Verify Quick Payment Page amount field validation", groups = {"developer", "regression", "quick-payment", "validation"})
    public void verifyPaymentAmountValidation() throws Throwable {

        calendarPage.tapOnCalendar();
        calendarPage.tapOnGlobalPlusButton();
        calendarPage.clickOnQuickPayment();

        quickPaymentPage.validateAmount("50.00", true);
        quickPaymentPage.validateAmount("0.00", true);
        quickPaymentPage.validateAmount("-10.00", false); // it's a negative test case.
        quickPaymentPage.validateAmount("999999.99", true);
        quickPaymentPage.validateAmount("25.50", true);

        // Navigate back to calendar page
        quickPaymentPage.clickOnBackButton();
    }

    @Test(priority = 4, enabled = true, description = "Verify standalone payment collection without requiring appointment", groups = {"developer", "regression", "quick-payment", "standalone-payment"})
    public void verifyStandalonePaymentWithoutAppointment() throws Throwable {

        calendarPage.tapOnCalendar();

        calendarPage.tapOnGlobalPlusButton();
        calendarPage.clickOnQuickPayment();

        quickPaymentPage.validateQuickPaymentBeforeEnteringAmount();

        String paymentAmount = "25.00";
        quickPaymentPage.enterAmount(paymentAmount);
        passMessage("Payment amount entered: " + paymentAmount);

        quickPaymentPage.clickOnContinuePaymentButton();
        passMessage("Standalone payment process initiated successfully");

        takePaymentPage.clickOnCashPaymentMethodButton();
        takePaymentPage.clickOnCollectPayment();

        takePaymentPage.validateCollectedAmount(paymentAmount);
    }

    @Test(priority = 5, enabled = true, description = "Verify Quick Payment performance and responsiveness", groups = {"developer", "regression", "quick-payment", "performance"})
    public void verifyQuickPaymentPerformance() throws Throwable {

        calendarPage.tapOnCalendar();
        calendarPage.tapOnGlobalPlusButton();

        long startTime = System.currentTimeMillis();
        calendarPage.clickOnQuickPayment();
        long endTime = System.currentTimeMillis();

        //calculate load time
        long loadTime = endTime - startTime;

        // validate
        quickPaymentPage.validatePerformaceBasedOnTimeToLoad(loadTime);

        quickPaymentPage.clickOnBackButton();
    }
} 