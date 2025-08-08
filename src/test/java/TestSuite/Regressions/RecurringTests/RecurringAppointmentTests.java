package TestSuite.Regressions.RecurringTests;

import Utils.AppointmentFunctions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class RecurringAppointmentTests extends AppointmentFunctions {
    @BeforeClass
    public void setupReportTest() {
        test = extent.createTest("TestSuite.Regressions.Recurring Appointments");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "TestSuite.Regressions.Recurring appointment - Daily / Never")
    public void checkAppointmentsDaily() throws Throwable {
        checkAppointments("Daily", "Never");
    }

    @Test(enabled = true, priority = 2, description = "TestSuite.Regressions.Recurring appointment - Weekly / Never")
    public void checkAppointmentsWeekly() throws Throwable {
        checkAppointments("Weekly", "Never");
    }

    @Test(enabled = true, priority = 3, description = "TestSuite.Regressions.Recurring appointment - Monthly / Never")
    public void checkAppointmentsMonthly() throws Throwable {
        checkAppointments("Monthly", "Never");
    }

    @Test(enabled = true, priority = 4, description = "TestSuite.Regressions.Recurring appointment - Every working day / Never")
    public void checkAppointmentsYearly() throws Throwable {
        checkAppointments("Every", "Never");
    }

    @Test(enabled = true, priority = 5, description = "TestSuite.Regressions.Recurring appointment - Annually / Never")
    public void checkAppointmentsAnnually() throws Throwable {
        checkAppointments("Annually", "Never");
    }

    @AfterMethod
    public static void end(ITestResult result) {
        status(driver, result);
    }

}
