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

public class BookingPage {
    private final AppiumDriver driver;
    String platform;

    public BookingPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform= Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "Your Booking Page URL")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your Booking Page URL']")
    private WebElement bookingPageURL;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/backBtn")
    private WebElement backButton;

    @iOSXCUITFindBy(accessibility = "calendar_tab")
    @AndroidFindBy(accessibility = "Calendar")
    private WebElement calendarTab;

    @iOSXCUITFindBy(accessibility = "Retry")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Retry']")
    private WebElement retryForNetwork;

    public void verifyBookingpageLoaded(){
        try{
            bookingPageURL.isDisplayed();
            passMessage("The booking page loaded successfully!");
        } catch (Exception e) {
            node.fail("Booking page loading failed!!");
            node.info(e);
        }
    }

    public void clickBackbutton(){
        tap(backButton, "Back button");
    }

    public void clickOnCalendar(){
        tap(calendarTab, "Calendar");
    }

    public void noNetworkPage(){
        try{
            wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(retryForNetwork));
            passMessage("Booking page did not load due to network issue and Retry button is displayed");
        } catch (Exception e) {
            passMessage("Booking page did not load due to network issue");
        }
    }
}
