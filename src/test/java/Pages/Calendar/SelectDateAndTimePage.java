package Pages.Calendar;

import BaseClass.Config;
import BaseClass.Hooks;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import static Pages.Calendar.CalendarPreferencePage.actualSlotFrequency;
import static Utils.CommonUtils.*;
import static Utils.CommonUtils.logInfo;

public class SelectDateAndTimePage {
    public String startTime;
    private final AppiumDriver driver;
    String platform;

    public SelectDateAndTimePage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select date and time']")
    public WebElement selectDateAandTimeHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"DownArrow\"]/preceding-sibling::XCUIElementTypeStaticText")
    public WebElement currentMonthAndYear;

    @iOSXCUITFindBy(accessibility = "no_slots_available")
    public WebElement noSlotsAvailable;

    @iOSXCUITFindBy(accessibility = "find_an_opening")
    public WebElement findOpeningButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/descendant::XCUIElementTypeButton[1]/child::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.adaptavant.setmore:id/slotsView\"]/descendant::android.widget.TextView[1]")
    private WebElement firstSlotTime;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/descendant::XCUIElementTypeButton[1]/child::XCUIElementTypeStaticText[2]")
    private WebElement firstSlotTimePeriod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/descendant::XCUIElementTypeButton[2]/child::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.adaptavant.setmore:id/slotsView\"]/descendant::android.widget.TextView[2]")
    private WebElement secondSlotTime;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/descendant::XCUIElementTypeButton[2]/child::XCUIElementTypeStaticText[2]")
    private WebElement secondSlotTimePeriod;


    public void dateAndTimeHeader() {
        String header = getTextOfElement(selectDateAandTimeHeader);
        System.out.println("Header: " + header);
    }

    public void currentMonthAndYear() {
        String monthAndYear = getTextOfElement(currentMonthAndYear);
        System.out.println("Current month and year: " + monthAndYear);
    }

    public void selectSlot() {
        selectCurrentTime();
    }

    private static String previousRoundedTime = ""; // Track last rounded time
    private static int callCount = 0; // Track function calls

    public static String getRoundedTime(String currentTime) {
        String roundedTime = "";
        try {
            System.out.println("Time of device: " + currentTime);

            String[] timeParts = currentTime.split(":");
            int currentHr = Integer.parseInt(timeParts[0]);
            int currentMin = Integer.parseInt(timeParts[1]);

            int lHr = currentHr; // Start with current hour

            if (callCount == 0) {
                // First call: Round up to the next full hour
                lHr = (currentHr + 1) % 12;
                if (lHr == 0) lHr = 12; // Handle 12-hour format
                roundedTime = lHr + ":00";
            } else {
                // Apply the pattern based on minutes
                if (currentMin >= 50) {
                    lHr = (currentHr + 1) % 12;
                } else if (currentMin >= 5 && currentMin <= 20) {
                    lHr = (currentHr + 2) % 12;
                } else if (currentMin >= 25 && currentMin <= 30) {
                    lHr = (currentHr + 1) % 12;
                } else if (currentMin >= 31 && currentMin <= 40) {
                    lHr = (currentHr + 2) % 12;
                } else if (currentMin >= 41 && currentMin <= 49) {
                    lHr = (currentHr + 1) % 12;
                }

                if (lHr == 0) lHr = 12; // Ensure no 0:00 cases
                roundedTime = lHr + ":00";
            }

            // Store last rounded time
            previousRoundedTime = roundedTime;
            callCount++;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return roundedTime;
    }


    public String selectCurrentTime() {
        String time = new SimpleDateFormat("hh:mm").format(System.currentTimeMillis());
//        String time = "08:00"; // Hardcoded time for testing purpose
        String currenttime = getRoundedTime(time);
        currenttime = currenttime.toUpperCase();
        String timeFormat = removeLeadingZero(currenttime);
        System.out.println("Final time to click: " + timeFormat);
        if (platform.equalsIgnoreCase("iOS")) {
            selectDateNTimeiOS(timeFormat);
        } else {
            selectDateNTimeAndroid(timeFormat);
        }
        // Update previousRoundedTime with the newly computed adjustment
        previousRoundedTime = currenttime;
        return currenttime;
    }

    public static String removeLeadingZero(String str) {
        // Check if the string starts with '0' and its second character is a digit
        if (str.startsWith("0") && str.length() > 1 && Character.isDigit(str.charAt(1))) {
            return str.substring(1);  // Remove the leading zero
        }
        return str;
    }

    public void selectDateNTimeiOS(String timeFormat) {
        AppiumDriver driver = Hooks.getDriver();
        try {
            implicitlyWait(8);
            driver.findElement(By.xpath("//XCUIElementTypeButton[starts-with(@name, '" + timeFormat + "')]")).click();
        } catch (Exception e) {
            driver.findElement(By.xpath("//XCUIElementTypeButton[starts-with(@name, '" + timeFormat + "')]")).click();
        }
    }

    public void selectDateNTimeAndroid(String timeFormat) {
        AppiumDriver driver = Hooks.getDriver();
        try {
            implicitlyWait(8);
            driver.findElement(By.xpath("//android.widget.TextView[contains(@text, '" + timeFormat + "')]")).click();
        } catch (Exception e) {
            driver.findElement(By.xpath("//android.widget.TextView[contains(@text, '" + timeFormat + "')]")).click();
        }
    }

    public void getSlotFrequencyDifference(){

        try {
            String firstSlot;
            String secondSlot;
            firstSlot = getTextOfElement(firstSlotTime);
            secondSlot = getTextOfElement(secondSlotTime);
            if(platform.equalsIgnoreCase("iOS")){
                firstSlot = firstSlot + " " + getTextOfElement(firstSlotTimePeriod);
                secondSlot = secondSlot + " " + getTextOfElement(secondSlotTimePeriod);
            }
            firstSlot = firstSlot.trim().replaceAll(" +", " ");
            secondSlot = secondSlot.trim().replaceAll(" +", " ");
            SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a");

            Date date1 = sdf.parse(firstSlot);
            Date date2 = sdf.parse(secondSlot);

            long diffInMillis = date2.getTime() - date1.getTime();
            long slotFrequencyInSummaryPage = TimeUnit.MILLISECONDS.toMinutes(diffInMillis);
            String slotFrequencyMins = Long.toString(slotFrequencyInSummaryPage) + " minutes";
            if(slotFrequencyMins.equalsIgnoreCase(actualSlotFrequency)){
                passMessage("Slot frequency in the select slot page is same as slot frequency set in the calendar preferences: " + slotFrequencyMins);
            }
            else{
                logInfo("Slot frequency in the select slot page is not same as slot frequency set in the calendar preferences: " + slotFrequencyMins);
                failMessage("Slot frequency in the select slot page is not same as slot frequency set in the calendar preferences: " + slotFrequencyMins);
            }

        } catch (Exception e) {
            logInfo("Error while calculating time difference: " + e.getMessage());
        }

    }


}

