package Utils;

import BaseClass.Config;
import BaseClass.Hooks;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.github.javafaker.Faker;
import freemarker.core.ParseException;
import io.appium.java_client.*;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;

import java.io.*;
import java.net.ServerSocket;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.testng.AssertJUnit.fail;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;

public class CommonUtils {
    public static String reportFolderPath = "reports";
    public static Properties Prop;
    public static IOSDriver driver;
    public static ExtentSparkReporter spark;
    public static ExtentTest test;
    public static ExtentTest node;
    public static String currentAppointment;
    public static ExtentReports extent = new ExtentReports();
    public static WebDriverWait wait;
    public static String customerName;
    public String companyName;
    public String staffName;
    protected static String platform;
    public List<String> attributeNames = new ArrayList<String>();
    public List<String> overviewListLogs = new ArrayList<String>();
    public List<String> createListLogs = new ArrayList<String>();
    public List<String> editOverviewPageListLogs = new ArrayList<String>();
    public List<String> editPageListLogs = new ArrayList<String>();
    public List<String> createList = new ArrayList<String>();
    public List<String> overviewList = new ArrayList<String>();
    public List<String> editPageList = new ArrayList<String>();
    public List<String> editOverviewPageList = new ArrayList<String>();
    public List<String> serviceListLogs = new ArrayList<String>();
    public List<String> serviceList = new ArrayList<String>();
    public List<String> serviceOverViewListLogs = new ArrayList<String>();
    public List<String> serviceOverViewList = new ArrayList<String>();
    public List<String> addNewCustomerListLogs = new ArrayList<String>();
    public List<String> addNewCustomerList = new ArrayList<String>();
    public List<String> addNewCustomerOverviewListLogs = new ArrayList<String>();
    public List<String> appointmentInformationList = new ArrayList<String>();
    public List<String> appointmentList = new ArrayList<String>();
    public List<String> addNewCustomerOverviewList = new ArrayList<String>();
    public List<String> serviceEditOverViewList = new ArrayList<String>();
    public List<String> serviceEditOverViewListLogs = new ArrayList<String>();
    public List<String> editCustomerListLogs = new ArrayList<String>();
    public List<String> editCustomerList = new ArrayList<String>();
    public List<String> editOverviewListLogs = new ArrayList<String>();
    public List<String> editOverviewList = new ArrayList<String>();

    // POM
    public static Map<String, String> overviewPageDetail = new HashMap();
    public static Map<String, String> summaryPageDetail = new HashMap();
    public static Map<String, String> paymentSummaryPageDetails = new HashMap();
    public static Map<String, String> paymentReceiptDetails = new HashMap();
    public static Map<String, String> paymentDetailsToVerifyHistory = new HashMap();
    public static Map<String, String> paymentHistoryDetails = new HashMap();
    public static Map<String, String> selectionPageDetail = new HashMap();
    public static Map<String, String> staffWorkingHours = new HashMap<>();
    public static AppiumDriverLocalService service;
    public static String LocatorPropertiesFile = "./src/test/resources/Locator.properties";
    public static String AppConfigFilePath = "./src/test/resources/app.properties";
    public static String LocatorPropertiesFile3 = "./src/test/resources/Login.properties";
    public static String apiUrlfromSheets = "./src/test/resources/apiurl.properties";
    public static String email;
    public static boolean activate = false;
    public static boolean displayStatus = false;
    protected static final Logger logger = LogManager.getLogger(CommonUtils.class);
    public static StringBuilder contentBuilder;
    public static String appointmentType;
    public static String contactType;
    public static Boolean rtm = false;
    public static String process;
    public static JSONObject errorMessages;
    public static String simulatorUdid = "E407E22B-29B1-4866-8D89-7437AA49244D";
    public static String BuildNumber = "530";
    public static String rocketEmoji = "\uD83D\uDE80";
    public static String app;
    public static String accountType = "NA";
    public static String loggedInEmail;

