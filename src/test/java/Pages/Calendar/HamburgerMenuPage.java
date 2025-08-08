package Pages.Calendar;

import BaseClass.Config;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static Utils.CommonUtils.*;

public class HamburgerMenuPage {
    java.util.List<WebElement> staffList;
    int staffCount = 0;
    String[] staffNames = new String[5];
    String currentTime;
    String currentDay;
    private final AppiumDriver driver;
    String iOSStaffList = "//XCUIElementTypeStaticText[@name=\"guest_name\"]";
    String androidStaffList = "//androidx.recyclerview.widget.RecyclerView/child::androidx.appcompat.widget.LinearLayoutCompat/child::androidx.appcompat.widget.LinearLayoutCompat/child::androidx.appcompat.widget.LinearLayoutCompat/android.widget.TextView";
    String platform;

    public HamburgerMenuPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform= Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "menuButton")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/menu\")")
    private WebElement hamburgerMenuButton;

    @iOSXCUITFindBy(accessibility = "get_pro")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Get Pro']")
    private WebElement getPro;

    @iOSXCUITFindBy(accessibility = "agenda")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/schedule_view\")")
    private WebElement agenda;

    @iOSXCUITFindBy(accessibility = "day")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/single_day_view\")")
    private WebElement day;

    @iOSXCUITFindBy(accessibility = "3_day")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/three_day_view\")")
    private WebElement threeDay;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"All Schedules\"])[2]")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/all_staff\")")
    private WebElement allSchedules;

    @iOSXCUITFindBy(accessibility = "7_day")
    @AndroidFindBy(accessibility = "7_day")
    private WebElement sevenDay;

    @iOSXCUITFindBy(accessibility = "connect_calendar")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/add_calendar")
    private WebElement connectCalendar;

    @iOSXCUITFindBy(accessibility = "manage_calendars")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/add_calendar")
    private WebElement manageCalendars;

    @iOSXCUITFindBy(accessibility = "google_calendar")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Google Calendar']")
    private WebElement showGoogleCal;

    @iOSXCUITFindBy(accessibility = "show_office_cal")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Office 365 Calendar']")
    private WebElement showOfficeCal;

    @iOSXCUITFindBy(accessibility = "search")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/team_search")
    private WebElement search;

    @iOSXCUITFindBy(accessibility = "show_more")
    @AndroidFindBy(accessibility = "show_more")
    private WebElement showMore;

    @iOSXCUITFindBy(accessibility = "google_connect")
    @AndroidFindBy(accessibility = "google_connect")
    private WebElement googleConnect;

    @iOSXCUITFindBy(accessibility = "office_connect")
    @AndroidFindBy(accessibility = "office_connect")
    private WebElement officeConnect;

    @iOSXCUITFindBy(accessibility = "google_threedot")
    @AndroidFindBy(accessibility = "google_threedot")
    private WebElement googleThreeDot;

    @iOSXCUITFindBy(accessibility = "office_threedot")
    @AndroidFindBy(accessibility = "office_threedot")
    private WebElement officeThreeDot;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/back")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "calendar_tab")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Calendar']")
    private WebElement calendarTab;

    @iOSXCUITFindBy(accessibility = "services_tab")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Services']")
    private WebElement serviceTab;

    @iOSXCUITFindBy(accessibility = "customers_tab")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Customers']")
    private WebElement customerTab;

    @iOSXCUITFindBy(accessibility = "settings_tab")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Settings']")
    private WebElement settingsTab;

    @iOSXCUITFindBy(accessibility = "your_team")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your team']")
    private WebElement yourTeam;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"plus grey 2020\"])[2]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/schedule_view")
    private WebElement smallPlusButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Event\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_create_event")
    private WebElement event;

    @iOSXCUITFindBy(accessibility = "global_plus_button")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/fab")
    private WebElement globalPlusbutton;

    @iOSXCUITFindBy(accessibility = "close")
    @AndroidFindBy(accessibility = "Back icon")
    private WebElement close;

    @iOSXCUITFindBy(accessibility = "M")
    @AndroidFindBy(accessibility = "M")
    private WebElement MonDay;

    @iOSXCUITFindBy(accessibility = "test")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/dayview")
    private WebElement androidDayView;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"MY CALENDARS\"]/following-sibling::XCUIElementTypeCell")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/my_calendar\")")
    private WebElement myCalendar;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"MY CALENDARS\"]/following-sibling::XCUIElementTypeCell")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.adaptavant.setmore:id/btnScheduleHeaderAddEvent\"])[1]")
    private WebElement agendaViewCalendar;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "back icon")
    private WebElement yourTeamBackButton;

    public void clickHamburgerMenuButton() {
        tap(hamburgerMenuButton, "Hamburger Menu");
    }

    public void clickGetPro() {
        tap(getPro, "Get Pro");
    }

    public void clickAgenda() {
        tap(agenda, "Agenda");
    }

    public boolean agendaViewDisplayed() {
        return isDisplayStatus(agenda, "Agenda");
    }

    public void clickDay() {
        tap(day, "Day");
    }

    public void clickThreeDay() {
        tap(threeDay, "3-Day");
    }

    public void clickSevenDay() {
        tap(sevenDay, "7-Day");
    }

    public void clickConnectCalendar() {
        tap(connectCalendar, "Connect Calendar");
    }

    public void clickManageCalendars() {
        tap(manageCalendars, "Manage Calendars");
    }

    public void clickShowGoogleCal() {
        tap(showGoogleCal, "Show Google Calendar");
    }

    public void clickShowOfficeCal() {
        tap(showOfficeCal, "Show Office Calendar");
    }

    public void clickSearch() {
        tap(search, "Search");
    }

    public void clickShowMore() {
        tap(showMore, "Show More");
    }

    public void clickGoogleConnect() {
        tap(googleConnect, "Google Connect");
    }

    public void clickOfficeConnect() {
        tap(officeConnect, "Office Connect");
    }

    public void clickGoogleThreeDot() {
        tap(googleThreeDot, "Google Three Dot");
    }

    public void clickOfficeThreeDot() {
        tap(officeThreeDot, "Office Three Dot");
    }

    public void clickMyCalendar() {
        tap(myCalendar, "My Calendar");
    }

    public void openHamburgerMenu() throws Throwable {
        clickHamburgerMenuButton();
    }

    public void clickOnBack() {
        tap(back, "Back");
    }

    public void backFromYourTeam() {
        tap(yourTeamBackButton, "Back");
    }

    public void clickCalendarTab() {
        tap(calendarTab, "Calendar Tab");
    }

    public void clickSettingsTab() {
        tap(settingsTab, "Settings Tab");
    }

    public void clickYourTeam() {
        tap(yourTeam, "Your Team");
    }

    public void clickGlobalPlusButton() {
        tap(globalPlusbutton, "Global Plus Button");
    }

    public void clickServiceTab() {
        tap(serviceTab, "Service Tab");
    }

    public void clickevent() {
        tap(event, "Event");
    }

    public void clickClose() {
        tap(close, "Close");
    }

    public void clickAllSchedules() {
        tap(allSchedules, "All Schedules");
    }

    public void validateHamburgerMenuOpened() throws Throwable {
        openHamburgerMenu();
        try {
            boolean value = agendaViewDisplayed();
            if (value) {
                passMessage("The hamburger menu is opened successfully");
            } else {
                node.fail("Failed open the hamburger menu");
            }
        } catch (Exception e) {
            node.fail("Failed find the attribute");
        }
    }

    public void findCurrentDayAndTime() {
        currentTime = findNearestHour();
        currentDay = findCurrentDay();
    }

    public static String findNearestHour() {
        LocalDateTime currentTime = LocalDateTime.now();
        int currentMinute = currentTime.getMinute();
        if (currentMinute >= 30) {
            currentTime.plusHours(1).truncatedTo(java.time.temporal.ChronoUnit.HOURS);
        } else {
            currentTime.truncatedTo(java.time.temporal.ChronoUnit.HOURS);
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ha");
        return currentTime.format(formatter).toUpperCase();
    }

    public static String findCurrentDay() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("E");
        String dayOfWeekString = currentDate.format(formatter);
        return dayOfWeekString;
    }

    public void navigateToDayView() throws Throwable {
        findCurrentDayAndTime();
        clickDay();
        if (platform.equalsIgnoreCase("iOS")) {
            try {
                String sideTime = driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + currentTime + "']")).getAttribute("visible");
                String headerDay = getSpecificAttribute(MonDay, "visible");
                if (sideTime.equalsIgnoreCase("true") && headerDay.equalsIgnoreCase("true")) {
                    passMessage("The calendar is switched to Daily view");
                } else {
                    node.fail("Failed to switch to the day view");
                }
            } catch (Exception e) {
                node.fail(e);
            }
            openHamburgerMenu();
        } else {
            verifyAndroidDayView();
            openHamburgerMenu();
        }
    }

    public void navigateToThreeDayView() throws Throwable {
        clickThreeDay();
        if (platform.equalsIgnoreCase("iOS")) {
            try {
                String value = driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + currentDay + "']"))
                        .getAttribute("visible");
                if (value.equalsIgnoreCase("true")) {
                    passMessage("The calendar is switched to 3-Day view");
                } else {
                    node.fail("Failed to switch to the 3-day view");
                }
            } catch (Exception e) {
                node.fail("Failed find the attribute");
            }
            openHamburgerMenu();
        } else {
            verifyAndroidDayView();
            openHamburgerMenu();
        }
    }

    public void navigateToAgendaView() throws Throwable {
        String value;
        clickAgenda();
        if (platform.equalsIgnoreCase("iOS")) {
            switchToiOSAgenda();
        } else {
            switchToAndroidAgenda();
        }
        openHamburgerMenu();

    }

    public void switchToiOSAgenda() throws Throwable {
        String value = getSpecificAttribute(smallPlusButton, "visible");
        if (value.equalsIgnoreCase("true")) {
            passMessage("The calendar is switched to Agenda view");
        } else {
            node.fail("Failed to switch to the Agenda view");
        }
    }

    public void switchToAndroidAgenda() throws Throwable {
        boolean status = isDisplayStatus(agendaViewCalendar, "Agenda view calencar");
        if (status) {
            passMessage("The calendar is switched to Agenda view");
        } else {
            node.fail("Failed to switch to the Agenda view");
        }
    }

    public void checkAllScheduleView(String calendarView) throws Throwable {
        //This function is to check if the All schedule view is displayed when user is in Day view, 3 day view and Agenda view
        switch (calendarView) {
            case "Day-view", "3-Day-view":
                noAllScheduleView(isNotDisplayStatus(allSchedules, "All Schedules"));
                break;
            case "AgendaView":
                allScheduleView(isDisplayStatus(allSchedules, "All Schedules"));
                break;
        }
    }

    public void noAllScheduleView(boolean status) {
        if (status) {
            passMessage("All Schedules view is not displayed");
        } else {
            failMessage("All Schedules view is displayed");
        }

    }

    public void allScheduleView(boolean status) {
        if (status) {
            passMessage("All Schedules view is displayed");
        } else {
            failMessage("All Schedules view is not displayed");
        }
    }

    public String getSpecificAttribute(WebElement element, String attribute) {
        return element.getAttribute(attribute);
    }

    public void navigateToExternalCalendarMenu() throws Throwable {
        clickConnectCalendar();
        boolean isCaledarConnected = isDisplayStatus(showGoogleCal, "Google Calendar");
        if (isCaledarConnected) {
            passMessage("The user reached on the external calendar connect/disconnect page.");
        } else {
            node.fail("The external calendar view did not load");
        }
        closeExternalCalendarPage();
    }

    public void closeExternalCalendarPage() throws Throwable {
        if (platform.equalsIgnoreCase("iOS")) {
            clickOnBack();
            switchToiOSAgenda();
        } else {
//            driver.findElement(By.xpath("//android.view.View[@content-desc=\"Back icon\"]")).click();
            clickOnBack();
            switchToAndroidAgenda();
        }
    }

    public void navigateToMyTeam() throws Throwable {
        clickSettingsTab();
        clickYourTeam();
        getTheStaffList();
    }

    public void navigateToCalendarTab() {
        backFromYourTeam();
        clickCalendarTab();
    }

    public void getTheStaffList() throws Throwable {
        if (platform.equalsIgnoreCase("iOS")) {
            getIOSStaffDetails();
        } else {
            getAndroidStaffDetails();
        }

    }

    public void getIOSStaffDetails() {
        staffList = getListOfStaffs(iOSStaffList);
        staffCount = staffList.size();
        for (int i = 0; i < staffList.size(); i++) {
            staffNames[i] = staffList.get(i).getAttribute("value");
            System.out.println("Text is: " + staffNames[i]);
        }
        node.info("The length in the my team =" + staffCount);
    }

    public void getAndroidStaffDetails() {
        staffList = getListOfStaffs(androidStaffList);
        staffCount = staffList.size();
        for (int i = 0; i < staffList.size(); i++) {
            staffNames[i] = staffList.get(i).getText();
            System.out.println("Text is: " + staffNames[i]);
        }
        node.info("The length in the my team =" + staffCount);
    }

    public java.util.List<WebElement> getListOfStaffs(String path) {
        java.util.List<WebElement> listOfElements = driver.findElements(By.xpath(path));
        return listOfElements;
    }

    public void switchToStaffCalendar() throws Throwable {
        openHamburgerMenu();
        for (int i = staffCount - 1; i >= 0; i--) {
            Thread.sleep(2000);
            if (platform.equalsIgnoreCase("iOS")) {
                switchToiOSStaffCalendar(staffNames[i]);
            } else {
                switchToAndroidStaffCalendar(staffNames[i]);
            }
            node.info("The user has clicked on Staff - " + staffNames[i]);
            clickGlobalPlusButton();
            clickevent();
            checkCalendarName(staffNames[i]);
            clickClose();
            openHamburgerMenu();
        }
        closeHamburgerView();
    }

    public void switchToiOSStaffCalendar(String staffName) {
        try {
            driver.findElement(By.xpath("//XCUIElementTypeStaticText[@value='" + staffName + "']")).click();
        } catch (Exception e) {
            node.fail(e);
        }
    }

    public void switchToAndroidStaffCalendar(String staffName) {
        try {
            driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + staffName + "')]")).click();
        } catch (Exception e) {
            node.fail(e);
        }
    }

    public void checkCalendarName(String staffName) {
        if (platform.equalsIgnoreCase("iOS")) {
            try {
                driver.findElement(By.xpath("//XCUIElementTypeStaticText[@value='" + staffName + "']")).isDisplayed();
                passMessage("The calendar has switched to staff: " + staffName);
            } catch (Exception e) {
                node.fail("Failed to switch to the staff");
            }
        } else {
            try {
                driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + staffName + "')]"));
                passMessage("The calendar has switched to staff: " + staffName);
            } catch (Exception e) {
                node.fail("Failed to switch to the staff");
            }
        }
    }

    public void switchToAllStaffView() throws Throwable {
        openHamburgerMenu();
        clickAllSchedules();
        openHamburgerMenu();
        if (platform.equalsIgnoreCase("iOS")) {
            verifyiOSAllstaffView();
        } else {
            verifyAndroidAllStaffView();
        }
        clickMyCalendar();
    }

    public void verifyiOSAllstaffView() {
        String allStaffCalendar;
        try {
            allStaffCalendar = driver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name=\"All Schedules\"])[2]"))
                    .getAttribute("visible");
            if (allStaffCalendar.equalsIgnoreCase("false")) {
                passMessage("The user has switched to All staff view successfully!");
            } else {
                node.fail("Failed to load the All schedule view");
            }
        } catch (Exception e) {
            node.fail(e);
        }
    }

    public void verifyAndroidAllStaffView() {
        try {
            boolean allStaffCalendar = isDisplayStatus(allSchedules, "All Schedules");
            if (allStaffCalendar) {
                passMessage("The user has switched to All staff view successfully!");
            } else {
                node.fail("Failed to load the All schedule view");
            }
        } catch (Exception e) {
            logError(String.valueOf(e));
        }
    }

    public void closeHamburgerView() throws Throwable {
        if (platform.equalsIgnoreCase("iOS")) {
            try {
                driver.findElement(AppiumBy.accessibilityId(staffNames[0])).click();
            } catch (Exception e) {
                node.fail(e);
            }
        } else {
            clickMyCalendar();
        }
    }

    public void switchStaffCalendar(String staffName) throws Throwable {

        openHamburgerMenu();
        try {
            System.out.println("The staff name is: " + staffName);
            driver.findElement(By.xpath("//XCUIElementTypeStaticText[@value='" + staffName + "']")).click();
        } catch (Exception e) {
            node.fail("Failed to switch to the staff calendar : [" + staffName + "]");
        }
    }

    public void verifyAndroidDayView() {
        boolean dayView = isDisplayStatus(androidDayView, "Day View");
        if (dayView) {
            passMessage("The calendar is switched to Daily view");
        } else {
            node.fail("Failed to switch to the day view");
        }

    }

    public void switchToMyCalendar() throws Throwable {
        if (platform.equalsIgnoreCase("iOS")) {
            node.info("User is already on the My calendar");
        } else {
            openHamburgerMenu();
            clickMyCalendar();
        }

    }
}