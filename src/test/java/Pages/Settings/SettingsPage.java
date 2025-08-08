package Pages.Settings;

import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Login.LoginPage;
import Utils.CommonUtils;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static Utils.CommonUtils.*;

public class SettingsPage {
    public LoginPage loginPage;
    private final AppiumDriver driver;
    String platform;
    public CalendarPage calendarPage;

    public SettingsPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform= Config.getInstance().getPlatform();
        calendarPage = new CalendarPage(Hooks.getDriver());
    }
    @iOSXCUITFindBy(accessibility = "settings_tab")
    @AndroidFindBy(accessibility = "Settings")
    public WebElement settings;

    @iOSXCUITFindBy(accessibility = "name")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/user_info\")")
    public WebElement contactName;

    @iOSXCUITFindBy(accessibility = "Your brand")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your brand']")
    private WebElement yourBrand;

    @iOSXCUITFindBy(accessibility = "your_team")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your team']")
    private WebElement yourTeam;

    @iOSXCUITFindBy(accessibility = "general")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='General']")
    private WebElement general;

    @iOSXCUITFindBy(accessibility = "calendar_preferences")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Calendar preferences']")
    private WebElement calendarPreferences;

    @iOSXCUITFindBy(accessibility = "Booking Page")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Booking Page']")
    private WebElement bookingPage;

    @iOSXCUITFindBy(accessibility = "payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payments']")
    private WebElement payments;

    @iOSXCUITFindBy(accessibility = "billing")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Billing']")
    private WebElement billing;

    @iOSXCUITFindBy(accessibility = "notifications")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Notifications']")
    private WebElement notifications;

    @iOSXCUITFindBy(accessibility = "Reviews")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reviews']")
    private WebElement reviews;

    @iOSXCUITFindBy(accessibility = "integrations")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Integrations']")
    private WebElement integrations;

    @iOSXCUITFindBy(accessibility = "refer_a_friend")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Refer a friend']")
    private WebElement referAFriend;

    @iOSXCUITFindBy(accessibility = "activity")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Activity']")
    private WebElement activity;

    @iOSXCUITFindBy(accessibility = "help")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.adaptavant.setmore:id/item_title_tv' and @text='Help']")
    private WebElement help;

    @iOSXCUITFindBy(accessibility = "terms_&_privacy")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.adaptavant.setmore:id/item_title_tv' and @text='Terms & Privacy']")
    private WebElement termsAndPrivacy;

    @iOSXCUITFindBy(accessibility = "switch_account")
    @AndroidFindBy(accessibility = "switch_account")
    private WebElement switchAccount;

    @iOSXCUITFindBy(accessibility = "log_out")
    @AndroidFindBy(accessibility = "logout")
    private WebElement logOut;

    @iOSXCUITFindBy(accessibility = "Cancel")
    @AndroidFindBy(id = "android:id/button2")
    private WebElement logoutCancel;

    @iOSXCUITFindBy(accessibility = "Yes, log out")
    @AndroidFindBy(id = "android:id/button1")
    private WebElement yesLogOut;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='version'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"VERSION\")]")
    private WebElement appVersion;

    public void clickSettings() {
        tap(settings, "Settings");
    }

    public void clickContactName() {
        tap(contactName, "contactName");
    }

    public void clickYourBrand() {
        tap(yourBrand, "yourBrand");
    }

    public void clickYourTeam() {
        tap(yourTeam, "Your Team");
    }

    public void clickGeneral() {
        tap(general, "general");
    }

    public void clickCalendarPreferences() {
        tap(calendarPreferences, "calendarPreferences");
    }

    public void clickBookingPage() {
        tap(bookingPage, "bookingPage");
    }

    public void clickPayments() {
        tap(payments, "payments");
    }

    public void clickBilling() {
        tap(billing, "billing");
    }

    public void clickNotifications() {
        tap(notifications, "notifications");
    }

    public void clickReviews() {
        tap(reviews, "reviews");
    }

    public void clickIntegrations() {
        tap(integrations, "integrations");
    }

    public void clickReferAFriend() {
        tap(referAFriend, "referAFriend");
    }

    public void clickActivity() {
        tap(activity, "activity");
    }

    public void clickHelp() {
        tap(help, "help");
    }

    public void clickTermsAndPrivacy() {
        tap(termsAndPrivacy, "termsAndPrivacy");
    }

    public void clickLogOut() {
        if(platform.equalsIgnoreCase("Android")) {
            scrollToElement((AndroidDriver) driver, "Log out");
            tap(logOut, "Log out");
        }else {
            tap(logOut, "Log out");
        }
    }

    public void clickLogoutCancel() {
        tap(logoutCancel, "logoutCancel");
    }

    public void clickYesLogOut() {
        tap(yesLogOut, "Yes, Log out");
    }
    public void verifyLogoutSuccess() {
        loginPage= new LoginPage(driver);
        try {
            if (loginPage.continueWithEmail.isDisplayed()) {
                passMessage("User is logged out successfully");
            } else {
                node.log(Status.FAIL, "User is not logged out.", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64((IOSDriver) driver), "Failed image").build());
            }
        }
        catch (Exception e) {
            node.info(e);
        }
    }

    public static void scrollToElement(AndroidDriver driver, String text) {
        try {
            driver.findElement(MobileBy.AndroidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))" +
                            ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"));
            System.out.println("Element found: " + text);
        } catch (Exception e) {
            System.out.println("Element not found: " + text);
        }
    }

    public void clickSwitchAccount(){
        tap(switchAccount, "switchAccount");
    }
    public void verifyLogout() {
        clickLogOut();
        clickYesLogOut();
        verifyLogoutSuccess();
    }
    public Boolean isSwitchAccount(){
        return isDisplayStatus(switchAccount, "Switch Account Option");
    }

    public void validateCurrentSession(){
        node.info("Validating the current logged in user account status. (normal account or multi location account)");
        if(isDisplay(calendarPage.calendar, "calendar")) {
            clickSettings();
            if(!isSwitchAccount()){
                verifyLogout();
                accountType = "normal";
                passMessage("Account type is normal");
            }else{
                accountType = "multi Account";
                passMessage("Account type is multi Account");
            }
        }else{
            accountType = "NA";
            logInfo("Account is not logged in with any account");
        }
    }
}
