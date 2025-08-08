package Pages.Calendar;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static Utils.CommonUtils.*;

public class SelectServicePage {
    private final AppiumDriver driver;
    SummaryPage summaryPage;
    public String className;
    public static String costInServiceSelectionpage;

    public SelectServicePage(AppiumDriver driver) {
        this.driver = driver;
        summaryPage = new SummaryPage(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Select a service\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select a service\"]")
    public WebElement servicePageTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Select a class\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select a class\"]")
    public WebElement classPageTitle;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "Back icon")
    private WebElement back;

    @iOSXCUITFindBy(accessibility = "search")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search\"]")
    private WebElement search;

    @iOSXCUITFindBy(accessibility = "no_result_message")
    @AndroidFindBy(accessibility = "no_result_message")
    private WebElement noResultMessage;

    @iOSXCUITFindBy(accessibility = "clear")
    @AndroidFindBy(accessibility = "clear")
    private WebElement clear;

    @iOSXCUITFindBy(accessibility = "cancel")
    private WebElement cancel;

    @iOSXCUITFindBy(accessibility = "create_service")
    @AndroidFindBy(accessibility = "create_service")
    private WebElement createService;

    @iOSXCUITFindBy(accessibility = "assign_service")
    @AndroidFindBy(accessibility = "assign_service")
    private WebElement assignService;

    @iOSXCUITFindBy(accessibility = "close")
    @AndroidFindBy(id = "com.adaptavant.setmore:id/back")
    private WebElement close;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSearchField[@name=\"search\"]/following::XCUIElementTypeTable/child::XCUIElementTypeCell[1]/XCUIElementTypeStaticText[1]")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/title\")")
    public WebElement firstServiceName;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSearchField[@name=\"search\"]/following::XCUIElementTypeTable/child::XCUIElementTypeCell[1]/XCUIElementTypeStaticText[2]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/subtitle\").instance(0)")
    public WebElement firstServiceInfo;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSearchField[@name=\"search\"]/following::XCUIElementTypeTable/child::XCUIElementTypeCell[2]/XCUIElementTypeStaticText[1]")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceIdMatches(\".*:id/title\").instance(1)")
    public WebElement secondServiceName;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSearchField[@name=\"search\"]/following::XCUIElementTypeTable/child::XCUIElementTypeCell[2]/XCUIElementTypeStaticText[2]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/subtitle\").instance(1)")
    public WebElement secondServiceInfo;


    public void clickBack() {
        tap(back, "Back");
    }

    public void clickSearch() {
        tap(search, "Search");
    }

    public void clickClear() {
        tap(clear, "Clear");
    }

    public void clickCancel() {
        tap(cancel, "Cancel");
    }

    public void clickCreateService() {
        tap(createService, "Create Service");
    }

    public void clickAssignService() {
        tap(assignService, "Assign Service");
    }

    public void clickClose() {
        tap(close, "Close");
    }

    public String[] getNoResultMessage() {
        return getText(noResultMessage, "No Result Message");
    }

    public String[] getFirstServiceName() {
        if(appointmentType.equalsIgnoreCase("class")){
            className = firstServiceName.getText();
            return getText(firstServiceName, "Name");
        }
        return getText(firstServiceName, "Name");
    }

    public String[] getSecondServiceName() {
        className = secondServiceName.getText();
        if(appointmentType.equalsIgnoreCase("class")){
            return getText(secondServiceName, "Name");
        }
        return getText(secondServiceName, "Name");
    }

    public String[] getServiceDuration(WebElement serviceInfo) {
        return new String[]{"Duration", parseString(getTextOfElement(serviceInfo))[0]+" minutes"};
    }

    public String[] getServiceBufferTime(WebElement serviceInfo) {
        if(!parseString(getTextOfElement(serviceInfo))[1].equals("0")){
            return new String[]{"Buffer Time", parseString(getTextOfElement(serviceInfo))[1]+" minutes"};
        }
        return new String[]{"Buffer Time", parseString(getTextOfElement(serviceInfo))[1]};
    }

    public String[] getServiceCost(WebElement serviceInfo) {
        costInServiceSelectionpage = parseString(getTextOfElement(serviceInfo))[2];
        return new String[]{"Cost", costInServiceSelectionpage};
    }
    public String[] getClassSeatCount(WebElement serviceInfo) {
        return new String[]{"Seats", parseString(getTextOfElement(serviceInfo))[3]};
    }

    public void selectService(String process) {
        boolean isCreate = process.equals("create");
        if(!isCreate){
            if (appointmentType.equals("class")) {
                summaryPage.clickOnClassName();
            }
            else {
                summaryPage.clickOnAppointmentName();
            }
        }
        String[] serviceName = isCreate ? getFirstServiceName() : getSecondServiceName();
        WebElement serviceInfo = isCreate ? firstServiceInfo : secondServiceInfo;
        WebElement serviceElement = isCreate ? firstServiceName : secondServiceName;
        addValue(serviceName, selectionPageDetail);
        //addValue(getServiceDuration(serviceInfo), selectionPageDetail);
        addValue(getServiceBufferTime(serviceInfo), selectionPageDetail);
        if (process.equals("create")) {
            addValue(getServiceCost(serviceInfo), selectionPageDetail);
        }
        if (appointmentType.equals("class")) {
            addValue(getClassSeatCount(serviceInfo), selectionPageDetail);
            addValue(extractDuration(serviceInfo), selectionPageDetail);
            tap(serviceElement, "Class Name - "+ serviceName[1]);
        }
        else {
            addValue(getServiceDuration(serviceInfo), selectionPageDetail);
            tap(serviceElement, "Service Name - " + serviceName[1]);
        }
    }

    public String[] extractDuration(WebElement element) {
        String text= element.getText();
        Pattern pattern = Pattern.compile("\\d+\\s+mins");
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            String duration = matcher.group().split(" ")[0]; // Extracts "30"
            return new String[]{"Duration", duration+" minutes"};
        }

        throw new IllegalArgumentException("Duration not found in text: " + text);
    }

}
