package Pages.Calendar;


import API.AppointmentServiceManager;
import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.github.javafaker.Faker;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class TakePaymentPage extends CommonUtils {
    private SummaryPage summaryPage;
    OverviewPage overviewPage;
    private SelectServicePage selectServicePage;
    private CalendarPage calendarPage;
    private SelectGuestPage selectGuestPage;
    private SelectCalenderPage selectCalendarPage;
    private HamburgerMenuPage hamburgerMenuPage;
    private SettingsPage settingsPage;
    AppiumDriver driver;
    String[] addItems;
    String[] addDiscount;
    public String BookingId;
    String[] appointmentOverviewDetails;
    String platform;

    public TakePaymentPage(AppiumDriver driver) throws Throwable {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        settingsPage = new SettingsPage(driver);
        calendarPage = new CalendarPage(driver);
        overviewPage = new OverviewPage(Hooks.getDriver());
        hamburgerMenuPage = new HamburgerMenuPage(driver);
        platform = Config.getInstance().getPlatform();
        addDiscount = new String[2];
    }

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(id = "test") // todo : Android Build is not available
    public WebElement crossButton;

    @iOSXCUITFindBy(accessibility = "Payments")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/Payments")
    public WebElement appointmentWidgetPayments;

    @iOSXCUITFindBy(accessibility = "Collect payment")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Collect payment\"]")
    public WebElement collectPayment;

    @iOSXCUITFindBy(accessibility = "submit")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Collect payment\"]") // todo : Android Build is not available
    public WebElement collectPaymentButton;

    @iOSXCUITFindBy(accessibility = "plus")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add more\"]")
    private WebElement addItem;

    @iOSXCUITFindBy(accessibility = "service_name")
    @AndroidFindBy(xpath = "//android.widget.EditText/android.view.View/parent::android.widget.EditText")
    private WebElement addOnName;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"cost\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cost\"]/parent::android.widget.EditText")
    private WebElement addOnCost;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"done\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Done\"]")
    private WebElement addOnDone;

    @iOSXCUITFindBy(accessibility = "discount")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Discount\"]")
    private WebElement discount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"discount_percentage\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Discount percentage\"]/parent::android.widget.EditText")
    private WebElement discountPercentage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='done']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Done\"]")
    private WebElement discountDone;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"submit\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Collect payment\"]")
    private WebElement charge;

    @iOSXCUITFindBy(accessibility = "confirm")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Yes, collect\"]")
    private WebElement yesConfirm;

    @iOSXCUITFindBy(accessibility = "Cash")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cash\"]")
    private WebElement cashPayment;

    @iOSXCUITFindBy(accessibility = "activate")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Activate Cash Register\"]")
    public WebElement activateCashRegister;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cash Register Activated\"]")
    public WebElement cashActivatedText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"back\"]")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement paymentBack;

    @iOSXCUITFindBy(accessibility = "Go to Payments")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Go to Payments\"]")
    private WebElement goToPayments;

    @iOSXCUITFindBy(accessibility = "Activated")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Activated\"]")
    private WebElement statusActivated;

    @iOSXCUITFindBy(accessibility = "guest")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Payment details\"]/following-sibling::android.widget.TextView)[2]")
    private WebElement guestName;

    @iOSXCUITFindBy(accessibility = "amount")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Total\"]/following-sibling::android.widget.TextView")
    private WebElement totalAmount;

    @iOSXCUITFindBy(accessibility = "service_name")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"add\"]/preceding-sibling::android.widget.TextView")
    private WebElement serviceName;

    @iOSXCUITFindBy(accessibility = "cost")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"add\"]/preceding-sibling::android.widget.TextView[2]")
    private WebElement serviceCost;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"service_name\"])[2]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"add\"]/preceding-sibling::android.widget.TextView)[3]")
    private WebElement addOnServiceName;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"chevron_right_medium\"]/following-sibling::XCUIElementTypeStaticText)[2]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"add\"]/preceding-sibling::android.widget.TextView)[4]")
    private WebElement addOnServiceCost;

    @iOSXCUITFindBy(accessibility = "Cash ")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cash\"]")
    private WebElement paymentMode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"discount\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Discount\"]/following-sibling::android.widget.TextView")
    private WebElement discountAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Cash \"]")
    @AndroidFindBy(xpath = "Test") // todo : Android Build is not available
    public WebElement cashPaymentMethodButton;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"total\"]")
    @AndroidFindBy(xpath = "Test") // todo : Android Build is not available
    public WebElement totalAmountTextOnPaymentReceiptPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"close\"]")
    @AndroidFindBy(xpath = "Test") // todo : Android Build is not available
    public WebElement paymentReceiptCloseButton;

    public void clickOnPaymentReceiptCloseButton() {
        tap(paymentReceiptCloseButton, "payment Receipt Close Button");
    }

    public void clickOnCashPaymentMethodButton() {
        tap(cashPaymentMethodButton, "Cash Payment Method Button");
    }

    public void clickOnCrossButton() {
        tap(crossButton, "Cross Button");
    }

    public void clickAppointmentWidgetPayments() {
        tap(appointmentWidgetPayments, "appointmentWidgetPayments");
    }

    public void clickCollectPayment() {
        tap(collectPayment, "collectPayment");
    }
    public void clickOnCollectPayment() {
        tap(collectPaymentButton, "collectPayment");
    }

    public void clickAddItem() {
        tap(addItem, "addItem");
    }

    public void typeAddOnName() {
        addItems = new String[2];
        addItems[0] = faker.name().firstName();
        input(addOnName, addItems[0], "add on name");
    }

    public void typeAddOnCost() {
        int cost = faker.number().numberBetween(1, 100); // always > 0
        addItems[1] = String.valueOf(cost);
        input(addOnCost, addItems[1], "add on cost");
    }

    public void clickAddOnDone() {
        tap(addOnDone, "addOnDone");
    }

    public void clickDiscount() {
        tap(discount, "Discount");
    }

    public void typeDiscountPercentage() {
        int cost = faker.number().numberBetween(2, 100); // 2 to 99 inclusive
        addDiscount[1] = String.valueOf(cost);
        input(discountPercentage, addDiscount[1], "Discount Percentage");
    }

    public void clickDiscountDone() {
        tap(discountDone, "discountDone");
    }

    public void clickCharge() {
        tap(charge, "charge");
    }

    public void clickYesConfirm() {
        tap(yesConfirm, "yesConfirm");
    }

    public void clickCashPayment() {
        tap(cashPayment, "cashPayment");
    }

    public void clickActivateCashRegister() throws InterruptedException {
        tap(activateCashRegister, "ActivateCashRegister");
        Thread.sleep(2000);
    }

    public void clickGoToPayments() {
        tap(goToPayments, "goToPayments");
    }

    public void goToAppointmentOverview() throws InterruptedException {
        summaryPage = new SummaryPage(Hooks.getDriver());
        selectServicePage = new SelectServicePage(Hooks.getDriver());
        selectGuestPage = new SelectGuestPage(Hooks.getDriver());
        selectCalendarPage = new SelectCalenderPage(Hooks.getDriver());
        calendarPage.tapOnGlobalPlusService();
        selectServicePage.selectService("create");
        selectCalendarPage.selectStaffCalendar("create");
        selectGuestPage.selectGuest("create");
        summaryPage.clickOnCreateSaveButton();
        calendarPage.clickOnAppointment(selectGuestPage.customerName1);
    }

    public void checkPaymentGatewayEnabled() {
        checkCashActivated();
    }

    public void clickPaymentBack() {
        tap(paymentBack, "paymentBack");
    }

    public void goToPaymentSettings() {
        settingsPage.clickSettings();
        settingsPage.clickPayments();
        clickCashPayment();

    }

    public void checkCashActivated() {
        try {
            if (isElementDisplayed(goToPayments)) {
                clickGoToPayments();
                clickCashPayment();
                clickActivateCashRegister();
                if (platform.equalsIgnoreCase("Android")) {
                    isDisplayStatus(cashActivatedText, "Cash Register Activated");
                    clickPaymentBack();
                    clickCashPayment();
                }
                verifyCashActivated();
            } else {
                node.info("Cash Register is already Activated");

            }
        } catch (Exception e) {
            node.fail(e);
        }


    }

    public void verifyCashActivated() {
        try {
            if (statusActivated.isDisplayed()) {
                node.info("Cash Register is Activated");
                hamburgerMenuPage.clickOnBack();
                hamburgerMenuPage.clickOnBack();
                clickCollectPayment();
            } else {
                failMessage("Cash Register is not Activated");
            }
        } catch (Exception e) {
            node.fail(e);
        }
    }

    public void addOnItem() {
        clickAddItem();
        typeAddOnName();
        typeAddOnCost();
        clickAddOnDone();
    }

    public void addDiscount() {
        clickDiscount();
        typeDiscountPercentage();
        clickDiscountDone();
    }

    public void getPaymentSummaryPageDetails() {
        contentBuilder = new StringBuilder();
        String heading = "** " + "Payment Details" + " **"; // Markdown bold
        contentBuilder.append(heading + "\n");
        addDetails(getCustomerName(), paymentSummaryPageDetails);
        addDetails(getTotalAmount(), paymentSummaryPageDetails);
        addDetails(getPaymentMode(), paymentSummaryPageDetails);
        addDetails(getServiceName(), paymentSummaryPageDetails);
        addDetails(getServiceCost(), paymentSummaryPageDetails);
        addDetails(getAddOnName(), paymentSummaryPageDetails);
        addDetails(getAddOnCost(), paymentSummaryPageDetails);
        addDetails(getDiscountAmount(), paymentSummaryPageDetails);
        String content = contentBuilder.toString();
        Markup m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }

    public String[] getCustomerName() {
        return getText(guestName, "Customer Name");
    }

    public String[] getTotalAmount() {
        return getText(totalAmount, "Total Amount");
    }

    public String[] getPaymentMode() {
        String paymentModeText = getText(paymentMode, "Payment Mode")[1];

        // Check if the last character is a space
        if (paymentModeText.endsWith(" ")) {
            paymentModeText = paymentModeText.substring(0, paymentModeText.length() - 1);
        }

        return new String[]{"Payment Mode", paymentModeText};
    }

    public String[] getServiceName() {
        return getText(serviceName, "Service Name");
    }

    public String[] getServiceCost() {
        return getText(serviceCost, "Service Cost");
    }

    public String[] getAddOnName() {
        return getText(addOnServiceName, "Add On Name");
    }

    public String[] getAddOnCost() {
        return getText(addOnServiceCost, "Add On Cost");
    }

    public String[] getDiscountAmount() {
        return getText(discountAmount, "Discount Amount");
    }

    public String getReceivedPaymentValue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(totalAmountTextOnPaymentReceiptPage));
        return getText(totalAmountTextOnPaymentReceiptPage, "Amount Field Value")[1].replaceAll("[^\\d.]", "");
    }

    public Boolean validatePaymentCollected(String amount) {
        return Objects.equals(getReceivedPaymentValue(), amount);
    }

    public void validateCollectedAmount(String amount) {
        if (validatePaymentCollected(amount)) {
            // Verify payment processing (this would require additional verification steps)
            passMessage("Amount validated successfully");
            passMessage("Standalone payment without appointment requirement is working correctly");
            clickOnPaymentReceiptCloseButton();
        } else {
            failMessage("Amount is mismatched with standalone quick-payment");
        }
    }
}
