package Pages.Calendar;

import BaseClass.Config;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.Objects;

import static Utils.CommonUtils.*;

public class QuickPaymentPage {
    private final AppiumDriver driver;
    String platform;

    public QuickPaymentPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "enter_amount")
    @AndroidFindBy(id = "enter_amount") // todo : Android Build is not available
    private WebElement quickPaymentPageTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"amount\"]")
    @AndroidFindBy(id = "amount") // todo : Android Build is not available
    private WebElement amountField;

    @iOSXCUITFindBy(accessibility = "submit")
    @AndroidFindBy(id = "submit") // todo : Android Build is not available
    private WebElement continuePaymentButton;

    @iOSXCUITFindBy(accessibility = "close")
    @AndroidFindBy(id = "close") // todo : Android Build is not available
    private WebElement closeButton;

    public void clickOnBackButton() {
        tap(closeButton, "Close button");
    }

    public void clickOnContinuePaymentButton() {
        tap(continuePaymentButton, "Continue payment");
    }

    public void enterAmount(String amount) {
        input(amountField, amount, "Enter Amount");
    }

    public Boolean isQuickPaymentPageTitleDisplayed() {
        return isDisplayStatus(quickPaymentPageTitle, "Quick Payment Page Title");
    }

    public Boolean isAmountFieldEnabled() {
        return amountField.isEnabled();
    }

    public Boolean isContinueButtonEnabled() {
        return continuePaymentButton.isEnabled();
    }

    public void clearAmountField() {
        amountField.clear();
    }

    public String getAmountFieldValue() {
        return getText(amountField, "Amount Field Value")[1];
    }

    public void verifyPageElements() {
        if (isDisplayStatus(quickPaymentPageTitle, "Quick Payment Page Title") &&
                isDisplayStatus(amountField, "Amount Field") &&
                isDisplayStatus(continuePaymentButton, "Continue Payment Button") &&
                isDisplayStatus(closeButton, "Close Button")) {
            passMessage("All essential Quick Payment page elements are displayed");
        } else {
            failMessage("Some essential Quick Payment page elements are missing");
        }
        if (isQuickPaymentPageTitleDisplayed()) {
            passMessage("Quick Payment page title is displayed correctly");
        } else {
            failMessage("Quick Payment page title is not displayed");
        }

        if (isAmountFieldEnabled()) {
            passMessage("Amount input field is accessible and enabled");
        } else {
            failMessage("Amount input field is not accessible");
        }

        if (isContinueButtonEnabled()) {
            failMessage("Continue payment button is accessible and enabled");
        } else {
            passMessage("Continue payment button is accessible and enabled");
        } else {
            failMessage("Continue payment button is not accessible");
        }

        enterAmount("15.75");
        if (isContinueButtonEnabled()) {
            passMessage("Keyboard input for amount field is working");
            passMessage("Continue payment button is accessible and enabled");
        } else {
            failMessage("Continue payment button is not accessible");
        }

        clickOnBackButton();
    }
    public void validateQuickPaymentVisibility(){
        if (isQuickPaymentPageTitleDisplayed()) {
            passMessage("Quick Payment page is successfully displayed");
        } else {
            failMessage("Quick Payment page is not displayed");
        }
    }
    public void validateEnteredAmount(String amount) {
        if (Objects.equals(getAmountFieldValue(), amount)) {
            passMessage("Valid amount entered: " + amount);
        } else {
            logError("Actual Amount entered: " + amount + " is not equal to " + getAmountFieldValue());
            failMessage("Amount entered and showed is not matching");
        }
    }
    public void validateEnteredAmountNegative(String amount) {
        if (Objects.equals(getAmountFieldValue(), amount)) {
            logError("Actual Amount entered: " + amount + " is not equal to " + getAmountFieldValue());
            failMessage("Amount entered and showed is not matching");
        } else {
            passMessage("Invalid amount ( " + amount + " ) entered converted to positive amount : " + getAmountFieldValue());
        }
    }

    public void validateAmount(String amount, boolean isPositiveCase) {
        enterAmount(amount);
        if (isPositiveCase) {
            validateEnteredAmount(amount);
        } else {
            validateEnteredAmountNegative(amount);
        }
        clearAmountField();
    }

    public void validateQuickPaymentBeforeEnteringAmount(){
        if (!isQuickPaymentPageTitleDisplayed()) {
            failMessage("Quick Payment page is not displayed");
            return;
        }

        if (isAmountFieldEnabled()) {
            passMessage("Amount field is enabled and ready for input");
        } else {
            failMessage("Amount field is not enabled");
        }
    }
    public void validatePerformaceBasedOnTimeToLoad(long loadTime) {
        if (loadTime < 3000) { // 3 seconds threshold
            passMessage("Quick Payment page loaded quickly: " + loadTime + "ms");
        } else {
            failMessage("Quick Payment page took too long to load: " + loadTime + "ms");
        }
    }
}
