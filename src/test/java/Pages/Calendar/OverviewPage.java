package Pages.Calendar;

import BaseClass.Config;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.Objects;

import static Utils.CommonUtils.*;

public class OverviewPage {

    private final AppiumDriver driver;
    private HamburgerMenuPage hamburgerMenuPage;
    private CalendarPage calendarPage;
    String platform;
    public boolean isValidated = false;


    public OverviewPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "Back icon")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "Edit")
    @AndroidFindBy(accessibility = "edit button")
    private WebElement edit;

    @iOSXCUITFindBy(accessibility = "More")
    @AndroidFindBy(accessibility = "more button")
    private WebElement more;

    @iOSXCUITFindBy(accessibility = "details")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/share")
    private WebElement details;

    @iOSXCUITFindBy(accessibility = "payment")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payments']")
    private WebElement payment;

    @iOSXCUITFindBy(accessibility = "name")
    @AndroidFindBy(xpath = "(//android.widget.ScrollView//following-sibling::android.widget.TextView)[1]")
    private WebElement AppointmentName;

    @iOSXCUITFindBy(accessibility = "cost")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/cost\")")
    private WebElement cost;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cost:\"]/following-sibling::android.widget.TextView")
    private WebElement currency;

    @iOSXCUITFindBy(accessibility = "duration")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/duration\")")
    private WebElement duration;

    @iOSXCUITFindBy(accessibility = "buffer")
    @AndroidFindBy(accessibility = "buffer")
    private WebElement buffer;

    @iOSXCUITFindBy(accessibility = "seat")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/seat\")")
    private WebElement seats;

    @iOSXCUITFindBy(accessibility = "repeat_info")
    @AndroidFindBy(xpath = "test")
    private WebElement repeatInfo;

    @iOSXCUITFindBy(accessibility = "date_and_time")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/date_and_time\").instance(1).childSelector(new UiSelector().className(\"android.widget.TextView\"))")
    private WebElement dateAndTime;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id=\"com.adaptavant.setmore:id/date_and_time\"]//following-sibling::android.widget.TextView)[1]")
    private WebElement sessionDateAndTime;

    @iOSXCUITFindBy(accessibility = "add_label")
    @AndroidFindBy(xpath = "(//android.widget.ScrollView//following-sibling::android.widget.TextView)[9]")
    private WebElement addLabel;

    @iOSXCUITFindBy(accessibility = "add_label")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"event label icon\"]/following-sibling::android.widget.TextView")
    private WebElement overviewLabel;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"event label icon\"]//following-sibling::android.widget.TextView")
    private WebElement getSessionLabel;

    @iOSXCUITFindBy(accessibility = "guest_name")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/customer_name\")")
    private WebElement guestName;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/customer_name\").instance(0)")
    private WebElement sessionGuestName1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"select_guests\"]/following-sibling::XCUIElementTypeTable/child::XCUIElementTypeCell[2]/descendant::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/customer_name\").instance(1)")
    private WebElement guestName2;

    @iOSXCUITFindBy(accessibility = "email")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"customer_name\"])[2]")
    private WebElement email;

    @iOSXCUITFindBy(accessibility = "address")
    @AndroidFindBy(xpath = "test")
    private WebElement address;

    @iOSXCUITFindBy(accessibility = "customer_address")
    @AndroidFindBy(xpath = "test")
    private WebElement customerAddress;

    @iOSXCUITFindBy(accessibility = "select_location")
    @AndroidFindBy(xpath = "test")
    private WebElement selectLocation;

    @iOSXCUITFindBy(accessibility = "link")
    @AndroidFindBy(xpath = "test")
    private WebElement locationLink;

    @iOSXCUITFindBy(accessibility = "join")
    @AndroidFindBy(xpath = "test")
    private WebElement joinButton;

    @iOSXCUITFindBy(accessibility = "share_location")
    @AndroidFindBy(xpath = "test")
    private WebElement shareLocation;

    @iOSXCUITFindBy(accessibility = "notes_info")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/notes\")")
    private WebElement notes;

    @iOSXCUITFindBy(accessibility = "notes_info")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/notes\")")
    private WebElement getSessionNotes;

    @iOSXCUITFindBy(accessibility = "booked_from")
    @AndroidFindBy(xpath = "(//android.widget.ScrollView//following-sibling::android.widget.TextView)[12]")
    private WebElement bookedFrom;

    @iOSXCUITFindBy(accessibility = "calendar_name")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/calendar_name\")")
    private WebElement calendarName;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/calendar_name\")")
    private WebElement getSessionCalendarName;

    @iOSXCUITFindBy(accessibility = "booking_id")
    @AndroidFindBy(xpath = "(//android.widget.ScrollView//following-sibling::android.widget.TextView)[13]")
    private WebElement bookingId;

    @iOSXCUITFindBy(accessibility = "copy")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='copy button']")
    private WebElement copyBookingId;

    @iOSXCUITFindBy(accessibility = "Delete")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/delete\")")
    private WebElement deleteButton;

    @iOSXCUITFindBy(accessibility = "Yes, delete")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Yes, delete\"]")
    private WebElement deleteConfirmationButton;

    @iOSXCUITFindBy(accessibility = "Overview")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/event_layout\")")
    private WebElement overView;

    public void clickOnOverView() {
        tap(overView, "OverView");
    }

    public void clickOnBackButton() {
        tap(back, "Back");
    }

    public void clickOnEditButton() {
        tap(edit, "Edit");
    }

    public void clickOnMoreButton() {
        tap(more, "More");
    }

    public void clickOnDetailsButton() {
        tap(details, "Details");
    }

    public void clickOnPaymentButton() {
        tap(payment, "Payment");
    }

    public String[] getAppointmentName(String appointmentNameType) {
        return getText(AppointmentName, appointmentNameType);
    }

    public String[] getCurrency() {
        return getText(currency, "Currency");
    }

    public String[] getCost() {
        String[] costText = new String[2];
        costText = getText(cost, "Cost");
        if (platform.equalsIgnoreCase("android")) {
            try {
                cost.isDisplayed();
                costText[1] = getCurrency()[1] + costText[1];
                return costText;
            } catch (Exception e) {
                logInfo("Cost is not present on the overview page");
            }
        }
        if (Objects.equals(costText[1], "")) {
            costText = new String[]{"Cost", "0"}; // Assign default value if cost is not present
        }

        return costText;
    }

    public String[] getDuration() {
        String[] textArray = getText(duration, "Duration"); // Assuming this returns a String[]
        String text = textArray[1]; // Extracting the second element
        if (platform.equalsIgnoreCase("iOS")) {
            return textArray;
        } else {
            String[] parts = text.split(": ");
            String parts1 = parts[parts.length - 1]; // Extract the last part (e.g., "15 minutes")
            return new String[]{textArray[0], parts1};
        }
    }

    public String[] getBuffer() {
        String[] bufferText = new String[2];
        bufferText = getText(buffer, "Buffer Time");
        if (Objects.equals(bufferText[1], "")) {
            bufferText = new String[]{"Buffer Time", "0"}; // Assign default value if buffer is not present
        }
        return bufferText;
    }

    public String[] getSeats() {
        String[] textArray = getText(seats, "Seats"); // Assuming this returns a String[]
        String text = textArray[1];
        if (platform.equalsIgnoreCase("iOS")) {
            return textArray;
        } else {
            String[] parts = text.split(": ");
            String parts1 = parts[parts.length - 1];
            return new String[]{textArray[0], parts1};
        }
    }

    public String[] getRepeatInfo() {
        String[] repeatText = new String[2];
        repeatText = getText(repeatInfo, "Repeat Info");
        if (Objects.equals(repeatText[1], "")) {
            repeatText = new String[]{"Repeat Info", "Does not repeat"}; // Assign default value repeat info is not present
        }
        return repeatText;
    }

    public String[] getDateAndTime() {
        return getText(dateAndTime, "Date and Time");
    }

    public String[] getSessionDateAndTime() {
        return getText(sessionDateAndTime, "Date and Time");
    }

    public String[] getGuestName() {
        return getText(guestName, "Guest Name1");
    }

    public String[] getGuestName1() {
        return getText(guestName, "Guest Name1");
    }

    public String[] getSessionGuestName1() {
        return getText(sessionGuestName1, "Guest Name1");
    }

    public String[] getGuestName2() {
        return getText(guestName2, "Guest Name2");
    }

    public String[] getEmail() {
        return getText(email, "Email");
    }

    public String[] getAddress() {
        return getText(address, "Address");
    }

    public String[] getCustomerAddress() {
        return getText(customerAddress, "Customer Address");
    }

    public String[] getSelectLocation() {
        return getText(selectLocation, "Select Location");
    }

    public String[] getLocationLink() {
        return getText(locationLink, "Location Link");
    }

    public String[] getJoinButton() {
        return getText(joinButton, "Join");
    }

    public String[] getShareLocation() {
        return getText(shareLocation, "Share Location");
    }

    public String[] getNotes() {
        return getText(notes, "Notes");
    }

    public String[] getSessionNotes() {
        return getText(getSessionNotes, "Notes");
    }

    public String[] getLabel() {
        return getText(overviewLabel, "Label");
    }

    public String[] getSessionLabel() {
        return getText(getSessionLabel, "Label");
    }

    public String[] getCalendarName() {
        return getText(calendarName, "Calendar Name");
    }

    public String[] getSessionCalendarName() {
        return getText(getSessionCalendarName, "Calendar Name");
    }

    public void clickOnDeleteButton() {
        tap(deleteButton, "Delete");
    }

    public String[] getBookingId() {
        String[] bookingText = new String[2];
        bookingText = getText(bookingId, "Booking ID");
        if (bookingText.length > 1 && bookingText[1].contains("Booking ID")) { // Ensure the array has enough elements
            bookingText = new String[]{"Booking ID", bookingText[1].split(": ")[1]}; // Extract the booking ID
        }
        return bookingText;
    }

    public void clickOnDeleteConfirmationButton() {
        tap(deleteConfirmationButton, "Delete Confirmation Button");
    }

    public void getOverviewPageDetails(String appointmentType, String appointmentName) {
        String content;
        Markup m;
        contentBuilder = new StringBuilder();
        addDetails(getAppointmentName("Name"), overviewPageDetail);
        if (appointmentType.equalsIgnoreCase("class") || appointmentType.equalsIgnoreCase("appointment")) {
            addDetails(getCost(), overviewPageDetail);
            addDetails(getDuration(), overviewPageDetail);
            addDetails(getBuffer(), overviewPageDetail);
        }
        if (appointmentType.equalsIgnoreCase("class")) {
            addDetails(getSeats(), overviewPageDetail);
        }
        addDetails(getRepeatInfo(), overviewPageDetail);
        addDetails(getDateAndTime(), overviewPageDetail);
        if (appointmentType.equalsIgnoreCase("class")) {
            addDetails(getGuestName1(), overviewPageDetail);
            addDetails(getGuestName2(), overviewPageDetail);
        } else if (appointmentType.equalsIgnoreCase("appointment")) {
            addDetails(getGuestName1(), overviewPageDetail);
        }
        addDetails(getNotes(), overviewPageDetail);
        if (appointmentType.equalsIgnoreCase("class") || appointmentType.equalsIgnoreCase("appointment")) {
            addDetails(getLabel(), overviewPageDetail);
        }
        addDetails(getCalendarName(), overviewPageDetail);
        if (rtm) {
            if (appointmentType.equalsIgnoreCase("appointment")) {
                addDetails(getBookingId(), overviewPageDetail);
            }
        }
        content = contentBuilder.toString();
        m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }

    public void validateAppointmentDetails(String appointmentType, String appointmentName) throws InterruptedException {
        //clickOnOverView();
        if (platform.equalsIgnoreCase("Android") && appointmentType.equalsIgnoreCase("class")) {
            getAndroidClassOverview();
        } else {
            getOverviewPageDetails(appointmentType, appointmentName);
        }
        isValidated = validateOverviewDetails();
    }

    public boolean validateOverviewDetails() {
        return validate(summaryPageDetail, overviewPageDetail, "Summary", "Overview");
    }

    public void openAppointmentOverview(String customerName1) throws InterruptedException {
        if (platform.equalsIgnoreCase("iOS")) {
            clickOnOverView();
        } else {
            hamburgerMenuPage = new HamburgerMenuPage(driver);
            calendarPage = new CalendarPage(driver);
            hamburgerMenuPage.clickHamburgerMenuButton();
            String staffname = summaryPageDetail.get("Calendar Name");
            hamburgerMenuPage.switchToAndroidStaffCalendar(staffname);
            calendarPage.clickOnAppointment(customerName1);
        }

    }

    public void getAndroidClassOverview() {
        String content;
        Markup m;
        contentBuilder = new StringBuilder();
        addDetails(getAppointmentName("Name"), overviewPageDetail);
        addDetails(getCost(), overviewPageDetail);
        addDetails(getDuration(), overviewPageDetail);
        addDetails(getBuffer(), overviewPageDetail);
        addDetails(getSeats(), overviewPageDetail);
        addDetails(getRepeatInfo(), overviewPageDetail);
        addDetails(getSessionDateAndTime(), overviewPageDetail);
        addDetails(getSessionGuestName1(), overviewPageDetail);
        addDetails(getGuestName2(), overviewPageDetail);
        addDetails(getSessionNotes(), overviewPageDetail);
        addDetails(getSessionLabel(), overviewPageDetail);
        addDetails(getSessionCalendarName(), overviewPageDetail);
        content = contentBuilder.toString();
        m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }

}







