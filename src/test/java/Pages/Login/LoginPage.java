package Pages.Login;

import BaseClass.Config;
import Pages.Calendar.CalendarPage;
import Pages.Contacts.ContactsPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static Utils.AccountLoginHandler.getSwitchAccountLoginAndPassword;
import static Utils.CommonUtils.*;

public class LoginPage {
    public static String loggedInEmail;
    public String profileEmail;
    public ContactsPage contactsPage;
    public CalendarPage calendarPage;
    private final AppiumDriver driver;
    String platform;

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
        contactsPage = new ContactsPage(driver);
        calendarPage = new CalendarPage(driver);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Continue with email']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue with Email']")
    public WebElement continueWithEmail;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Email']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"email\"]")
    private WebElement email;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSecureTextField[@value='Password']")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/password\")")
    private WebElement password;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Log in']")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/submit\")")
    public WebElement login;

    @iOSXCUITFindBy(accessibility = "calendar_tab")
    @AndroidFindBy(accessibility = "Calendar")
    private WebElement calendar;

    @iOSXCUITFindBy(accessibility = "test")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Allow']")
    private WebElement allowNotification;

    @iOSXCUITFindBy(accessibility = "test")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Cancel']")
    private WebElement widgetCancel;

    @iOSXCUITFindBy(accessibility = "Not Now")
    @AndroidFindBy(accessibility = "Not Now")
    private WebElement notNowButton;

    @iOSXCUITFindBy(accessibility = "Forgot password?")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"forgot_password\"]")
    public WebElement forgotPassword;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "back")
    public WebElement backButton;

    public void tapBackButton() {
        tap(backButton, "Back Button");
    }

    public void clickForgotPassword() {
        tap(forgotPassword, "Forgot Password");
    }

    public void clickContinueWithEmail() {
        tap(continueWithEmail, "Continue with email");
    }

    public void enterEmail() throws Throwable {
        loggedInEmail = credential("username");
        input(email, loggedInEmail, "Email");
    }

    public void enter2FAEnabledAccountEmail() throws Throwable {
        loggedInEmail = credential("2fausername");
        input(email, loggedInEmail, "2FA Enabled account Email");
    }

    public void enterPassword() throws Throwable {
        input(password, credential("password"), "Password");
    }
    public void enterUpdatedPassword() throws Throwable {
        input(password, credential("newPassword"), "Password");
    }

    public void clickLoginButton() {
        tap(login, "Log in");
    }

    public void clickNotNowButton() {
        tapIfPresent(notNowButton, "Not Now");
    }

    public void validateUser() {
        if (loggedInEmail.equals(contactsPage.getLoggedInEmail())) {
            passMessage("User is logged in successfully with " + accountType);
        } else {
            logError("User is not logged in");
        }
        calendarPage.tapOnCalendar();
    }

    public void landedToCalendar() throws Throwable {
        if (platform.equalsIgnoreCase("iOS")) {
            tapIfPresent(notNowButton, "Not Now");
        } else {
            handleWidgetPopup();
            checkUserLandedToCalendar();
        }
    }

    public void handleWidgetPopup() {
        boolean notificationPopup = isDisplayStatus(allowNotification, "Allow Notification");
        if (notificationPopup) {
            tap(allowNotification, "Allow Notification");
        } else {
            logInfo("Notification popup is not displayed!!");
        }
        boolean widgetPopup = isDisplayStatus(widgetCancel, "Not Now");
        if (widgetPopup) {
            tap(widgetCancel, "Not Now");
        } else {
            logInfo("Widget popup is not displayed!!");
        }
    }

    public void checkUserLandedToCalendar() {
        boolean calendarPage = isDisplayStatus(calendar, "Calendar");
        if (calendarPage) {
            logInfo("User landed to Calendar page");
        } else {
            logError("User not landed to Calendar page");
        }
    }

    public void loginWithSwitchAccount() throws Throwable {
        clickContinueWithEmail();
        CommonUtils.loggedInEmail = loggedInEmail = getSwitchAccountLoginAndPassword()[0];
        node.info("Logged in Primary account = "+loggedInEmail);
        logInfo("Logged in Primary account = "+loggedInEmail);
        input(email, loggedInEmail, "Email");
        input(password, getSwitchAccountLoginAndPassword()[1], "Password");
        clickLoginButton();
        passMessage("Logged in with Switch Account");
        validateUser();
    }
}
