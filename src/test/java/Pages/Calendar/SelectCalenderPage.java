package Pages.Calendar;

import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SelectCalenderPage extends CommonUtils {
    String staffName;
    private AppiumDriver driver;
    SummaryPage summaryPage;

    public SelectCalenderPage(AppiumDriver driver) {
        this.driver = driver;
        summaryPage = new SummaryPage(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"guest_name\"])[1]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/calendar_name\").instance(0)")
    private WebElement myProfile;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeNavigationBar[@name=\"Select Calendar\"] \n" +
            "/following-sibling::XCUIElementTypeOther \n" +
            "/descendant::XCUIElementTypeTable \n" +
            "/child::XCUIElementTypeCell[2]/child::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").resourceIdMatches(\".*:id/calendar_name\").instance(1)")
    private WebElement secondStaffProfile;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "back")
    private WebElement back;
    @iOSXCUITFindBy(accessibility = "search")
    @AndroidFindBy(accessibility = "search")
    private WebElement search;

    public void clickMyProfile() {
        tap(myProfile, myProfile.getText());
    }

    public void clickSecondStaffProfile() {
        tap(secondStaffProfile, secondStaffProfile.getText());
    }

    public void clickBack() {
        tap(back, "Back");
    }

    public void clickSearch() {
        tap(search, "Search");
    }

    public void selectStaffCalendar(String process) {
        if (process.equalsIgnoreCase("Create")) {
            addValue(getText(myProfile, "Calendar Name"), selectionPageDetail);
            clickMyProfile();
        } else {
            summaryPage.clickOnCalendarName();
            addValue(getText(secondStaffProfile, "Calendar Name"), selectionPageDetail);
            clickSecondStaffProfile();
        }


    }

    public String getSpecificAttribute(WebElement element, String attribute) {
        return element.getAttribute(attribute);
    }

}
