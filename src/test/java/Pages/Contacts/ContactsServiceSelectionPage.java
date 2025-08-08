package Pages.Contacts;

import BaseClass.Config;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ContactsServiceSelectionPage extends CommonUtils {
    private final AppiumDriver driver;
    String platform;

    public ContactsServiceSelectionPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "com.adaptavant.setmore:id/back")
    private WebElement backButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Create service\"]")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/placeholder_button\"]/android.widget.Button")
    private WebElement createServiceButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"No services to display\"]")
    @AndroidFindBy(accessibility = "com.adaptavant.setmore:id/placeholder_title")
    private WebElement noServicesText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"defaultCheckSym\"])[1]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Selection Button\"])[2]")
    private WebElement firstServiceCheckbox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"radioSym\"]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Selection Button\"])[2]")
    private WebElement firstSelectedServiceCheckbox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"defaultCheckSym\"]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Selection Button\"])[3]")
    private WebElement secondServiceCheckbox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"save\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Done\"]")
    private WebElement saveButton;

    public void clickOnCreateServiceButton() {
        if (isDisplayStatus(noServicesText, "No Services to display")) {
            tap(createServiceButton, "Create service Button");
        }
    }

    public void clickBackButton() {
        tap(backButton, "Back Button");
    }

    public Boolean selectServices() {
        if (isDisplayStatus(firstServiceCheckbox, "Two services Available")) {
            tap(firstServiceCheckbox, "First Service Checkbox");
            return true;
        } else if (isDisplayStatus(noServicesText, "No services available to select")) {
            logError("No Services Available");
            return false;
        } else {
            return false;
        }
    }

    public void clickSaveButton() {
        tap(saveButton, "Save Button");
    }

    public Boolean unSelectFirstService() {
        if (isDisplayStatus(firstSelectedServiceCheckbox, "First Service Checkbox Selected")) {
            tap(firstSelectedServiceCheckbox, "First Service Checkbox");
            clickSaveButton();
            return true;
        } else {
            return false;
        }
    }
}
