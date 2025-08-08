package Pages.Services;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

import static Utils.CommonUtils.*;

public class EasyShareServicesPage {
    private final AppiumDriver driver;
    public EasyShareServicesPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    @iOSXCUITFindBy(accessibility = "services_tab")
    @AndroidFindBy(accessibility = "Services")
    public WebElement services;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"Services & classes\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Services & classes\"]")
    public WebElement servicesPageTitle;
    @iOSXCUITFindBy(accessibility = "Something went wrong")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Something went wrong\"]")
    public WebElement servicePageError;

    @iOSXCUITFindBy(accessibility = "Add Button")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Add Button\"]")
    public WebElement servicesAddButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Add\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add\"]")
    public WebElement serviceBottomSheetTitle;

    @iOSXCUITFindBy(accessibility = "Service")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"service\"]")
    public WebElement serviceBottomService;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"New service\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"New service\"]")
    public WebElement newServiceTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"New class\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"New class\"]")
    public WebElement newClassTitle;

    @iOSXCUITFindBy(accessibility = "Class")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"class\"]")
    public WebElement serviceBottomClass;

    @iOSXCUITFindBy(accessibility = "Create")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"submit-btn\"]")
    public WebElement createButton;

    @iOSXCUITFindBy(accessibility = "Form back button")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Form back button\"]")
    public WebElement backButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"Title *\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"title\"]")
    public WebElement newServiceTitleField;


    public void clickOnService(){
        tap(services, "Services Tab");
    }
    public void clickOnBackButton(){
        tap(backButton, "Back Button");
    }
    public void clickOnCreateButton(){
        tap(createButton, "Create Button");
    }
    public void clickOnBottomSheetService(){
        tap(serviceBottomService, "Bottom Sheet Service");
    }
    public void clickOnBottomSheetClass(){
        tap(serviceBottomClass, "Bottom Sheet Class");
    }
    public void clickOnAddButton(){
        tap(servicesAddButton, "Add Button");
    }
    public void validateBottomSheetOpened() {
        isDisplayStatus(serviceBottomSheetTitle, "Bottom Sheet Title");
        isDisplayStatus(serviceBottomService, "Bottom Sheet Service");
        isDisplayStatus(serviceBottomClass, "Bottom Sheet Class");
    }
    public void verifyServicesTabLoading() {
        if(isDisplayStatus(servicesPageTitle, "Services Page Title") && isDisplayStatus(servicesAddButton, "Add Button")){
            passMessage("Service Page loaded successfully");
        } else {
            failMessage("Service Page did not load successfully");
            Assert.fail("Service Page did not load successfully");
        }
    }

    public void verifyPageTitle(String Title) {
        try {
            switch (Title) {
                case "Service":
                    if((isDisplayStatus(newServiceTitle, "New Service Creation Page Title") && isDisplayStatus(newServiceTitleField, "New Service Title Field")) && isDisplayStatus(createButton, "Create Button")){
                        passMessage("New Service Creation Page loaded successfully");
                    } else {
                        failMessage("New Service Creation Page did not load successfully");
                        Assert.fail("New Service Creation Page did not load successfully");
                    }

                    break;
                case "Class":
                    if((isDisplayStatus(newClassTitle, "New Class Creation Page Title") &&
                            isDisplayStatus(newServiceTitleField, "New Class Title Field"))  &&
                            isDisplayStatus(createButton, "Create Button")){
                        passMessage("New Class Creation Page loaded successfully");
                    }else {
                        failMessage("New Class Creation Page did not load successfully");
                        Assert.fail("New Class Creation Page did not load successfully");
                    }
                    break;
            }
        } catch (Exception e) {
            logError("Error in verifying page title");
            e.printStackTrace();
        }
    }
    public void verifyNewServiceAddButton() {
        Assert.assertTrue(servicesAddButton.isDisplayed(), "Video Meeting Section is not displayed");
    }
    public void verifyErrorMessageOfServicePage() {
        isDisplayStatus(servicePageError, "Service Page Error Message");
        passMessage("Service Page Error Message displayed successfully");
    }
    public void verifyServicesTabNotLoading() throws InterruptedException {
        try{
            wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            wait.until(ExpectedConditions.visibilityOf(servicePageError));
            verifyErrorMessageOfServicePage();
            passMessage("Service Page did not load as expected");
        } catch (Exception e) {
            verifyNewServiceAddButton();
            failMessage("Service Page loaded unexpectedly on no network condition");
            Assert.fail("Service Page loaded unexpectedly on no network condition");
        }
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            wait.until(ExpectedConditions.visibilityOf(servicePageError));
            verifyNewServiceAddButton();
            failMessage("Service Page loaded unexpectedly on no network condition");
            Assert.fail("Service Page loaded unexpectedly on no network condition");
        } catch (Exception e) {
            passMessage("Service Page did not load as expected");
        }
    }
}
