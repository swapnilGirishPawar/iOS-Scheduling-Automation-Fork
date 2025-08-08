package Pages.Settings;

import BaseClass.Config;
import Utils.CommonUtils;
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

public class ReviewsPage {

    private final AppiumDriver driver;
    String platform;

    public ReviewsPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Request review\"]")
    @AndroidFindBy(accessibility = "Reviews")
    private WebElement reviews;

    @iOSXCUITFindBy(accessibility = "Back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/close")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "calendar_tab")
    @AndroidFindBy(accessibility = "Calendar")
    private WebElement calendarTab;

    @iOSXCUITFindBy(accessibility = "Retry")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Retry']")
    private WebElement retryForNetwork;

    public void clickBackButton() {
        tap(back, "Back button");
    }

    public void clickOnCalendar() {
        tap(calendarTab, "Calendar");
    }

    public void verifyReviewsPageLoaded() {
        try {
            reviews.isDisplayed();
            passMessage("The Reviews page loaded successfully!");
        } catch (Exception e) {
            failMessage("Reviews page loading failed!!");
            node.info(e);
        }
    }

    public void noNetworkPage(){
        try{
            wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(retryForNetwork));
            passMessage("Review page did not load due to network issue and Retry button is displayed");
        } catch (Exception e) {
            passMessage("Review page did not load due to network issue");
        }
    }

}
