package Pages.Contacts;

import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Calendar.HamburgerMenuPage;
import Pages.Calendar.SelectDateAndTimePage;
import Pages.Calendar.SelectServicePage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class ContactsTimeOffPage extends CommonUtils {
    private final AppiumDriver driver;
    public CalendarPage calendarPage;
    public SettingsPage settingsPage;
    public ContactSummaryPage contactSummaryPage;
    public ContactOverviewPage contactOverviewPage;
    public HamburgerMenuPage hamburgerMenuPage;
    public SelectDateAndTimePage selectDateAndTimePage;
    public SelectServicePage selectServicePage;
    public String platform;
    public boolean newTimeOff;
    public String timeOffTitle;
    public String timeOffType;
    public String ValueOfCheckBox;
    public String serviceName = "15 Minutes Meeting";
    public String calendarName;
    public boolean isSingleStaffAccount;

    public ContactsTimeOffPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
        calendarPage = new CalendarPage(driver);
        settingsPage = new SettingsPage(driver);
        contactSummaryPage = new ContactSummaryPage(driver);
        contactOverviewPage = new ContactOverviewPage(driver);
        hamburgerMenuPage = new HamburgerMenuPage(driver);
        selectDateAndTimePage = new SelectDateAndTimePage(driver);
        selectServicePage = new SelectServicePage(driver);
    }

    @iOSXCUITFindBy(accessibility = "Time off")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement timeOffPageTitle;

    @iOSXCUITFindBy(accessibility = "add_new")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement addNewTimeOffButton;
    @iOSXCUITFindBy(accessibility = "add_new")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement addNewTimeOffButtonIfTimeOffPresent;

    @iOSXCUITFindBy(accessibility = "Title")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement inputTimeOffTitle;

    @iOSXCUITFindBy(accessibility = "create")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement timeOffCreateButton;

    @iOSXCUITFindBy(accessibility = "all_day")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement allDayCheckBox;

    @iOSXCUITFindBy(accessibility = "customers_tab")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement timeOffPageTitle2;
    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement backButton;

    //timeOff Overview Page
    @iOSXCUITFindBy(accessibility = "More")
    @AndroidFindBy(accessibility = "test")
    private WebElement threeDotsEventButton;

    @iOSXCUITFindBy(accessibility = "Delete")
    @AndroidFindBy(accessibility = "test")
    private WebElement PopupDeleteButton;

    @iOSXCUITFindBy(accessibility = "Yes, delete")
    @AndroidFindBy(accessibility = "test")
    private WebElement deleteConfirm;


    public void navigateToTimeOffFromCalendarPage() throws Throwable {
        settingsPage.clickSettings();
        settingsPage.clickYourTeam();
        contactSummaryPage.selectStaff();
        contactOverviewPage.ClickTimeOff();
        validateTimeOffPage();
    }

    public void validateTimeOffPage() throws Throwable {
        isDisplayStatus(timeOffPageTitle, "Time Off");
        if (isDisplayStatus(addNewTimeOffButton, "Add New button")) {
            newTimeOff = true;
        } else newTimeOff = false;
    }

    public void createTimeOff() throws Throwable {
        createSimpleTimeOff();
    }

    public void createSimpleTimeOff() throws Throwable {
        if (newTimeOff) {
            tap(addNewTimeOffButton, "Add New Time Off Button");
        } else {
            tap(addNewTimeOffButtonIfTimeOffPresent, "Add New Time Off Button");
        }
        timeOffTitle = inputTimeOffName(randomTitle());
        timeOffType = checkTimeOffType();
        ValueOfCheckBox = getValue(allDayCheckBox, "checkBox");
        tap(timeOffCreateButton, "Time Off Create Button");
        logTrace("Time Off Created with title: " + timeOffTitle);
    }

    private String inputTimeOffName(String name) throws Throwable {
        return input(inputTimeOffTitle, name, "TimeOff Title");
    }

    public String checkTimeOffType() throws Throwable {
        ValueOfCheckBox = getValue(allDayCheckBox, "checkBox");
        return !ValueOfCheckBox.equals("0") ? "FullDay" : "Durational";
    }

    public void validateTimeOffAfterCreation() throws Throwable {
        validateTimeOFfOnTimeOffPage();
        validateTimeOFfOnAgendaView();
        if (timeOffType.equalsIgnoreCase("FullDay")) {
            validateServiceCreationOnFullDayTimeOff("create");
            navigateToAgendaView();
        }
        validateTimeOffOn3DayCalendar();
//        validateTimeOffOnDayView();
    }

    public void validateTimeOFfOnTimeOffPage() throws Throwable {
        By timeOff = By.xpath("//XCUIElementTypeStaticText[@name=\"" + timeOffTitle.replace(" ", "_").toLowerCase() + "\"]");
        WebElement timeOffElement = driver.findElement(timeOff);
        if (isDisplayStatus(timeOffElement, timeOffTitle)) {
            node.info("Time Off Title: " + timeOffTitle);
        }
    }

    public void validateTimeOFfOnAgendaView() throws Throwable {
        navigateToCalendarPageFromTimeOff();
        navigateToAgendaView();
        By timeOff = By.xpath("//XCUIElementTypeStaticText[@name=\"" + timeOffTitle + "\"]");
        WebElement timeOffElement = driver.findElement(timeOff);
        if (!isDisplayStatus(timeOffElement, timeOffTitle)) {
            scrollUp(driver);
            isDisplayStatus(timeOffElement, timeOffTitle);
        }
    }

    public void navigateToCalendarPageFromTimeOff() throws Throwable {
        tap(backButton, "time off back button");
        contactOverviewPage.tapOnContactBackButton();
        contactOverviewPage.tapOnContactBackButton();
        calendarPage.tapOnCalendar();
    }

    public void navigateToAgendaView() throws Throwable {
        hamburgerMenuPage.openHamburgerMenu();
        hamburgerMenuPage.clickAgenda();
        calendarPage.tapOnCalendar();
    }

    public void validateTimeOffOn3DayCalendar() throws Throwable {
        hamburgerMenuPage.openHamburgerMenu();
        hamburgerMenuPage.clickThreeDay();
        calendarPage.tapOnCalendar();
        timeOffNodeValidator();
    }

    public void validateTimeOffOnDayView() throws Throwable {
        hamburgerMenuPage.openHamburgerMenu();
        hamburgerMenuPage.clickDay();
        calendarPage.tapOnCalendar();
        timeOffNodeValidator();
    }

    public void timeOffNodeValidator() {
        String title = timeOffType.equalsIgnoreCase("FullDay") ? timeOffTitle + "  All day " : timeOffTitle; // update this for durational time off.
        By timeOff = By.xpath("//XCUIElementTypeStaticText[@name=\"" + title + "\"]");
        WebElement timeOffElement = driver.findElement(timeOff);
        if (timeOffElement.isDisplayed()) {
            logTrace("time Off Displayed on Calendar");
            node.log(Status.PASS, "[ " + timeOffTitle + " ] is present", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(Hooks.getDriver()), "Passed image").build());
        } else {
            node.log(Status.FAIL, "Unable to locate the element [ " + timeOffTitle + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(Hooks.getDriver()), "Failed image").build());
        }
    }

    public void validateServiceCreationOnFullDayTimeOff(String flow) throws Throwable {
        serviceCreationFLowForFullDayTimeOffDay(flow);
    }

    // Service Creation functions
    public void serviceCreationFLowForFullDayTimeOffDay(String flow) throws Throwable {
        driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
        switch (flow) {
            case "create":
                node.info("Service Creation after time Off Create");
                break;
            case "edit":
                node.info("Service Creation after time Off Edit");
                break;
            case "delete":
                node.info("Service Creation after time Off delete");
                break;
            default:
                node.fail("Wrong flow type mentioned - " + flow);
                break;
        }
        Thread.sleep(3500);
        Boolean check = isVisible(calendarPage.globalPlusButton);
        if (check) {
            tap(calendarPage.globalPlusButton, "Global Plus Button");
        } else {
            failMessage("Global Plus Button not visible");
        }
        calendarPage.clickOnService();
        Thread.sleep(2000);
        WebElement firstService = driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + serviceName + "']"));
        serviceName = firstService.getText();
        tap(firstService, "service");
        try {
            contactSummaryPage.selectStaff();
        } catch (Exception e) {
            isSingleStaffAccount = true;
            node.info("Single staff account");
        }
        //tap on today's date
        String today = getTodayDate();
        today = today.startsWith("0") ? today.substring(1) : today;
        Thread.sleep(2000);
        By TodayDate = By.xpath("//XCUIElementTypeStaticText[@name=\"Select date and time\"]/..//../following-sibling::XCUIElementTypeOther/child::XCUIElementTypeOther/child::XCUIElementTypeOther/child::XCUIElementTypeOther/child::XCUIElementTypeOther[2]/child::XCUIElementTypeOther/child::XCUIElementTypeOther[2]/child::XCUIElementTypeOther[2]/child::XCUIElementTypeButton[@name='" + today + "']");
        WebElement TodayDateElement = driver.findElement(TodayDate);
        tap(TodayDateElement, "today date");

        if (timeOffType.equalsIgnoreCase("FullDay") && flow.equalsIgnoreCase("create")) {
            Thread.sleep(1000);
            timeSlotValidation(flow);
        } else if (timeOffType.equalsIgnoreCase("FullDay") && flow.equalsIgnoreCase("delete")) {
            Thread.sleep(1000);
            timeSlotValidation(flow);
        } else {
            Thread.sleep(1000);
            timeSlotValidation(flow);
        }

    }

    public String getTodayDate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd");
        Date currentDate = new Date();
        return dateFormat.format(currentDate);
    }

    public void timeSlotValidation(String flow) throws Throwable {
        switch (flow) {
            case "create":
                Thread.sleep(1000);
                if (isVisible(selectDateAndTimePage.noSlotsAvailable) && isVisible(selectDateAndTimePage.findOpeningButton)) {
                    node.pass("For full day time off - not allowing to create a service.");
                } else {
                    node.fail("For full day time off - allowing to create a service.");
                }
                contactOverviewPage.tapOnContactBackButton();
                if (!isSingleStaffAccount) {
                    contactOverviewPage.tapOnContactBackButton();
                }
                selectServicePage.clickClose();
                node.info("back to calendar page.");
                break;
            case "edit":
//                Thread.sleep(1000);
//                // validation of time slots
//                if (!isVisible("datetime.noSlotsAvailableText")) {
//                    node.pass("Allowing to create service after editing time off");
//                } else {
//                    node.fail("slot page still showing no slots available after editing full day time off to durational");
//                }
//                tapOnElement("common.backButton2", "back to select service page");
//                tapOnElement("Booking.backEdit", "booking close button ");
//                node.info("back to calendar page.");
                break;
            case "delete":
                Thread.sleep(1000);
                if (!isVisible(selectDateAndTimePage.noSlotsAvailable)) {
                    node.pass("Allowing to create service after deleting time off");
                } else {
                    node.fail("slot page still showing no slots available after deleting timeoff");
                }
                node.pass("Allowing to create service after deleting full day time off");

                tap(backButton, "back to select calendar page");
                tap(backButton, "back to select service page");
                selectServicePage.clickClose();
                node.info("back to calendar page.");
                break;
        }
    }


    public void checkIfOffHoursDisabled() throws Throwable {
        tapOnElement("BottomNavBar.settings", "bottom nav bar settings");
        tapOnElement("settings.calendarPreferences", "Calendar Preferences tab");
        // Automation Blocker - https://anywhereworks.atlassian.net/browse/AWM-10984
        /* Logic
        if toggle is ON
        make it off
        go back to settings page. tapOnElement("common.backButton1", "back button on calendar pref page.");
        go back to calendar page. tapOnElement("BottomNavBar.calendar", "back to calendar page");
        else
        ignore and go back to settings page. tapOnElement("common.backButton1", "back button on calendar pref page.");
         go back to calendar page. tapOnElement("BottomNavBar.calendar", "back to calendar page");
        tapOnElement("common.backButton1", "back button on calendar pref page.");
        tapOnElement("BottomNavBar.calendar", "back to calendar page");
         */
    }

    public void deleteTimeOff() throws Throwable {
        navigateToAgendaView();
        By timeOff = By.xpath("//XCUIElementTypeStaticText[@name=\"" + timeOffTitle + "\"]");
        WebElement timeOffElement = driver.findElement(timeOff);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(timeOffElement));
        try {
            tap(timeOffElement, "timeOff");
            tap(threeDotsEventButton, "Three dot menu");
            tap(PopupDeleteButton, "Delete popup");
            tap(deleteConfirm, "Delete Confirm");
            Thread.sleep(2000);
        } catch (Exception e) {
            node.fail("Issue in time off delete flow");
            e.printStackTrace();
        }
    }

    public void validateTimeOFfDeleted() {
        try {
            if (driver.getPageSource().contains(timeOffTitle)) {
                node.log(Status.FAIL, "located the element [ " + timeOffTitle + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
            }
        } catch (Exception e) {
            node.info(timeOffTitle + " Time Off Deleted successfully");
            node.log(Status.PASS, "Unable to locate the time Off [ " + timeOffTitle + " ] " + "On the page, it is deleted", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Passed image").build());
        }
    }


//    public void validateTimeOffAfterEdit() throws Throwable {
//        validateTimeOFfOnTimeOffPage();
//        validateTimeOFfOnAgendaView();
//        if (timeOffType.equalsIgnoreCase("Durational")) {
//            validateServiceCreationOnFullDayTimeOff("edit");
//        }
//    }

    public void validateTimeOffAfterDeletion() throws Throwable {
        validateTimeOFfDeletedOnAgendaView();
        validateServiceCreationOnFullDayTimeOff("delete");
        validateTimeOffDeletedOn3DayCalendar();
        validateTimeOffDeletedOnDayView();
    }


    // composed methods specific to timeOff flows:-


    public void validateTimeOFfDeletedOnAgendaView() throws Throwable {
        scrollUp(driver);
        validateTimeOFfDeleted();
    }

    public void validateTimeOffDeletedOn3DayCalendar() throws Throwable {
        hamburgerMenuPage.openHamburgerMenu();
        hamburgerMenuPage.clickThreeDay();
        calendarPage.tapOnCalendar();
        validateTimeOFfDeleted();
    }

    public void validateTimeOffDeletedOnDayView() throws Throwable {
        hamburgerMenuPage.openHamburgerMenu();
        hamburgerMenuPage.clickDay();
        calendarPage.tapOnCalendar();
        validateTimeOFfDeleted();
        navigateToAgendaView();
    }

//    public void validateTimeOFfDeletedOnTimeOffPage() throws Throwable {
//        Thread.sleep(2000);
//        if (driver.getPageSource().contains(timeOffTitle) && isDisplaying(SpecialLocator.timeOffName(driver, timeOffTitle), timeOffTitle)) {
//            node.info("Time Off Not deleted on time off page");
//            node.log(Status.FAIL, "Located Time Off [ " + timeOffTitle + " ] After Deletion.", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
//        } else {
//            node.info("Time Off Deleted successfully on time off page");
//            node.log(Status.PASS, "Time Off [ " + timeOffTitle + " ] deleted successfully.", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Passed image").build());
//        }
//        validateTimeOFfDeleted();
//    }


//    public void editTimeOff() throws Throwable {
//        try {
//            clickIt(SpecialLocator.timeOffName(driver, timeOffTitle), timeOffTitle);
//            ClickOnAllDayCheckBox();
//            changeTheEndDate();
//            tapOnElement("Customers.create", "Time Off Save Button");
//            timeOffType = "Durational";
//        } catch (Exception e) {
//            node.fail("Issue in time off edit flow");
//            e.printStackTrace();
//        }
//    }


//
//    public void ClickOnAllDayCheckBox() throws Throwable {
//        tapOnElement("addTimeOff.AllDayCheckBox", "All Day checkbox");
//        ValueOfCheckBox = getValue("addTimeOff.AllDayCheckBox", "checkBox", "value\n");
//        if (ValueOfCheckBox.equals("0")) {
//            timeOffType = checkTimeOffType();
//            isDisplaying("EditTimeOff.startDateTime", "Start Time");
//            isDisplaying("EditTimeOff.endDateTime", "End Time");
//            node.log(Status.PASS, "Start date and End date component rendered properly", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Passed image").build());
//        }
//    }


    public void changeTheStartDate() throws Throwable {
        tapOnElement("EditTimeOff.startDate", "Start Date");
    }

//    public void changeTheEndDate() throws Throwable {
//        tapOnElement("EditTimeOff.endDateTime", "End Date");
//        currentEndTime = getTextOfElement("EditTimeOff.endDateTime");
//        newEndTime = (Integer.parseInt(currentEndTime.split(":")[0])) - 2;
//        currentEndTime = String.valueOf(newEndTime);
//        driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"End date\"]/following::XCUIElementTypePickerWheel[1]")).sendKeys(currentEndTime);
//        node.info("End time set to " + currentEndTime);
//        Thread.sleep(2000);
//
//    }

    public void editDate() throws Throwable {
        tapOnElement("Booking.date", "Date");
        type("Booking.editDate", addDate(), "date+1");
        tapOnElement("Booking.date", "Date");
    }

    public void selectMyTeam() throws Throwable {
        tapOnElement("settings.myTeam", "Settings -> my team selected");
    }


    //    public void selectTimeOff() throws Throwable {
//        Thread.sleep(2000);
//        isDisplayStatus("staffProfile.timeOff", "TimeOff option");
//        tapOnElement("staffProfile.timeOff", "Time Off option on staff profile page");
//    }
    public void navigateThroughCalendarAndCustomer() throws InterruptedException {
        settingsPage.clickSettings();
        Thread.sleep(2000);
        calendarPage.tapOnCalendar();
        calendarPage.tapOnCalendar();
    }

}


