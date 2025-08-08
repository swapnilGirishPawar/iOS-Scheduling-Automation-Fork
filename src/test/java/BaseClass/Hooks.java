package BaseClass;

import API.*;
import Utils.CommonUtils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.time.LocalDate;
import java.util.concurrent.TimeUnit;

import static Utils.SheetsQuickstart.*;


public class Hooks extends CommonUtils {
    CustomerServiceManager customerServiceManager = CustomerServiceManager.getInstance();
    StaffServiceManager staffServiceManager = StaffServiceManager.getInstance();
    ServiceClassManager serviceClassManager = ServiceClassManager.getInstance();
    //AppointmentServiceManager appointmentServiceManager= AppointmentServiceManager.getInstance();
    OffHoursDoubleBookingManager offHoursDoubleBookingManager = OffHoursDoubleBookingManager.getInstance();
    public static String userName = System.getenv("LAMDA_USERNAME");
    public static String accessKey = System.getenv("LAMDA_ACCESSKEY");

    public Hooks() throws Throwable {
    }

    @BeforeTest(alwaysRun = true)
    @Parameters({"platform", "iOSDeviceName", "iOSDeviceVersion", "androidDeviceName", "appPath", "environment", "app"})
    public void beforeTestLaunchApp(String platform, String iOSDeviceName, String iOSDeviceVersion, String androidDeviceName, String appPath, String environment, String appName) throws Throwable {
        app = appName;
        fetchAppConfigs();
        fetchLoginCredentials("Login Credentials", LocatorPropertiesFile3);
        fetchLoginCredentials("API Url", apiUrlfromSheets);
        customerServiceManager.manageCustomer();
        staffServiceManager.manageStaffCount();
        serviceClassManager.validateAndCreateSchedules();
        serviceClassManager.assignFirstTwoServicesToAllStaff();
        offHoursDoubleBookingManager.enableOffHoursAndDoubleBooking();
        if (environment.equalsIgnoreCase("cloud")) {
            LaunchAppInAndroidCloud(androidDeviceName, appPath);
        } else if (environment.equalsIgnoreCase("local")) {
            preReq(platform, iOSDeviceName, iOSDeviceVersion, androidDeviceName);
        }
        extentReports(platform, appName);
        Config.getInstance().setPlatform(platform);
    }

    @AfterSuite(alwaysRun = true)
    public void after() throws Throwable {
        /*removeAllProperties(LocatorPropertiesFile3);
        removeAllProperties(LocatorPropertiesFile);
        removeAllProperties(AppConfigFilePath);
        removeLeadingZero(apiUrlfromSheets);*/
        extent.flush();
    }


    public static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static void preReq(String platform, String iOSDeviceName, String iOSDeviceVersion, String androidDeviceName) throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        if (platform.equalsIgnoreCase("iOS")) {
            capabilities.setCapability("automationName", "XCUITest");
            capabilities.setCapability("platformName", "iOS");
            capabilities.setCapability("deviceName", iOSDeviceName);
            capabilities.setCapability("appium:platformVersion", iOSDeviceVersion);
            capabilities.setCapability("appium:autoDismissKeyboard", true);
//            capabilities.setCapability("bundleId", "com.setmore.app");
        } else if (platform.equalsIgnoreCase("Android")) {
            capabilities.setCapability("automationName", "UiAutomator2");
            capabilities.setCapability("platformName", "Android");
            capabilities.setCapability("appium:udid", androidDeviceName);
            capabilities.setCapability("appium:unicodeKeyboard", true);
        }
        capabilities.setCapability("noReset", true);
        capabilities.setCapability("appium:appWaitForLaunch", true);
        capabilities.setCapability("appium:autoDismissKeyboard", true);
        capabilities.setCapability("passwordRules", "minlength:16; maxlength:16; required-uppercase=0; required-lowercase=0; required-numbers=0; required-symbols=0;");

        if (platform.equalsIgnoreCase("iOS")) {
            driver.set(new IOSDriver(new URL("http://0.0.0.0:4723/"), capabilities));
        } else if (platform.equalsIgnoreCase("Android")) {
            driver.set(new AndroidDriver(new URL("http://0.0.0.0:4723/"), capabilities));
        }
        driver.get().manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
    }

    public static void LaunchAppInAndroidCloud(String androidDeviceName, String appPath) throws MalformedURLException, Throwable {
        System.out.println("launch app");
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        capabilities.setCapability("appium:platformName", "android");
        capabilities.setCapability("deviceName", androidDeviceName);
        capabilities.setCapability("platformVersion", "14");
        capabilities.setCapability("appium:app", appPath);
        capabilities.setCapability("isRealMobile", true);
        capabilities.setCapability("console", true);
        capabilities.setCapability("w3c", true);
        capabilities.setCapability("noReset", true);
        capabilities.setCapability("appium:appWaitForLaunch", true);
        capabilities.setCapability("autoAcceptAlerts", true);
        capabilities.setCapability("autoGrantPermissions", true);
        capabilities.setCapability("appium:ignoreHiddenApiPolicyError", true);
        capabilities.setCapability("visual", true);
        capabilities.setCapability("devicelog", true);
        capabilities.setCapability("build", "Setmore Android " + LocalDate.now());
        capabilities.setCapability("name", "Android Release Build :- " + BuildNumber + " " + CurrentTime());
        driver.set(new AndroidDriver(new URL("https://" + userName + ":" + accessKey + "@mobile-hub.lambdatest.com/wd/hub"), capabilities));
        driver.get().manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

    }

    public static AppiumDriver getDriver() {
        return driver.get();
    }

    public static void tearDown() {
        if (driver.get() != null) {
            driver.get().quit();
            System.out.println("Driver closed.");
        }
    }
}