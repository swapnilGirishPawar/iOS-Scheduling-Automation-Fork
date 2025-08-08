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

public class IntegrationPage {
    private final AppiumDriver driver;
    public IntegrationPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    @iOSXCUITFindBy(accessibility = "Back")
    @AndroidFindBy(accessibility = "Back icon")
    public WebElement back;
    @iOSXCUITFindBy(accessibility = "Integrations")
    @AndroidFindBy(accessibility = "Back icon")
    public WebElement integrationDetailsBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Integrations\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Integrations\"]")
    public WebElement integrationPageTitle;
    @iOSXCUITFindBy(accessibility = "Something went wrong")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Something went wrong\"]")
    public WebElement integrationPageError;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Retry\"]")
    public WebElement integrationPageErrorRetryButton;
    @iOSXCUITFindBy(accessibility = "Video Meeting")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"VIDEO MEETING\"]")
    public WebElement videoMeetingSection;
    @iOSXCUITFindBy(accessibility = "Zoom")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Zoom\"]")
    public WebElement zoomIntegration;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeNavigationBar[@name=\"Zoom\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Zoom\"])[1]")
    public WebElement zoomIntegrationPageTitle;
    @iOSXCUITFindBy(accessibility = "Google Meet")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Google Meet\"]")
    public WebElement googleMeetIntegration;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeNavigationBar[@name=\"Google Meet\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Google Meet\"])[1]")
    public WebElement googleMeetIntegrationPageTitle;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Support article\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Support article\"]")
    public WebElement bottomSupportArticle;

    @iOSXCUITFindBy(accessibility = "Social Integrations")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"SOCIAL INTEGRATIONS\"]")
    public WebElement socialIntegrationsSection;
    @iOSXCUITFindBy(accessibility = "Facebook")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Facebook\"]")
    public WebElement facebookIntegration;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeNavigationBar[@name=\"Facebook\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Facebook\"])[1]")
    public WebElement facebookIntegrationPageTitle;


    @iOSXCUITFindBy(accessibility = "Payment Integrations")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"PAYMENT INTEGRATIONS\"]")
    public WebElement paymentIntegrationsSection;

    @iOSXCUITFindBy(accessibility = "Stripe")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Stripe\"]")
    public WebElement stripeIntegration;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeNavigationBar[@name=\"Stripe\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Stripe\"])[1]")
    public WebElement stripeIntegrationPageTitle;

    @iOSXCUITFindBy(accessibility = "Square")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Square\"]")
    public WebElement squareIntegration;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeNavigationBar[@name=\"Square\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Square\"])[1]")
    public WebElement squareIntegrationPageTitle;

    @iOSXCUITFindBy(accessibility = "Connect")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Connect\"]")
    public WebElement paymentIntegrationConnectButton;



    public void clickOnZoomIntegration() {
        tap(zoomIntegration, "Zoom Integration");
    }
    public void clickOnGoogleMeetIntegration() {
        tap(googleMeetIntegration, "Google Meet Integration");
    }
    public void clickOnFacebookIntegration() {
        tap(facebookIntegration, "Facebook Integration");
    }
    public void clickOnStripeIntegration() {
        tap(stripeIntegration, "Stripe Integration");
    }
    public void clickOnSquareIntegration() {
        tap(squareIntegration, "Square Integration");
    }
    public void clickOnBottomSupportArticle() {
        tap(bottomSupportArticle, "Bottom Support Article");
    }
    public void verifyIntegrationPage() {
        try {
            verifyIntegrationPageTitle();
            verifyVideoMeetingSection();
            verifyZoomIntegration();
            verifyGoogleMeetIntegration();
            verifySocialIntegrationsSection();
            verifyFacebookIntegration();
            verifyPaymentIntegrationsSection();
            verifyStripeIntegration();
            verifySquareIntegration();
            passMessage("Integration Page loaded successfully");

        }
        catch (Exception e) {
            failMessage("Integration Page is not displayed");
            Assert.fail("Integration Page is not displayed");
        }
    }
    public void verifyErrorMessageOfIntegrationPage() {
        isDisplayStatus(integrationPageError, "Integration Page Error Message");
        passMessage("Integration Page Error Message displayed successfully");
    }
    public void verifyIntegrationPageNotLoading() {
        try{
            wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            wait.until(ExpectedConditions.visibilityOf(integrationPageError));
            verifyErrorMessageOfIntegrationPage();
            passMessage("Integration Page did not load as expected");
        } catch (Exception e) {
            verifyVideoMeetingSection();
            verifyZoomIntegration();
            failMessage("Integration Page loaded unexpectedly on no network condition");
            Assert.fail("Integration Page loaded unexpectedly on no network condition");
        }
    }
    public void verifyIntegrationPageTitle() {
        Assert.assertTrue(integrationPageTitle.isDisplayed(), "Integration Page Title is not displayed");
    }
    public void verifyVideoMeetingSection() {
        Assert.assertTrue(videoMeetingSection.isDisplayed(), "Video Meeting Section is not displayed");

    }
    public void verifySocialIntegrationsSection() {
        Assert.assertTrue(socialIntegrationsSection.isDisplayed(), "Social Integrations Section is not displayed");
    }
    public void verifyFacebookIntegration() {
        Assert.assertTrue(facebookIntegration.isDisplayed(), "Facebook Integration is not displayed");
    }
    public void verifyPaymentIntegrationsSection() {
        Assert.assertTrue(paymentIntegrationsSection.isDisplayed(), "Payment Integrations Section is not displayed");
    }
    public void verifyStripeIntegration() {
        Assert.assertTrue(stripeIntegration.isDisplayed(), "Stripe Integration is not displayed");
    }
    public void verifySquareIntegration() {
        Assert.assertTrue(squareIntegration.isDisplayed(), "Square Integration is not displayed");
    }
    public void verifyZoomIntegration() {
        Assert.assertTrue(zoomIntegration.isDisplayed(), "Zoom Integration is not displayed");
    }
    public void verifyGoogleMeetIntegration() {
        Assert.assertTrue(googleMeetIntegration.isDisplayed(), "Google Meet Integration is not displayed");
    }
    public void clickOnBackButton(){
        tap(back, "Back Button");
    }
    public void backToIntegrationPage(){
        tap(integrationDetailsBackButton, "Integration page back button");
    }
    public void verifyIntegrationDetailsPage(String integrationName){
        switch (integrationName){
            case "Zoom":
                isDisplayStatus(zoomIntegrationPageTitle, "Zoom Integration Page Title");
                isDisplayStatus(bottomSupportArticle, "Bottom Support Article");
                passMessage("Zoom Integration Page loaded successfully");
                break;
            case "Google Meet":
                isDisplayStatus(googleMeetIntegrationPageTitle, "Google Meet Integration Page Title");
                isDisplayStatus(bottomSupportArticle, "Bottom Support Article");
                passMessage("Google Meet Integration Page loaded successfully");
                break;
            case "Facebook":
                isDisplayStatus(facebookIntegrationPageTitle, "Facebook Integration Page Title");
                isDisplayStatus(bottomSupportArticle, "Bottom Support Article");
                passMessage("Facebook Integration Page loaded successfully");
                break;
            case "Stripe":
                isDisplayStatus(stripeIntegrationPageTitle, "Stripe Integration Page Title");
                isDisplayStatus(paymentIntegrationConnectButton, "Stripe Payment Integration Connect Button");
                passMessage("Stripe Integration Page loaded successfully");
                break;
            case "Square":
                isDisplayStatus(squareIntegrationPageTitle, "Square Integration Page Title");
                isDisplayStatus(paymentIntegrationConnectButton, "Square Payment Integration Connect Button");
                passMessage("Square Integration Page loaded successfully");
                break;
            default:
                failMessage("Integration Name not found");
                Assert.fail("Integration Name not found");
        }
    }
}
