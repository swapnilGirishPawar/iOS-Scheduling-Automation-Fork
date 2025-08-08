package Pages.Contacts;

import BaseClass.Config;
import Pages.Calendar.*;
import Utils.CommonUtils;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;
import java.util.Map;


public class ContactOverviewPage extends CommonUtils {
    private final AppiumDriver driver;
    private CalendarPage calendarPage;
    private SelectServicePage selectServicePage;
    private SelectDateAndTimePage selectDateAndTimePage;
    private SelectCalenderPage selectCalendarPage;
    private SelectGuestPage selectGuestPage;
    private SummaryPage summaryPage;
    String platform;

    public ContactOverviewPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        calendarPage = new CalendarPage(driver);
        selectServicePage = new SelectServicePage(driver);
        selectDateAndTimePage = new SelectDateAndTimePage(driver);
        selectCalendarPage = new SelectCalenderPage(driver);
        selectGuestPage = new SelectGuestPage(driver);
        summaryPage = new SummaryPage(driver);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "services")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Services\"]")
    private WebElement services;

    @iOSXCUITFindBy(accessibility = "Time off")
    @AndroidFindBy(xpath = "test")
    private WebElement timeOff;
    @iOSXCUITFindBy(accessibility = "close")
    private WebElement appointmentCtaPopupClose;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/back")
    private WebElement contactBack;

    @iOSXCUITFindBy(accessibility = "edit")
    @AndroidFindBy(xpath = "test")
    private WebElement contactEdit;

    @iOSXCUITFindBy(accessibility = "options")
    @AndroidFindBy(xpath = "test")
    private WebElement contactThreedotMenu;

    @iOSXCUITFindBy(accessibility = "name")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/name")
    private WebElement contactName;

    @iOSXCUITFindBy(accessibility = "appointments_cta")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/appointment_cta")
    private WebElement contactAppointmentsCta;

    @iOSXCUITFindBy(accessibility = "chat_cta")
    @AndroidFindBy(xpath = "test")
    private WebElement contactChatCta;

    @iOSXCUITFindBy(accessibility = "call_cta")
    @AndroidFindBy(xpath = "test")
    private WebElement contactCallCta;

    @iOSXCUITFindBy(accessibility = "email_cta")
    @AndroidFindBy(xpath = "test")
    private WebElement contactEmailCta;

    @iOSXCUITFindBy(accessibility = "phone_number")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/phone_number")
    private WebElement contactPhoneNumber;

    @iOSXCUITFindBy(accessibility = "phone_number_trailing_btn")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/phone_trailing_btn")
    private WebElement contactPhoneNumbermore;

    @iOSXCUITFindBy(accessibility = "email")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/email")
    private WebElement contactEmail;

    @iOSXCUITFindBy(accessibility = "email_trailing_btn")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/email_trailing_btn")
    private WebElement contactEmailMore;

    @iOSXCUITFindBy(accessibility = "company")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/company")
    private WebElement contactCompany;

    @iOSXCUITFindBy(accessibility = "address")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/address")
    private WebElement contactAddress;

    @iOSXCUITFindBy(accessibility = "website")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/website")
    private WebElement contactWebsite;

    @iOSXCUITFindBy(accessibility = "instagram")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/instagram")
    private WebElement contactInstagram;

    @iOSXCUITFindBy(accessibility = "twitter")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/twitter")
    private WebElement contactTwitter;

    @iOSXCUITFindBy(accessibility = "facebook")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/facebook")
    private WebElement contactFacebook;

    @iOSXCUITFindBy(accessibility = "youtube")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/youtube")
    private WebElement contactYoutube;

    @iOSXCUITFindBy(accessibility = "linkedin")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/linkedin")
    private WebElement contactLinkedin;

    @iOSXCUITFindBy(accessibility = "notes")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/notes")
    private WebElement contactNotes;

    @iOSXCUITFindBy(accessibility = "notes_trailing_btn")
    @AndroidFindBy(xpath = "test")
    private WebElement contactNotesEdit;

    @iOSXCUITFindBy(accessibility = "send button")
    @AndroidFindBy(xpath = "test")
    private WebElement contactNotesSend;

    @iOSXCUITFindBy(accessibility = "Appointments")
    @AndroidFindBy(xpath = "test")
    private WebElement contactAppointments;

    @iOSXCUITFindBy(accessibility = "Updates")
    @AndroidFindBy(xpath = "test")
    private WebElement contactUpdates;

    @iOSXCUITFindBy(accessibility = "chevron_left_large")
    @AndroidFindBy(xpath = "test")
    private WebElement contactAppointmentHistoryBack;

    @iOSXCUITFindBy(accessibility = "Book")
    @AndroidFindBy(xpath = "test")
    private WebElement contactBookNow;

    @iOSXCUITFindBy(accessibility = "All")
    @AndroidFindBy(xpath = "test")
    private WebElement appointmentHistoryAll;

    @iOSXCUITFindBy(accessibility = "Upcoming")
    @AndroidFindBy(xpath = "test")
    private WebElement appointmentHistoryUpcoming;

    @iOSXCUITFindBy(accessibility = "Completed")
    @AndroidFindBy(xpath = "test")
    private WebElement appointmentHistoryCompleted;

    @iOSXCUITFindBy(accessibility = "No appointments to display")
    @AndroidFindBy(xpath = "test")
    private WebElement appointmentHistoryNoAppointments;

    @iOSXCUITFindBy(accessibility = "Book appointment")
    @AndroidFindBy(xpath = "test")
    private WebElement appointmentHistoryBookAppointment;

    @iOSXCUITFindBy(accessibility = "search")
    @AndroidFindBy(xpath = "test")
    private WebElement contactSearch;

    @iOSXCUITFindBy(accessibility = "Cancel")
    @AndroidFindBy(xpath = "test")
    private WebElement cancelSearch;

    @iOSXCUITFindBy(accessibility = "Hmm, no results")
    @AndroidFindBy(xpath = "test")
    private WebElement contactNoResults;

    @iOSXCUITFindBy(accessibility = "clear")
    @AndroidFindBy(xpath = "test")
    private WebElement contactClearSearch;

    @iOSXCUITFindBy(accessibility = "options")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/more")
    private WebElement threeDot;

    @iOSXCUITFindBy(accessibility = "delete")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/bottom_sheet_item")
    private WebElement delete;

    @iOSXCUITFindBy(accessibility = "block_customer")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Block customer\"]")
    private WebElement blockCustomer;

    @iOSXCUITFindBy(accessibility = "unblock_customer")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Unblock customer\"]")
    private WebElement unblockCustomer;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Block customers\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.adaptavant.setmore:id/title\"]")
    private WebElement upgradePopupTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"blockCustomerCoverIphone\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"It's automatic\"]")
    private WebElement upgradePopupCoverPhoto;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"interface-close\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Bottom sheet header trailing icon\"]")
    private WebElement UpgradePopupClose;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Upgrade now\"]")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/bc_upgrade_now\"]")
    private WebElement upgradeNow;

    @iOSXCUITFindBy(accessibility = "yes,_delete")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/yes_delete")
    private WebElement deleteInformation;

    @iOSXCUITFindBy(accessibility = "confirm")
    @AndroidFindBy(id = "android:id/button1")
    private WebElement deleteConfirmation;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"yes,_block\"]")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/yes_block\"]")
    private WebElement blockConfirmation;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"yes,_unblock\"]")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/yes_unblock\"]")
    private WebElement unblockConfirmation;

    @iOSXCUITFindBy(accessibility = "tag")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Blocked\"]")
    private WebElement blockedTag;


    @iOSXCUITFindBy(accessibility = "Hmm, no results")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/search_empty")
    private WebElement noResults;

    @iOSXCUITFindBy(accessibility = "Cancel")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/cancel")
    private WebElement Cancel;

    @iOSXCUITFindBy(accessibility = "permission")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/permission")
    private WebElement permission;

    @iOSXCUITFindBy(accessibility = "about_me")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/about_me")
    private WebElement aboutMe;

    @iOSXCUITFindBy(accessibility = "designation")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/designation")
    private WebElement designation;

    @iOSXCUITFindBy(accessibility = "hours")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/hours")
    private WebElement workingHoursOverview;

    @iOSXCUITFindBy(accessibility = "delete")
    @AndroidFindBy(accessibility = "Delete")
    private WebElement deleteStaffProfile;

    public void tapOnServices() {
        tap(services, "Services");
    }

    public void tapOnContactBackButton() {
        tap(contactBack, "Contact Back");
    }

    public void tapOnContactEditButton() {
        tap(contactEdit, "Contact Edit");
    }

    public void tapOnContactThreeDotMenu() {
        tap(contactThreedotMenu, "Contact Three Dot Menu");
    }

    public void tapOnContactAppointmentsCTA() {
        tap(contactAppointmentsCta, "Contact Appointments CTA");
    }

    public void tapOnAppointmentCtaPopupClose() {
        tap(appointmentCtaPopupClose, "Appointment CTA Popup Close");
    }

    public void tapOnContactChatCTA() {
        tap(contactChatCta, "Contact Chat CTA");
    }

    public void tapOnContactCallCTA() {
        tap(contactCallCta, "Contact Call CTA");
    }

    public void tapOnContactEmailCTA() {
        tap(contactEmailCta, "Contact Email CTA");
    }

    public void tapOnContactNotesEdit() {
        tap(contactNotesEdit, "Contact Notes Edit");
    }

    public void tapOnContactNotesSend() {
        tap(contactNotesSend, "Contact Notes Send");
    }

    public void tapOnContactAppointments() {
        tap(contactAppointments, "Contact Appointments");
    }

    public void tapOnContactUpdates() {
        tap(contactUpdates, "Contact Updates");
    }

    public void contactSearch() {
        tap(contactSearch, "Contact Search");
    }

    public void cancelSearch() {
        tap(cancelSearch, "Cancel Search");
    }

    public void contactNoRsults() {
        tap(contactNoResults, "Contact No Results");
    }

    public void contactClearSearch() {
        tap(contactClearSearch, "Contact Clear Search");
    }

    public String[] getContactName() {
        return getText(contactName, "Name");
    }

    public String[] getContactPhoneNumber() {
        return getText(contactPhoneNumber, "Phone number");
    }

    public String[] getContactEmail() {
        return getText(contactEmail, "Email");
    }

    public String[] getDesignation() {
        return getText(designation, "Designation");
    }

    public String[] getContactCompany() {
        return getText(contactCompany, "Company");
    }

    public String[] getContactAddress() {
        return getText(contactAddress, "Address");
    }

    public String[] getContactWebsite() {
        return getText(contactWebsite, "Website");
    }

    public String[] getContactInstagram() {
        return getText(contactInstagram, "Instagram");
    }

    public String[] getContactTwitter() {
        return getText(contactTwitter, "Twitter");
    }

    public String[] getContactFacebook() {
        return getText(contactFacebook, "Facebook");
    }

    public String[] getContactYoutube() {
        return getText(contactYoutube, "Youtube");
    }

    public String[] getContactLinkedin() {
        return getText(contactLinkedin, "Linkedin");
    }

    public String[] getContactNotes() {
        return getText(contactNotes, "Notes");
    }

    public String[] getAboutMe() {
        return getText(aboutMe, "About Me");
    }

    public String[] getPermission() {
        return getText(permission, "Permission");
    }

    public void clickThreeDot() {
        tap(threeDot, "Three Dots");
    }

    public void clickDelete(String contactType) {
        if (contactType.equalsIgnoreCase("Customer")) {
            tap(delete, "Delete");
        } else {
            tap(deleteStaffProfile, "Delete Staff Profile");
        }
    }

    public void clickBlockCustomer() {
        tap(blockCustomer, "Block Customer");
    }

    public void clockUnblockCustomer() {
        tap(unblockCustomer, "Unblock Customer");
    }

    public void clickOnUpgradeNowButton() {
        tap(upgradeNow, "Upgrade Now");
    }

    public void clickDeleteConfirm() {
        if (platform.equalsIgnoreCase("iOS")) {
            tap(delete, "Delete Confirmation");
        } else if (platform.equalsIgnoreCase("Android")) {
            tap(deleteConfirmation, "Delete Confirmation");
        }

    }

    public void clickDeleteInformation() {
        tap(deleteInformation, "Delete Information");
    }

    public void customerDeleteValidation(String contactType) {
        if (contactType.equalsIgnoreCase("Customer")) {
            if (isElementDisplayed(noResults)) {
                passMessage("Customer deleted successfully.");
            } else {
                node.fail("Customer still not deleted");
            }
        } else if (contactType.equalsIgnoreCase("Staff")) {
            if (isElementDisplayed(noResults)) {
                passMessage("Staff deleted successfully.");
            } else {
                node.fail("Staff still not deleted");
            }
        }
    }

    public void clickCancel() {
        tap(Cancel, "Cancel");
    }

    public void getContactOverviewPageDetails(String contactType) {
        contentBuilder = new StringBuilder();
        String heading = "** " + contactType + " details" + " **"; // Markdown bold
        contentBuilder.append(heading + "\n");

        if (contactType.equalsIgnoreCase("Customer")) {
            addDetails(getContactName(), overviewPageDetail);
            addDetails(getContactPhoneNumber(), overviewPageDetail);
            addDetails(getContactEmail(), overviewPageDetail);
            addDetails(getContactCompany(), overviewPageDetail);
            addDetails(getContactAddress(), overviewPageDetail);
            addDetails(getContactWebsite(), overviewPageDetail);
            addDetails(getContactInstagram(), overviewPageDetail);
            addDetails(getContactTwitter(), overviewPageDetail);
            addDetails(getContactFacebook(), overviewPageDetail);
            addDetails(getContactYoutube(), overviewPageDetail);
            addDetails(getContactLinkedin(), overviewPageDetail);
            addDetails(getContactNotes(), overviewPageDetail);
        } else if (contactType.equalsIgnoreCase("Staff")) {
            if (process.equalsIgnoreCase("Create")) {
                visibilityOfElement(permission, driver);
                addDetails(getContactName(), overviewPageDetail);
                addDetails(getContactEmail(), overviewPageDetail);
                addDetails(getPermission(), overviewPageDetail);
            } else if (process.equalsIgnoreCase("Edit")) {
                visibilityOfElement(permission, driver);
                addDetails(getContactName(), overviewPageDetail);
                addDetails(getContactPhoneNumber(), overviewPageDetail);
                addDetails(getContactEmail(), overviewPageDetail);
                addDetails(getPermission(), overviewPageDetail);
                addDetails(getDesignation(), overviewPageDetail);
                addDetails(getContactWebsite(), overviewPageDetail);
                addDetails(getContactInstagram(), overviewPageDetail);
                addDetails(getContactTwitter(), overviewPageDetail);
                addDetails(getContactFacebook(), overviewPageDetail);
                addDetails(getContactYoutube(), overviewPageDetail);
                addDetails(getContactLinkedin(), overviewPageDetail);
                addDetails(getAboutMe(), overviewPageDetail);

            }
        }
        String content = contentBuilder.toString();
        Markup m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }

    public void validateContactDetails(String contactType) {
        getContactOverviewPageDetails(contactType);
        validateOverviewPageDetails(contactType);

    }

    public void validateStaffOverviewWorkingHours() {

        String expectedStart = CommonUtils.staffWorkingHours.get("StartTime"); // "10:00 AM"
        String expectedEnd = CommonUtils.staffWorkingHours.get("EndTime");     // "4:00 PM"

        // Build expected string format per platform
        String expectedRange = platform.equalsIgnoreCase("iOS")
                ? expectedStart + " to " + expectedEnd          // "10:00 AM to 4:00 PM"
                : expectedStart + " - " + expectedEnd;          // "10:00 AM - 4:00 PM"

        tap(workingHoursOverview, "Working Hours Overview");

        boolean allMatched = true;

        if (platform.equalsIgnoreCase("iOS")) {
            List<WebElement> workingHourLines = driver.findElements(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText"));

            for (WebElement line : workingHourLines) {
                String text = line.getText(); // e.g., "Monday - 10:00 AM to 4:00 PM"
                if (text.matches("^(Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday).*")) {
                    String[] parts = text.split(" - ");
                    if (parts.length == 2) {
                        String day = parts[0].trim();
                        String actualRange = parts[1].trim();

                        if (actualRange.equals(expectedRange)) {
                            passMessage("✅ Working hours match for " + day + ": " + actualRange);
                        } else {
                            allMatched = false;
                            failMessage("❌ Mismatch on " + day + ": expected [" + expectedRange + "] but found [" + actualRange + "]");
                        }
                    }
                }
            }
            tap(workingHoursOverview, "Working Hours Overview");

        } else if (platform.equalsIgnoreCase("Android")) {
            // Get all TextViews with working hours
            List<WebElement> workingHourLines = driver.findElements(By.xpath("//android.widget.TextView[contains(@text, 'AM') or contains(@text, 'PM')]"));

            int dayCounter = 0;
            for (WebElement line : workingHourLines) {
                String actualRange = line.getText().trim(); // e.g., "10:00 AM - 4:00 PM"

                if (actualRange.equals(expectedRange)) {
                    passMessage("✅ Working hours match on day index " + dayCounter + ": " + actualRange);
                } else {
                    allMatched = false;
                    failMessage("❌ Mismatch on day index " + dayCounter + ": expected [" + expectedRange + "] but found [" + actualRange + "]");
                }
                dayCounter++;
                if (dayCounter == 7) break; // Only validate 7 days
            }
            swipeDown((AndroidDriver) driver);
        }

        if (allMatched) {
            System.out.println("🎉 All staff overview working hours match the expected values: " + expectedRange);
        }


    }


    public void validateOverviewPageDetails(String contactType) {
        validateGeneralFields(summaryPageDetail, overviewPageDetail, "Summary", "Overview");
        if (contactType.equalsIgnoreCase("Customer")) {
            validateAddressComponentsInFullAddress(summaryPageDetail, overviewPageDetail, "Summary", "Overview");
        } else {
            node.info("Skipping address validation for Staff overview page as it is not applicable.");
        }

    }

    public void ClickTimeOff() {
        if (timeOff.isDisplayed()) {
            tap(timeOff, "Time Off");
        }
    }

    public void clickBlockConfirmation() {
        tap(blockConfirmation, "Block Confirmation");
    }

    public void clickUnblockConfirmation() {
        tap(unblockConfirmation, "Unblock Confirmation");
    }

    public void verifyBlockedCustomerTagOnOverviewPage() throws InterruptedException {
        if (isDisplayStatus(blockedTag, "Blocked Tag")) {
            passMessage("Blocked tag is visible on Customer overview page. Customer is blocked successfully.");
        } else {
            failMessage("Blocked tag is not visible on Customer overview page.");
            Assert.fail("Blocked tag is not visible on Customer overview page.");
        }
    }

    public void verifyUnblockedCustomerTagOnOverviewPage() throws InterruptedException {
        if (platform.equalsIgnoreCase("Android")) {
            Thread.sleep(500); // Note: This is a workaround for Android to wait for the UI to update after unblocking. #Required
        }
        if (isNotDisplayStatus(blockedTag, "Blocked Tag")) {
            passMessage("Blocked tag is not visible on Customer overview page. Customer is unblocked successfully.");
        } else {
            failMessage("Blocked tag is visible on Customer overview page. Customer is still Blocked.");
            Assert.fail("Blocked tag is visible on Customer overview page. Customer is still Blocked.");
        }
    }

    public void verifyPremiumPopupContent() {
        if (
                isDisplayStatus(upgradePopupTitle, "Upgrade Popup Title") &&
                        isDisplayStatus(upgradePopupCoverPhoto, "Upgrade Popup Cover Photo") &&
                        isDisplayStatus(UpgradePopupClose, "Upgrade Popup Close") &&
                        isDisplayStatus(upgradeNow, "Upgrade Now")) {
            passMessage("Upgrade Popup is displayed properly");
        } else {
            failMessage("Upgrade Popup is not displayed properly");
        }
    }

    public void clickCrossButton() {
        tap(UpgradePopupClose, "Upgrade Popup Close");
    }

    public static boolean validateGeneralFields(Map<String, String> map1, Map<String, String> map2, String page1, String page2) {
        String[] keysToMatch = {
                "Name", "Phone number", "Email", "Company", "Designation", "Permission",
                "Website", "Facebook", "Twitter", "Instagram", "Youtube", "Linkedin", "Notes", "About Me"
        };

        boolean isValidationSuccessful = true;

        for (String key : keysToMatch) {
            String value1 = map1.getOrDefault(key, "").trim();
            String value2 = map2.getOrDefault(key, "").trim();

            if (key.equalsIgnoreCase("Phone number")) {
                value1 = normalizePhoneNumber(value1);
                value2 = normalizePhoneNumber(value2);
            }

            if (!value1.equalsIgnoreCase(value2)) {
                String message = String.format("Mismatch for key '%s': %s = '%s', %s = '%s'",
                        key, page1, value1, page2, value2);
                failMessage(message);
                isValidationSuccessful = false;
            }
        }

        if (isValidationSuccessful) {
            passMessage(String.format("General fields in %s match those in %s.", page1, page2));
        }

        return isValidationSuccessful;
    }

    private static String normalizePhoneNumber(String phone) {

        String digitsOnly = phone.replaceAll("\\D", "");
        if (digitsOnly.length() > 10) {
            return digitsOnly.substring(digitsOnly.length() - 10);
        }

        return digitsOnly;
    }


    public static boolean validateAddressComponentsInFullAddress(Map<String, String> map1, Map<String, String> map2, String page1, String page2) {
        String[] addressComponents = {"address", "city", "state", "pin code"};
        boolean isValidationSuccessful = true;

        String fullAddress = map2.getOrDefault("address", "").toLowerCase();

        for (String key : addressComponents) {
            String component = map1.getOrDefault(key, "").toLowerCase().trim();
            if (!component.isEmpty() && !fullAddress.contains(component)) {
                String message = String.format("Address mismatch: %s value '%s' not found in %s full address: '%s'",
                        key, component, page2, fullAddress);
                failMessage(message);
                isValidationSuccessful = false;
            }
        }

        if (isValidationSuccessful) {
            passMessage(String.format("Address components in %s are present in %s full address.", page1, page2));
        }

        return isValidationSuccessful;
    }

    public void verifyBlockedCustomerTagInAppointmentCreationFlow() {
        tapOnContactAppointmentsCTA();
        calendarPage.clickOnService();
        appointmentType = "service";
        selectServicePage.selectService("create");
        if (platform.equalsIgnoreCase("iOS")) {
            selectCalendarPage.selectStaffCalendar("create");
        }
        selectDateAndTimePage.selectSlot();
        if (isElementDisplayed(summaryPage.blockedTag)) {
            passMessage("Blocked tag is visible on Appointment Summary Page. Customer is blocked successfully.");
        } else {
            failMessage("Blocked tag is not visible on Appointment Summary Page.");
            Assert.fail("Blocked tag is not visible on Appointment Summary Page.");
        }
        summaryPage.clickOnBackButton();
        summaryPage.clickOnDiscardButton();
    }

    public void verifyBlockedCustomerTagNotShowingInAppointmentCreationFlow() {
        tapOnContactAppointmentsCTA();
        calendarPage.clickOnService();
        appointmentType = "service";
        selectServicePage.selectService("create");
        if (platform.equalsIgnoreCase("iOS")) {
            selectCalendarPage.selectStaffCalendar("create");
        }
        selectDateAndTimePage.selectSlot();
        if (isNotDisplayStatus(blockedTag, "Blocked Tag")) {
            passMessage("Blocked tag is not visible on Appointment Summary Page. Customer is Unblocked successfully.");
        } else {
            failMessage("Blocked tag is visible on Appointment Summary Page. Customer is Still Blocked.");
            Assert.fail("Blocked tag is visible on Appointment Summary Page. Customer is Still Blocked.");
        }
        summaryPage.clickOnBackButton();
        summaryPage.clickOnDiscardButton();
    }
}
