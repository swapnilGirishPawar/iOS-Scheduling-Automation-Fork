package Pages.Calendar;

import BaseClass.Config;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.Random;

public class CalendarPreferencePage extends CommonUtils {
    public final AppiumDriver driver;
    public String platform;
    public boolean toggleStatus;
    public String eventDefaultDuration;
    public SummaryPage summaryPage;
    public SettingsPage settingsPage;
    public static String actualDuration;
    public static String defaultSlotFrequency;
    public static String actualSlotFrequency;
    String[] slotOptions;
    String randomSlot;



    public CalendarPreferencePage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch[@name=\"enable_off-hours_booking\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/enable_off-hours_booking")
    public WebElement enableOffHoursBooking;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch[@name=\"enable_double_booking\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/enable_double_booking")
    public WebElement enableDoubleBooking;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch[@name=\"show_income_stats\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/show_income_stats")
    private WebElement showIncomeStats;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch[@name=\"show_activity\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/show_activity")
    private WebElement showActivity;

    @iOSXCUITFindBy(accessibility = "save")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Save\"]")
    private WebElement save;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/back")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "week_starts_on")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/week_starts_on")
    private WebElement weekStartsOn;

    @iOSXCUITFindBy(accessibility = "monday")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Monday\"]")
    private WebElement monday;

    @iOSXCUITFindBy(accessibility = "tuesday")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Tuesday\"]")
    private WebElement tuesday;

    @iOSXCUITFindBy(accessibility = "wednesday")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Wednesday\"]")
    private WebElement wednesday;

    @iOSXCUITFindBy(accessibility = "thursday")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Thursday\"]")
    private WebElement thursday;

    @iOSXCUITFindBy(accessibility = "friday")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Friday\"]")
    private WebElement friday;

    @iOSXCUITFindBy(accessibility = "saturday")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Saturday\"]")
    private WebElement saturday;

    @iOSXCUITFindBy(accessibility = "sunday")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sunday\"]")
    private WebElement sunday;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"event_default_duration\" and @label=\"Event default duration\"]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Arrow icon\"])[2]")
    private WebElement eventDefaultDurationLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"slot_frequency\" and @label=\"Slot frequency\"]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Arrow icon\"])[3]")
    private WebElement slotFrequencyLabel;


    @iOSXCUITFindBy(accessibility = "5_minutes")
    @AndroidFindBy(accessibility = "//android.widget.TextView[@text=\"5 minutes\"]")
    private WebElement fiveMinutes;

    @iOSXCUITFindBy(accessibility = "15_minutes")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"15 minutes\"]")
    private WebElement fifteenMinutes;

    @iOSXCUITFindBy(accessibility = "30_minutes")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"30 minutes\"]")
    private WebElement thirtyMinutes;

    @iOSXCUITFindBy(accessibility = "60_minutes")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"60 minutes\"]")
    private WebElement sixtyMinutes;

    @iOSXCUITFindBy(accessibility = "custom")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Custom\"]")
    private WebElement custom;

    @iOSXCUITFindBy(accessibility = "cancel")
    private WebElement cancel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"event_default_duration\"][2]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Arrow icon\"])[2]/preceding-sibling::android.widget.TextView")
    private WebElement eventDefaultDurationValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"slot_frequency\"][2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Slot frequency']/following-sibling::android.view.View/child::android.widget.TextView\n")
    private WebElement appointmentDurationValue;

    public void clickOnBack() {
        tap(back, "Back");
    }

    private boolean isEnabled(WebElement element) {
        if (element.getAttribute("value").equals("1")) {
            toggleStatus = true;
        } else {
            toggleStatus = false;
        }
        return toggleStatus;
    }

    public void validateToggleStatus(WebElement element, String status) {
        if (status.equalsIgnoreCase("enable")) {
            if (isEnabled(element)) {
                CommonUtils.passMessage(process + " is enabled");
            } else {
                CommonUtils.failMessage(process + " is not enabled");
            }
        } else if (status.equalsIgnoreCase("disable")) {
            if (isEnabled(element)) {
                CommonUtils.failMessage(process + " is not disabled");
            } else {
                CommonUtils.passMessage(process + " is disabled");
            }
        }
    }

    public void clickEnableOffHoursBooking() {
        if (!isEnabled(enableOffHoursBooking)) {
            enableOffHoursBooking.click();
        }
    }

    public void clickEnableDoubleBooking() {
        if (!isEnabled(enableDoubleBooking)) {
            enableDoubleBooking.click();
        }
    }

    public void clickWeekStartsOn() {
        tap(weekStartsOn, "Week Starts On");
    }

    public void clickMonday() {
        tap(monday, "Monday");
    }

    public void clickTuesday() {
        tap(tuesday, "Tuesday");
    }

    public void clickWednesday() {
        tap(wednesday, "Wednesday");
    }

    public void clickThursday() {
        tap(thursday, "Thursday");
    }

    public void clickFriday() {
        tap(friday, "Friday");
    }

    public void clickSaturday() {
        tap(saturday, "Saturday");
    }

    public void clickSunday() {
        tap(sunday, "Sunday");
    }

    public void clickSaveButton() {
        tap(save, "Save");
    }

    public boolean isSaveButtonVisible() {
        try {
            return save.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickEventDefaultDuration() {
        tap(eventDefaultDurationLabel, "Event Default Duration");
    }

    public void clickAppointmentSlotFrequency() {
        tap(slotFrequencyLabel, "Slot Frequency");
    }

    public void clickOnFiveMinsDuration() {
        tap(fiveMinutes, "5 Minutes");
    }

    public void clickOnFifteenMinsDuration() {
        tap(fifteenMinutes, "15 Minutes");
    }

    public void clickOnThirtyMinsDuration() {
        tap(thirtyMinutes, "30 Minutes");
    }

    public void clickOnSixtyMinsDuration() {
        tap(sixtyMinutes, "60 Minutes");
    }

    public void clickOnCustomDuration() {
        tap(custom, "Custom Duration");
    }

    public void clickCancelButton() {
        tap(cancel, "Cancel");
    }

    public String getEventDefaultDurationValue() throws Throwable {
        if (platform.equalsIgnoreCase("iOS")) {
            eventDefaultDuration = getAttribute(eventDefaultDurationValue, "label");
        } else if (platform.equalsIgnoreCase("Android")) {
            eventDefaultDuration = getAttribute(eventDefaultDurationValue, "text");
        }
        logInfo("Event Default Duration: " + eventDefaultDuration);
        return eventDefaultDuration;
    }

    public String getAppointmentDurationValue() throws Throwable {
        if (platform.equalsIgnoreCase("iOS")) {
            defaultSlotFrequency = getAttribute(appointmentDurationValue, "label");
        } else if (platform.equalsIgnoreCase("Android")) {
            defaultSlotFrequency = getAttribute(appointmentDurationValue, "text");
        }
        logInfo("Appointment Duration: " + defaultSlotFrequency);
        return defaultSlotFrequency;
    }

    public void setEventDefaultDuration(String duration) {
        switch (duration) {
            case "5 minutes":
                clickOnFiveMinsDuration();
                break;
            case "15 minutes":
                clickOnFifteenMinsDuration();
                break;
            case "30 minutes":
                clickOnThirtyMinsDuration();
                break;
            case "60 minutes":
                clickOnSixtyMinsDuration();
                break;
            default:
                logError("Invalid duration: " + duration);
                throw new IllegalArgumentException("Invalid duration: " + duration);
        }
    }

    public void setAppointmentSlot() {
        slotOptions = new String[]{"15 minutes", "30 minutes", "5 minutes", "60 minutes"};
        randomSlot = slotOptions[new Random().nextInt(slotOptions.length)];
        switch (randomSlot) {
            case "5 minutes":
                clickOnFiveMinsDuration();
                break;
            case "15 minutes":
                clickOnFifteenMinsDuration();
                break;
            case "30 minutes":
                clickOnThirtyMinsDuration();
                break;
            case "60 minutes":
                clickOnSixtyMinsDuration();
                break;
            case "Custom":
                clickOnCustomDuration();
                break;
            default:
                logError("Invalid duration: " + randomSlot);
                throw new IllegalArgumentException("Invalid duration: " + randomSlot);
        }
    }

    public void validateSelectedEventDefaultDuration() throws Throwable {
        settingsPage = new SettingsPage(driver);
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        actualDuration = getEventDefaultDurationValue();
        logInfo("Actual Duration: " + actualDuration);
        Assert.assertEquals(actualDuration, "15 minutes", "Default duration validation failed: ");
        passMessage("Default duration is set to 15 minutes");
        clickOnBack();
    }

    public void validateSelectedAppointmentSlot() throws Throwable {
        settingsPage = new SettingsPage(driver);
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        actualSlotFrequency = getAppointmentDurationValue();
        logInfo("Actual Slot Frequency: " + actualSlotFrequency);
        Assert.assertEquals(actualSlotFrequency, randomSlot, "Default slot frequency validation failed: ");
        passMessage("Default slot frequency is set to " + actualSlotFrequency);
        clickOnBack();
    }
    public void showIncomeStats(String status) {
        if (platform.equalsIgnoreCase("iOS")) {
            if (status.equalsIgnoreCase("enable") && !isEnabled(showIncomeStats)) {
                tap(showIncomeStats, "enable button");
                clickSaveButton();
            } else if (status.equalsIgnoreCase("disable") && isEnabled(showIncomeStats)) {
                tap(showIncomeStats, "disable button");
                clickSaveButton();
            } else {
                clickOnBack();
            }
        } else {
            tap(showIncomeStats, status + " button");
            clickSaveButton();
            clickOnBack();
        }
    }
}
