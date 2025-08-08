package TestSuite.Calendar;

import Utils.CommonUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Hamburger extends CommonUtils {
    java.util.List<WebElement> staffList;
    int staffCount = 0;
    String[] staffNames = new String[5];
    String currentTime;
    String currentDay;

    @Test(enabled = true)
    public void hamburgerMenu() throws Throwable {
        test = extent.createTest("Hamburger menu");
        node = test.createNode("Hamburger menu");
        openHamburgerMenu();
        validateTheMenuOpened();
        findCurrentDayAndTime();
        navigateToDayView();
        openHamburgerMenu();
        checkAllScheduleView("Day-view");
        navigateToThreeDayView();
        openHamburgerMenu();
        checkAllScheduleView("3-Day-view");
        navigateToAgendaView();
        openHamburgerMenu();
        checkAllScheduleView("AgendaView");
        navigateToExternalCalendarMenu();
        closeHamburgerMenu();
        navigateToMyTeam();
        openHamburgerMenu();
        switchToStaffCalendar();
        switchToAllStaffView();
        switchToOwnerCalendar();
    }

    public void openHamburgerMenu() throws Throwable {
        visibilityOfElement("hamburgerMenu.menuIcon", driver);
        tapOnElement("hamburgerMenu.menuIcon", "Hamburger menu");
    }

    public void validateTheMenuOpened() throws Throwable {
        try {
            String value = driver.findElement(By.xpath("//XCUIElementTypeImage[@name=\"SetmoreHamMenuLogo\"]"))
                    .getAttribute("enabled");
            if (value.equalsIgnoreCase("true")) {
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
        System.out.println(currentTime);
        System.out.println(currentDay);
    }

    public void navigateToDayView() throws Throwable {
        visibilityOfElement("hamburgerMenu.singleDayView", driver);
        tapOnElement("hamburgerMenu.singleDayView", "Day view");
        String sideTime;
        try {
            sideTime = driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + currentTime + "']")).getAttribute("visible");
            System.out.println(sideTime);
            System.out.println(currentTime);

            if (sideTime.equalsIgnoreCase("true")) {
                passMessage("The calendar is switched to Daily view");
            } else {
                node.fail("Failed to switch to the day view");
            }
        } catch (Exception e) {
            node.fail(e);
        }
    }

    public void navigateToThreeDayView() throws Throwable {
        visibilityOfElement("hamburgerMenu.singleDayView", driver);
        tapOnElement("hamburgerMenu.3DayView", "3-Day view");
        System.out.println(currentDay);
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
    }

    public void navigateToAgendaView() throws Throwable {
        visibilityOfElement("hamburgerMenu.agendaView", driver);
        tapOnElement("hamburgerMenu.agendaView", "Agenda view");
        String value = getAttribute("calendar.smallPlusButton", "visible");
        if (value.equalsIgnoreCase("true")) {
            passMessage("The calendar is switched to Agenda view");
        } else {
            node.fail("Failed to switch to the Agenda view");
        }
    }

    public void navigateToExternalCalendarMenu() throws Throwable {
        visibilityOfElement("hamburgerMenu.addExternalCalendar", driver);
        tapOnElement("hamburgerMenu.addExternalCalendar", "Connect external calendar");
        visibilityOfElement("externalCalendartab.connectExternalCalendar", driver);
        boolean isCaledarConnected = isVisible("externalCalendartab.connectExternalCalendar");
        if (isCaledarConnected) {
            passMessage("The user reached on the external calendar connect/disconnect page.");
        } else {
            node.fail("The external calendar view did not load");
        }
        tapOnElement("externalCalendartab.close", "close");
    }

    public void closeHamburgerMenu() throws Throwable {
        boolean setmoreLogo = isVisible("hamburgerMenu.brandLogo");
        if (setmoreLogo) {
            node.fail("The hamburger menu is not closed");
        } else {
            passMessage("The hamburger menu is closed successfully!");
        }
    }

    public void checkAllScheduleView(String calendarView) throws Throwable {
        switch (calendarView) {
            case "Day-view":
                shouldNotBeDisplayed("hamburgerMenu.allSchedules", "All schedule view in day view");
                break;
            case "3-Day-view":
                shouldNotBeDisplayed("hamburgerMenu.allSchedules", "All schedule view in 3 day view");
                break;
            case "AgendaView":
                shouldNotBeDisplayed("hamburgerMenu.allSchedules", "All schedule view in Agenda view");
                break;
        }
    }

    public void navigateToMyTeam() throws Throwable {
        visibilityOfElement("bottomNavigation.settings", driver);
        tapOnElement("bottomNavigation.settings", "Settings");
        visibilityOfElement("settings.myTeam", driver);
        tapOnElement("settings.myTeam", "Your team");
        visibilityOfElement("myTeam.addNewTeamMember", driver);
        getTheStaffList();
        visibilityOfElement("bottomNavigation.calendar", driver);
        tapOnElement("bottomNavigation.calendar", "Calendar");
    }

    public void getTheStaffList() throws Throwable {
        staffList = getListOfStaffs("//XCUIElementTypeTable//XCUIElementTypeCell/child::XCUIElementTypeStaticText[1]");
        staffCount = staffList.size();
        for (int i = 0; i < staffList.size(); i++) {
            staffNames[i] = staffList.get(i).getAttribute("value");
            System.out.println("Text is: " + staffNames[i]);
        }
        System.out.println("The length in the my team =" + staffCount);
        node.info("The length in the my team =" + staffCount);
        tapOnElement("myTeam.backIcon", "Back");
    }

    public java.util.List<WebElement> getListOfStaffs(String path) {
        java.util.List<WebElement> listOfElements = driver.findElements(By.xpath(path));
        return listOfElements;
    }

    public void switchToStaffCalendar() throws Throwable {
        for (int i = staffCount - 1; i >= 0; i--) {
            System.out.println("Staff name :" + staffNames[i]);
            driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + staffNames[i] + "']")).click();
            node.info("The user has clicked on Staff - " + staffNames[i]);
            visibilityOfElement("calendar.globalPlusbutton", driver);
            tapOnElement("calendar.globalPlusbutton", "Fab");
            visibilityOfElement("Booking.eventButton", driver);
            tapOnElement("Booking.eventButton", "Event");
            try {
                driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + staffNames[i] + "']"))
                        .isDisplayed();
                passMessage("The calendar has switched to staff: " + staffNames[i]);
            } catch (Exception e) {
                node.fail("Failed to switch to the staff");
            }
            tapOnElement("Booking.backEdit", "Close");
            openHamburgerMenu();
        }
    }

    public void switchToAllStaffView() throws Throwable {
        visibilityOfElement("hamburgerMenu.allSchedules", driver);
        tapOnElement("hamburgerMenu.allSchedules", "All Staff");
        openHamburgerMenu();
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

    public void switchToOwnerCalendar() throws Throwable {
        try {
            tapOnElement("hamburgerMenu.myProfile", "My Profile");
        } catch (Exception e) {
            node.fail(e);
        }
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
        System.out.println("Current day of the week: " + dayOfWeekString);
        return dayOfWeekString;
    }

    @AfterMethod
    public static void end(ITestResult result) {
        status(driver, result);
    }
}

