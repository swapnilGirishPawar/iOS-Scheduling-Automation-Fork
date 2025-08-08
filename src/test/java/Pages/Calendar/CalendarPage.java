package Pages.Calendar;

import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Contacts.ContactSummaryPage;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import com.github.javafaker.App;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collections;
import java.util.NoSuchElementException;

import static Utils.CommonUtils.*;

public class CalendarPage {
    private AppiumDriver driver;
    public OverviewPage overviewPage;
    public SelectServicePage selectServicePage;
    public SummaryPage summaryPage;
    public ContactSummaryPage contactSummaryPage;
    public HamburgerMenuPage hamburgerMenuPage;
    public SelectGuestPage selectGuestPage;
    public boolean isPremiumAccount;
    String platform;

    public CalendarPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
        overviewPage = new OverviewPage(Hooks.getDriver());
        selectServicePage = new SelectServicePage(Hooks.getDriver());
        summaryPage = new SummaryPage(Hooks.getDriver());
        contactSummaryPage = new ContactSummaryPage(Hooks.getDriver());
        hamburgerMenuPage = new HamburgerMenuPage(Hooks.getDriver());
        selectGuestPage = new SelectGuestPage(Hooks.getDriver());
    }

    @iOSXCUITFindBy(accessibility = "calendar_tab")
    @AndroidFindBy(accessibility = "Calendar")
    public WebElement calendar;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"get_pro\"]")
    @AndroidFindBy(accessibility = "get_pro")
    public WebElement getProFloatingButton;

    @iOSXCUITFindBy(accessibility = "global_plus_button")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/fab\")")
    public WebElement globalPlusButton;

    @iOSXCUITFindBy(accessibility = "service")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Service\"]")
    private WebElement globalPlusServiceButton;

    @iOSXCUITFindBy(accessibility = "class")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Class\"]")
    private WebElement globalPlusClassButton;

    @iOSXCUITFindBy(accessibility = "event")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Event\"]")
    private WebElement globalPlusEventButton;

    @iOSXCUITFindBy(accessibility = "specific_slots")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/specific_slots") // TODO review
    private WebElement globalPlusSpecificSlotsButton;

    @iOSXCUITFindBy(accessibility = "close")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/touch_outside")
    private WebElement globalPlusCloseButton;


    @iOSXCUITFindBy(accessibility = "quick_payment")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Quick Payment\"]")
    private WebElement globalPlusQuickPaymentButton;
    @iOSXCUITFindBy(accessibility = "Connect")
    @AndroidFindBy(xpath = "test") // todo : Android Build is not available
    public WebElement globalPlusQuickPaymentConnectButton;

    @iOSXCUITFindBy(accessibility = "customer")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Customer\"]")
    private WebElement globalPlusCustomerButton;

    @iOSXCUITFindBy(accessibility = "team_member")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Team member\"]")
    private WebElement globalPlusAddTeamMemberButton;

    @iOSXCUITFindBy(accessibility = "share_booking_page")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Share Booking Page\"]")
    private WebElement globalPlusShareBookingPageButton;

    @iOSXCUITFindBy(accessibility = "M")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_staff")
    private WebElement monday;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"T\"])[1]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_staff")
    private WebElement tuesday;

    @iOSXCUITFindBy(accessibility = "W")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_staff")
    private WebElement wednesday;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"T\"])[2]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_staff")
    private WebElement thursday;

    @iOSXCUITFindBy(accessibility = "F")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_staff")
    private WebElement friday;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"S\"])[1]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_staff")
    private WebElement saturday;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"S\"])[2]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_staff")
    private WebElement sunday;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"calendar_picker\"]/child::XCUIElementTypeOther[1]/child::XCUIElementTypeStaticText[@name=\"M\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_staff")
    private WebElement weekStartOn;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/event_description\")")
    private WebElement appointmentNameOnCalendar;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/event_label\")")
    private WebElement agendaViewLabel;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/event_label\")")
    private WebElement dayNThreeDayLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Add manually\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/add_manually")
    public WebElement addManuallyButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Import from contacts\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/import_contacts")
    public WebElement importFromContactsButton;


    @iOSXCUITFindBy(accessibility = "Money")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/incomeStatsIcon")
    public WebElement income;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"Money\"]/following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/incomeStatsIcon")
    public WebElement incomeCost;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"xmark\"]/preceding-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/tvProviderName")
    public WebElement incomeStatsName;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"xmark\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/touch_outside")
    public WebElement closeIncomeStats;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"plus grey 2020\"])[2]")
    @AndroidFindBy(id = "plus grey 2020")
    public WebElement smallPlusButton;

    @iOSXCUITFindBy(accessibility = "screen_title")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Share Booking Page\"]")
    public WebElement shareBookingPageTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"share_link\" and @label=\"Copy link\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Copy link\"]")
    public WebElement copyLinkButton;


    public void clickOnCopyLinkButton() {
        tap(copyLinkButton, "Copy link Button");
    }

    public void nativeBackButton() {
        driver.navigate().back();
    }

    public void tapOnCalendar() {
        tap(calendar, "Calendar");
    }

    public String getAppointmentName() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(appointmentNameOnCalendar));
        return appointmentNameOnCalendar.getText();
    }

    public void tapOnSmallPlusButton() {
        tap(smallPlusButton, "Small Plus Button");
    }

    public void tapOnGlobalPlusService() {
        tapOnGlobalPlusButton();
        tap(globalPlusServiceButton, "Global Plus Service");
    }

    public void tapOnGlobalPlusClass() {
        tapOnGlobalPlusButton();
        tap(globalPlusClassButton, "Global Plus Class");
    }

    public void tapOnGlobalPlusEvent() {
        tapOnGlobalPlusButton();
        tap(globalPlusEventButton, "Global Plus Event");
    }


    public void tapOnService() {
        tap(globalPlusServiceButton, "Service");
    }

    public void tapOnClass() {
        tap(globalPlusClassButton, "Class");
    }

    public void tapOnGlobalPlusAddCustomer() {
        tap(globalPlusCustomerButton, "Global Plus Add Customer");
    }

    public void tapOnImportFromContacts() {
        tap(importFromContactsButton, "Import From Contacts");
    }

    public void tapOnGlobalPlusAddTeamMember() {
        tap(globalPlusAddTeamMemberButton, "Global Plus Add Team Member");
    }

    public void tapOnGlobalPlusShareBookingPage() {
        tap(globalPlusShareBookingPageButton, "Global Plus Share Booking Page");
    }

    public void tapOnGlobalPlusClose() {
        tap(globalPlusCloseButton, "Global Plus Close");
    }


    public void clickOnClass() {
        tap(globalPlusClassButton, "Calendar slot");
    }

    public void clickOnEvent() {
        tap(globalPlusEventButton, "Event");
    }


    public void selectSlotInCalendar(String process) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap;

        // Get screen width and height
        Dimension screenSize = driver.manage().window().getSize();
        int screenWidth = screenSize.getWidth();
        int screenHeight = screenSize.getHeight();

        // Define percentage-based coordinates
        int x;
        int y;
        if (platform.equalsIgnoreCase("iOS")) {
            x = (int) (0.18 * screenWidth);
            y = (int) (0.50 * screenHeight);
        } else {
            x = (int) (0.18 * screenWidth);
            if (process.equalsIgnoreCase("create")) {
                y = (int) (0.43 * screenHeight);
            } else {
                y = (int) (0.55 * screenHeight);
            }
        }

        tap = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));
    }

    public void clickOnAppointment(String appointmentName) throws InterruptedException {
        AppiumDriver driver = Hooks.getDriver();
        //tap(calendar, "Calendar");
        if (platform.equalsIgnoreCase("iOS")) {
            openIosAppointmentOverview(appointmentName);
        } else {
            openAndroidAppointmentOverview(appointmentName);
        }

    }

    public void clickOnAppointmentFrom3Day(String process) throws InterruptedException {
        if (process.equalsIgnoreCase("create")) {
            Thread.sleep(2000);
            selectSlotInCalendar(process);
        } else {
            hamburgerMenuPage = new HamburgerMenuPage(driver);
            hamburgerMenuPage.clickHamburgerMenuButton();
            String staffName = summaryPageDetail.get("Calendar Name");
            hamburgerMenuPage.switchToAndroidStaffCalendar(staffName);
            Thread.sleep(2000);
            selectSlotInCalendar(process);
        }
    }

    public void openIosAppointmentOverview(String appointmentName) {
        try {
            //I tried many ways to remove this sleep but it is not working. If you have any solution please make sure, it will work in all three calendar views.
            Thread.sleep(5000);
            WebElement appointmentLocator = driver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + appointmentName + "')]"));
            // Scroll to the element (if necessary) before tapping
            tap(appointmentLocator, "Appointment: " + appointmentName);
            passMessage("[Appointment: " + appointmentName + "] is created successfully");

        } catch (TimeoutException e) {
            logError("❌ Appointment [" + appointmentName + "] is not visible.");
            failMessage("❌ Appointment [" + appointmentName + "] is not visible.");
            Assert.fail("Test failed: Appointment [" + appointmentName + "] is not visible.", e);
        } catch (NoSuchElementException e) {
            logError("❌ Appointment [" + appointmentName + "] not found.");
            failMessage("❌ Appointment [" + appointmentName + "] not found.");
            Assert.fail("Test failed: Appointment [" + appointmentName + "] not found.", e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void openAndroidAppointmentOverview(String appointmentName) {
        try {
            By appointmentLocator = AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*:id/event_layout\")");

            // Wait until the element is visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement appointmentElement = wait.until(ExpectedConditions.visibilityOfElementLocated(appointmentLocator));

            // Scroll to the element (if necessary) before tapping
            tap(appointmentElement, "Appointment: " + appointmentName);
            passMessage("[Appointment: " + appointmentName + "] is created successfully");

        } catch (TimeoutException e) {
            logError("❌ Appointment [" + appointmentName + "] is not visible.");
            failMessage("❌ Appointment [" + appointmentName + "] is not visible.");
            Assert.fail("Test failed: Appointment [" + appointmentName + "] is not visible.", e);
        } catch (NoSuchElementException e) {
            logError("❌ Appointment [" + appointmentName + "] not found.");
            failMessage("❌ Appointment [" + appointmentName + "] not found.");
            Assert.fail("Test failed: Appointment [" + appointmentName + "] not found.", e);
        }

    }

    public void verifyVideoIcon(String appointmentName) {
        By videoIcon = By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + appointmentName + "')]/following-sibling::XCUIElementTypeImage[@name='video_meet_inactive' or @name='video_meet_active']");
        if (checkDisplayed(videoIcon, "Video Icon")) {
            passMessage("Video Icon is displayed for the appointment [" + appointmentName + "]");
        } else {
            failMessage("Video Icon is not displayed for the appointment [" + appointmentName + "]");
        }
    }

    public boolean verifyLabel(String appointmentName, String label, String view, String service) {
        By labelText = null;
        if (platform.equalsIgnoreCase("iOS")) {
            switch (view) {
                case "Agenda":
                    String apptName = appointmentName + " " + service;
                    labelText = By.xpath("//XCUIElementTypeStaticText[contains(@label, '" + apptName + "')]/../../following-sibling::XCUIElementTypeOther/child::XCUIElementTypeStaticText[contains(@label, '" + label + "')]");
                    break;
                case "Day", "Three Day":
                    labelText = By.xpath("//XCUIElementTypeStaticText[contains(@label, '" + appointmentName + "')]/../../preceding-sibling::XCUIElementTypeOther/child::XCUIElementTypeOther/child::XCUIElementTypeStaticText[contains(@label, '" + label + "')]");
                    break;
            }
            if (checkDisplayed(labelText, "Label")) {
                passMessage("Label [" + label + "] is displayed for the appointment [" + appointmentName + "]");
                return true;
            } else {
                failMessage("Label [" + label + "] is not displayed for the appointment [" + appointmentName + "]");
                return false;
            }
        }
        if (platform.equalsIgnoreCase("Android")) {
            switch (view) {
                case "Agenda":
                    if (agendaViewLabel.isDisplayed()) {
                        passMessage("Label [" + label + "] is displayed for the appointment [" + appointmentName + "]");
                        return true;
                    } else {
                        failMessage("Label [" + label + "] is not displayed for the appointment [" + appointmentName + "]");
                        return false;
                    }
                case "Day", "Three Day":
                    node.info("Checking label in Day and Three Day view is not available");
                    break;
            }
        }
        return false;
    }

    public void verifyLabelInAllThreeViews(String customerName, String serviceName) {
        tap(calendar, "Calendar");
        hamburgerMenuPage.clickHamburgerMenuButton();
        hamburgerMenuPage.clickAgenda();
        verifyLabel(customerName, summaryPageDetail.get("Label"), "Agenda", serviceName);
        if (Integer.parseInt(summaryPageDetail.get("Duration").replaceAll("[^0-9]", "")) <= 8) {
            node.info("ℹ\uFE0F Skipping the label validations for the Day and Three Day view as the appointment duration is less than or equal to 8 minutes.");
        } else {
            hamburgerMenuPage.clickHamburgerMenuButton();
            hamburgerMenuPage.clickDay();
            verifyLabel(customerName, summaryPageDetail.get("Label"), "Day", serviceName);
            hamburgerMenuPage.clickHamburgerMenuButton();
            hamburgerMenuPage.clickThreeDay();
            verifyLabel(customerName, summaryPageDetail.get("Label"), "Three Day", serviceName);
            hamburgerMenuPage.clickHamburgerMenuButton();
            hamburgerMenuPage.clickAgenda();
        }
    }


    public void clickOnService() {
        tap(globalPlusServiceButton, "Service");
    }

    public void validateAppointmentDeleted(String appointmentName) {
        AppiumDriver driver = Hooks.getDriver();
        tap(calendar, "Calendar");
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
            if (platform.equalsIgnoreCase("iOS")) {
                chkAppointmentDeletediOS(appointmentName);
            } else {
                chkAppointmentDeletedAndroid(appointmentName);
            }
            failMessage("[Appointment : " + appointmentName + "] is not deleted");
        } catch (Exception e) {
            passMessage("[Appointment : " + appointmentName + "] is deleted successfully");
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        }
    }

    public void chkAppointmentDeletediOS(String appointmentName) {
        driver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + appointmentName + "')]")).isDisplayed();
    }

    public void chkAppointmentDeletedAndroid(String appointmentName) {
        driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + appointmentName + "')]")).isDisplayed();
    }

    public void tapOnGlobalPlusButton() {
        tap(globalPlusButton, "Global Plus");
    }

    public void validateBottomSheetOpened() {
        isDisplayStatus(globalPlusServiceButton, "Global Plus Service Button");
        isDisplayStatus(globalPlusClassButton, "Global Plus  Class Button");
        isDisplayStatus(globalPlusEventButton, "Global Plus Event Button");
        isDisplayStatus(globalPlusAddTeamMemberButton, "Global Plus Add Team Member Button");
        isDisplayStatus(globalPlusCustomerButton, "Global Plus Customer Button");
        isDisplayStatus(globalPlusQuickPaymentButton, "Global Plus Quick Payement Button");
        isDisplayStatus(globalPlusShareBookingPageButton, "Global Plus Share Booking Page Button");
    }
    public Boolean isQuickPaymentConnectButtonDisplayed() {
        return isDisplayStatus(globalPlusQuickPaymentConnectButton, "Quick Payment Connect Button");
    }
    public void tapOnQuickPaymentConnectButton() {
        tap(globalPlusQuickPaymentConnectButton, "Quick Payment Connect Button");
    }

    public void verifyPageTitle(String Title) {
        try {
            switch (Title) {
                case "Service":
                    isDisplayStatus(selectServicePage.servicePageTitle, "Service Page Title");
                    passMessage("Service Page Title is Displayed");
                    break;
                case "Class":
                    isDisplayStatus(selectServicePage.classPageTitle, "Class Page Title");
                    passMessage("Class Page Title is Displayed");
                    break;
                case "Event":
                    isDisplayStatus(summaryPage.selectLocation, "Event Page Location");
                    passMessage("Event Page Location is Displayed");
                    break;
                case "Customer":
                    isDisplayStatus(contactSummaryPage.customerPageTitle, "Add Customer Page Title");
                    passMessage("Add Customer Page Title is Displayed");
                    break;
                case "Staff":
                    isDisplayStatus(contactSummaryPage.addStaffTitle, "Add Staff Page Title");
                    passMessage("Add Staff Page Title is Displayed");
                    break;
                case "bookingPage":
                    isDisplayStatus(shareBookingPageTitle, "Share Booking Page Title");
                    passMessage("Share Booking Page Title is Displayed");
                    break;
            }
        } catch (Exception e) {
            logError("Error in verifying page title");
            e.printStackTrace();
        }
    }

    public void tapOnAddManuallyButton() throws Throwable {
        tap(addManuallyButton, "Add Manually Button");
    }

    private WebElement weekStartOn(String day) {
        AppiumDriver driver = Hooks.getDriver();
        WebElement element = null;
        if (platform.equalsIgnoreCase("iOS")) {
            element = driver.findElement(By.xpath("//XCUIElementTypeOther[@name='calendar_picker']/child::XCUIElementTypeOther[1]/child::XCUIElementTypeStaticText[1][@name='" + day + "']"));
        } else {
            element = driver.findElement(By.xpath("//android.widget.TableLayout[@resource-id=\"com.adaptavant.setmore:id/table_layout_weekdayname\"]//android.widget.TextView[1][@text='" + day + "']"));
        }
        return element;
    }

    public void validateFirstDay(String day) throws Throwable {
        String weekStartOnMsg = "Week starts on ";
        switch (day) {
            case "Monday":
                isDisplaying(weekStartOn("M"), weekStartOnMsg + "Monday");
                break;
            case "Tuesday":
                isDisplaying(weekStartOn("T"), weekStartOnMsg + "Tuesday");
                break;
            case "Wednesday":
                isDisplaying(weekStartOn("W"), weekStartOnMsg + "Wednesday");
                break;
            case "Thursday":
                isDisplaying(weekStartOn("T"), weekStartOnMsg + "Thursday");
                break;
            case "Friday":
                isDisplaying(weekStartOn("F"), weekStartOnMsg + "Friday");
                break;
            case "Saturday":
                isDisplaying(weekStartOn("S"), weekStartOnMsg + "Saturday");
                break;
            case "Sunday":
                isDisplaying(weekStartOn("S"), weekStartOnMsg + "Sunday");
                break;
            default:
                logError("Invalid day: " + day);
                break;

        }
    }

    public void validateIncomeStats(String status) {
        if (status.equalsIgnoreCase("enable")) {
            if (displayCheck(income, "Income Stats")) {
                passMessage("Income Stats is showing in the calendar view");
            } else {
                failMessage("Income Stats is not showing in the calendar view");
            }
        } else {
            if (displayCheck(income, "Income Stats")) {
                failMessage("Income Stats is still showing in the calendar view");
            } else {
                passMessage("Income Stats is not showing in the calendar view");
            }
        }

    }

    public String getIncomeCost(String process) {
        String cost = incomeCost.getText();
        node.info("Income Cost " + process + ": " + cost);
        return cost.substring(1);
    }

    public void validateTheWeekInfo(String previousCostInCalendarPage, String currentCostInCalendarPage) {
        try {
            BigDecimal previousCostDecimal = new BigDecimal(previousCostInCalendarPage);
            BigDecimal currentCostDecimal = new BigDecimal(currentCostInCalendarPage);
            BigDecimal expectedCost = previousCostDecimal.add(new BigDecimal("10.00"));
            if (currentCostDecimal.compareTo(expectedCost) == 0) {
                passMessage("Week info is updated correctly (cost increased by 10)");
            } else {
                failMessage("Week info is not updated correctly");
            }
        } catch (NumberFormatException | NullPointerException e) {
            failMessage("Invalid number format or null value: " + e.getMessage());
        }
    }

    public void tapOnIncome() {
        tap(income, "Income");
    }

    public void validateStaffInIncomeStats(String nameInMyProfile) {
        if (incomeStatsName.getText().equalsIgnoreCase(nameInMyProfile)) {
            passMessage("Staff name in income stats is same as in my profile");
        } else {
            failMessage("Staff name in income stats is not same as in my profile");
        }
    }

    public void tapOnIncomeStatsClose() {
        tap(closeIncomeStats, "Close Income Stats");
    }

    public boolean isNotPremiumAccount() {
        isPremiumAccount = isNotDisplayStatus(getProFloatingButton, "Get Pro Floating Button");
        return !isPremiumAccount;
    }

    public void clickOnQuickPayment() {
        tap(globalPlusQuickPaymentButton, "Global Plus Quick Payment");
    }

    public void clickOnCustomer() {
        tap(globalPlusCustomerButton, "Global Plus Customer");
    }

    public void clickOnSpecificSlots() {
        tap(globalPlusSpecificSlotsButton, "Global Plus Specific");
    }

    public Boolean isQuickPaymentIntegrationActive(){
        if (isNotDisplayStatus(globalPlusQuickPaymentConnectButton, "Quick Payment Connect Button")) {
            passMessage("Quick Payment option is already activated with some payment options");
            return true;
        } else {
            passMessage("Quick Payment need cash connection to be activated");
            return false;
        }
    }
}
