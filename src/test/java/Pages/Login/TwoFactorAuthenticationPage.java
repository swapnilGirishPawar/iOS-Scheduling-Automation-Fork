package Pages.Login;

import API.MailosaurServiceManager;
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
import java.util.Map;

import static API.MailosaurServiceManager.SERVERID;
import static Utils.CommonUtils.*;

public class TwoFactorAuthenticationPage {
    private final AppiumDriver driver;
    public String platform;
    private MailosaurServiceManager mailosaurServiceManager;

    public TwoFactorAuthenticationPage(AppiumDriver driver) throws Throwable {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
        mailosaurServiceManager = MailosaurServiceManager.getInstance();
    }

    @iOSXCUITFindBy(accessibility = "MFALogo")
    @AndroidFindBy(accessibility = "test")
    private WebElement mfaLogo;

    @iOSXCUITFindBy(accessibility = "resend_code")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Resend code\"]")
    private WebElement resendCodeButton;

    @iOSXCUITFindBy(accessibility = "other_email")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Login with other email?\"]")
    private WebElement loginWithOtherEmailButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"otp_field\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement otpField;

    @iOSXCUITFindBy(accessibility = "mfa_error_message")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sorry, that code isn’t correct. Please try again.\"]")
    private WebElement mfaErrorMessage;

    public boolean verifyMfaPageOpened() {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(otpField));
        } catch (Exception e) {
            failMessage("2FA page not opened (exception occurred - timeout)");
            return false;
        }
        if (isDisplayStatus(resendCodeButton, "Resend Code Button") &&
                isDisplayStatus(loginWithOtherEmailButton, "Login with other email button")) {
            passMessage("2FA page opened successfully");
            return true;
        } else {
            failMessage("2FA page not opened");
            return false;
        }
    }

    public void enterWrongOtp() {
        input(otpField, "000000", "2FA OTP Field");
    }

    public void verifyErrorMessage() {
        if (isDisplayStatus(mfaErrorMessage, "MFA Error Message")) {
            passMessage("Error message displayed");
        } else {
            failMessage("Error message not displayed");
        }
    }

    public void clickOnEnter() {
        if(platform.equalsIgnoreCase("Android")) {
            driver.executeScript("mobile: performEditorAction", Map.of("action", "done"));
        }
    }

    public void clearOtpField() {
        otpField.clear();
    }

    public void enterValidOTP() throws Throwable {
        String OTP = MailosaurServiceManager.fetchLastAuthenticationEmail(SERVERID, CommonUtils.credential("2fausername"));
        input(otpField, OTP, "2FA OTP Field");
    }

    public void clickOnResendCode() {
        tap(resendCodeButton, "Resend Code Button");
    }

    public void clickOnLoginWithOtherEmail() {
        tap(loginWithOtherEmailButton, "Login with other email button");
    }

    public void resendCodeButtonClickInAndroid() {
        if (platform.equalsIgnoreCase("Android")) {
            clickOnResendCode();
        }
    }
}
