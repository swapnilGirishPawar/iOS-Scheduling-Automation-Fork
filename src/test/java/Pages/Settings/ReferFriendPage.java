package Pages.Settings;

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

public class ReferFriendPage {
    private final AppiumDriver driver;

    public ReferFriendPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Refer a friend\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.adaptavant.setmore:id/latoBoldTextview3\"]")
    public WebElement referFriendPageTitle;

    @iOSXCUITFindBy(accessibility = "Back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/close")
    public WebElement referFriendPageBackButton;

    @iOSXCUITFindBy(accessibility = "Something went wrong")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Something went wrong\"]")
    public WebElement referFriendError;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Simplified scheduling, for everyone\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Simplified scheduling, for everyone\"]")
    public WebElement referFriendPageContent;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Refer a friend\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Refer a friend\"]")
    public WebElement referFriendPageReferButton;

    @iOSXCUITFindBy(accessibility = "Close")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button2\"]")
    public WebElement nativeSharePopupCloseButton;

    public void clickReferButton() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.elementToBeClickable(referFriendPageReferButton));
        tap(referFriendPageReferButton, "Refer a Friend button");
    }

    public void clickBackButton() {
        tap(referFriendPageBackButton, "Refer a Friend page back button");
    }

    public void clickNativeSharePopupCloseButton() {
        tap(nativeSharePopupCloseButton, "Refer a Friend page native share popup close button");
    }

    public void verifyReferFriendPageTitle() {
        Assert.assertTrue(referFriendPageTitle.isDisplayed(), "Refer a Friend page title is not displayed");
    }

    public void verifyReferFriendPageContent() {
        Assert.assertTrue(referFriendPageContent.isDisplayed(), "Refer a Friend page content is not displayed");
    }

    public void verifyReferFriendError() {
        Assert.assertTrue(referFriendError.isDisplayed(), "Refer a Friend page error is not displayed");
    }

    public void verifyReferFriendPageReferButton() {
        Assert.assertTrue(referFriendPageReferButton.isDisplayed(), "Refer a Friend page refer button is not displayed");
    }

    public void verifyNativeSharePopup() {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            wait.until(ExpectedConditions.visibilityOf(nativeSharePopupCloseButton));
            Assert.assertTrue(nativeSharePopupCloseButton.isDisplayed(), "Refer a Friend page native share popup close button is not displayed");
        } catch (Exception e) {
            failMessage("Refer a Friend page native share popup is not displayed");
            Assert.fail("Refer a Friend page native share popup is not displayed");
        }
    }

    public void verifyReferFriendPageLoading() {
        try {
            verifyReferFriendPageTitle();
            verifyReferFriendPageContent();
            verifyReferFriendPageReferButton();
            passMessage("Refer a Friend Page loaded successfully");
        } catch (Exception e) {
            failMessage("Refer a Friend Page is not displayed");
            Assert.fail("Refer a Friend Page is not displayed");
        }
    }

    public boolean verifyReferAFriendPageNotLoading() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOf(referFriendPageReferButton));
        if (isNotDisplayStatus(referFriendPageReferButton, "Refer a Friend button")) {
            return true;
        } else
            return false;
    }

}
