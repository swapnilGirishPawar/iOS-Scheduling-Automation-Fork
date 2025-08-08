package Pages.Settings;

import BaseClass.Config;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Utils.CommonUtils.*;

public class NotificationsPage extends CommonUtils {
    private final AppiumDriver driver;

    public NotificationsPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Notifications\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Notifications\"]")
    public WebElement notificationsPageTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Your notifications\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Your notifications\"]")
    public WebElement yourNotificationSection;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Staff\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Staff\"]")
    public WebElement staffSection;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='All']/preceding-sibling::XCUIElementTypeOther\n")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"All\"]")
    public WebElement   all;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Focus mode']/preceding-sibling::XCUIElementTypeOther\n")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Focus mode\"]")
    public WebElement focusMode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='None']/preceding-sibling::XCUIElementTypeOther\n")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"None\"]")
    public WebElement none;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\":r0:\"]")
    public WebElement allRadioButton;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\":r1:\"]")
    public WebElement focusModeRadioButton;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\":r2:\"]")
    public WebElement noneRadioButton;

    @iOSXCUITFindBy(accessibility = "Cancel")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Cancel\"]")
    public WebElement cancelButton;

    @iOSXCUITFindBy(accessibility = "Save")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Save\"]")
    public WebElement saveButton;

    @iOSXCUITFindBy(accessibility = "Back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/close")
    public WebElement backButton;

    @iOSXCUITFindBy(accessibility = "Retry")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Retry']")
    private WebElement retryForNetworkButton;

    public void clickOnBackButton() {
        if (backButton.isDisplayed()) {
            tap(backButton, "Back button");
            logTrace("Clicked on Back button");
        } else {
            logTrace("Back button is not displayed");
        }
    }

    public void clickOnSaveButton() {
        tap(saveButton, "Save button");
    }

    public void clickOnCancelButton() {
        tap(cancelButton, "Cancel button");
    }

    public void selectAll() {
        tap(all, "All");
    }

    public void selectFocusMode() {
        tap(focusMode, "Focus");
    }

    public void selectNone() {
        tap(none, "None");
    }

    public boolean verifyNotificationsPage() throws InterruptedException {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(notificationsPageTitle));
        if ((isDisplayStatus(notificationsPageTitle, "Notifications Page Title") && isDisplayStatus(yourNotificationSection, "Your Notifications Section")) && isDisplayStatus(staffSection, "Staff Section")) {
            passMessage("Notifications Page loaded successfully");
            return true;
        } else
            return false;
    }

    public boolean NotificationsPageNotLoading() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOf(yourNotificationSection));
        if (isNotDisplayStatus(yourNotificationSection, "Your Notifications Section")) {
            return true;
        } else
            return false;
    }

    public String getCurrentNotificationsValue() throws Throwable {
        String value = "";

        if (platform.equalsIgnoreCase("Android")) {
            Thread.sleep(4000);
            if (getAttribute(allRadioButton, "checked").equalsIgnoreCase("true") || getAttribute(allRadioButton, "focused").equalsIgnoreCase("true")) {
                value = "All";
            } else if (getAttribute(focusModeRadioButton, "checked").equalsIgnoreCase("true") || getAttribute(focusModeRadioButton, "focused").equalsIgnoreCase("true")) {
                value = "Focus Mode";
            } else if (getAttribute(noneRadioButton, "checked").equalsIgnoreCase("true") || getAttribute(noneRadioButton, "focused").equalsIgnoreCase("true")) {
                value = "None";
            } else {
                failMessage("Notifications value is not displayed");
                return null;
            }
        } else if (platform.equalsIgnoreCase("iOS")) {
            if (getAttribute(all, "value").equalsIgnoreCase("1")) {
                value = "All";
            } else if (getAttribute(focusMode, "value").equalsIgnoreCase("1")) {
                value = "Focus Mode";
            } else if (getAttribute(none, "value").equalsIgnoreCase("1")) {
                value = "None";
            } else {
                failMessage("Notifications value is not displayed");
                return null;
            }
        }
        return value;
    }
}

