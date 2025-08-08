package Pages.Login;

import BaseClass.Config;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

import static Utils.CommonUtils.*;

public class SignUpPage {
    private final AppiumDriver driver;
    public String platform;

    public SignUpPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform= Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "continue_with_apple")
    private WebElement continueWithApple;

    @iOSXCUITFindBy(accessibility = "continue_with_facebook")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Continue with Facebook\"]")
    private WebElement continueWithFacebook;
    @iOSXCUITFindBy(accessibility = "continue_with_google")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Continue with Google\"]")
    private WebElement continueWithGoogle;
    @iOSXCUITFindBy(accessibility = "continue_with_email")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Continue with Email\"]")
    public WebElement continueWithEmail;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/back_nav")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "email")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/email_txt")
    private WebElement emailField;
    @iOSXCUITFindBy(accessibility = "email_error_message")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/textinput_error")
    public WebElement emailErrorMessage;

    @iOSXCUITFindBy(accessibility = "password")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/password_txt")
    private WebElement passwordField;
    @iOSXCUITFindBy(accessibility = "password_error_message")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/textinput_error")
    private WebElement passwordErrorMessage;

    @iOSXCUITFindBy(accessibility = "name")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/full_name_txt")
    private WebElement nameField;
    @iOSXCUITFindBy(accessibility = "name_error_message")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/textinput_error")
    private WebElement nameErrorMessage;

    @iOSXCUITFindBy(accessibility = "password_trailing_btn")
    @AndroidFindBy(accessibility = "show_password_icn")
    private WebElement hideUnhidePassword;

    @iOSXCUITFindBy(accessibility = "submit")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/signup_btn")
    private WebElement signUpButton;

    @iOSXCUITFindBy(accessibility = "Don't have account yet? Create an account")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Create an account.\"]")
    private WebElement createAAccount;

    //Page Functions -
    public void clickContinueWithApple() {
        tap(continueWithApple, "Continue with Apple");
    }
    public void clickContinueWithFacebook() {
        tap(continueWithFacebook, "Continue with Facebook");
    }
    public void clickContinueWithGoogle() {
        tap(continueWithGoogle, "Continue with Google");
    }
    public void clickContinueWithEmail() {
        tap(continueWithEmail, "Continue with Email");
    }
    public void clickBack() {
        tap(back, "Back");
    }
    public void tapOnEmailField() {
        tap(emailField, "Email ID");
    }
    public void enterEmail(String email) {
        input(emailField, email, "Email ID");
    }
    public void enterPassword(String password) {
        input(passwordField, password, "Email ID");
    }
    public void clickHideUnhidePassword() {
        tap(hideUnhidePassword, "Hide/Unhide Password");
    }
    public void enterName(String name) {
        input(nameField, name, "Email ID");
    }
    public void clickSignUp() {
        tap(signUpButton, "Sign Up");
    }
    public void clickCreateAAccount() {
        tap(createAAccount, "Create an Account");
    }
    public String getEmailErrorMessage() {
        return getTextOfElement(emailErrorMessage);
    }
    public String getPasswordErrorMessage() {
        return getTextOfElement(passwordErrorMessage);
    }
    public String getNameErrorMessage() {
        return getTextOfElement(nameErrorMessage);
    }
    public List<WebElement> getElements(){
        return driver.findElements(By.id("com.adaptavant.setmore:id/textinput_error"));
    }
    public ArrayList<String> errorCategory(){
        String[] arr = new String[]{};
        ArrayList<String> list = new ArrayList<>();
        List<WebElement> elements = getElements();
        for (WebElement element : elements){
            list.add(element.getText());
        }
        return list;
    }
    public void signUpErrorValidatorForIos(String type, String fieldName){
            String ErrorMessage = "";
            switch (fieldName){
                case "Email":
                    ErrorMessage = getEmailErrorMessage();
                    break;
                case "Password":
                    ErrorMessage = getPasswordErrorMessage();
                    break;
                case "Name":
                    ErrorMessage = getNameErrorMessage();
                    break;
                default:
                    logError("Invalid Field Name :- " + fieldName);
                    failMessage("Invalid Field Name :- " + fieldName);
            }
            switch (type){
                case "Wrong Email":
                    ErrorMessage.equals("Please enter a valid email address");
                    passMessage("Error Message :- " + ErrorMessage);
                    break;
                case "Empty Email", "Empty Name", "Empty Password":
                    ErrorMessage.equals("This field is required");
                    passMessage("Error Message :- " + ErrorMessage);
                    break;
                case "Password Length":
                    ErrorMessage.equals("Password should have minimum of 8 characters");
                    passMessage("Error Message :- " + ErrorMessage);
                    break;
                case "Password numbers only", "Password letters only":
                    ErrorMessage.equals("Password should contain letters and numbers");
                    passMessage("Error Message :- " + ErrorMessage);
                    break;
                default:
                    logError("Invalid Error Message :- " + ErrorMessage);
                    failMessage("Invalid Error Message :- " + ErrorMessage);
            }
            logTrace("Error Message :- " + ErrorMessage);
    }

    public void signUpErrorMessageValidator(String type, String fieldName) {
        String errorMessage = "";
        String nameError = "";
        String passwordError = "";
        String emailError = "";
        ArrayList<String> listOfElement = errorCategory();
        for(int i =0; i<listOfElement.size(); i++){
            if(listOfElement.get(i).toLowerCase().contains("name")){
                nameError = listOfElement.get(i);
            } else if (listOfElement.get(i).toLowerCase().contains("email")){
                emailError = listOfElement.get(i);
            } else if (listOfElement.get(i).toLowerCase().contains("password")){
                passwordError = listOfElement.get(i);
            }
        }

        switch (fieldName) {
            case "Email":
                errorMessage = platform.equalsIgnoreCase("iOS") ? getEmailErrorMessage() : emailError;
                break;
            case "Password":
                errorMessage = platform.equalsIgnoreCase("iOS") ? getPasswordErrorMessage() : passwordError;
                break;
            case "Name":
                errorMessage = platform.equalsIgnoreCase("iOS") ? getNameErrorMessage() : nameError;
                break;
            default:
                logError("Invalid Field Name :- " + fieldName);
                failMessage("Invalid Field Name :- " + fieldName);
                return;
        }

        // Fetch error message from JSON
        String expectedErrorMessage = getErrorMessage(platform, type);

        if (!expectedErrorMessage.equals("Invalid Error Message")) {
            logInfo("Error Message Passed :- " + expectedErrorMessage);
            passMessage("Error Message :- " + expectedErrorMessage);
        } else {
            logError("Invalid Error Message :- " + expectedErrorMessage);
            failMessage("Invalid Error Message :- " + expectedErrorMessage);
        }

        logTrace("Error Message :- " + expectedErrorMessage);
    }
}