    public static WebElement selectCreatedAppointment(AppiumDriver driver, String a) {
        return driver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + a + "')]"));
    }

    public static By selectCreatedAppointmentByElement(AppiumDriver driver, String a) {
        return By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + a + "')]");
    }

    // Appium Server snippets :-
    public static AppiumDriverLocalService startServer() {
        boolean flag = checkIfServerRunning(4723);
        if (!flag) {
            AppiumServiceBuilder builder = new AppiumServiceBuilder();
            builder.withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js")).usingDriverExecutable(new File("/usr/local/bin/node")).usingPort(4723).withArgument(GeneralServerFlag.USE_PLUGINS, "element-wait").withLogFile(new File("test-output/AppiumLogs/" + "AppiumLog.txt"));
            service = AppiumDriverLocalService.buildService(builder);
            service.start();
        }
        return service;
    }

    public static boolean checkIfServerRunning(int portNumber) {
        boolean isServerRunning = false;
        ServerSocket serversocket;
        try {
            serversocket = new ServerSocket(portNumber);
            serversocket.close();
        } catch (IOException e) {
            isServerRunning = true;
        }
        return isServerRunning;
    }

    public static String notes() {
        String note = "";
        long number = randomNumber(1, 5);
        if (number == 1) {
            note = "Verify that the case number is " + randomPhoneNumber();
        } else if (number == 2) {
            note = "The last recorded vaccination date is " + currentDateFormat();
        } else if (number == 3) {
            note = randomTamilName() + " " + randomEmoji();
        } else if (number == 4) {
            note = randomCharacter();
        } else {
            String newlineNote = randomFullName() + "\n" + randomFullName();
            note = newlineNote;
        }
        return note;
    }

    public static String currentDateFormat() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return currentDate.format(formatter);
    }

    public static String randomCharacter() {
        String randomLetter = faker.lorem().characters(1);
        return String.valueOf(randomLetter.charAt(0));
    }

    public static long randomNumber(long from, long to) {

        return faker.number().numberBetween(from, to);
    }

    public static String randomTamilName() {
        Random random = new Random();
        List<String> tamilNames = Arrays.asList("மன்னன்", "பயணம்", "வணக்கம்");
        int index = random.nextInt(tamilNames.size());
        String randomTamilName = tamilNames.get(index);
        return randomTamilName;
    }

    public static String randomEmoji() {
        Random random = new Random();
        List<String> emojiList = Arrays.asList("\uD83D\uDC89", // 💉 - Syringe
                "\uD83D\uDC8A", // 💊 - Pill
                "\uD83E\uDEA0", // 🦠 - Microbe
                "\uD83E\uDE79", // 🩹 - Adhesive Bandage
                "\uD83E\uDE7A", // 🩺 - Stethoscope
                "\uD83E\uDE78", // 🩸 - Drop of Blood
                "\uD83D\uDC87\u200D\u2640\uFE0F", // 💇‍♀️ - Woman Getting Haircut
                "\uD83D\uDC87\u200D\u2642\uFE0F", // 💇‍♂️ - Man Getting Haircut
                "\uD83D\uDC85"); // 💅 - Nail Polish
        int index = random.nextInt(emojiList.size());
        String randomEmoji = emojiList.get(index);
        return randomEmoji;
    }

    protected static String extractDate(String timeRange) {
        String[] parts = timeRange.split("‧");
        String date = parts[0].trim();
        return date;
    }

    protected static String extractStartTime(String timeRange) {
        int dotIndex = timeRange.indexOf("‧");
        int hyphenIndex = timeRange.indexOf(" - ");
        String valueBetween = timeRange.substring(dotIndex + 2, hyphenIndex);
        return valueBetween;
    }

    protected static String extractEndTime(String timeRange) {
        String[] parts = timeRange.split("-");
        String endTime = parts[1].trim();
        return endTime;
    }

    public static WebElement mobileElement(String element) throws Throwable {
        logTrace("Attempting to locate mobile element: " + element);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        if (value != null) {
        } else {
            logError("Failed to locate mobile element: " + element);
            node.fail("Unable to locate the element [ " + element + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully located mobile element: " + element);
        return value;
    }

    public static String ReadProperties(String Property, String Location) {
        Prop = new Properties();
        File FileLocation = new File(Location);
        try (FileReader ReadFile = new FileReader(FileLocation)) {
            Prop.load(ReadFile);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return Prop.getProperty(Property);
    }

    public void deleteAppointment(String name) throws Throwable {
        logTrace("Attempting to delete the [" + name + "] appointment");
        tapOnElement("Booking.threeDotsEventButton", "Three dots in the overview page");
        tapOnElement("Booking.deleteEventButton", "Delete button");
        tapOnElement("Booking.confirmDeleteEventButton", "Yes, Delete");
        visibilityOfElement("BottomNavBar.calendar", driver);
        if (driver.getPageSource().contains(name)) {
            logError("The deleted [" + name + "] appointment is still displaying");
            node.log(Status.FAIL, "The deleted [" + name + "] appointment is still displaying", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Faied image").build());
        } else {
            logInfo("The deleted [" + name + "] appointment is not displaying");
            passMessage("The deleted [" + name + "] appointment is not displaying");
        }
        logTrace("Successfully deleted the [" + name + "] appointment");
    }

    // Helper function to check if the element is displayed
    protected boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public static void removeAllProperties(String filePath) {
        Properties properties = new Properties();
        try (FileOutputStream fileOutputStream = new FileOutputStream(filePath)) {
            // Clear all properties
            properties.clear();
            // Save the empty properties to the file
            properties.store(fileOutputStream, null);
            logTrace("All data removed from " + filePath);
        } catch (IOException e) {
            logError("Failed to remove all properties from file: " + filePath);
            e.printStackTrace();
        }
    }

    // Unknown snipets :-
    public String address() throws Throwable {
        String country = getTextOfElement("Customers.countryText");
        scrolldown("Website", driver);
        String address = getTextOfElement("Customers.addressText");
        String city = getTextOfElement("Customers.cityText");
        String state = getTextOfElement("Customers.stateText");
        String postalCode = getTextOfElement("Customers.postalText");
        String combinedAddress = address + ", " + city + ", " + state + ", " + country + " - " + postalCode;
        return combinedAddress;
    }

    public static void editNext() {
        driver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"Anywhere_Back\"]")).click();
        driver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"Cancel\"]")).click();
    }

    // Common Functions:-=
    public static void implicitlyWait(int sec) {
        driver.manage().timeouts().implicitlyWait(sec, TimeUnit.SECONDS);
    }

    // action functions :-
    public static void print(String action) {
        node.log(Status.INFO, action);
        System.out.println(action);
    }

    public static String getBase64(AppiumDriver driver) {
        String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        return base64;
    }

    public static boolean validateStringList(List<String> list1, List<String> list2, List<String> attributeNames) throws Exception {
        if (list1.size() != list2.size()) {
            logError("List sizes are not equal");
            System.out.println("not equal");
            node.fail("list size of both are not equal");
            fail("list size of both are not equal");
            return false;
        }
        boolean listsAreEqual = true;

        for (int i = 0; i < list1.size(); i++) {
            if (attributeNames.get(i).equalsIgnoreCase("Buffer") && !activate) {
                continue;
            } else {
                if (!list1.get(i).equals(list2.get(i))) {
                    listsAreEqual = false;
                    String errorMessage = list1.get(i) + " and " + list2.get(i) + " are not matched";
                    String error = "<b>" + process + " " + currentAppointment + " " + attributeNames.get(i) + " are not matched with " + currentAppointment + " overview " + attributeNames.get(i) + "</b>";
                    logError(errorMessage);
                    node.fail(error, MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver)).build());
                } else {
                    String passMessage = "<b>" + process + " " + currentAppointment + " " + attributeNames.get(i) + " are matched with " + currentAppointment + " overview" + attributeNames.get(i) + "</b>" + greenTick();
                    node.pass(passMessage);
                }
            }
        }
        return listsAreEqual;
    }

    public static boolean validateStringLists(List<String> createdList, List<String> overviewList, List<String> attributeNames) throws Exception {
        // Check if the sizes of the lists are equal
        Assert.assertEquals(createdList.size(), overviewList.size(), "List sizes are not equal");

        boolean listsAreEqual = true;

        for (int i = 0; i < createdList.size(); i++) {
            try {
                // Assert that each element in list1 is equal to the corresponding element in list2
                Assert.assertEquals(createdList.get(i), overviewList.get(i));

                // If the assertion passes, log a pass message
                String passMessage;
                if (currentAppointment != null) {
                    passMessage = "<b>" + process + " " + currentAppointment + " " + attributeNames.get(i) + " are matched with " + currentAppointment + " overview " + attributeNames.get(i) + "</b>" + greenTick();
                } else {
                    passMessage = "<b>" + process + " (" + attributeNames.get(i) + ") are matched with overview page (" + attributeNames.get(i) + ")</b>" + greenTick();
                }
                node.pass(passMessage);
            } catch (AssertionError e) {
                // If the assertion fails, set listsAreEqual to false and log a failure message
                listsAreEqual = false;
                String errorMessage = "<b>" + process + " " + currentAppointment + " " + attributeNames.get(i) + " are not matched with " + currentAppointment + " overview " + attributeNames.get(i) + "</b>";
                logError(errorMessage);
                node.fail(errorMessage, MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver)).build());
            }
        }
        return listsAreEqual;
    }

    public static void status(IOSDriver driver, ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.SUCCESS) {
            } else if (result.getStatus() == ITestResult.FAILURE) {
                node.fail("failed", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver)).build());
                driver.terminateApp("com.setmore.app");  // Ensure this is the correct iOS bundle identifier
                driver.activateApp("com.setmore.app");  // Reopen the app after failure
                logError("Test case execution status is FAILURE");
            } else if (result.getStatus() == ITestResult.SKIP) {
                logWarn("Test case execution status is SKIP");
            }
        } catch (Exception e) {
            logError("Exception occurred: " + e.getMessage());
        }
    }

    public static void testStatus(ITestResult result) {
        System.out.println("Status of execution is:" + result.getStatus());
        try {
            if (result.getStatus() == ITestResult.SUCCESS) {
                System.out.println("Test case execution status is SUCCESS");
            } else if (result.getStatus() == ITestResult.FAILURE) {
                IOSDriver driver = (IOSDriver) Hooks.getDriver();
                if(app.equalsIgnoreCase("inch")){
                    driver.terminateApp("io.full.inch");
                    driver.activateApp("io.full.inch");
                }
                else {
                    driver.terminateApp("com.setmore.app");
                    driver.activateApp("com.setmore.app");
                }
                System.out.println("Test case execution status is FAILURE");
            } else if (result.getStatus() == ITestResult.SKIP) {
                System.out.println("Test case execution status is SKIP");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static WebElement wait(WebElement element, AppiumDriver driver) {
        logTrace("Waiting for element to be clickable: " + element);
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        logTrace("Element is clickable: " + element);
        return element;
    }

    public static WebElement visibilityOfElement(WebElement element, AppiumDriver driver) {
        logTrace("Waiting for element to be visible: " + element);
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.visibilityOf(element));
        logTrace("Element is visible: " + element);
        return element;
    }

    public static WebElement visibilityOfElement(String element, AppiumDriver driver) throws Throwable {
        logTrace("Waiting for element to be visible: " + element);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.visibilityOf(value));
        logTrace("Element is visible: " + element);
        return value;
    }

    public static void invisibilityOfElement(String element, String elementName) throws Throwable {
        Thread.sleep(1500);
        boolean value = driver.getPageSource().contains(elementName);
        try {
            if (!value) {
                passMessage("[ " + elementName + " ]  is not visible on the screen");
            } else {
                node.log(Status.FAIL, "[ " + value + " ] is still visible on the screen", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void display(WebElement element, String elementName, boolean validate) {
        try {
            visibilityOfElement(element, driver);
            element.isDisplayed();
            if (validate) {
                passMessage(elementName + " displayed");
            } else {
                print(elementName + " displayed");
            }
        } catch (Exception e) {
            logError("[ " + elementName + " not displayed] ");
            node.log(Status.FAIL, "[ " + elementName + " not displayed] ", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
    }

    public static void display(String element, String elementName, boolean validate) throws Throwable {
        logTrace("Attempting to display element: " + elementName);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        try {
            visibilityOfElement(value, driver);
            value.isDisplayed();
            if (validate) {
                passMessage(elementName + " displayed");
            } else {
                print(elementName + " displayed");
            }
        } catch (Exception e) {
            logError("[ " + elementName + " not displayed] ");
            node.log(Status.FAIL, "[ " + elementName + " not displayed] ", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully displayed element: " + elementName);
    }

    public static void type(WebElement element, String input, String elementName) {
        logTrace("Attempting to type on element: " + elementName);
        try {
            visibilityOfElement(element, driver);
            element.clear();
            element.sendKeys(input);
            print("Typed [" + input + "] on the " + elementName);
        } catch (Exception e) {
            logError("Failed to type on element: " + elementName);
            System.out.println("failed");
            node.log(Status.FAIL, "Unable to locate the element [ " + elementName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully typed on element: " + elementName);
    }

    public static void type(String element, String input, String elementName) throws Throwable {
        logTrace("Attempting to type on element: " + elementName);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        if (value != null) {
            value.clear();
            value.sendKeys(input);
            print("Typed [" + input + "] on the " + elementName);
        } else {
            logError("Failed to locate element: " + elementName);
            System.out.println("failed");
            node.log(Status.FAIL, "Unable to locate the element [ " + elementName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully typed on element: " + elementName);
    }

    public static void clickIt(WebElement element, String elementName) {
        logTrace("Attempting to click on element: " + elementName);
        try {
            wait(element, driver);
            element.click();
            print("Clicked on the [" + elementName + "]");
        } catch (Exception e) {
            logError("Failed to click on element: " + elementName);
            node.log(Status.FAIL, "Unable to locate the element [ " + elementName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully clicked on element: " + elementName);
    }

    public static void clickIt(By element, String elementName) {
        logTrace("Attempting to click on element: " + elementName);
        try {
            logInfo("Attempting to click on element: " + elementName);
            wait(element, driver, 10);
            driver.findElement(element).click();
            print("Clicked on the [" + elementName + "]");
            logInfo("Successfully clicked on element: " + elementName);
        } catch (Exception e) {
            logError("Failed to click on element: " + elementName);
            node.log(Status.FAIL, "Unable to locate the element [ " + elementName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully clicked on element: " + elementName);
    }

    public static void clickIt(String element, String elementName) throws Throwable {
        logTrace("Attempting to click on element: " + elementName);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        try {
            wait(value, driver);
            value.click();
            print("Clicked on [" + elementName + "]");
        } catch (Exception e) {
            logError("Failed to click on element: " + elementName);
            System.out.println("failed");
            node.log(Status.FAIL, "Unable to locate the element [ " + elementName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully clicked on element: " + elementName);
    }

    public static void ClearIt(String element) throws Throwable {
        logTrace("Attempting to clear the field: " + element);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        try {
            wait(value, driver);
            value.clear();
        } catch (Exception e) {
            logError("Unable to locate the element: " + element);
            System.out.println("failed");
            node.log(Status.FAIL, "Unable to locate the element [ " + element + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully cleared the field: " + element);
    }

    public static void clickIt(String element) throws Throwable {
        logTrace("Attempting to click on element: " + element);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        try {
            wait(value, driver);
            value.click();
        } catch (Exception e) {
            logError("Failed to click on element: " + element);
            System.out.println("failed");
            node.log(Status.FAIL, "Unable to locate the element [" + element + "]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully clicked on element: " + element);
    }

    public static void tapOnElement(String element, String elementName) throws Throwable {
        logTrace("Attempting to tap on element: " + elementName);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        logDebug("Locator for element [" + elementName + "]: " + Locator);
        WebElement value = StringToElementConverter(Locator);
        if (value == null) {
            logError("Failed to locate the element: " + elementName);
            node.log(Status.FAIL, "Unable to locate the element [ " + elementName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        } else {
            value.click();
            print("Clicked on [" + elementName + "]");
        }
        logTrace("Successfully tapped on element: " + elementName);
    }

    public static By wait(By element, IOSDriver driver, int sec) {
        logTrace("Waiting for visibility of element: " + element);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
            wait.until(ExpectedConditions.visibilityOfElementLocated(element));
            return element;
        } catch (Exception e) {
            logError("Element is not there: " + element);
            return null;
        }
    }

    public static By waitAndClick(By element, AppiumDriver driver, int sec) {
        logTrace("Waiting for visibility and clicking on element: " + element);
        wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
        wait.until(ExpectedConditions.visibilityOfElementLocated(element)).click();
        logTrace("Successfully clicked on element: " + element);
        return element;
    }

    private static WebElement StringToElementConverter(String locator) throws Exception {
        String LocatorType = locator.split("\\$")[0];
        String LocatorValue = locator.split("\\$")[1];
        By elementLocation;
        if (LocatorType.equalsIgnoreCase("xpath")) {
            elementLocation = By.xpath(LocatorValue);
        } else if (LocatorType.equalsIgnoreCase("id")) {
            elementLocation = By.id(LocatorValue);
        } else if (LocatorType.equalsIgnoreCase("accessibilityid")) {
            elementLocation = MobileBy.accessibilityId(LocatorValue);
        } else if (LocatorType.equalsIgnoreCase("classChain")) {
            elementLocation = AppiumBy.iOSClassChain(LocatorValue);
        } else if (LocatorType.equalsIgnoreCase("predicateString")) {
            elementLocation = AppiumBy.iOSNsPredicateString(LocatorValue);
        } else {
            logError("Unknown locator type: " + LocatorType);
            throw new Exception("Unknown locator type '" + LocatorType + "'");
        }
        By waitedElementLocation = wait(elementLocation, driver, 15);
        if (waitedElementLocation == null) {
            return null;
        } else {
            WebElement element = driver.findElement(waitedElementLocation);
            return element;
        }
    }

    // getter and setters :-
    public void getValue(WebElement element, String fieldName, List<String> list, List<String> list1) {
        logTrace("Attempting to get value of element: " + fieldName);
        String value = "";
        try {
            visibilityOfElement(element, driver);
            value = element.getText();
            String a = fieldName + ": " + value;
            list.add(value);
            list1.add(a);
            System.out.println(fieldName + ": " + value);
        } catch (Exception e) {
            logError("Unable to locate the element: " + fieldName);
            node.log(Status.FAIL, "Unable to locate the element [ " + fieldName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully got value of element: " + fieldName);
    }

    public String getValue(String element, String fieldName) throws Throwable {
        logTrace("Attempting to get value of element: " + fieldName);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement Test = StringToElementConverter(Locator);
        String value = "";
        try {
            visibilityOfElement(element, driver);
            value = Test.getText();
            String a = fieldName + ": " + value;
            System.out.println(fieldName + ": " + value);
        } catch (Exception e) {
            logError("Unable to locate the element: " + fieldName);
            node.log(Status.FAIL, "Unable to locate the element [ " + fieldName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully got value of element: " + fieldName);
        return value;
    }

    public String getValue(WebElement element, String fieldName) throws Throwable {
        String val = "";
        try {
            visibilityOfElement(element, driver);
            val = element.getAttribute("value");
            System.out.println(fieldName + ": " + val);
        } catch (Exception e) {
            logError("Unable to locate the element: " + fieldName);
            failMessage("Unable to locate the element: " + fieldName);
        }
        logTrace("Successfully got value of element: " + fieldName);
        return val;
    }


    public void getValue(String element, String fieldName, List<String> list, List<String> list1) throws Throwable {
        logTrace("Attempting to get value of element: " + fieldName);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement state = StringToElementConverter(Locator);
        String value = "";
        try {
            visibilityOfElement(state, driver);
            value = state.getText();
            String a = fieldName + ": " + value;
            list.add(value);
            list1.add(a);
            System.out.println(fieldName + ": " + value);
        } catch (Exception e) {
            logError("Unable to locate the element: " + fieldName);
            node.log(Status.FAIL, "Unable to locate the element [ " + fieldName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully got value of element: " + fieldName);
    }

    public static String getTextOfElement(String element) throws Throwable {
        logTrace("Getting text of element: " + element);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        String text = value.getText();
        logTrace("Text of element [" + element + "]: " + text);
        return text;
    }

    // Common Date & time functions :-
    public String addDate() {
        LocalDate currentDate = LocalDate.now();
        int day = currentDate.getDayOfMonth();
        int dayPlus = day + 1;
        String nextDay = String.valueOf(dayPlus);

        if (dayPlus > 30 || (dayPlus > 28 && currentDate.getMonthValue() == 2)) {
            dayPlus = 1;
        }
        return nextDay;
    }

    public static int generateRandomNumber(int numDigits) {
        // Calculate the minimum and maximum values for the specified number of digits
        int min = (int) Math.pow(10, numDigits - 1);
        int max = (int) Math.pow(10, numDigits) - 1;

        // Generate a random number within the specified range
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    public static void extentReports(String platform, String appName) {
//        spark.config().setTimelineEnabled(true);
        spark = new ExtentSparkReporter(reportFolderPath + "/" + platform +"_"+ appName +"_"+ getCurrentDateTime() + ".html");
        spark.config().setCss(
                ".header { animation: zoomIn 0.5s; }" +
                        ".test.pass { animation: fadeIn 0.5s ease-in-out; }" +
                        ".test.fail { animation: shake 0.5s; }" +
                        ".test-summary { animation: pulse 1.5s infinite; }" +
                        ".test:hover { background-color: #f0f8ff; transform: scale(1.02); transition: 0.3s ease-in-out; }" +
                        "@keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }" +
                        "@keyframes shake { 0%, 100% { transform: translateX(0); } 25% { transform: translateX(-5px); } 50% { transform: translateX(5px); } 75% { transform: translateX(-5px); } }" +
                        "@keyframes zoomIn { from { transform: scale(0.5); } to { transform: scale(1); } }" +
                        "@keyframes pulse { 0% { transform: scale(1); } 50% { transform: scale(1.05); } 100% { transform: scale(1); } }"
        );
        spark.config().setDocumentTitle(appName+"Automation Report");
        spark.config().setReportName(platform + appName);
        extent.attachReporter(spark);
    }

    public static String getCurrentDateTime() {
        // Get the current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();
        // Define a custom date and time format if needed
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH:mm:ss");
        // Format the current date and time using the formatter
        return currentDateTime.format(formatter);
    }

    public static String getTodaysDate() {
        // Get the current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();
        // Add one day to get tomorrow's date
        // Define a custom date and time format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // Format tomorrow's date and time using the formatter
        return currentDateTime.format(formatter).substring(0, 10);
    }

    public static String getTomorrowsDate() {
        // Get the current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();
        // Add one day to get tomorrow's date
        LocalDateTime tomorrowDateTime = currentDateTime.plusDays(1);
        // Define a custom date and time format2025-04-10
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // Format tomorrow's date and time using the formatter
        return tomorrowDateTime.format(formatter).substring(0, 10);
    }


    // Flow funtions :-
    public static void logout(IOSDriver driver) throws Throwable {
        logTrace("Attempting to logout");
        tapOnElement("BottomNavBar.settings", "Settings");
        scrollDown(driver);
        tapOnElement("Login.logOutButton", "Logout button");
        tapOnElement("Logout.confirm", "Logout confirm");
        display("Login.emailLogin", "Continue with Email", true);
        node.pass("<b>Logged out successfully</b>" + greenTick());
        logTrace("Successfully logged out");
    }

    public void delete(String appointment, String name) throws Throwable {
        logTrace("Attempting to delete the [" + appointment + "] appointment");
        delete();
        try {
            elementisDisplayed("BottomNavBar.calendar");
            selectCreatedAppointment(driver, name).isDisplayed();
            node.log(Status.FAIL, "The deleted event is still displaying", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Faied image").build());
            logWarn("The deleted [" + appointment + "] appointment is still displaying");
        } catch (Exception e) {
            passMessage("The deleted [" + appointment + "] appointment is not displaying");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        logTrace("Successfully deleted the [" + appointment + "] appointment");
    }

    public void delete() throws Throwable {
        clickIt("Booking.threeDotsEventButton", "Three dots in the overview page");
        clickIt("Booking.deleteEventButton", "Delete button");
        clickIt("Booking.confirmDeleteEventButton", "Delete -confirmation popup button");
    }

    public void addNewCustomerSession() throws Throwable {
        customerName = randomFullName();
        type("Customers.fullName", customerName, "Customer Name");
        type("Customers.phoneNumber", randomPhoneNumber(), "Customer Phone number");
        type("Customers.email", randomEmail(), "Customer email");
    }

    public static String addNewCustomerOnlyWithName() throws Throwable {
        customerName = randomFullName();
        type("Customers.fullName", customerName, "Customer Name");
        return customerName;
    }

    private static String previousRoundedTime = "00:00"; // Initialize with a default value
    private static boolean isFirstCall = true; // Flag to track the first call

    public static String getRoundedTime(String currentTime) throws ParseException {
        String roundedTime = "";
        try {
            System.out.println("Time of device: " + currentTime);

            if (isFirstCall) {
                // Round off the time only on the first call
                String[] timeParts = currentTime.split(":");
                int lHr = Integer.parseInt(timeParts[0]);
                int lMin = Integer.parseInt(timeParts[1]);
                // Round off the minutes to 00
                lMin = 0;
                // Store the rounded time in roundedTime
                roundedTime = String.format("%02d", lHr) + ":" + String.format("%02d", lMin);
                isFirstCall = false; // Set the flag to false after rounding off for the first time
            } else {
                // Add 1 hour to the previous rounded time on subsequent calls
                String[] timeParts = previousRoundedTime.split(":");
                int lHr = Integer.parseInt(timeParts[0]);
                int lMin = Integer.parseInt(timeParts[1]);

                lHr = (lHr + 1) % 12;
                if (lHr == 0) {
                    lHr = 12;
                }

                // Round off the minutes to 00
                lMin = 0;

                // Store the adjusted time in roundedTime
                roundedTime = String.format("%02d", lHr) + ":" + String.format("%02d", lMin);
            }
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            e.printStackTrace();
        }

        return roundedTime;
    }

    public static String selectCurrentTime() throws Exception {
        String time = new SimpleDateFormat("hh:mm").format(System.currentTimeMillis());
        System.out.println("Device time: " + time);

        String currenttime = getRoundedTime(time);
        currenttime = currenttime.toUpperCase();
        System.out.println("The trimmed time: " + currenttime);
        String timeFormat = removeLeadingZero(currenttime);
        System.out.println(timeFormat);
        AppiumDriver driver = Hooks.getDriver();
        try {
            implicitlyWait(2);
            driver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + timeFormat + " '])[2]")).click();
        } catch (Exception e) {
            driver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + timeFormat + " '])[1]")).click();
        }

        // Update previousRoundedTime with the newly computed adjustment
        previousRoundedTime = currenttime;

        return currenttime;
    }

    public static String removeLeadingZero(String str) {
        // Check if the string starts with '0' and its second character is a digit
        if (str.startsWith("0") && str.length() > 1 && Character.isDigit(str.charAt(1))) {
            return str.substring(1) + " ";
        }
        return str;
    }


    public static String gettime(String currenttime) throws ParseException {

        String lRes = "";
        try {
            System.out.println("Time of device : " + currenttime);

            String lTime = currenttime;
            int lHr = Integer.parseInt(lTime.substring(0, lTime.indexOf(':')));
            int lMin = Integer.parseInt(lTime.substring(lTime.indexOf(':') + 1, lTime.indexOf(' ')));
            String lAMPM = lTime.substring(lTime.indexOf(' ') + 1, lTime.length());
            // int lDiff = 30 - (lMin % 30);
            int lDiff = 60 - (lMin % 60);
            if (lDiff != 60) {
                lMin = lMin + lDiff;
                if (lMin >= 60) {
                    if (lHr == 12) {
                        lHr = 1;
                    } else {
                        lHr = lHr + 1;
                    }
                    lMin = lMin % 60;
                    if (lHr == 12 && lAMPM.equals("AM")) {
                        lAMPM = "PM";
                    }
                }
            }
            lRes = String.valueOf(lHr) + ":" + String.format("%02d", lMin) + " " + lAMPM;
            lRes = lRes.toUpperCase();
        } catch (Exception e) {
            System.out.println("exc :: +" + e.getMessage());
            e.printStackTrace();
        }

        return lRes;
    }

    public static String eventTitle() {
        String adjective = faker.color().name();
        String noun = faker.gameOfThrones().character();
        String eventType = faker.company().buzzword();
        return adjective + " " + eventType;
    }

    public static String jobTitle() {
        String jobTitle = faker.job().title();
        return jobTitle;
    }

    public static String greenTick() {
        return " ✅";
    }

    public static String infoSymbol() {
        return "ℹ\uFE0F ";
    }

    public void clearList() {
        serviceList.clear();
        serviceListLogs.clear();
        serviceOverViewList.clear();
        serviceOverViewListLogs.clear();
        attributeNames.clear();

    }


    public void groupContent(List<String> list1, String groupHeading) {
        String s = list1.toString();
        s = s.substring(1, s.length() - 1);
        String[] items = s.split(", ");
        StringBuilder contentBuilder = new StringBuilder();
        contentBuilder.append(groupHeading + "\n");
        for (String item : items) {
            contentBuilder.append(item).append("\n");
        }
        String content = contentBuilder.toString();
        Markup m = MarkupHelper.createCodeBlock(content);
        node.info(m);
    }


    public Sheet input() throws IOException {
        FileInputStream fis = new FileInputStream("/Users/sethuraman/eclipse-workspace/SetMore/excel/data.xlsx");
        Workbook workbook = new XSSFWorkbook(fis);
        return workbook.getSheetAt(0);
    }

    public static Faker faker = new Faker();

    public static String randomFullName() {
        return faker.name().firstName() + " " + faker.name().lastName().replace("\'", "");
    }

    public static String randomName() {
        return faker.name().firstName().replace("\'", "");
    }

    public static String randomPhoneNumber() {
        return "9" + faker.number().numberBetween(100000000, 999999999);
    }

    public static String usRandomPhoneNumber() {
        return "202-555-" + faker.number().numberBetween(1000, 9999);
    }

    public static String randomEmail() {
        return faker.internet().emailAddress();
    }

    public static String randomCompany() {
        return faker.company().industry();
    }

    public static String randomDesignation() {
        return faker.job().title();
    }

    public static String randomDescription() {
        return faker.lorem().paragraph();
    }

    public static String randomSite() {
        return faker.lorem().word() + ".com";
    }

    public static String randomAddress() {
        return faker.address().fullAddress();
    }

    public static String randomCity() {
        return faker.address().city();
    }

    public static String randomPostalCode() {
        return faker.address().zipCode();
    }

    public static void scrollup(String element, IOSDriver driver) {
        logTrace("Attempting to scroll up to element: " + element);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        HashMap<String, Object> scrollObject = new HashMap<String, Object>();
        scrollObject.put("direction", "up");
        scrollObject.put("name", element);
        js.executeScript("mobile:scroll", scrollObject);
        logTrace("Successfully scrolled up to element: " + element);
    }

    public static void scrolldown(String element, IOSDriver driver) {
        logTrace("Attempting to scroll down to element: " + element);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        HashMap<String, Object> scrollObject = new HashMap<String, Object>();
        scrollObject.put("direction", "down");
        scrollObject.put("name", element);
        js.executeScript("mobile:scroll", scrollObject);
        logTrace("Successfully scrolled down to element: " + element);
    }

    public static void scrollDown(AppiumDriver driver) {
        logTrace("Attempting to scroll down");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        HashMap<String, String> scrollObject = new HashMap<>();
        scrollObject.put("direction", "down");
        js.executeScript("mobile: scroll", scrollObject);
        logTrace("Successfully scrolled down");
    }

    public static void scrollUp(AppiumDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        HashMap<String, String> scrollObject = new HashMap<String, String>();
        scrollObject.put("direction", "up");

        js.executeScript("mobile: scroll", scrollObject);
    }

    public static void enter() {
        driver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"Return\"]")).click();
    }

    public static void addFieldButton() throws Throwable {
        logTrace("Attempting to click on Add field button");
        clickIt("General.addField", "Add field");
        logTrace("Successfully clicked on Add field button");
    }

    public static void addEmail() throws Throwable {
        addFieldButton();
        clickIt("General.addEmail", "Email");
        type("Customers.email", randomEmail(), "Customer email");
    }

    public static void addEmailStaff() throws Throwable {
        addFieldButton();
        clickIt("General.addEmail", "Email");
        type("General.staffEmail", randomEmail(), "Customer email");
    }

    public static void addPhoneNumber() throws Throwable {
        addFieldButton();
        tapOnElement("General.addPhoneNumber", "Phone Number");
        tapOnElement("General.countryCode", "Country code");
        type("app.searchText", "United Sta", "Search country");
        tapOnElement("Customers.unitedStates", "United States");
        type("Customers.phoneNumber", usRandomPhoneNumber(), "US number");

    }

    public static void addWebsiteAndSocial() throws Throwable {
        addFieldButton();
        tapOnElement("General.addWebsiteOrSocial", "Website and social");
        tapOnElement("General.addWebsite", "Website");
        type("General.website", randomSite(), "Website field");
        enter();

        addFieldButton();
        tapOnElement("General.addWebsiteOrSocial", "Website and social");
        tapOnElement("General.addFacebook", "Facebook");
        type("General.facebook", randomSite(), "Facebook field");
        enter();

        addFieldButton();
        tapOnElement("General.addWebsiteOrSocial", "Website and social");
        tapOnElement("General.addTwitter", "Twitter");
        type("General.twitter", randomSite(), "Twitter field");
        enter();

        addFieldButton();
        tapOnElement("General.addWebsiteOrSocial", "Website and social");
        tapOnElement("General.addInstagram", "Instagram");
        type("General.instagram", randomSite(), "Instagram field");
        enter();

        addFieldButton();
        tapOnElement("General.addWebsiteOrSocial", "Website and social");
        tapOnElement("General.addYouTube", "YouTube");
        type("General.youTube", randomSite(), "YouTube field");
        enter();

        addFieldButton();
        tapOnElement("General.addWebsiteOrSocial", "Website and social");
        tapOnElement("General.addLinkedin", "LinkedIn");
        type("General.linkedIn", randomSite(), "LinkedIn field");
        enter();

    }

    public static void addField() throws Throwable {
        addEmail();
        enter();
        addPhoneNumber();
        clickIt("General.threeDotEmail", "three dots");
        driver.findElement(By.xpath("//XCUIElementTypeButton[@name=\" \"]")).click();
        addWebsiteAndSocial();
    }

    public static String clearPhoneNumber(String phoneNumber) {
        return phoneNumber.replaceAll("[\\s-]", "");
    }

    public static String appendPhoneNumber(String countryCode, String phonenumber) {
        String attachPhoneNumeber = countryCode + phonenumber;
        return clearPhoneNumber(attachPhoneNumeber);
    }

    public void elementisDisplayed(String element) throws Throwable {
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        assert value != null;
        value.isDisplayed();
    }

    public void printPageDetails(List<String> list1, String groupHeading) {
        String s = list1.toString();
        s = s.substring(1, s.length() - 1);
        String[] items = s.split(", ");
        StringBuilder contentBuilder = new StringBuilder();
        contentBuilder.append(groupHeading + "\n");
        for (String item : items) {
            contentBuilder.append(item).append("\n");
        }
        String content = contentBuilder.toString();
        Markup m = MarkupHelper.createCodeBlock(content);
        node.info(m);
        list1.clear();
    }

    public static void displayedView(String xpath, String elementName) {
        logTrace("Attempting to check if element is displayed: " + elementName);
        String xPath = String.format(xpath);
        try {
            WebElement element = driver.findElement(By.xpath(xPath));
            wait(element, driver);
            if (element.isDisplayed()) {
                passMessage("[" + elementName + "] is displayed");
            } else {
                node.log(Status.FAIL, "[ " + elementName + " ] is not displayed", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
                logError("[" + elementName + "] is not displayed");
            }
        } catch (NoSuchElementException e) {
            node.log(Status.FAIL, "[ " + elementName + " ]  is not displayed", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
            logError("[" + elementName + "] is not displayed");
        }
        logTrace("Successfully checked if element is displayed: " + elementName);
    }

    public static String randomSetmoreEmail() {
        String name = faker.name().firstName();
        return name.toLowerCase() + "@setmore.com";
    }

    public static void validate(String actual, String expected, String message) {
        logTrace("Validating: " + message);
        if (actual.equals(expected)) {
            passMessage(message + " are equal");
        } else {
            logError(actual + " and " + expected + " are not equal");
            node.log(Status.FAIL, message + " are not equal", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(Hooks.getDriver()), "Failed image").build());
        }
        logTrace("Successfully validated: " + message);
    }

    public static void displayed(String element, String elementName) throws Throwable {
        logTrace("Checking if element is displayed: " + elementName);
        String Locator = ReadProperties(element, LocatorPropertiesFile);
        WebElement value = StringToElementConverter(Locator);
        try {
            wait(value, driver);
            value.isDisplayed();
            node.log(Status.PASS, "[" + elementName + "] displayed");
        } catch (Exception e) {
            logError("Unable to locate the element: " + elementName);
            node.log(Status.FAIL, "Unable to locate the element [ " + elementName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(Hooks.getDriver()), "Failed image").build());
        }
        logTrace("Element displayed: " + elementName);
    }

    public static void displayed(WebElement element, String elementName) {
        logTrace("Checking if element is displayed: " + elementName);
        try {
            wait(element, driver);
            element.isDisplayed();
            node.log(Status.PASS, "[" + elementName + "] displayed");
        } catch (Exception e) {
            logError("Unable to locate the element: " + elementName);
            node.log(Status.FAIL, "Unable to locate the element [ " + elementName + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(Hooks.getDriver()), "Failed image").build());
        }
        logTrace("Element displayed: " + elementName);
    }

    public static void pass(String action) {
        node.log(Status.PASS, action);
        System.out.println(action);
    }

    public boolean isVisible(String element) throws Throwable {
        try {
            String Locator = ReadProperties(element, LocatorPropertiesFile);
            WebElement value = StringToElementConverter(Locator);
            boolean isVisible = value.isDisplayed();
            return isVisible;
        } catch (Exception e) {
            logError("Failed to check visibility of element: " + element);
            return false;
        }
    }

    public boolean isVisible(WebElement element) throws Throwable {
        try {

            boolean isVisible = element.isDisplayed();
            return isVisible;
        } catch (Exception e) {
            logError("Failed to check visibility of element: " + element);
            failMessage("Failed to check visibility of element: " + element);
            return false;
        }
    }

    public String getAttribute(String element, String attributeName) throws Throwable {
        String value2 = "fail";
        try {
            String Locator = ReadProperties(element, LocatorPropertiesFile);
            WebElement value = StringToElementConverter(Locator);
            String attributeValue = value.getAttribute(attributeName);
            return attributeValue;
        } catch (Exception e) {
            logError("Failed to get attribute [" + attributeName + "] of element: " + element);
            return value2;
        }
    }

    public String getAttribute(WebElement element, String attributeName) throws Throwable {
        String value2 = "No Attribute Value Found";
        try {
            String attributeValue = element.getAttribute(attributeName);
            return attributeValue;
        } catch (Exception e) {
            logError("Failed to get attribute [" + attributeName + "] of element: " + element);
            return value2;
        }
    }

    public static String getCurrentClassName() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String fullClassName = stackTrace[2].getClassName();
        int lastDotIndex = fullClassName.lastIndexOf('.');
        if (lastDotIndex != -1) {
            return fullClassName.substring(lastDotIndex + 1);
        } else {
            return fullClassName;
        }
    }


    public static void isDisplaying(WebElement element, String elementName) throws Throwable {
        AppiumDriver driver = Hooks.getDriver();
        try {
            wait(element, driver);
            element.isDisplayed();
            System.out.println("[ " + elementName + " ] is displayed");
            passMessage("[" + elementName + "] is displayed");
        } catch (Exception e) {
            System.out.println("[ " + elementName + " ] is not displayed");
            node.log(Status.FAIL, "[ " + elementName + " ] is not displayed", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());

        }
    }

    public static String credential(String credentialType) throws Throwable {
        return ReadProperties(credentialType, LocatorPropertiesFile3);
    }

    public static String Urlscredential(String credentialType) {
        return ReadProperties(credentialType, apiUrlfromSheets);
    }

    public static String bulkBookingDetails(String attribute) {
        return ReadProperties(attribute, apiUrlfromSheets);
    }

    public static void passMessage(String message) {
        logTrace(message);
        node.log(Status.PASS, "<b>" + "✅ " + message + "</b>");
        Assert.assertTrue(true, message);
    }

    public static void highlightInformation(String message) {
        node.log(Status.INFO, infoSymbol() + "<b>" + message + "</b>");
    }

    public static String generateRandomNumber(int wholeDigits, int decimalDigits) {
        Random random = new Random();
        int wholePart = (int) Math.pow(10, wholeDigits - 1) + random.nextInt((int) Math.pow(10, wholeDigits) - (int) Math.pow(10, wholeDigits - 1));
        if (decimalDigits == 0) {
            return String.valueOf(wholePart);
        }
        int decimalPart = random.nextInt((int) Math.pow(10, decimalDigits));
        String format = "%d.%0" + decimalDigits + "d";
        return String.format(format, wholePart, decimalPart);
    }

    public void shouldNotBeDisplayed(String name, String reportInfo) throws Throwable {
        logTrace("Checking if [" + name + "] is not displayed");
        if (!driver.getPageSource().contains(name)) {
            passMessage(reportInfo + " is not displayed");
            logInfo(reportInfo + " is not displayed");
        } else {
            logError("[" + reportInfo + "] is still displaying");
            node.log(Status.FAIL, "[" + reportInfo + "] is still displaying", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
        }
        logTrace("Successfully checked if [" + name + "] is not displayed");
    }

    public static String getFirstWord(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        String[] words = input.split("\\s+");
        return words.length > 0 ? words[0] : "";
    }

    public static String getLastWord(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        String[] words = input.split("\\s+");
        return words.length > 0 ? words[words.length - 1] : "";
    }

    public String getCurrentYear() {
        LocalDate currentDate = LocalDate.now();
        return String.valueOf(currentDate.getYear());
    }

    public static String getCurrentDateWithMonth() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMM");
        return currentDate.format(formatter);
    }

    public static String getCurrentAndNextDay() {
        LocalDate currentDate = LocalDate.now();
        LocalDate nextDate = currentDate.plusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE");

        // Format the days with only the first letter capitalized
        String currentDay = currentDate.format(formatter).substring(0, 1).toUpperCase() + currentDate.format(formatter).substring(1).toLowerCase();
        String nextDay = nextDate.format(formatter).substring(0, 1).toUpperCase() + nextDate.format(formatter).substring(1).toLowerCase();

        return currentDay + " & " + nextDay;  // Added space between current and next day
    }

    public static String getNextDayInitial() {
        LocalDate nextDate = LocalDate.now().plusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE");
        String nextDay = nextDate.format(formatter);
        return nextDay.substring(0, 1).toUpperCase();
    }

    public static String getCurrentDay() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE");

        // Format the current day with only the first letter capitalized
        return currentDate.format(formatter).substring(0, 1).toUpperCase() + currentDate.format(formatter).substring(1).toLowerCase();
    }

    public static String getNextDay() {
        LocalDate nextDate = LocalDate.now().plusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE");

        // Format the next day with only the first letter capitalized
        return nextDate.format(formatter).substring(0, 1).toUpperCase() + nextDate.format(formatter).substring(1).toLowerCase();
    }


    public static void tap(WebElement element, String elementName) {
        logTrace("Attempting to tap on element: " + elementName);
        element.click();
        node.info("Tapped on [" + elementName + "]");
        logTrace("Tapped on " + elementName);
    }

    public static void tapIfPresent(WebElement element, String elementName) {
        AppiumDriver driver = Hooks.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            logTrace("Attempting to tap on element: " + elementName);

            if (element != null) {
                // Wait for the element to be visible and clickable
                element = wait.until(ExpectedConditions.elementToBeClickable(element));

                element.click();
                node.info("Tapped on [" + elementName + "]");
                logTrace("Tapped on " + elementName);
            } else {
                logWarn("Skipping tap: Element [" + elementName + "] is not present.");
            }
        } catch (TimeoutException te) {
            logError("Timeout: Element [" + elementName + "] was not found or not clickable within the wait time.");
            failMessage("Failed to tap on element: [" + elementName + "]. It was not visible or interactive.");
        } catch (Exception e) {
            logError("Unexpected error while tapping on element: " + elementName);
            failMessage("Failed to tap on element: [" + elementName + "]. Unexpected error occurred.");
        }
    }


    public static String input(WebElement element, String input, String elementName) {
        AppiumDriver driver = Hooks.getDriver();
        logTrace("Attempting to type on element: " + elementName);
        element.clear();
        element.sendKeys(input);
        node.info("Typed " + input + " on [" + elementName + "]");
        logTrace("Typed on " + elementName);
        return input;
    }

    public static void logInfo(String message) {
        logger.info(message);
    }

    public static void logError(String message) {
        logger.error(message);
    }

    public static void logDebug(String message) {
        logger.debug(message);
    }

    public static void logWarn(String message) {
        logger.warn(message);
    }

    public static void logTrace(String message) {
        logger.trace(message);
    }

    public static String[] getText(WebElement element, String elementName) {
        WebDriver driver = Hooks.getDriver(); // Assuming Hooks provides the WebDriver instance
        int originalTimeout = 20; // Replace with your default implicit wait timeout if different
        try {
            // Temporarily set a minimal wait time
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
            return new String[]{elementName, element.getText()};
        } catch (Exception e) {
            logError("Unable to get text of element: " + elementName);
            return new String[]{elementName, ""};
        } finally {
            // Restore the original implicit wait time
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(originalTimeout));
        }
    }

    public static boolean isDisplayStatus(WebElement element, String elementName) {
        try {
            element.isDisplayed();
            logTrace("Element is displayed: " + elementName);
            Assert.assertTrue(true);
            return true;
        } catch (Exception e) {
            failMessage("Failed to locate the element: " + elementName);
            return false;
        }
    }
    public static boolean isDisplay(WebElement element, String elementName) {
        try {
            boolean isDisplayed = element.isDisplayed();
            logTrace("Element display status (" + elementName + "): " + isDisplayed);
            return isDisplayed;
        } catch (Exception e) {
            logTrace("Failed to locate the element: " + elementName);
            return false;
        }
    }


    public static boolean displayCheck(WebElement element, String elementName) {
        try {
            element.isDisplayed();
            logTrace("Element is displayed: " + elementName);
            Assert.assertTrue(true);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isNotDisplayStatus(WebElement element, String elementName) {
        try {
            if (!element.isDisplayed()) {
                logTrace("Element is NOT displayed: " + elementName);
                return true;
            } else {
                logTrace("Element is unexpectedly displayed: " + elementName);
                return false;
            }
        } catch (Exception e) {
            // If an exception occurs (e.g., element not found), treat it as not displayed
            logTrace("Element is NOT displayed (exception caught): " + elementName);
            return true;
        }
    }

    public static boolean checkDisplayed(By element, String elementName) {
        try {
            AppiumDriver driver = Hooks.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(element));
            logTrace("Element is displayed: " + elementName);
            Assert.assertTrue(true);
            return true;
        } catch (Exception e) {
            logError("Unable to locate the element: " + elementName);
            return false;
        }
    }

    public static void addValue(String[] attribute, Map<String, String> pageKey) {
        pageKey.put(attribute[0], attribute[1]);
        logTrace(attribute[0] + " : " + attribute[1]);
    }

    public static void addDetails(String[] attribute, Map<String, String> pageKey) {
        pageKey.put(attribute[0], attribute[1]);
        contentBuilder.append(attribute[0] + " : " + attribute[1]).append("\n");
        logTrace(attribute[0] + " : " + attribute[1]);
    }

    public static boolean validate(Map<String, String> map1, Map<String, String> map2, String page1, String page2) {
        boolean isValidationSuccessful = true; // Track if all validations pass

        for (Map.Entry<String, String> entry : map1.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (map2.containsKey(key)) {
                String map2Value = map2.get(key);
                if (!map2Value.equals(value)) {
                    String message = "The (" + key + " : " + value + ") in " + page1 + " is not equal to (" + key + " : " + map2Value + ") " + page2;
                    logError(message);
                    node.log(Status.FAIL, message, MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(Hooks.getDriver()), "Failed image").build());
                    isValidationSuccessful = false; // Mark validation as failed
                }
            } else {
                String message = "The key " + key + " with value (" + key + " : " + value + ") in " + page1 + " is not present in " + page2 + "";
                logError(message);
                node.log(Status.FAIL, message, MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(Hooks.getDriver()), "Failed image").build());
                isValidationSuccessful = false; // Mark validation as failed
            }
        }

        // Display the pass message only if all validations passed
        if (isValidationSuccessful) {
            passMessage("The " + page1 + " details are matching with " + page2 + " details.");
            return true;
        }
        return false;
    }


    public static String getTextOfElement(WebElement element) {
        return element.getText();
    }

    public static String[] parseString(String input) {
        String classRegex;
        platform = Config.getInstance().getPlatform();
        String[] result = new String[4];
        result[1] = "0";
        result[2] = "0";
        result[3] = "0";
        String serviceRegex = "(\\d+) mins(?: ‧ (\\d+) mins buffer)?(?: ‧ ([₹$€]?\\d+(?:\\.\\d+)?|Free))?";
        if (platform.equalsIgnoreCase("iOS")) {
            classRegex = "(\\d+) seats(?: ‧ (\\d+) mins)?(?: ‧ ([₹$€]?\\d+(?:\\.\\d+)?|Free))?";
        } else {
            classRegex = "(\\d+) seats(?:\\s*[‧·.]?\\s*(\\d+) mins)?(?:\\s*[‧·.]?\\s*([₹$€]?\\d+(?:\\.\\d+)?|Free))?";
        }
        Pattern pattern = Pattern.compile(serviceRegex);
        Matcher matcher = pattern.matcher(input);
        Pattern pattern1 = Pattern.compile(classRegex);
        Matcher matcher1 = pattern1.matcher(input);

        if (matcher.find()) {
            result[0] = matcher.group(1);

            if (matcher.group(2) != null) {
                result[1] = matcher.group(2);
            }

            if (matcher.group(3) != null) {
                String costStr = matcher.group(3);
                if (!costStr.equals("Free")) {
                    result[2] = costStr.replace("$", "$");
                }
            }
        }

        if (matcher1.find()) {
            result[3] = matcher1.group(1);
            result[0] = matcher1.group(2);

            if (matcher1.group(3) != null) {
                String costStr = matcher1.group(3);
                if (!costStr.equals("Free")) {
                    result[2] = costStr.replace("$", "$");
                }
            }
        }
        return result;
    }

    public static String message(String message) {
        return "<b>" + message + "</b>";
    }

    public static boolean isElementPresent(AppiumDriver driver, By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            System.out.println("Element not found");
            return false;
        }
    }

    public static void failMessage(String message) {
        logError(message);
        node.log(Status.FAIL, message, MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(Hooks.getDriver()), "Failed image").build());
        Assert.fail(message);
    }

    private static void logWarning(String message) {
        Logger logger = LogManager.getLogger(CommonUtils.class);
        logger.warn(message);
    }

    public static void skipMessage(String message) {
        logWarning(message);
        node.log(Status.SKIP, message);
    }

    public static String randomTitle() {
        return faker.book().title();
    }

    public static String generateRandomEmail() {
        Random random = new Random();
        long number = 1000000000L + (long) (random.nextDouble() * 9000000000L);
        return "setmore" + number + "@maildrop.cc";
    }

    static {
        try (FileReader reader = new FileReader("src/test/resources/JSONs/signupErrorMessages.json", StandardCharsets.UTF_8)) {
            errorMessages = new JSONObject(new JSONTokener(reader));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getErrorMessage(String platform, String type) {
        return errorMessages.getJSONObject(platform).optString(type, "Invalid Error Message");
    }

    public static void disableNetwork() throws IOException {
        try {
            new ProcessBuilder("sudo", "/sbin/pfctl", "-E").inheritIO().start();
            new ProcessBuilder("/bin/bash", "-c", "echo 'block drop out on en0' | sudo /sbin/pfctl -f -").inheritIO().start();
            new ProcessBuilder("/bin/bash", "-c", "echo 'block drop in on en0' | sudo /sbin/pfctl -f -").inheritIO().start(); // Block incoming
            passMessage("Internet connection disabled successfully");
        } catch (Exception e) {
            failMessage("Failed to disable internet connection");
            e.printStackTrace();
        }
    }

    public static void enableNetwork() throws IOException {
        try {
            // Assuming you disabled the network using pfctl
            // You might need to flush the rules or disable pf entirely
            new ProcessBuilder("sudo", "/sbin/pfctl", "-d").inheritIO().start();
            passMessage("Internet connection enabled successfully");
        } catch (Exception e) {
            failMessage("Failed to enable internet connection");
            e.printStackTrace();
        }
    }

    public static void disableAndroidNetwork() throws IOException {
        Runtime.getRuntime().exec("adb shell svc wifi disable");
        Runtime.getRuntime().exec("adb shell svc data disable");
        passMessage("Internet connection disabled successfully");
    }

    public static void enableAndroidNetwork() throws IOException {
        Runtime.getRuntime().exec("adb shell svc wifi enable");
        Runtime.getRuntime().exec("adb shell svc data enable");
        passMessage("Internet connection enabled successfully");
    }

    public static String CurrentTime() {
        ZoneId istZoneId = ZoneId.of("Asia/Kolkata");
        LocalTime timeInIST = ZonedDateTime.now(istZoneId).toLocalTime();
        int hour = timeInIST.getHour();
        String meridian = hour > 12 ? "PM" : "AM";
        String formattedTime = String.format("%02d:%02d", hour % 12, timeInIST.getMinute());
        return formattedTime + " " + meridian;
    }

    public static void closeApp() {
        IOSDriver driver = (IOSDriver) Hooks.getDriver();
        driver.terminateApp("com.setmore.app");
    }

    public static void openApp() {
        IOSDriver driver = (IOSDriver) Hooks.getDriver();
        driver.activateApp("com.setmore.app");
    }

    public static void disableInternet() throws IOException {
        platform = Config.getInstance().getPlatform();
        if (platform.equalsIgnoreCase("Android")) {
            CommonUtils.disableAndroidNetwork();
        } else {
            CommonUtils.disableNetwork();
        }
    }

    public static void enableInternet() throws IOException, InterruptedException {
        platform = Config.getInstance().getPlatform();
        if (platform.equalsIgnoreCase("Android")) {
            CommonUtils.enableAndroidNetwork();
            Thread.sleep(4000); //This wait is required to wait for the network to be enabled
        } else {
            CommonUtils.enableNetwork();
        }
    }

    public static void swipeUp(AndroidDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.85);
        int endY = (int) (size.height * 0.15);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    public static void swipeDown(AndroidDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.15);
        int endY = (int) (size.height * 0.85);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    public static void deviceBackButton() {
        try {
            Hooks.getDriver().navigate().back();
            passMessage("Back button clicked");
        } catch (Exception e) {
            failMessage("Back button not clicked");
            node.info(e);
        }
    }

    public static void swipeUp(AppiumDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            HashMap<String, String> swipeParams = new HashMap<>();
            swipeParams.put("direction", "up");
            js.executeScript("mobile: swipe", swipeParams);
        } catch (Exception e) {
            logError("Failed to swipe up: " + e.getMessage());
        }
    }

    public static void updatePasswordInPropertiesFile(String filePath, String newPassword) throws IOException {
        Properties properties = new Properties();
        try (FileInputStream fileIn = new FileInputStream(filePath)) {
            properties.load(fileIn);
        }
        properties.setProperty("newPassword", newPassword);
        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            properties.store(fileOut, "Updated password");
        }
        logInfo("Password updated to: " + newPassword);
    }

    public static String generateRandomPassword(int length) {
        final String CHAR_SET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%&*!";
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CHAR_SET.length());
            password.append(CHAR_SET.charAt(index));
        }
        logInfo("Generated password "+password.toString());
        return password.toString();
    }
}