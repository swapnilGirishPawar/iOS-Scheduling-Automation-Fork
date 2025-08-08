package TestSuite.Regressions.RecurringTests;

import Utils.AppointmentFunctions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class CustomRecurringAppointmentTests extends AppointmentFunctions {
    @BeforeClass
    public void setupReportTest() {
        test = extent.createTest("TestSuite.Regressions.Recurring Appointments - Custom");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        repeatType="Custom";
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 4, description = "TestSuite.Regressions.Recurring appointment - 2 Days / Never")
    public void checkAppointmentsDaily() throws Throwable {
        checkAppointments("Days", "Never");
    }

    @Test(enabled = true, priority = 1, description = "TestSuite.Regressions.Recurring appointment - 2 Weeks / Never")
    public void checkAppointmentsWeekly() throws Throwable {
        checkAppointments("Weeks", "Never");
    }

    @Test(enabled = true, priority = 2, description = "TestSuite.Regressions.Recurring appointment - 2 Months / Never")
    public void checkAppointmentsMonthly() throws Throwable {
        checkAppointments("Months", "Never");
    }

    @Test(enabled = true, priority = 3, description = "TestSuite.Regressions.Recurring appointment - 2 Years / Never")
    public void checkAppointmentsYearly() throws Throwable {
        checkAppointments("Years", "Never");
    }

    @AfterMethod
    public static void end(ITestResult result) {
        status(driver, result);
    }

}
