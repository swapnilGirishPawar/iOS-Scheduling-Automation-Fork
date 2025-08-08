package TestSuite.Settings;

import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Settings.ReferFriendPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class ReferFriendTests extends CommonUtils {
    SettingsPage settingsPage;
    ReferFriendPage referFriendPage;
    CalendarPage calendarPage;
    private String platform;
    @BeforeClass(alwaysRun = true)
    @Parameters({"platform"})
    public void setup(String platform) throws Throwable {
        this.platform = platform;
        settingsPage = new SettingsPage(Hooks.getDriver());
        referFriendPage = new ReferFriendPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        test = extent.createTest("Refer A Friend Page ");
    }
    @BeforeMethod(alwaysRun = true)
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }
    @Test(enabled = true, priority = 1, description = "Verify the Refer A Friend Page when no internet connection is available.", groups = {"webviews", "regression"})
    public void VerifyReferFriendPageWithNoInternet() throws Throwable {
        if(platform.equalsIgnoreCase("iOS")){
            settingsPage.clickSettings();
            CommonUtils.disableNetwork();
            settingsPage.clickReferAFriend();
            referFriendPage.verifyReferAFriendPageNotLoading();
            CommonUtils.enableNetwork();
            referFriendPage.clickBackButton();
            calendarPage.tapOnCalendar();
        }
        else {
            node.info("This test is not applicable for Android");
            logTrace("This test is not applicable for Android");
        }
    }
    @Test(enabled = true, priority = 2, description = "Verify Refer A Friend Page is loading", groups = {"webviews", "regression","smoke"})
    public void VerifyReferFriendPageIsLoading() {
        settingsPage.clickSettings();
        settingsPage.clickReferAFriend();
        referFriendPage.verifyReferFriendPageLoading();
    }

    @Test(enabled = true, priority = 3, description = "Verify Refer A Friend Page native share popup",groups = {"webviews", "regression","smoke"})
    public void VerifyReferFriendPageNativeSharePopup(){
        referFriendPage.clickReferButton();
        referFriendPage.verifyNativeSharePopup();
        referFriendPage.clickNativeSharePopupCloseButton();
        referFriendPage.clickBackButton();
        calendarPage.tapOnCalendar();
    }
}
