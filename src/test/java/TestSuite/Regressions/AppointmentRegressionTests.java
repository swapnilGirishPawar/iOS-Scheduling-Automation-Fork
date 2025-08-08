package TestSuite.Regressions;

import API.AppointmentServiceManager;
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

public class AppointmentRegressionTests extends CommonUtils {

    private SummaryPage summaryPage;
    private OverviewPage overviewPage;
    private SelectServicePage selectServicePage;
    private CalendarPage calendarPage;
    private SelectGuestPage selectGuestPage;
    private SelectCalenderPage selectCalendarPage;
    private SelectDateAndTimePage selectDateAndTimePage;
    private HamburgerMenuPage hamburgerMenuPage;
    private AppointmentServiceManager appointmentServiceManager;

    @BeforeClass
    public void setup() throws Throwable {
        AppiumDriver driver = Hooks.getDriver();
        summaryPage = new SummaryPage(driver);
        overviewPage = new OverviewPage(driver);
        selectServicePage = new SelectServicePage(driver);
        calendarPage = new CalendarPage(driver);
        selectGuestPage = new SelectGuestPage(driver);
        selectCalendarPage = new SelectCalenderPage(driver);
        selectDateAndTimePage = new SelectDateAndTimePage(driver);
        hamburgerMenuPage = new HamburgerMenuPage(driver);
        appointmentServiceManager = AppointmentServiceManager.getInstance();
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        appointmentType = "service";
        selectionPageDetail.clear();
        summaryPageDetail.clear();
        overviewPageDetail.clear();
    }

    @Test(enabled = true, priority = 1, description = "Video icon verification for Service Appointment - Agenda view")
    public void createServiceAppointment() throws Throwable {
        process = "create";
        test = extent.createTest(message("Agenda - Video icon verification"));
        node = test.createNode(message("Video icon verification in the appointment created"));
        summaryPageDetail = appointmentServiceManager.createAppointment();
        logInfo(rocketEmoji+" Appointment created successfully through API");
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        System.out.println(summaryPageDetail.get("Guest Name1"));
        calendarPage.verifyVideoIcon(summaryPageDetail.get("Guest Name1"));
    }

    @Test(enabled = true, priority = 2, description = "Video icon verification for Service Appointment - 3-day view")
    public void createServiceAppointment_3DayView() throws Throwable {
        process = "create";
        test = extent.createTest(message("3-Day view - Video icon verification"));
        node = test.createNode(message("Video icon verification in the appointment created"));
        summaryPageDetail = appointmentServiceManager.createAppointment();
        logInfo(rocketEmoji+" Appointment created successfully through API");
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickThreeDay();
        calendarPage.verifyVideoIcon(summaryPageDetail.get("Guest Name1"));
    }

    @Test(enabled = true, priority = 3, description = "Video icon verification for Service Appointment - Day view")
    public void createServiceAppointment_DayView() throws Throwable {
        process = "create";
        test = extent.createTest(message("Day view - Video icon verification"));
        node = test.createNode(message("Video icon verification in the appointment created"));
        summaryPageDetail = appointmentServiceManager.createAppointment();
        logInfo(rocketEmoji+" Appointment created successfully through API");
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickDay();
        calendarPage.verifyVideoIcon(summaryPageDetail.get("Guest Name1"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        testStatus(result);
    }

}
