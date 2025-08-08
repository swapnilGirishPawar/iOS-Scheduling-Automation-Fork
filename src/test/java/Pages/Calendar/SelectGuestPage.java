package Pages.Calendar;

import BaseClass.Config;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SelectGuestPage extends CommonUtils {
    AppiumDriver driver;
    public String customerName1;
    String customerName2;
    SummaryPage summaryPage;
    String platform;
    public SelectGuestPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        summaryPage = new SummaryPage(driver);
        platform= Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(accessibility = "guest_name")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/customer_name\").instance(0)")
    private WebElement guestName1;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='guest_name'])[2]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/customer_name\").instance(1)")
    private WebElement guestName2;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='guest_name'])[5]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/customer_name\").instance(2)")
    private WebElement guestName3;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='guest_name'])[6]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/customer_name\").instance(3)")
    private WebElement guestName4;

    @iOSXCUITFindBy(accessibility = "Add new customer")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add new customer']")
    private WebElement AddNewCustomer;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "Back icon")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "search")
    @AndroidFindBy(accessibility = "Search icon")
    private WebElement search;

    //Skip button: Using 'RightBar' as accessibility id for Skip action because the exact accessibility is(Skip) is not performing click action.
    @iOSXCUITFindBy(accessibility = "RightBar")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Skip']")
    private WebElement Skip;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Next']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Next']")
    private WebElement Next;

    @iOSXCUITFindBy(xpath = "test")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Update seat count?\"]")
    private WebElement updateSeatCountPopup;

    @iOSXCUITFindBy(xpath = "test")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button1\"]")
    private WebElement yesUpdate;


    @iOSXCUITFindBy(accessibility = "capsule close")
    @AndroidFindBy(accessibility = "Delete chip icon")
    private WebElement capsuleClose;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"guest_name\"])[1]")
    @AndroidFindBy(xpath = "test")
    private WebElement searchContact;


    public void clickGuestName1() {
        tap(guestName1, guestName1.getText());
    }

    public void clickGuestName2() {
        tap(guestName2, guestName2.getText());
    }

    public void clickGuestName3() {
        tap(guestName3, guestName3.getText());
    }

    public void clickGuestName4() {
        tap(guestName4, guestName4.getText());
    }

    public void clickAddNewCustomer() {
        tap(AddNewCustomer, "AddNewCustomer");
    }

    public void clickBack() {
        tap(back, "back");
    }

    public void clickSearch() {
        tap(search, "search");
    }

    public void clickSkip() {
        tap(Skip, "Skip");
    }

    public void clickNext() {
        tap(Next, "Next");
    }

    public void enterContactName(String contactName) {
        input(search, contactName, "search");
    }

    public void clickSearchedContact() {
        tap(searchContact, searchContact.getText());
    }

    public void clickCapsuleClose() {
        tap(capsuleClose, "capsuleClose");
    }
    public void selectGuest(String process) {
        if (process.equalsIgnoreCase("Create")) {
            handleGuestSelection(true);
        } else {
            summaryPage.clickOnSelectGuest();
            if (isElementDisplayed(Next)){
                clickCapsuleClose();
                clickCapsuleClose();
            }
            handleGuestSelection(false);
        }
    }

    public void clickYesUpdate() {
        tap(yesUpdate, "yesUpdate");
    }

    private void handleGuestSelection(boolean isCreate) {
        if(platform.equalsIgnoreCase("Android")) {
            androidGuestSelect(isCreate);
        }
        else{
            iOSGuestSelect(isCreate);
        }
    }

    public void iOSGuestSelect(boolean isCreate){
        if (isElementDisplayed(Skip)) {
            if (isCreate) {
                customerName1 = guestName1.getAttribute("label");
                customerName2 = guestName2.getAttribute("label");
                clickGuestName1();
                clickGuestName2();
            } else {
                customerName1 = guestName3.getAttribute("label");
                customerName2 = guestName4.getAttribute("label");
                clickGuestName3();
                clickGuestName4();
            }
            clickNext();
        } else {
            if (isCreate) {
                customerName1 = guestName1.getAttribute("label");
                clickGuestName1();
            } else {
                customerName1 = guestName2.getAttribute("label");
                clickGuestName2(); // Assuming this is intentional for "Edit" as well
            }
        }
    }

    public void androidGuestSelect(boolean isCreate){
        if (isElementDisplayed(Skip)) {
            if (isCreate) {
                clickGuestName1();
                clickGuestName2();
                customerName1 = guestName1.getAttribute("text");
                customerName2 = guestName2.getAttribute("text");
            } else {
                clickGuestName3();
                clickGuestName4();
                customerName1 = guestName3.getAttribute("text");
                customerName2 = guestName4.getAttribute("text");
            }
            clickNext();
        } else {
            if (isCreate) {
                customerName1 = guestName1.getAttribute("text");
                clickGuestName1();
            } else {
                customerName1 = guestName2.getAttribute("text");
                clickGuestName2(); // Assuming this is intentional for "Edit" as well
            }
        }
    }

}

































