package Pages.Contacts;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static Utils.CommonUtils.tap;

public class ContactsWorkingHoursPage {
    private final AppiumDriver driver;

    public ContactsWorkingHoursPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "")
    private WebElement backButton;

    @iOSXCUITFindBy(accessibility = "working_hours")
    @AndroidFindBy(accessibility = "")
    private WebElement workingHoursDropDown;

    @iOSXCUITFindBy(accessibility = "weekdays")
    @AndroidFindBy(accessibility = "")
    private WebElement workingHoursWeekDays;

    @iOSXCUITFindBy(accessibility = "custom")
    @AndroidFindBy(accessibility = "")
    private WebElement workingHoursCustom;

    @iOSXCUITFindBy(accessibility = "save")
    @AndroidFindBy(accessibility = "")
    private WebElement saveButton;

    @iOSXCUITFindBy(accessibility = "done")
    @AndroidFindBy(accessibility = "")
    private WebElement doneButton;

    @iOSXCUITFindBy(accessibility = "mon")
    @AndroidFindBy(accessibility = "")
    private WebElement mondayCheckBox;
    @iOSXCUITFindBy(accessibility = "tue")
    @AndroidFindBy(accessibility = "")
    private WebElement tuesdayCheckBox;

    @iOSXCUITFindBy(accessibility = "wed")
    @AndroidFindBy(accessibility = "")
    private WebElement wednesdayCheckBox;

    @iOSXCUITFindBy(accessibility = "thu")
    @AndroidFindBy(accessibility = "")
    private WebElement thursdayCheckBox;

    @iOSXCUITFindBy(accessibility = "fri")
    @AndroidFindBy(accessibility = "")
    private WebElement fridayCheckBox;

    @iOSXCUITFindBy(accessibility = "sat")
    @AndroidFindBy(accessibility = "")
    private WebElement saturdayCheckBox;


    @iOSXCUITFindBy(accessibility = "sun")
    @AndroidFindBy(accessibility = "")
    private WebElement sundayCheckBox;

    // this need to fix - this locator's first place(day) must be dynamic.
    @iOSXCUITFindBy(accessibility = "monday_start_0")
    @AndroidFindBy(accessibility = "")
    private WebElement startTime;

    // this need to fix - this locator's first place(day) must be dynamic.
    @iOSXCUITFindBy(accessibility = "monday_end_0")
    @AndroidFindBy(accessibility = "")
    private WebElement endTime;

    @iOSXCUITFindBy(accessibility = "apply_to_all")
    @AndroidFindBy(accessibility = "")
    private WebElement applyAll;

    public void clickBackButton() {
        tap(backButton, "Back");
    }

    public void clickWorkingHoursDropDown() {
        tap(workingHoursDropDown, "Working Hours Drop Down");
    }

    public void clickWorkingHoursWeekDays() {
        tap(workingHoursWeekDays, "Working Hours Week Days");
    }

    public void clickWorkingHoursCustom() {
        tap(workingHoursCustom, "Working Hours Custom");
    }

    public void clickSaveButton() {
        tap(saveButton, "Save");
    }

    public void clickDoneButton() {
        tap(doneButton, "Done");
    }

    public void clickMondayCheckBox() {
        tap(mondayCheckBox, "Monday");
    }

    public void clickTuesdayCheckBox() {
        tap(tuesdayCheckBox, "Tuesday");
    }

    public void clickWednesdayCheckBox() {
        tap(wednesdayCheckBox, "Wednesday");
    }

    public void clickThursdayCheckBox() {
        tap(thursdayCheckBox, "Thursday");
    }

    public void clickFridayCheckBox() {
        tap(fridayCheckBox, "Friday");
    }

    public void clickSaturdayCheckBox() {
        tap(saturdayCheckBox, "Saturday");
    }

    public void clickSundayCheckBox() {
        tap(sundayCheckBox, "Sunday");
    }

    public void clickStartTime() {
        tap(startTime, "Start Time");
    }

    public void clickEndTime() {
        tap(endTime, "End Time");
    }

    public void clickApplyAll() {
        tap(applyAll, "Apply All");
    }

}
