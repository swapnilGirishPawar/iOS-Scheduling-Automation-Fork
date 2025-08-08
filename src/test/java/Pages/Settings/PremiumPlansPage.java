package Pages.Settings;

import BaseClass.Config;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class PremiumPlansPage extends CommonUtils {
    private final AppiumDriver driver;
    String platform;

    public PremiumPlansPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform= Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Get more with Pro\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Get more with Pro\"]")
    private WebElement billingPageTitle;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Get access to exclusive features.\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Unlock access to exclusive features.\"]")
    private WebElement billingPageTitleSubText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"subscribe\"]")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/subscribe\"]")
    private WebElement subscribeButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"close\"]")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/close\"]")
    private WebElement crossButton;

    @iOSXCUITFindBy(accessibility = "1_user_plan")
    private WebElement oneUserPlan;

    @iOSXCUITFindBy(accessibility = "4_user_plan")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.adaptavant.setmore:id/2–4 users\"]")
    private WebElement twoFourUserPlan;

    @iOSXCUITFindBy(accessibility = "6_user_plan")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.adaptavant.setmore:id/5–6 users\"]")
    private WebElement fourSixUserPlan;

    public void clickOnSubscribeButton() {
        tap(subscribeButton, "Subscribe Button");
    }
    public void clickCrossButton() {
        tap(crossButton, "Cross Button");
    }
    public void clickOnOneUserPlanButton() {
        tap(oneUserPlan, "One User Plan");
    }
    public void clickOnTwoFourUserPlanButton() {
        tap(twoFourUserPlan, "Two User Plan");
    }
    public void clickOnFourSixUserPlanButton() {
        tap(fourSixUserPlan, "Four User Plan");
    }

    public void verifyPremiumPlansPage() {
        boolean allElementsDisplayed =
                isDisplayStatus(billingPageTitle, "Billing Page Title") &&
                        isDisplayStatus(billingPageTitleSubText, "Billing Page Title Sub Text") &&
                        isDisplayStatus(subscribeButton, "Subscribe Button") &&
                        isDisplayStatus(crossButton, "Cross Button") &&
                        isDisplayStatus(twoFourUserPlan, "Two To Four User Plan") &&
                        isDisplayStatus(fourSixUserPlan, "Four To Six User Plan");

        if (allElementsDisplayed) {
            if (platform.equals("iOS")) {
                if (isDisplayStatus(oneUserPlan, "One User Plan")) {
                    passMessage("Premium Plans Page is displayed properly");
                } else {
                    failMessage("Premium Plans Page is not displayed properly");
                }
            } else {
                passMessage("Premium Plans Page is displayed properly");
            }
        } else {
            failMessage("Premium Plans Page is not displayed properly");
        }
    }

}
