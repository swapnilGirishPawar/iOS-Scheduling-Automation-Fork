package TestSuite.Calendar;

import BaseClass.Hooks;
import Pages.Calendar.HamburgerMenuPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class HamburgerMenuTests extends CommonUtils {
    private HamburgerMenuPage hamburgerMenuPage;

    @BeforeClass
    public void setUp() throws Exception {
        AppiumDriver driver = Hooks.getDriver();
        hamburgerMenuPage = new HamburgerMenuPage(driver);
        test = extent.createTest("Hamburger Menu");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(priority = 1, enabled = true, description = "Verify Day View Navigation")
    public void verifyDayViewNavigation() throws Throwable {
        hamburgerMenuPage.validateHamburgerMenuOpened();
        hamburgerMenuPage.navigateToDayView();
        hamburgerMenuPage.checkAllScheduleView("Day-view");
    }

    @Test (priority = 2, enabled = true, description = "Verify 3-Day View Navigation")
    public void verifyThreeDayViewNavigation() throws Throwable {
        hamburgerMenuPage.navigateToThreeDayView();
        hamburgerMenuPage.checkAllScheduleView("3-Day-view");
    }

    @Test (priority = 3, enabled = true, description = "Verify Agenda View Navigation")
    public void verifyAgendaViewNavigation() throws Throwable {
        hamburgerMenuPage.navigateToAgendaView();
        hamburgerMenuPage.checkAllScheduleView("AgendaView");
    }

    @Test (priority = 4, enabled = true, description = "Verify External calendar page")
    public void verifyExternalCalendarNavigation() throws Throwable {
        hamburgerMenuPage.navigateToExternalCalendarMenu();
    }

    @Test (priority = 6,enabled = true, description = "Verify All Schedules Navigation")
    public void verifyAllSchedulesNavigation() throws Throwable {
        hamburgerMenuPage.switchToAllStaffView();
    }

    @Test (priority = 5, enabled = true, description = "Verify Staff Navigation")
    public void verifyStaffNavigation() throws Throwable {
        hamburgerMenuPage.navigateToMyTeam();
        hamburgerMenuPage.navigateToCalendarTab();
        hamburgerMenuPage.switchToStaffCalendar();
    }
}
