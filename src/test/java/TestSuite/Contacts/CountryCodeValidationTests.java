package TestSuite.Contacts;

import API.CountryServiceManager;
import API.CustomerServiceManager;
import BaseClass.Capabilities;
import BaseClass.Hooks;
import Utils.APIUtils.ApiService;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CountryCodeValidationTests extends Capabilities {
    String backBtn;
    String calendarBtn;
    String cancelSearch;
    List<String> PassedCountries = new ArrayList<>();
    List<String> failedCountries = new ArrayList<>();
    private ApiService apiService;
    private String[] contactInfo;
    String filePath = "src/test/resources/JSONs/SmokeCountryCode.json";

    public CountryCodeValidationTests() throws Exception {
    }


    public Boolean customerFlow(String countryName, String phoneNumber, String dialingCode) throws Throwable {

        return createCustomer(countryName, phoneNumber, dialingCode);
    }

    public Boolean createCustomer(String countryName, String mobileNumber, String dialingCode) {
        driver = (IOSDriver) Hooks.getDriver();
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"Add new customer\"`][1]")).click();
        driver.findElement(AppiumBy.iOSNsPredicateString("name == \"Add manually\" AND label == \"Add manually\" AND type == \"XCUIElementTypeButton\"")).click();
        node.info("Customer Name: " + countryName);
        driver.findElement(AppiumBy.iOSNsPredicateString("value == \"Full name\"")).sendKeys(countryName);
        driver.findElement(AppiumBy.iOSNsPredicateString("value == \"Phone number\"")).sendKeys(mobileNumber);
        node.info("Customer phone number:  " + "+" + dialingCode + " " + mobileNumber);
        driver.findElement(AppiumBy.iOSNsPredicateString("name == \"Save\" AND label == \"Save\" AND type == \"XCUIElementTypeButton\"")).click();
        node.info("Clicked on save button");
        try {
            waitAndClick(AppiumBy.iOSNsPredicateString("name == \"back\""), driver, 10);
            passMessage("Customer created Successfully!!");
        } catch (Exception e) {
            Boolean isSaveButton = driver.findElement(AppiumBy.iOSNsPredicateString("name == \"Save\" AND label == \"Save\" AND type == \"XCUIElementTypeButton\"")).isDisplayed();
            if (isSaveButton) {
                System.out.println("❌ ❌ ❌Customer created Failed!!");
                node.fail("❌ ❌ ❌Customer created Failed!!");
                try {
                    exitCustomerCreate();
                    return false;
                } catch (Exception x) {
                    System.out.println(x);
                }
            }
        }
        return true;
    }

    public void exitCustomerCreate() throws Exception {
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"close\"`]")).click();
        driver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"Discard and leave\"]")).click();
    }

    public void clickElementByXPath(String xpath) throws Exception {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
        } catch (WebDriverException e) {
            throw new Exception("Element not found or not clickable: " + xpath, e);
        }
    }
    public void UpdateCountryAPIRequest(String contactId, String phoneNumber, String name, String locationId) {
        // Prepare the URL with the dynamic contactId
        String url = "https://contacts.anywhere.co/services/data/v2.0/objects/Contact/" + contactId + "/businessProfile";

        // Prepare the request body without the phone number
        String requestBody = String.format("""
                {
                    "linkedLocations": [
                        {
                            "country": "%s",
                            "id": "%s"
                        }
                    ]
                }
                """, name, locationId);
        try {
            // Make the API request
            String response = apiService.makeAPIRequest("PUT", url, requestBody);

            // Check if the response indicates success
            if (response != null) {
                System.out.println("Country value is updated to " + name);
            }
        } catch (Exception e) {
            System.err.println("Country value is not updated: " + name);
            e.printStackTrace();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void updateAndValidateCountryCode() throws Throwable {
        CountryServiceManager serviceManager = new CountryServiceManager();
        this.apiService = new ApiService();
        this.contactInfo = serviceManager.getContactInfo();
        String locationId = contactInfo[0];
        String contactId = contactInfo[1];
        JSONArray countries = serviceManager.readCountryDetails(filePath);

        String PhoneNumber = null;
        CustomerServiceManager customerServiceManager = CustomerServiceManager.getInstance();;

        for (int i = 0; i < countries.length(); i++) {
            JSONObject countryObj = countries.getJSONObject(i);
            String countryName = countryObj.getString("name");
            String dialingCode = countryObj.getString("dialingCode");
            node = test.createNode("Country: " + countryName);
            try {
                PhoneNumber = countryObj.getString("phoneNumber");

            } catch (NullPointerException e) {
                failedCountries.add(countryName);
                System.out.println("⚠️ Country skipped due to unavailable phone number in JSON file: " + countryName);
                continue;
            }
            UpdateCountryAPIRequest(contactId, PhoneNumber, countryName, locationId);
            Boolean status = this.customerFlow(countryName, PhoneNumber, dialingCode);
            if (status) {
                String customerId = customerServiceManager.fetchAndCheckCustomer(countryName, PhoneNumber, dialingCode);
                customerServiceManager.deleteCustomer(customerId);
            }
        }
    }

}