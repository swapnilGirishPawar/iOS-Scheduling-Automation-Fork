package Pages.Login;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static Utils.CommonUtils.*;

public class ForgotPasswordPage {
    private final AppiumDriver driver;

    public ForgotPasswordPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Forgot password?\"]")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/header_title")
    public WebElement forgotPasswordPageTitle;

    @iOSXCUITFindBy(accessibility = "email")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"email\"]")
    public WebElement emailInput;

    @iOSXCUITFindBy(accessibility = "submit")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/submit")
    public WebElement sendResetLinkButton;

    @iOSXCUITFindBy(accessibility = "Back")
    @AndroidFindBy(accessibility = "com.adaptavant.setmore:id/back")
    public WebElement backButton;

    @iOSXCUITFindBy(accessibility = "email_error_message")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Enter a valid email address\"]")
    public WebElement emailErrorMessage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Success\"]")
    @AndroidFindBy(accessibility = "test")
    public WebElement successMessage;


    // Basic tap utils
    public void tapEmailInput() {
        tap(emailInput, "Email Field");
    }

    public void tapSendResetLinkButton() {
        sendResetLinkButton.click();
    }

    public void tapBackButton() {
        backButton.click();
    }
    public void enterEmail(String email) {
        input(emailInput, email, "Email Input");
    }
    public void isPageTitle() {
        if (forgotPasswordPageTitle.isDisplayed()) {
            passMessage("Forgot Password Page is displayed.");
        } else {
            failMessage("Forgot Password Page is not displayed.");
        }
    }
    public void isEmptyEmailErrorMessage() {
        if (emailErrorMessage.isDisplayed()) {
            passMessage("Empty Email Error is displayed.");
        } else {
            failMessage("Empty Email Error is not displayed.");
        }
    }
    public boolean isSuccessMessage() {
        if (successMessage.isDisplayed()) {
            passMessage("Success message is displayed.");
            return true;
        } else {
            failMessage("Success message is not displayed.");
            return false;
        }
    }
}
