package Pages.Settings;

import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.CalendarPage;
import Pages.Contacts.ContactsPage;
import Pages.Login.LoginPage;
import TestSuite.Settings.SwitchAccountTests;
import Utils.AccountLoginHandler;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;

import static Utils.CommonUtils.*;

public class SwitchAccountPage {
    private final AppiumDriver driver;
    String platform;
    public String[] businessNames;
    ContactsPage contactsPage;
    CalendarPage calendarPage;

    public SwitchAccountPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        platform = Config.getInstance().getPlatform();
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Choose account\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Choose account']")
    public WebElement switchAccountPageTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Switch\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Switch\"]")
    public WebElement switchButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"back\"]")
    @AndroidFindBy(xpath = "//android.view.View[@clickable='true' and contains(@resource-id, ':id/back')]\n")
    public WebElement backButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeCollectionView")
    @AndroidFindBy(xpath = "test")
    public WebElement listViewOfAccounts;


    public void loginWithPrimaryAccount() {
    }

    public void loginWithSecondaryAccount() {
    }
    public void switchToPrimaryAccount() {
        List<WebElement> accounts = listViewOfAccounts.findElements(By.xpath(".//XCUIElementTypeCell"));
        tap(accounts.get(0), "Primary account");
    }

    public void switchToSecondaryAccount() {
        List<WebElement> accounts = listViewOfAccounts.findElements(By.xpath(".//XCUIElementTypeCell"));
        logInfo("Switching to secondary account - " + accounts.get(0).getText());
        node.info("Switching to secondary account - " + accounts.get(0).getText());
        tap(accounts.get(1), "Secondary account");
    }

    public boolean isSwitchAccountPageTitle() {
        return isDisplayStatus(switchAccountPageTitle, "Switch Account Page");
    }

    public boolean isSwitchButton() {
        return isDisplayStatus(switchButton, "Switch Button");
    }

    public void clickSwitchButton() {
        tap(switchButton, "switchButton");
    }

    public void clickBackButton() {
        tap(backButton, "Back");
    }
    public void secondaryAccountShouldMatchCountOfAccounts() throws Throwable {
        String[] secondaryAccountsFromJson = AccountLoginHandler.secondaryAccounts;
        logInfo("List of accounts available - "+ Arrays.toString(secondaryAccountsFromJson));
        node.info("List of accounts available - "+ Arrays.toString(secondaryAccountsFromJson));
        List<WebElement> accounts = listViewOfAccounts.findElements(By.xpath(".//XCUIElementTypeCell"));
        int countOfSecondaryAccounts = accounts.size();
        Assert.assertEquals(countOfSecondaryAccounts, secondaryAccountsFromJson.length,
                "Mismatch between number of secondary accounts and UI elements.");
        getAllAccountsName();
    }

    public void switchedAccountValidation(){
        // validate the logged account email is not matching.
        validateSwitchedAccountUserInProfile();
    }
    public void validateSwitchedAccountUserInProfile(){
        validateUser();

    }
    public void validateUser() {
        contactsPage = new ContactsPage(Hooks.getDriver());
        calendarPage = new CalendarPage(Hooks.getDriver());
        if (!CommonUtils.loggedInEmail.equals(contactsPage.getLoggedInEmail())) {
            passMessage("User is logged in with secondary Account properly");
        } else {
            logError("Issue in Switched Account Flow");
        }
        calendarPage.tapOnCalendar();
    }

    public String getPrimaryAccountName() {
        return businessNames[0];
    }
    public String getSwitchedAccountName() {
        return businessNames[1];
    }

    public String[] getAllAccountsName(){
        List<WebElement> nameElements = driver.findElements(By.xpath("//XCUIElementTypeCollectionView/XCUIElementTypeCell//XCUIElementTypeStaticText[1]"));
        businessNames = new String[nameElements.size()];
        logInfo("Number of Secondary Businesses available: " + nameElements.size());
            for (int i = 0; i < nameElements.size(); i++) {
                logInfo("Name of secondary Business: " + nameElements.get(i).getText());
                node.info("Name of secondary Business: " + nameElements.get(i).getText());
                businessNames[i] = nameElements.get(i).getText();
            }
            return businessNames;
    }

}
