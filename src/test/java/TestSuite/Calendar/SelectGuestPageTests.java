package TestSuite.Calendar;

import BaseClass.Hooks;
import Pages.Calendar.SelectGuestPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class SelectGuestPageTests extends CommonUtils {
    private SelectGuestPage selectGuestPage;

    @BeforeClass
    public void setupReportTest() {
        selectGuestPage = new SelectGuestPage(Hooks.getDriver());
        test = extent.createTest("Onboarding");
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(priority = 1, enabled = true, description = "Select Guest")
    public void testSelectGuest(String platform) {
        selectGuestPage.selectGuest("Create");
    }
}
