package TestSuite.Calendar;

import API.AppointmentServiceManager;
import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.*;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class TakePaymentTest extends CommonUtils {
    private CalendarPage calendarPage;
    private TakePaymentPage takePaymentPage;
    private PaymentReceiptPage paymentReceiptPage;
    private SummaryPage summaryPage;
    private AppointmentServiceManager appointmentServiceManager;
    private HamburgerMenuPage hamburgerMenuPage;
    String platform;

    @BeforeClass
    public void setup() throws Throwable {
        AppiumDriver driver = Hooks.getDriver();
        calendarPage = new CalendarPage(driver);
        takePaymentPage = new TakePaymentPage(driver);
        paymentReceiptPage = new PaymentReceiptPage(driver);
        summaryPage = new SummaryPage(driver);
        hamburgerMenuPage = new HamburgerMenuPage(driver);
        appointmentServiceManager = AppointmentServiceManager.getInstance();
        platform = Config.getInstance().getPlatform();
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        appointmentType = "service";
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
        paymentSummaryPageDetails.clear();
        paymentReceiptDetails.clear();
        paymentHistoryDetails.clear();
    }

    @Test(priority = 1, enabled = true, description = "Take Payment")
    public void takePayment() throws Throwable {
        test = extent.createTest(message("Collect Payment"));
        node = test.createNode(message("Service Appointment - Collect Payment"));
        createServiceAppointment();
        calendarPage.clickOnAppointment(summaryPageDetail.get("Guest Name1"));
        takePaymentPage.clickCollectPayment();
        takePaymentPage.checkPaymentGatewayEnabled();
        takePaymentPage.addOnItem();
        takePaymentPage.addDiscount();
        takePaymentPage.getPaymentSummaryPageDetails();
        takePaymentPage.clickCharge();
        takePaymentPage.clickYesConfirm();
        paymentReceiptPage.validatePaymentDetails();
        paymentReceiptPage.clickClose();
        if(platform.equalsIgnoreCase("android")) {
            takePaymentPage.clickAppointmentWidgetPayments();
        }
        paymentReceiptPage.validatePaymentHistoryDetails();
        paymentReceiptPage.clickBack();
        deleteServiceAppointment();
    }
    public void createServiceAppointment() throws Throwable {
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        summaryPageDetail = appointmentServiceManager.createAppointment();
        takePaymentPage.BookingId = summaryPageDetail.get("id");
    }

    public void deleteServiceAppointment() throws Throwable {
        appointmentServiceManager.deleteAppointment(takePaymentPage.BookingId);
        node.info("Service Appointment deleted successfully");
    }
}

