package TestSuite.Login;

import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Login.OnboardingPage;
import Pages.Login.SignUpPage;
import Utils.CommonUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;

import static Utils.SheetsQuickstart.storeEmailInGoogleSheet;

public class SignUpTests extends CommonUtils {
    private SignUpPage signUpPage;
    private OnboardingPage onboardingPage;
    private CalendarPage calendarPage;
    public String platform;

    @BeforeClass
    public void setup() {
        signUpPage = new SignUpPage(Hooks.getDriver());
        onboardingPage = new OnboardingPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        test = extent.createTest("Sign Up");
        platform= Config.getInstance().getPlatform();
    }

    @BeforeMethod
    public void setupReportNode(Method method) {
        node = test.createNode(method.getAnnotation(Test.class).description());
    }

    @Test(priority =0, enabled = true, description = "Sign Up without entering any data")
    public void signUpWithoutData() {
        signUpPage.clickCreateAAccount();
        signUpPage.clickContinueWithEmail();
        signUpPage.tapOnEmailField();
        signUpPage.clickSignUp();
        if(platform.equalsIgnoreCase("iOS")){
            signUpPage.signUpErrorValidatorForIos("Empty Email", "Email");
            signUpPage.signUpErrorValidatorForIos("Empty Password", "Password");
            signUpPage.signUpErrorValidatorForIos("Empty Name", "Name");
        }
        else if(platform.equalsIgnoreCase("Android")){
            signUpPage.signUpErrorMessageValidator("Empty Email", "Email");
            signUpPage.signUpErrorMessageValidator("Empty Password", "Password");
            signUpPage.signUpErrorMessageValidator("Empty Name", "Name");
        }
        signUpPage.clickBack();
    }
    @Test(priority =1, enabled = true, description = "Sign Up with invalid email")
    public void signUpWithEmailWithWrongEmail() throws InterruptedException {
        signUpPage.clickContinueWithEmail();
        signUpPage.enterEmail("test@naukdrio,ccom");
        signUpPage.enterPassword("Setmore@123");
        signUpPage.clickSignUp();
        if(platform.equalsIgnoreCase("iOS")){
            signUpPage.signUpErrorValidatorForIos("Wrong Email", "Email");
        }
        else if(platform.equalsIgnoreCase("Android")){
            signUpPage.signUpErrorMessageValidator("Wrong Email", "Email");
        }
        signUpPage.clickBack();
    }

    @Test(priority =2, enabled = true, description = "sign up with valid email and less number of characters password")
    public void signUpWithEmailWithLessPassword() throws InterruptedException {
        signUpPage.clickContinueWithEmail();
        signUpPage.enterEmail("checksignup@maildrop.cc");
        signUpPage.enterPassword("set123");
        signUpPage.clickSignUp();
        if(platform.equalsIgnoreCase("iOS")){
            signUpPage.signUpErrorValidatorForIos("Password Length", "Password");
        }
        else if (platform.equalsIgnoreCase("Android")){
            signUpPage.signUpErrorMessageValidator("Password Length", "Password");
        }
        signUpPage.clickBack();
    }

    @Test(priority =3, enabled = true, description = "sign up with valid email and numbers only password")
    public void signUpWithEmailWithNumbersOnlyPassword() throws InterruptedException {
        signUpPage.clickContinueWithEmail();
        signUpPage.enterEmail("checksignup@maildrop.cc");
        signUpPage.enterPassword("123456789");
        signUpPage.clickSignUp();
        if (platform.equalsIgnoreCase("iOS")){
            signUpPage.signUpErrorValidatorForIos("Password letters only", "Password");
        }
        else if(platform.equalsIgnoreCase("Android")){
            signUpPage.signUpErrorMessageValidator("Password letters only", "Password");
        }
        signUpPage.clickBack();
    }
    @Test(priority =4, enabled = true, description = "sign up with valid email and letters only password")
    public void signUpWithEmailWithLettersOnlyPassword() throws InterruptedException {
        Thread.sleep(2500); // We need to wait until update password popup terminates, so this sleep is required
        if(isDisplayStatus(signUpPage.continueWithEmail, "Continue with Email")){
            signUpPage.clickContinueWithEmail();
        }
        signUpPage.enterEmail("checksignup12@maildrop.cc");
        signUpPage.enterPassword("ABCDEFGHIJK");
        signUpPage.clickSignUp();
        if(platform.equalsIgnoreCase("iOS")){
            signUpPage.signUpErrorValidatorForIos("Password numbers only", "Password");
        }
        else if(platform.equalsIgnoreCase("Android")){
            signUpPage.signUpErrorMessageValidator("Password numbers only", "Password");
        }
        signUpPage.clickBack();
    }

    @Test(priority =5, enabled = true, description = "sign up with valid email and password")
    public void signUpWithEmailWithValidEmailAndPassword() throws InterruptedException, GeneralSecurityException, IOException {
        Thread.sleep(2500); // We need to wait until update password popup terminates, so this sleep is required
        if(isDisplayStatus(signUpPage.continueWithEmail, "Continue with Email")){
            signUpPage.clickContinueWithEmail();
        }
        String email = generateRandomEmail();
        signUpPage.enterEmail(email);
        signUpPage.enterPassword("setmore23");
        signUpPage.enterName("Setmore Automation");
        signUpPage.clickSignUp();
        storeEmailInGoogleSheet(email);
        onboardingPage.onBoardingBrand();
        onboardingPage.onBoardingIndustry();
        onboardingPage.onBoardingTimeZone();
        Thread.sleep(3000);
        if(isDisplayStatus(calendarPage.calendar, "Calendar Tab") && isDisplayStatus(calendarPage.globalPlusButton, "Global Plus Button")){
            passMessage("Signed Up successfully with valid email and password");
        }
    }

}
