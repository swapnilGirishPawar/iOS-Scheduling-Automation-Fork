package Pages.Login;

import BaseClass.Config;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.security.GeneralSecurityException;

import static Utils.CommonUtils.*;

public class OnboardingPage {
    private final AppiumDriver driver;
    public String brandName;
    public String phoneNumber;
    public String platform;

    public OnboardingPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform= Config.getInstance().getPlatform();
    }

    // Screen 1
    @iOSXCUITFindBy(accessibility = "Let's start with your brand")
    @AndroidFindBy(accessibility = "test")
    public WebElement brandNamePageTitle;

    @iOSXCUITFindBy(accessibility = "name")
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[1]")
    public WebElement brandNameField;
    @iOSXCUITFindBy(accessibility = "phone_number")
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[2]")
    public WebElement phoneNumberField;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"+91\"]")
    public WebElement phoneNumberCountryCode;
    @iOSXCUITFindBy(accessibility = "phone_number_leading_btn")
    @AndroidFindBy(accessibility = "test")
    private WebElement countryPicker;
    @iOSXCUITFindBy(accessibility = "country_code")
    @AndroidFindBy(accessibility = "test")
    private WebElement countryCode;
    @iOSXCUITFindBy(accessibility = "search")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search\"]")
    private WebElement searchBar;
    @iOSXCUITFindBy(accessibility = "cancel")
    @AndroidFindBy(accessibility = "test")
    private WebElement searchCancel;
    @iOSXCUITFindBy(accessibility = "clear")
    @AndroidFindBy(accessibility = "test")
    private WebElement searchClear;
    @iOSXCUITFindBy(accessibility = "no_result")
    @AndroidFindBy(accessibility = "test")
    private WebElement noResultMessage;
    @iOSXCUITFindBy(accessibility = "phone_number_error_message")
    @AndroidFindBy(accessibility = "test")
    private WebElement pleaseEnterValidPhoneNumber;
    @iOSXCUITFindBy(accessibility = "submit")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Next\"]")
    private WebElement nextButton;
    @iOSXCUITFindBy(accessibility = "Sheet Grabber")
    @AndroidFindBy(accessibility = "test")
    private WebElement sheetGrabber;


    // Screen 2
    @iOSXCUITFindBy(accessibility = "What's your industry?")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"What's your brand's industry?\"]")
    public WebElement industryPageTitle;
    @iOSXCUITFindBy(accessibility = "Other")
    @AndroidFindBy(accessibility = "test")
    public WebElement otherIndustry;

    @iOSXCUITFindBy(accessibility = "search_industries_trailing_btn")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search industries\"]/following-sibling::android.view.View")
    public WebElement industryDropDownButton;

    @iOSXCUITFindBy(accessibility = "industry")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search industries\"]")
    public WebElement industryName;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sports\"]")
    public WebElement sportIndustry;

    @iOSXCUITFindBy(accessibility = "close")
    @AndroidFindBy(accessibility = "test")
    private WebElement searchClose;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "test")
    private WebElement back;

    // Screen 3
    @iOSXCUITFindBy(accessibility = "time_zone_trailing_btn")
    @AndroidFindBy(accessibility = "test")
    public WebElement timeZone;
    @iOSXCUITFindBy(accessibility = "(GMT +05:30) Asia/Kolkata - India Standard Time")
    @AndroidFindBy(accessibility = "test")
    public WebElement asiaKolkataTimeZone;
    @iOSXCUITFindBy(accessibility = "(GMT +12:00) Pacific/Tarawa - Gilbert Is. Time")
    @AndroidFindBy(accessibility = "test")
    public WebElement pacificTarawaTimeZone;



    @iOSXCUITFindBy(accessibility = "time_zone")
    @AndroidFindBy(accessibility = "test")
    private WebElement selectedContinental;
    @iOSXCUITFindBy(accessibility = "time_zone_abbrv")
    @AndroidFindBy(accessibility = "test")
    private WebElement selectedTimeZoneCountry;

    @iOSXCUITFindBy(accessibility = "currency_trailing_btn")
    @AndroidFindBy(accessibility = "test")
    private WebElement currencyDropDown;
    @iOSXCUITFindBy(accessibility = "currency_symbol")
    @AndroidFindBy(accessibility = "test")
    private WebElement selectedCurrencySymbol;
    @iOSXCUITFindBy(accessibility = "currency")
    @AndroidFindBy(accessibility = "test")
    private WebElement selectedCurrencyName;
    @iOSXCUITFindBy(accessibility = "Confirm your time zone & currency")
    @AndroidFindBy(accessibility = "test")
    public WebElement timeZonePageTitle;


    // common functions
    public void clickOnSearchBar() {
        tap(searchBar, "Search Bar");
    }
    public void clickOnSubmitButton() {
        tap(nextButton, "Next Button");
    }

    public void clickOnSheetGrabber() {
        tap(sheetGrabber, "Sheet Grabber");
    }

    public void clickOnSearchClose() {
        tap(searchClose, "Search Close");
    }

    public void clickOnBackButton() {
        tap(back, "Back Button");
    }

    public void clickOnCancelSearch() {
        tap(searchCancel, "Cancel Search");
    }

    public void clickOnClearSearch() {
        tap(searchClear, "Clear Search");
    }


    // screen-1 functions
    public void enterBrandName() {
        brandName = "Setmore Automation";
        input(brandNameField, brandName, "Brand Name");
    }

    public void enterPhoneNumber() {
        phoneNumber = "9999999999";
        if(platform.equalsIgnoreCase("android")){
            tap(phoneNumberCountryCode, "Phone Number");
            input(phoneNumberField, phoneNumber, "Brand Name");
        }
        else if(platform.equalsIgnoreCase("ios")){
            input(phoneNumberField, phoneNumber, "Brand Name");
        }

    }

    public void clickOnCountryPicker() {
        tap(countryPicker, "Country Picker");
    }

    // screen-2 functions
    public void clickOnIndustryDropDown() {
        tap(industryDropDownButton, "Industry Drop Down");
    }
    public void enterIndustryName(String industryName) {
        input(searchBar, industryName, "Industry Name");
    }
    public void clickOnOtherIndustry(){
        tap(otherIndustry, "Other Industry");
    }
    public void clickOnSportsIndustry(){
        tap(sportIndustry, "Sports Industry");
    }

    // screen-3 functions
    public void clickOnTimeZone() {
        tap(timeZone, "Time Zone");
    }

    public void enterAndSelectTimeZone(String timeZone) {
        input(searchBar, timeZone, "Industry Name");
        switch (timeZone) {
            case "Asia/Kolkata":
                tap(asiaKolkataTimeZone, "Kolkata Time Zone");
                break;
            case "Pacific/Tarawa":
                tap(pacificTarawaTimeZone, "Tarawa Time Zone");
                break;
            default:
                System.out.println("Time Zone not found");
        }
    }

    public void onBoardingBrand() throws GeneralSecurityException, IOException {
        boolean isBrandPageVisible = isDisplayStatus(brandNameField, "Onboarding Brand Page");
        boolean isPhonePageVisible = platform.equalsIgnoreCase("iOS")
                ? isDisplayStatus(phoneNumberField, "Onboarding Phone Number Page")
                : isDisplayStatus(phoneNumberCountryCode, "Onboarding Phone Number Page");
        if (isBrandPageVisible && isPhonePageVisible) {
            enterPhoneNumber();
            enterBrandName();
            clickOnSubmitButton();
        }
    }

    public void onBoardingIndustry(){
        if(platform.equalsIgnoreCase("iOS")){
            if(isDisplayStatus(industryName, "Onboarding Industry Page") && isDisplayStatus(industryPageTitle, "Onboarding Industry Page Title")){
                clickOnIndustryDropDown();
                clickOnSearchBar();
                enterIndustryName("Other");
                clickOnOtherIndustry();
                clickOnSubmitButton();
            }
        }
        else if(platform.equalsIgnoreCase("Android")){
            if(isDisplayStatus(industryName, "Onboarding Industry Page") && isDisplayStatus(industryPageTitle, "Onboarding Industry Page Title")){
                clickOnSportsIndustry();
                clickOnSubmitButton();
            }
        }
    }

    public void onBoardingTimeZone(){
        if(platform.equalsIgnoreCase("iOS")){
            if(isDisplayStatus(timeZone, "Onboarding timezone Page") && isDisplayStatus(timeZonePageTitle, "Onboarding timezone Page Title")){
                clickOnTimeZone();
                clickOnSearchBar();
                enterAndSelectTimeZone("Asia/Kolkata");
                clickOnSubmitButton();
            }
        }
        else if(platform.equalsIgnoreCase("Android")){
            clickOnSubmitButton();
        }
    }

}
