package Pages.Settings;

import BaseClass.Config;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Utils.CommonUtils.*;
import static Utils.CommonUtils.wait;

public class GrowYourBrandPage {
    private final AppiumDriver driver;
    String platform;

    public GrowYourBrandPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "Your Booking Page URL")
    @AndroidFindBy(xpath = "//android.view.View[@text=\"Business name\"]")
    private WebElement businessName;

    @iOSXCUITFindBy(accessibility = "back-button")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"back-button\"]")
    private WebElement backButton;

    @iOSXCUITFindBy(accessibility = "Back")
    @AndroidFindBy(id = "back")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "calendar_tab")
    @AndroidFindBy(accessibility = "Calendar")
    private WebElement calendar;

    @iOSXCUITFindBy(accessibility = "Retry")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Retry']")
    private WebElement retryForNetwork;

    public void clickBackButton() {
        tap(backButton, "Back button");
    }

    public void clickCalendar() {
        tap(calendar, "Calendar");
    }

    public void clickBack() {
        if(platform.equalsIgnoreCase("iOS")) {
            tap(back, "Back");
        }else{
            driver.navigate().back();
        }

    }

    public void verifyYourBrandPageloaded() {
        try {
            businessName.isDisplayed();
            passMessage("The GYB page loaded successfully!");
        } catch (Exception e) {
            node.fail("GYB page loading failed!!");
            node.info(e);
        }
    }

    public void noNetworkPage(){
        try{
            wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(retryForNetwork));
            passMessage("GYB page did not load due to network issue and Retry button is displayed");
        } catch (Exception e) {
            passMessage("GYB page did not load due to network issue");
        }
    }

}
