package TestSuite.Login;

import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Login.LoginPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class LoginTests extends CommonUtils {

    private LoginPage loginPage;
    private CalendarPage calendarPage;

    @BeforeClass(alwaysRun = true)
    public void setup(){
        calendarPage = new CalendarPage(Hooks.getDriver());
        loginPage = new LoginPage(Hooks.getDriver());
        System.out.println("email login");
        test = extent.createTest("Login");
    }

    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(enabled = true, priority = 1, description = "Login with email", groups = {"developer", "smoke"})
    public void continueWithEmail() throws Throwable {
        loginPage.clickContinueWithEmail();
        loginPage.enterEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        loginPage.landedToCalendar();
        loginPage.validateUser();
        calendarPage.tapOnCalendar();
    }
}
