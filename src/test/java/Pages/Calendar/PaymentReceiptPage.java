package Pages.Calendar;

import Utils.CommonUtils;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class PaymentReceiptPage extends CommonUtils {
    AppiumDriver driver;

    public PaymentReceiptPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(accessibility = "payer_name")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Payer name\"]/following-sibling::android.widget.TextView")
    private WebElement guestName;

    @iOSXCUITFindBy(accessibility = "total")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Total\"]/following-sibling::android.widget.TextView")
    private WebElement totalAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PURCHASE(S)\"]/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/purchaseDetailTag\"]/android.widget.TextView")
    private WebElement serviceName;

    @iOSXCUITFindBy(accessibility = "cost")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/purchaseDetailTag\"]/android.widget.TextView[2]")
    private WebElement serviceCost;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"cost\"])[2]/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/purchaseDetailTag\"][2]/android.widget.TextView")
    private WebElement addOnServiceName;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"PURCHASE(S)\"]/following-sibling::XCUIElementTypeStaticText)[4]")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.adaptavant.setmore:id/purchaseDetailTag\"][2]/android.widget.TextView[2]")
    private WebElement addOnServiceCost;

    @iOSXCUITFindBy(accessibility = "payment_mode")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cash\"]")
    private WebElement paymentMode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"discount\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Discount\"]/following-sibling::android.widget.TextView")
    private WebElement discountAmount;

    @iOSXCUITFindBy(accessibility = "close")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/back")
    private WebElement close;

    @iOSXCUITFindBy(accessibility = "guest")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"paymentStatus\"]/preceding-sibling::android.widget.TextView[2]")
    private WebElement paymentHistoryGuestName;

    @iOSXCUITFindBy(accessibility = "amount")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"paymentStatus\"]/preceding-sibling::android.widget.TextView[3]")
    private WebElement paymentHistoryTotalAmount;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/back")
    private WebElement back;

    public void clickClose() {
        tap(close, "Close");
    }

    public void clickBack() {
        tap(back, "Back");
    }

    public void getPaymentRecieptDetails() {
        String content;
        Markup m;
        contentBuilder = new StringBuilder();
        String heading = "** " + "Payment Receipt Details" + " **"; // Markdown bold
        contentBuilder.append(heading + "\n");
        addDetails(getCustomerName(), paymentReceiptDetails);
        addDetails(getTotalAmount(), paymentReceiptDetails);
        addDetails(getPaymentMethod(), paymentReceiptDetails);
        addDetails(getServiceName(), paymentReceiptDetails);
        addDetails(getServiceCost(), paymentReceiptDetails);
        addDetails(getAddOnName(), paymentReceiptDetails);
        addDetails(getAddOnCost(), paymentReceiptDetails);
        addDetails(getDiscountAmount(), paymentReceiptDetails);
        content = contentBuilder.toString();
        m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }



    public String[] getCustomerName() {
        return getText(guestName, "Customer Name");
    }

    public String[] getTotalAmount() {
        return getText(totalAmount, "Total Amount");
    }

    public String[] getPaymentMethod() {
        return getText(paymentMode, "Payment Mode");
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

    public String[] getPaymentHistoryCustomerName() {
        return getText(paymentHistoryGuestName, "Customer Name");
    }

    public String[] getPaymentHistoryTotalAmount() {
        return getText(paymentHistoryTotalAmount, "Total Amount");
    }

    public void validatePaymentDetails(){
        getPaymentRecieptDetails();
        validateDetails();
        getPaymentDetailsToVerifyHistory();
    }
    public void validateDetails(){
        validate(paymentSummaryPageDetails, paymentReceiptDetails, "Summary", "Reciept");
    }

    public void getPaymentHistoryDetails() {
        String content;
        Markup m;
        contentBuilder = new StringBuilder();
        String heading = "** " + "Payment History Details" + " **"; // Markdown bold
        contentBuilder.append(heading + "\n");
        addDetails(getPaymentHistoryCustomerName(), paymentDetailsToVerifyHistory);
        addDetails(getPaymentHistoryTotalAmount(), paymentDetailsToVerifyHistory);
        content = contentBuilder.toString();
        m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }

    public void validatePaymentHistoryDetails() {
        isDisplayStatus(paymentHistoryGuestName, "Payment History Guest Name");
        getPaymentHistoryDetails();
        validate(paymentDetailsToVerifyHistory, paymentHistoryDetails, "Receipt", "Payment History");
    }

    public void getPaymentDetailsToVerifyHistory() {
        contentBuilder = new StringBuilder();
        String heading = "** " + "Payment Receipt Details" + " **"; // Markdown bold
        contentBuilder.append(heading + "\n");
        addDetails(getCustomerName(), paymentHistoryDetails);
        addDetails(getTotalAmount(), paymentHistoryDetails);
        String content = contentBuilder.toString();
        Markup m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }

}
