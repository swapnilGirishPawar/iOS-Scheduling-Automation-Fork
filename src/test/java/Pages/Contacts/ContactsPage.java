package Pages.Contacts;

import Pages.Settings.SettingsPage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static Utils.CommonUtils.tap;

public class ContactsPage {
    public SettingsPage settingsPage;
    private final AppiumDriver driver;
    public ContactsPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
         settingsPage = new SettingsPage(driver);
    }

    @iOSXCUITFindBy(accessibility = "customers_tab")
    @AndroidFindBy(accessibility = "//android.widget.TextView[@text='Customers']")
    private WebElement customers;

    @iOSXCUITFindBy(accessibility = "email")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Email']/following-sibling::android.view.View[1]//android.widget.TextView")
    private WebElement profileEmail;

    @iOSXCUITFindBy(accessibility = "back")
    @AndroidFindBy(accessibility = "GO BACK")
    private WebElement back;

    public void clickCustomersTab() {
        tap(customers, "Customers");
    }

    public String getLoggedInEmail() {
        settingsPage.clickSettings();
        settingsPage.clickContactName();
        String profileUser =  profileEmail.getText();
        tap(back, "back");
        return profileUser;
    }


}
