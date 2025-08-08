package Pages.Calendar;

import BaseClass.Config;
import BaseClass.Hooks;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import static Pages.Calendar.CalendarPreferencePage.actualDuration;
import static Pages.Calendar.CalendarPreferencePage.actualSlotFrequency;
import static Utils.CommonUtils.*;

public class SummaryPage {

    public final AppiumDriver driver;
    public String eventName = eventTitle();
    String platform;
    public String label;
    public CalendarPreferencePage calendarPreferencePage;
    public  CalendarPage calendarPage;
    String appName;

    public SummaryPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
        calendarPreferencePage = new CalendarPreferencePage(Hooks.getDriver());

    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='close' or @name='back']")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/back\"]/android.widget.Button | //android.widget.Button")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "save")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Create']")
    public WebElement save;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Save']")
    public WebElement androidEditSave;

    @iOSXCUITFindBy(accessibility = "discard")
    @AndroidFindBy(id = "android:id/button2")
    private WebElement discardAndLeave;

    @iOSXCUITFindBy(accessibility = "continue")
    @AndroidFindBy(id = "android:id/button1")
    private WebElement noContinueEditing;

    @iOSXCUITFindBy(accessibility = "name")
    @AndroidFindBy(xpath = "(//android.view.View//android.view.View//following-sibling::android.widget.TextView)[4]")
    public WebElement appointmentName;

    @iOSXCUITFindBy(accessibility = "cost")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/cost\")")
    private WebElement cost;

    @iOSXCUITFindBy(accessibility = "seat")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Seats\"]//following-sibling::android.widget.EditText")
    private WebElement seat;

    @iOSXCUITFindBy(accessibility = "duration")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Duration']//following-sibling::android.widget.TextView")
    private WebElement duration;

    @iOSXCUITFindBy(accessibility = "buffer")
    @AndroidFindBy(xpath = "test")
    private WebElement buffer;

    @iOSXCUITFindBy(accessibility = "date_and_time")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/date_and_time\").instance(1).childSelector(new UiSelector().className(\"android.widget.TextView\"))")
    private WebElement dateAndTime;

    @iOSXCUITFindBy(accessibility = "date_and_time")
    @AndroidFindBy(xpath = "((//android.view.View)[13]//following-sibling::android.widget.TextView)[1]")
    private WebElement date;

    @iOSXCUITFindBy(accessibility = "select_guests")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select guest(s)\"]")
    private WebElement selectGuests;

    @iOSXCUITFindBy(accessibility = "guest_name")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/guest_name\").instance(0)")
    private WebElement guestName;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"guest_name\"])[2]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/guest_name\").instance(1)")
    private WebElement guestName2;

    @iOSXCUITFindBy(accessibility = "calendar_name")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/calendar_name\")")
    private WebElement calendarName;

    @iOSXCUITFindBy(accessibility = "remove_guest")
    @AndroidFindBy(xpath = "test")
    private WebElement removeGuest;

    @iOSXCUITFindBy(accessibility = "more_guests")
    @AndroidFindBy(xpath = "test")
    private WebElement moreGuests;

    @iOSXCUITFindBy(accessibility = "less_guests")
    @AndroidFindBy(xpath = "test")
    private WebElement lessGuests;

    @iOSXCUITFindBy(accessibility = "select_location")
    @AndroidFindBy(accessibility = "location icon")
    public WebElement selectLocation;

    @iOSXCUITFindBy(accessibility = "share_location")
    @AndroidFindBy(xpath = "test")
    private WebElement shareLocation;

    @iOSXCUITFindBy(accessibility = "link")
    @AndroidFindBy(xpath = "test")
    private WebElement googleMeet;

    @iOSXCUITFindBy(accessibility = "link")
    @AndroidFindBy(xpath = "test")
    private WebElement zoomMeet;

    @iOSXCUITFindBy(accessibility = "remove_videolink")
    @AndroidFindBy(xpath = "test")
    private WebElement removeVideoLink;

    @iOSXCUITFindBy(accessibility = "notes")
    @AndroidFindBy(accessibility = "notes icon")
    private WebElement notes;

    @iOSXCUITFindBy(accessibility = "repeat_info")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Repeat']//following-sibling::android.widget.TextView")
    private WebElement repeatInfo;

    @iOSXCUITFindBy(accessibility = "currency_symbol")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cost\"]/following-sibling::android.widget.TextView")
    private WebElement currencySymbol;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextView")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/notes_info\")")
    private WebElement notesInfo;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeTextView[@name=\"notes_info\"])[2]")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/notes_info\")")
    private WebElement editNotesInfo;

    @iOSXCUITFindBy(accessibility = "more")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='More']")
    private WebElement more;

    @iOSXCUITFindBy(accessibility = "done")
    @AndroidFindBy(xpath = "test")
    private WebElement done;

    @iOSXCUITFindBy(accessibility = "less")
    @AndroidFindBy(xpath = "test")
    private WebElement less;

    @iOSXCUITFindBy(accessibility = "Add label")
    @AndroidFindBy(accessibility = "event label icon")
    private WebElement addLabel;

    @iOSXCUITFindBy(accessibility = "add_label")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add label']//following-sibling::android.widget.TextView")
    private WebElement labelInfo;

    @iOSXCUITFindBy(accessibility = "pending")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pending']")
    private WebElement pending;

    @iOSXCUITFindBy(accessibility = "confirmed")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Confirmed']")
    private WebElement confirmed;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Event name\"]/ancestor::XCUIElementTypeCell/following-sibling::XCUIElementTypeCell/child::XCUIElementTypeButton[2]")
    @AndroidFindBy(xpath = "(//android.view.View[@resource-id=\"com.adaptavant.setmore:id/date_and_time\"])[2]/child::android.widget.TextView[2]")
    private WebElement startTime;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Event name\"]/ancestor::XCUIElementTypeCell/following-sibling::XCUIElementTypeCell/child::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "(//android.view.View[@resource-id=\"com.adaptavant.setmore:id/date_and_time\"])[2]/child::android.widget.TextView[4]")
    private WebElement endTime;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"tag\"])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Blocked\"]")
    public WebElement blockedTag;


    public void clickOnBackButton() {
        tap(back, "Back");
    }

    public void clickOnCreateSaveButton() {
        tap(save, "Create");
    }

    public void clickSavebutton() {
        if (platform.equalsIgnoreCase("iOS")) {
            tap(save, "Save");
        } else {
            tap(androidEditSave, "Save");
        }
    }

    public void clickOnDoneButton() {
        tap(done, "Done");
    }

    public void clickOnDiscardButton() {
        tap(discardAndLeave, "Discard");
    }

    public void clickOnContinueButton() {
        tap(noContinueEditing, "Continue");
    }

    public String[] getAppointmentName(String appointmentNameType) {
        return getText(appointmentName, appointmentNameType);
    }

    public void enterAppointmentName() {
        input(appointmentName, eventName, "Service or Class Name");
    }


    public String[] getCost() {
        String[] costText = getText(cost, "Cost"); // Retrieve cost text

        // If getText() returns null or an empty array, return ["Cost", "0"]
        if (costText == null || costText.length < 2 || costText[1].trim().isEmpty()) {
            return new String[]{"Cost", "0"};
        }
        if (platform.equalsIgnoreCase("iOS")) {
            try {
                double costValue = Double.parseDouble(costText[1]);

                // If costText[1] is exactly "0", return ["Cost", "0"] without formatting
                if (costText[1].trim().equals("0")) {
                    return new String[]{"Cost", "0"};
                }

                // Format cost to two decimal places and prepend currency symbol

                if (appointmentType.equalsIgnoreCase("service")) {
                    costText[1] = getCurrencySymbol()[1] + String.format("%.2f", costValue);
                } else {
                    costText[1] = getCurrencySymbol()[1] + String.format("%.2f", costValue);
                }
            } catch (NumberFormatException e) {
                return new String[]{"Cost", "0"}; // If parsing fails, return default value
            }
        } else if (platform.equalsIgnoreCase("Android")) {
            // If cost is exactly "0", return unformatted
            if (costText[1].trim().equals("0")) {
                return new String[]{"Cost", "0"};
            } else {
                costText[1] = getCurrencySymbol()[1] + costText[1];
            }
        }
        return costText;
    }

    public String[] getSeat() {
        return getText(seat, "Seats");
    }

    public String[] getDuration() {
        return getText(duration, "Duration");
    }

    public String[] getBuffer() {
        String[] bufferText = new String[2];
        bufferText = getText(buffer, "Buffer Time");
        if (Objects.equals(bufferText[1], "")) {
            bufferText = new String[]{"Buffer Time", "0"}; // Assign default value if buffer is not present
        }
        return bufferText;
    }


    public String[] getDateAndTime() {
        return getText(dateAndTime, "Date and Time");
    }

    public String[] getDate() {
        return getText(date, "Date");
    }

    public void clickOnSelectGuest() {
        tap(selectGuests, "Select Guests");
    }

    public void clickOnAppointmentName() {
        tap(appointmentName, "Service Name");
    }

    public void clickOnClassName() {
        tap(appointmentName, "Class Name");
    }

    public String[] getGuestName() {
        return getText(guestName, "Guest Name");
    }

    public String[] getGuestName1() {
        return getText(guestName, "Guest Name1");
    }

    public String[] getGuestName2() {
        return getText(guestName2, "Guest Name2");
    }

    public String[] getRepeatInfo() {
        return getText(repeatInfo, "Repeat Info");
    }

    public String[] getCurrencySymbol() {
        return getText(currencySymbol, "Currency Symbol");
    }

    public void clickOnRemoveGuest() {
        tap(removeGuest, "Remove Guest");
    }

    public void clickOnMoreGuests() {
        tap(moreGuests, "More Guests");
    }

    public void clickOnLessGuests() {
        tap(lessGuests, "Less Guests");
    }

    public void clickOnSelectLocation() {
        tap(selectLocation, "Select Location");
    }

    public void clickOnShareLocation() {
        tap(shareLocation, "Share Location");
    }

    public void clickOnGoogleMeet() {
        tap(googleMeet, "Google Meet");
    }

    public void clickOnZoomMeet() {
        tap(zoomMeet, "Zoom Meet");
    }

    public void clickOnRemoveVideoLink() {
        tap(removeVideoLink, "Remove VideoLink");
    }

    public void clickOnNotes() {
        tap(notes, "Notes");
    }

    public String[] getNotes() {
        if (process.equalsIgnoreCase("create")) {
            return getText(notesInfo, "Notes");
        } else {
            return getText(editNotesInfo, "Notes");
        }

    }

    public String[] getLabel() {
        return getText(labelInfo, "Label");
    }

    public void addNotes() {
        clickOnNotes();
        input(notesInfo, notes(), "Notes");
        if (platform.equalsIgnoreCase("iOS")) {
            clickOnDoneButton();
        } else {
            System.out.print("Keyboard is already hidden");
        }
    }

    public void addLabel(String process) {
        tap(addLabel, "Add Label");
        if (process.equalsIgnoreCase("create")) {
            tap(pending, "Pending");
            label="Pending";
        }
        else{
            tap(confirmed, "Confirmed");
            label="Confirmed";
        }
    }
    public void addCost(String process) {
        if (process.equalsIgnoreCase("edit")) {
            tap(cost, "Cost");
            input(cost, "895", "Cost");
        }
    }


    public void clickOnMore() {
        tap(more, "More");
    }

    public void clickOnLess() {
        tap(less, "Less");
    }

    public String[] getCalendarName() {
        return getText(calendarName, "Calendar Name");
    }

    public void clickOnCalendarName() {
        tap(calendarName, "Calendar Name");
    }

    public void getSummaryPageDetails(String appointmentType) {
        contentBuilder = new StringBuilder();
        String heading = "** " + appointmentType + " details" + " **"; // Markdown bold
        contentBuilder.append(heading + "\n");
        addDetails(getAppointmentName("Name"), summaryPageDetail);
        addDetails(getCost(), summaryPageDetail);
        addDetails(getDuration(), summaryPageDetail);
        if (appointmentType.equalsIgnoreCase("class")) {
            addDetails(getSeat(), summaryPageDetail);
        }
        addDetails(getBuffer(), summaryPageDetail);
        addDetails(getDateAndTime(), summaryPageDetail);
        addDetails(getRepeatInfo(), summaryPageDetail);
        if (appointmentType.equalsIgnoreCase("class")) {
            addDetails(getGuestName1(), overviewPageDetail);
            addDetails(getGuestName2(), overviewPageDetail);
        } else if (appointmentType.equalsIgnoreCase("appointment")) {
            addDetails(getGuestName1(), overviewPageDetail);
        }
        addDetails(getNotes(), summaryPageDetail);
        addDetails(getLabel(), summaryPageDetail);
        addDetails(getCalendarName(), summaryPageDetail);
        String content = contentBuilder.toString();
        Markup m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }

    public void validateSummaryDetails() {
        validate(selectionPageDetail, summaryPageDetail, "Selected", "Summary");
    }

    public void getTimeDifferenceInMinutes() {
        try {
            String time1 = getTextOfElement(startTime);
            String time2 = getTextOfElement(endTime);
            SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a");

            Date date1 = sdf.parse(time1);
            Date date2 = sdf.parse(time2);

            long diffInMillis = date2.getTime() - date1.getTime();
            long eventDurationInSummaryPage = TimeUnit.MILLISECONDS.toMinutes(diffInMillis);
            String eventMins = Long.toString(eventDurationInSummaryPage) + " minutes";
            if(eventMins.equalsIgnoreCase(actualDuration)){
                passMessage("Event duration in summary page is same as event default duration");
            }
            else{
                logInfo("Event duration in summary page is not same as event default duration " + eventMins);
                failMessage("Event duration in summary page is not same as event default duration");
            }

        } catch (Exception e) {
            logInfo("Error while calculating time difference: " + e.getMessage());
        }
    }




}