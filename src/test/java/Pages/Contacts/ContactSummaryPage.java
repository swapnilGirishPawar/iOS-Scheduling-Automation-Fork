package Pages.Contacts;

import BaseClass.Config;
import Utils.CommonUtils;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.*;

import static Pages.Settings.SettingsPage.scrollToElement;

public class ContactSummaryPage extends CommonUtils {
    AppiumDriver driver;
    public String blockedCustomerName;
    public static String createdCustomerName;
    String ContactType;
    String platform;
    String staffPermission;

    public ContactSummaryPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "No customers to display")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.adaptavant.setmore:id/placeholder_normal\"]")
    public WebElement noCustomersToDisplay;

    @iOSXCUITFindBy(accessibility = "You")
    @AndroidFindBy(accessibility = "Test")
    public WebElement loggedInUser;

    @iOSXCUITFindBy(accessibility = "customers_tab")
    @AndroidFindBy(accessibility = "Customers")
    private WebElement customersTab;

    @iOSXCUITFindBy(accessibility = "Add new customer")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add new customer\"]")
    private WebElement addNewCustomer;

    @iOSXCUITFindBy(accessibility = "Add manually")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/txt_add_manually")
    private WebElement addManually;

    @iOSXCUITFindBy(accessibility = "name")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/name")
    private WebElement customerName;

    @iOSXCUITFindBy(accessibility = "phone_number_leading_btn")
    @AndroidFindBy(accessibility = "Flags")
    private WebElement countryCode;

    @iOSXCUITFindBy(accessibility = "search")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement countrySearch;

    @iOSXCUITFindBy(accessibility = "United States")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"United States\"]")
    private WebElement UnitedStates;

    @iOSXCUITFindBy(accessibility = "India")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"India\"]")
    private WebElement india;

    @iOSXCUITFindBy(accessibility = "phone_number")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/phone_number")
    private WebElement phoneNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Email\"]/following-sibling::XCUIElementTypeTextField | //XCUIElementTypeTextField[@name=\"email\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/email")
    private WebElement email;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    private WebElement staffEmail;

    @iOSXCUITFindBy(accessibility = "company_name")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/company")
    private WebElement companyName;

    @iOSXCUITFindBy(accessibility = "country")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/country")
    private WebElement countryDropDown;

    @iOSXCUITFindBy(accessibility = "address")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/address")
    private WebElement address;

    @iOSXCUITFindBy(accessibility = "city")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/city")
    private WebElement city;

    @iOSXCUITFindBy(accessibility = "state")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/state")
    private WebElement state;

    @AndroidFindBy(xpath = "(//android.widget.TextView)[5]")
    private WebElement randomStatePicker;

    @iOSXCUITFindBy(accessibility = "pin_code")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/zip")
    private WebElement pinCode;

    @iOSXCUITFindBy(accessibility = "zip_code")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/zip")
    private WebElement zipCode;

    @iOSXCUITFindBy(accessibility = "notes")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/notes")
    private WebElement notes;

    @iOSXCUITFindBy(accessibility = "Add Field")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/add_field")
    private WebElement addField;

    @iOSXCUITFindBy(accessibility = "phone_number")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Phone number\"]")
    private WebElement extraPhoneNumber;

    @iOSXCUITFindBy(accessibility = "email_address")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Email address\"]")
    private WebElement extraEmailAddress;

    @iOSXCUITFindBy(accessibility = "website_or_social")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Website or social\"]")
    private WebElement websiteOrSocial;

    @iOSXCUITFindBy(accessibility = "website")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Website\"]")
    private WebElement website;

    @AndroidFindBy(id = "com.adaptavant.setmore:id/website")
    private WebElement websiteField;

    @iOSXCUITFindBy(accessibility = "facebook")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Facebook\"]")
    private WebElement facebook;

    @AndroidFindBy(id = "com.adaptavant.setmore:id/facebook")
    private WebElement facebookField;

    @iOSXCUITFindBy(accessibility = "twitter")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Twitter\"]")
    private WebElement twitter;

    @AndroidFindBy(id = "com.adaptavant.setmore:id/twitter")
    private WebElement twitterField;

    @iOSXCUITFindBy(accessibility = "instagram")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Instagram\"]")
    private WebElement instagram;

    @AndroidFindBy(id = "com.adaptavant.setmore:id/instagram")
    private WebElement instagramField;

    @iOSXCUITFindBy(accessibility = "youtube")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Youtube\"]")
    private WebElement youtube;

    @AndroidFindBy(id = "com.adaptavant.setmore:id/youtube")
    private WebElement youTubeField;

    @iOSXCUITFindBy(accessibility = "linkedin")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"LinkedIn\"]")
    private WebElement linkedin;

    @AndroidFindBy(id = "com.adaptavant.setmore:id/linkedin")
    private WebElement linkedinField;

    @iOSXCUITFindBy(accessibility = "Cancel")
    @AndroidFindBy(accessibility = "Close sheet")
    private WebElement cancel;

    @iOSXCUITFindBy(accessibility = "Save")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/save")
    private WebElement save;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "GO BACK")
    private WebElement back;

    @AndroidFindBy(accessibility = "back icon")
    private WebElement androidBackIcon;

    @iOSXCUITFindBy(accessibility = "search")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/search")
    private WebElement search;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"guest_name\"])[1]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/first_and_last_name")
    public WebElement contactName;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Add customer\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Add customer')]")
    public WebElement customerPageTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Add team member\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Add team member')]")
    public WebElement addStaffTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"chevron_left_large\"]")
    @AndroidFindBy(accessibility = "Back icon")
    public WebElement backArrowButton;

    @iOSXCUITFindBy(accessibility = "edit")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/edit")
    private WebElement edit;

    @iOSXCUITFindBy(accessibility = "Add team member")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/add_team_member")
    private WebElement addTeamMember;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Full name\"]/following-sibling::XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    private WebElement fullName;

    @iOSXCUITFindBy(accessibility = "Permission level")
    @AndroidFindBy(xpath = "(//android.widget.EditText)[3]")
    private WebElement permissionDropdown;

    @iOSXCUITFindBy(accessibility = "No access")
    @AndroidFindBy(accessibility = "test")
    private WebElement noAccess;

    @iOSXCUITFindBy(accessibility = "Standard")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Standard\"]")
    private WebElement standard;

    @iOSXCUITFindBy(accessibility = "Enhanced")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Enhanced\"]")
    private WebElement enhanced;

    @iOSXCUITFindBy(accessibility = "Admin")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Admin\"]")
    private WebElement admin;

    @iOSXCUITFindBy(accessibility = "Add")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add\"]")
    private WebElement add;

    @iOSXCUITFindBy(accessibility = "designation")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/designation")
    private WebElement designation;

    @iOSXCUITFindBy(accessibility = "about_me")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/about_me")
    private WebElement aboutMe;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Permission level']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(accessibility = "(//android.widget.EditText)[3]")
    private WebElement permission;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Return\"]")
    @AndroidFindBy(accessibility = "test")
    private WebElement returnButton;

    @iOSXCUITFindBy(accessibility = "Working hours")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/working_hours")
    private WebElement workingHours;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"8:00 AM\"])[1]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/monday_start_0")
    private WebElement workingHoursStartTime;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"5:00 PM\"])[1]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/monday_end_0")
    private WebElement workingHoursEndTime;

    @iOSXCUITFindBy(accessibility = "choose")
    @AndroidFindBy(id = "android:id/button1")
    private WebElement setWorkingHourTime;

    @iOSXCUITFindBy(accessibility = "Apply to all")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/apply_to_all")
    private WebElement applyToAll;

    @iOSXCUITFindBy(accessibility = "save")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/save")
    private WebElement saveButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeSearchField[@name=\"search\"])[2]")
    private WebElement countrySearchForAddress;

    @iOSXCUITFindBy(accessibility = "sat")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"selection\"])[6]")
    private WebElement saturday;

    @iOSXCUITFindBy(accessibility = "sun")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"selection\"])[7]")
    private WebElement sunday;

    public String[] getPermissionType() {
        return getText(permission, "Permission Type");
    }

    public void clickAddTeamMember() {
        tap(addTeamMember, "Add Team Member");
    }

    public String enterFullName() {
        createdCustomerName = randomFullName();
        input(fullName, createdCustomerName, "Full Name");
        return createdCustomerName;
    }

    public void clickPermissionDropdown() {
        tap(permissionDropdown, "Permission Dropdown");
    }

    public void clickOnWorkingHours() {
        tap(workingHours, "Working Hours");
    }

    public void selectWorkingHoursStartTime() {
        tap(workingHoursStartTime, "Working Hours Start Time");
    }

    public void selectWorkingHoursEndTime() {
        tap(workingHoursEndTime, "Working Hours End Time");
    }

    public void clickSetWorkingHourTime() {
        tap(setWorkingHourTime, "Set Working Hour Time");
    }

    public void clickApplyToAll() {
        tap(applyToAll, "Apply to All");
    }

    public void enableSaturdayWorking() {
        tap(saturday, "Saturday");
    }

    public void enableSundayWorking() {
        tap(sunday, "Sunday");
    }

    public String selectPermissionType() {
        List<String> permissionList = new ArrayList<String>(Arrays.asList("Standard", "Enhanced", "Admin"));
        Random rand = new Random();
        int randomIndex = rand.nextInt(permissionList.size());
        System.out.println(randomIndex);
        staffPermission = permissionList.get(randomIndex);
        System.out.println(permission);
        if (staffPermission.equalsIgnoreCase("Standard")) {
            tap(standard, "Standard");
        } else if (staffPermission.equalsIgnoreCase("Enhanced")) {
            tap(enhanced, "enhanced");
        } else {
            tap(admin, "admin");
        }
        return staffPermission;
    }

    public String[] getAndroidStaffPermission() {
        String[] permissions = new String[2];
        permissions[0] = "Permission";  // same key/label
        permissions[1] = staffPermission + " (pending)";
        return permissions;
    }

    public void clickAdd() {
        tap(add, "Add");
    }

    public void enterDesignation() {
        input(designation, jobTitle(), "Designation");
    }

    public void enterAboutMe() {
        input(aboutMe, eventTitle(), "About Me");
    }

    public void clickReturnButton() {
        if (platform.equalsIgnoreCase("iOS")) {
            tap(returnButton, "Return Button");
        } else {
            System.out.println("For android return button is not needed!!");
        }
    }


    public void clickCustomersTab() {
        tap(customersTab, "Customers Tab");
    }

    public void clickAddNewCustomer() {
        tap(addNewCustomer, "Add New Customer");
    }

    public void clickAddManually() {
        tap(addManually, "Add Manually");
    }

    public String enterCustomerName() {
        createdCustomerName = randomFullName();
        input(customerName, createdCustomerName, "Customer Name");
        return createdCustomerName;
    }

    public void clickCountryCode() {
        tap(countryCode, "Country Code");
    }

    public void enterCountrySearch(String operationType) {
        try {
            if (operationType.equalsIgnoreCase("Create")) {
                input(countrySearch, "India", "Country Search");
            } else {
                input(countrySearch, "United States", "Country Search");
            }
        } catch (Exception e) {
            System.out.println("Country Search field not found");
        }
    }


    public void clickIndia() {
        tap(india, "India");
    }

    public void clickUnitedStates() {
        tap(UnitedStates, "United States");
    }

    public void enterPhoneNumber(String operationType) {
        if (operationType.equalsIgnoreCase("Create")) {
            input(phoneNumber, randomPhoneNumber(), "Phone Number");
        } else {
            input(phoneNumber, usRandomPhoneNumber(), "Phone Number");
        }
    }

    public void enterEmail() {
        try {
            input(email, randomEmail(), "Email");
        } catch (Exception e) {
            input(staffEmail, randomEmail(), "Staff Email");
        }
    }

    public void enterCompanyName() {
        input(companyName, randomCompany(), "Company Name");
    }

    public void clickCountryDropDown() {
        tap(countryDropDown, "Country DropDown");
    }

    public void enterAddress() {
        input(address, randomAddress(), "Address");
    }

    public void enterCity() {
        input(city, randomCity(), "City");
    }

    public void enterState() {
        if (platform.equalsIgnoreCase("iOS")) {
            input(state, randomCity(), "State");
        } else {
            scrollToElement((AndroidDriver) driver, "State");
            tap(state, "State");
            tap(randomStatePicker, "Random State Picker");
        }
    }

    public void enterPinCode(String operationType) {
        if (platform.equalsIgnoreCase("Android")) {
            if (operationType.equalsIgnoreCase("Create")) {
                scrollToElement((AndroidDriver) driver, "PIN code");
                input(pinCode, randomPostalCode(), "Pin Code");
            } else {
                input(zipCode, randomPostalCode(), "Zip Code");
            }
        } else {
            if (operationType.equalsIgnoreCase("Create")) {
                input(pinCode, randomPostalCode(), "Pin Code");
            } else {
                swipeUp(driver);
                input(zipCode, randomPostalCode(), "Zip Code");
            }
        }
    }

    public void enterNotes() {
        if (platform.equalsIgnoreCase("Android")) {
            scrollToElement((AndroidDriver) driver, "Notes");
            input(notes, eventTitle(), "Notes");
        } else {
            input(notes, eventTitle(), "Notes");
        }
    }

    public void clickAddField() {
        if (platform.equalsIgnoreCase("iOS")) {
            tap(addField, "Add Field");
        } else {
            swipeUp((AndroidDriver) driver);
            visibilityOfElement(addField, driver);
            tap(addField, "Add Field");
        }
    }

    public void clickwebsiteOrSocial() {
        tap(websiteOrSocial, "Website or Social");
    }

    public void clickWebsite() {
        tap(website, "Website");
    }

    public void clickFacebook() {
        tap(facebook, "Facebook");
    }

    public void clickTwitter() {
        tap(twitter, "Twitter");
    }

    public void clickInstagram() {
        tap(instagram, "Instagram");
    }

    public void clickYoutube() {
        tap(youtube, "Youtube");
    }

    public void clickLinkedin() {
        tap(linkedin, "Linkedin");
    }

    public void enterSocialLink(String socialLink) {
        boolean isIOS = platform.equalsIgnoreCase("iOS");
        WebElement locator;

        switch (socialLink.toLowerCase()) {
            case "website":
                locator = isIOS ? website : websiteField;
                break;
            case "facebook":
                locator = isIOS ? facebook : facebookField;
                break;
            case "twitter":
                locator = isIOS ? twitter : twitterField;
                break;
            case "instagram":
                locator = isIOS ? instagram : instagramField;
                break;
            case "youtube":
                locator = isIOS ? youtube : youTubeField;
                break;
            case "linkedin":
                locator = isIOS ? linkedin : linkedinField;
                break;
            default:
                throw new IllegalArgumentException("Unsupported social link name: " + socialLink);
        }

        if (isIOS && process.equalsIgnoreCase("edit")) {
            swipeUp(driver);
        }

        input(locator, randomSite(), capitalize(socialLink));
    }

    private String capitalize(String str) {
        return str == null || str.isEmpty() ? str :
                str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }


    public void clickSave() {
        tap(save, "Save");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(edit));
    }

    public void clickBack() throws InterruptedException {
        if (platform.equalsIgnoreCase("iOS")) {
            Thread.sleep(2000);
            tap(back, "Back");
        } else {
            try {
                tap(back, "Back");
            } catch (Exception e) {
                tap(androidBackIcon, "Android Back Icon");
                tap(androidBackIcon, "Android Back Icon");
            }
        }
    }

    public void customerSearch() throws InterruptedException {
        if (platform.equalsIgnoreCase("iOS")) {
            input(search, createdCustomerName, "Search");
        } else {
            tap(search, "Search");
            input(search, createdCustomerName, "Search");
        }
        Thread.sleep(2000);
    }

    public void searchCustomer(String customer) throws InterruptedException {
        input(search, customer, "Search");
        Thread.sleep(2000);
    }

    public void clickcustomerName() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(contactName));
        tap(contactName, "Contact Name");
    }

    public String clickFirstCustomerName() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(contactName));
        blockedCustomerName = contactName.getText();
        tap(contactName, "Contact Name");
        return blockedCustomerName;
    }

    public void clickEdit() {
        tap(edit, "Edit");
    }

    public void addPhoneNumber(String operationType) {
        if (operationType.equalsIgnoreCase("Create")) {
            clickCountryCode();
            enterCountrySearch("Create");
            clickIndia();
            enterPhoneNumber("Create");
        } else {
            clickCountryCode();
            enterCountrySearch("Edit");
            clickUnitedStates();
            enterPhoneNumber("Edit");
        }
    }

    public void selectCountry(String operationType) {
        if (platform.equalsIgnoreCase("Android")) {
            if (operationType.equalsIgnoreCase("Create")) {
                clickCountryDropDown();
                enterCountrySearch("Create");
                clickIndia();
            } else {
                clickCountryDropDown();
                enterCountrySearch("Edit");
                clickUnitedStates();
            }
        } else {
            iOSCountryPicker(operationType);
        }
    }

    public void addFields(String operationType) {
        String[] fields = {"website", "facebook", "twitter", "instagram", "youtube", "linkedin"};

        if (operationType.equalsIgnoreCase("Create")) {
            for (String field : fields) {
                clickAddField();
                clickwebsiteOrSocial();

                switch (field) {
                    case "website":
                        clickWebsite();
                        break;
                    case "facebook":
                        clickFacebook();
                        break;
                    case "twitter":
                        clickTwitter();
                        break;
                    case "instagram":
                        clickInstagram();
                        break;
                    case "youtube":
                        clickYoutube();
                        break;
                    case "linkedin":
                        clickLinkedin();
                        break;
                }

                enterSocialLink(field);
            }
        } else {
            for (String field : fields) {
                enterSocialLink(field);
            }
        }
    }

    public void getContactSummaryPageDetails(String contactType, String process) {
        String currentPlatform = platform.equalsIgnoreCase("iOS") ? "iOS" : "Android";

        buildContactSummaryHeader(contactType);

        if (contactType.equalsIgnoreCase("Customer")) {
            addCustomerDetails(currentPlatform, process);
        } else if (contactType.equalsIgnoreCase("Staff")) {
            addStaffDetails(currentPlatform, process);
        }

        logSummaryContent();
    }

    private void addStaffDetails(String platform, String process) {
        if (process.equalsIgnoreCase("Create")) {
            addDetails(getFullName(), summaryPageDetail);
            if (platform.equalsIgnoreCase("Android")) {
                addDetails(getStaffEmail(), summaryPageDetail);
                addDetails(getAndroidStaffPermission(), summaryPageDetail);
            } else {
                addDetails(getEmail(), summaryPageDetail);
                addDetails(getPermission(), summaryPageDetail);
            }
        } else {
            if (platform.equalsIgnoreCase("Android")) {
                swipeDown((AndroidDriver) driver);
                addDetails(getFullName(), summaryPageDetail);
                addDetails(getDesignation(), summaryPageDetail);
                addDetails(getUsPhoneNumber(), summaryPageDetail);
                addDetails(getEmail(), summaryPageDetail);
                addDetails(getWebsiteField(), summaryPageDetail);
                addDetails(getFacebookField(), summaryPageDetail);
                swipeUp((AndroidDriver) driver);
                addDetails(getTwitterField(), summaryPageDetail);
                addDetails(getInstagramField(), summaryPageDetail);
                addDetails(getYoutubeField(), summaryPageDetail);
                addDetails(getLinkedinField(), summaryPageDetail);
                addDetails(getAboutMe(), summaryPageDetail);
            }else{
                addDetails(getFullName(), summaryPageDetail);
                addDetails(getDesignation(), summaryPageDetail);
                addDetails(getUsPhoneNumber(), summaryPageDetail);
                addDetails(getEmail(), summaryPageDetail);
                addDetails(getWebsite(), summaryPageDetail);
                addDetails(getFacebook(), summaryPageDetail);
                addDetails(getTwitter(), summaryPageDetail);
                addDetails(getInstagram(), summaryPageDetail);
                addDetails(getYoutube(), summaryPageDetail);
                addDetails(getLinkedin(), summaryPageDetail);
                addDetails(getAboutMe(), summaryPageDetail);
            }
        }
    }

    private void buildContactSummaryHeader(String contactType) {
        contentBuilder = new StringBuilder();
        String heading = "** " + contactType + " details" + " **";
        contentBuilder.append(heading + "\n");
    }

    private void logSummaryContent() {
        String content = contentBuilder.toString();
        Markup m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }

    private void addCustomerDetails(String platform, String process) {
        if (platform.equalsIgnoreCase("Android")) swipeDown((AndroidDriver) driver);

        addDetails(getCustomerName(), summaryPageDetail);
        addDetails(getPhoneNumber(), summaryPageDetail);
        addDetails(getEmail(), summaryPageDetail);
        addDetails(getCompanyName(), summaryPageDetail);
        addDetails(getAddress(), summaryPageDetail);
        addDetails(getCity(), summaryPageDetail);
        addDetails(getState(), summaryPageDetail);

        if (process.equalsIgnoreCase("Create")) {
            addDetails(getPinCode(), summaryPageDetail);
        } else {
            addDetails(getZipCode(), summaryPageDetail);
        }

        if (platform.equalsIgnoreCase("Android")) {
            swipeUp((AndroidDriver) driver);
            addDetails(getWebsiteField(), summaryPageDetail);
            addDetails(getFacebookField(), summaryPageDetail);
            addDetails(getTwitterField(), summaryPageDetail);
            addDetails(getInstagramField(), summaryPageDetail);
            addDetails(getYoutubeField(), summaryPageDetail);
            addDetails(getLinkedinField(), summaryPageDetail);
            addDetails(getNotes(), summaryPageDetail);
        }
        if (platform.equalsIgnoreCase("iOS")) {
            addDetails(getNotes(), summaryPageDetail);
            addDetails(getWebsite(), summaryPageDetail);
            addDetails(getFacebook(), summaryPageDetail);
            addDetails(getTwitter(), summaryPageDetail);
            addDetails(getInstagram(), summaryPageDetail);
            addDetails(getYoutube(), summaryPageDetail);
            addDetails(getLinkedin(), summaryPageDetail);
        }
    }

    public void updateWorkingHours() {
        String startTime = "10";
        String endTime = "4";
        String startTimeMeridiem = "AM";
        String endTimeMeridiem = "PM";
        setWorkingTime(startTime, startTimeMeridiem, endTime, endTimeMeridiem);
        CommonUtils.staffWorkingHours.put("StartTime", formatTime(startTime, startTimeMeridiem));
        CommonUtils.staffWorkingHours.put("EndTime", formatTime(endTime, endTimeMeridiem));
        tap(saveButton, "Save");
        if (platform.equalsIgnoreCase("iOS")) {
            visibilityOfElement(youtube, driver);
        } else {
            tap(backArrowButton, "Back Arrow Button");
        }
    }

    private void setWorkingTime(String start, String startMeridiem, String end, String endMeridiem) {
        clickOnWorkingHours();
        enableWeekendWorking();
        selectWorkingHoursStartTime();
        timeSetter(start, startMeridiem);
        clickSetWorkingHourTime();
        selectWorkingHoursEndTime();
        timeSetter(end, endMeridiem);
        clickSetWorkingHourTime();
        clickApplyToAll();
    }

    private void enableWeekendWorking() {
        enableSaturdayWorking();
        enableSundayWorking();
    }

    private String formatTime(String hour, String meridiem) {
        return String.format("%s:00 %s", hour, meridiem);
    }


    public void timeSetter(String time, String meridiem) {
        if (platform.equalsIgnoreCase("iOS")) {
            List<WebElement> wheels = driver.findElements(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypePickerWheel'"));
            wheels.get(0).sendKeys(time);
            wheels.get(2).sendKeys(meridiem);
        } else {
            // 1. Select hour
            driver.findElement(MobileBy.accessibilityId(time)).click();

            // 3. Select AM/PM if applicable
            try {
                String meridiemLabel = meridiem.toLowerCase();
                driver.findElement(MobileBy.id("android:id/" + meridiemLabel + "_label")).click();
            } catch (NoSuchElementException e) {
                System.out.println("AM/PM option not found, proceeding without it.");
            }
        }
    }

    public String[] getCustomerName() {
        return getText(customerName, "Name");
    }

    public String[] getPhoneNumber() {
        return getText(phoneNumber, "Phone number");
    }

    public String[] getUsPhoneNumber() {
        String[] usPhoneNumber = getText(phoneNumber, "Phone number");
        usPhoneNumber[1] = "+1 " + usPhoneNumber[1];
        return usPhoneNumber;
    }

    public String[] getEmail() {
        return getText(email, "Email");
    }

    public String[] getStaffEmail() {
        return getText(staffEmail, "Email");
    }

    public String[] getCompanyName() {
        return getText(companyName, "Company");
    }

    public String[] getAddress() {
        return getText(address, "Address");
    }

    public String[] getCity() {
        return getText(city, "City");
    }

    public String[] getState() {
        return getText(state, "State");
    }

    public String[] getPinCode() {
        return getText(pinCode, "Pin Code");
    }

    public String[] getZipCode() {
        return getText(zipCode, "Zip Code");
    }

    public String[] getNotes() {
        return getText(notes, "Notes");
    }

    public String[] getWebsite() {
        return getText(website, "Website");
    }

    public String[] getWebsiteField() {
        return getText(websiteField, "Website");
    }

    public String[] getFacebook() {
        return getText(facebook, "Facebook");
    }

    public String[] getFacebookField() {
        return getText(facebookField, "Facebook");
    }

    public String[] getTwitter() {
        return getText(twitter, "Twitter");
    }

    public String[] getTwitterField() {
        return getText(twitterField, "Twitter");
    }

    public String[] getInstagram() {
        return getText(instagram, "Instagram");
    }

    public String[] getInstagramField() {
        return getText(instagramField, "Instagram");
    }

    public String[] getYoutube() {
        return getText(youtube, "Youtube");
    }

    public String[] getYoutubeField() {
        return getText(youTubeField, "Youtube");
    }

    public String[] getLinkedin() {
        return getText(linkedin, "Linkedin");
    }

    public String[] getLinkedinField() {
        return getText(linkedinField, "Linkedin");
    }

    public String[] getFullName() {
        return getText(fullName, "Name");
    }

    public String[] getPermission() {
        String[] permissions = getText(permission, "Permission");
        permissions[1] = permissions[1] + " (pending) ";
        return permissions;
    }

    public String[] getDesignation() {
        return getText(designation, "Designation");
    }

    public String[] getAboutMe() {
        return getText(aboutMe, "About Me");
    }

    public void tapOnBackArrowButton() {
        tap(backArrowButton, "Back Arrow Button");

    }

    public void clickOnCancel() {
        tap(cancel, "Cancel");
    }

    public void selectStaff() throws Throwable {
        tap(loggedInUser, "Logged in staff");
    }

    public void clickOnFirstCustomer() throws InterruptedException {
        blockedCustomerName = clickFirstCustomerName();
    }

    public void iOSCountryPicker(String operationType) {
        if (operationType.equalsIgnoreCase("Create")) {
            clickCountryDropDown();
            input(countrySearchForAddress, "India", "Country Search");
            clickIndia();
        } else {
            clickCountryDropDown();
            input(countrySearch, "United States", "Country Search");
            clickUnitedStates();
        }
    }
}
