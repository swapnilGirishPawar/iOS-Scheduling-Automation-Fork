package TestSuite.Calendar;

import BaseClass.Hooks;
import Pages.Calendar.SelectDateAndTimePage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class SelectDateAndTimeTests extends CommonUtils {
    private SelectDateAndTimePage selectDateAndTimePage;
    private AppiumDriver driver;

    @BeforeClass
    public void setup() throws Exception {
        selectDateAndTimePage = new SelectDateAndTimePage(Hooks.getDriver());
        test = extent.createTest("Select Date and Time page");
    }
    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = false, priority = 1, description = "Verify current month and year")
    public void verifyCurrentMonthAndYear() {
        System.out.println("Current month and year");
        selectDateAndTimePage.currentMonthAndYear();
    }

    @Test(enabled = true, priority = 2, description = "Verify current time")
    public void verifyCurrentTime() throws Exception {
        selectDateAndTimePage.selectSlot();
    }

    @Test(enabled = false, priority = 3, description = "Verify current date and time header")
    public void verifyDateAndTimeHeader() {
        selectDateAndTimePage.dateAndTimeHeader();
    }

    @AfterClass
    public void tearDown() {
        Hooks.tearDown();
    }
}
