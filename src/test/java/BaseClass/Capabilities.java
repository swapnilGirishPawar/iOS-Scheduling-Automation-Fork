package BaseClass;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import Utils.CommonUtils;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.remote.DesiredCapabilities;

public class Capabilities extends CommonUtils {
    static String deviceName;
    static String platformVersion;
    static String platformName;
    static String udid;
    static String appPackage;
    static String appActivity;
    static String automationName;
    static String bundleId;
    static String xcodeSigningId;
    static String xcodeOrgId;
    public static String userName = System.getenv("LAMDA_USERNAME");
    public static String accessKey = System.getenv("LAMDA_ACCESSKEY");
    public static String gridURL = "@mobile-hub.lambdatest.com/wd/hub";
    String DeviceValue;
    String versionValue;
    String PlatformValue;

    public Capabilities() throws Exception {
        // Any initialization logic required for Capabilities constructor
    }

    public static void LaunchApplication2() throws Throwable {
        String automationName = ReadProperties("automationName", AppConfigFilePath);
        String deviceName = ReadProperties("deviceName", AppConfigFilePath);
        String platformVersion = ReadProperties("platformVersion", AppConfigFilePath);
        String platformName = ReadProperties("platformName", AppConfigFilePath);
        String udid = ReadProperties("udid", AppConfigFilePath);
        String bundleId = ReadProperties("bundleId", AppConfigFilePath);
        String xcodeSigningId = ReadProperties("xcodeSigningId", AppConfigFilePath);
        String xcodeOrgId = ReadProperties("xcodeOrgId", AppConfigFilePath);

        // capabilities for launching the real device :-
        XCUITestOptions options =new XCUITestOptions();
        options.setDeviceName(deviceName);
        options.setPlatformName(platformName);
        options.setPlatformVersion(platformVersion);
        options.setAutomationName(automationName);
//        options.setUdid(udid);
        options.setBundleId(bundleId);
        options.setCapability("xcodeSigningId", xcodeSigningId);
        options.setCapability("xcodeOrgId", xcodeOrgId);
        options.setShowXcodeLog(true);
        driver = new IOSDriver(new URL("http://127.0.0.1:4723/"), options);
    }

    static {
        try {
            automationName = ReadProperties("automationName", AppConfigFilePath);
            platformName = ReadProperties("platformName", AppConfigFilePath);
            deviceName = ReadProperties("deviceName", AppConfigFilePath);
            platformVersion = ReadProperties("platformVersion", AppConfigFilePath);
            bundleId = ReadProperties("bundleId", AppConfigFilePath);
            udid = ReadProperties("udid", AppConfigFilePath);
            appPackage = ReadProperties("appPackage", AppConfigFilePath);
            appActivity = ReadProperties("appActivity", AppConfigFilePath);
            xcodeSigningId = ReadProperties("xcodeSigningId", AppConfigFilePath);
            xcodeOrgId = ReadProperties("xcodeOrgId", AppConfigFilePath);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to initialize Capabilities properties", e);
        }
    }

    public static void preReq() throws MalformedURLException {
        System.out.println(" " + automationName + " " + platformName + " " + deviceName + " " + platformName + " " + bundleId);
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("automationName", automationName);
        capabilities.setCapability("platformName", platformName);
        capabilities.setCapability("deviceName", deviceName);
        capabilities.setCapability("appium:platformVersion", platformVersion);
        capabilities.setCapability("bundleId", bundleId);
        capabilities.setCapability("noReset", true);
        capabilities.setCapability("appium:appWaitForLaunch", true);
//        capabilities.setCapability("autoAcceptAlerts", true);
        capabilities.setCapability("appium:autoDismissKeyboard", true);
        driver = new IOSDriver(new URL("http://0.0.0.0:4723/"), capabilities);
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
    }

    @org.testng.annotations.Parameters(value = {"device", "version", "platform"})
    public static void LaunchApplication(String device, String version, String platform) {
        try {
            XCUITestOptions options = new XCUITestOptions();
            options.setDeviceName(device);
            options.setPlatformName(platform);
            options.setPlatformVersion(version);
            options.setAutomationName(automationName);
            options.setCapability("isRealMobile", true);
            options.setCapability("console", true);
            options.setCapability("network", true);
            options.setCapability("visual", true);
            options.setCapability("devicelog", true);

            String hub = "https://" + userName + ":" + accessKey + gridURL;
            driver = new IOSDriver(new URL(hub), options);
        } catch (Exception e) {
            System.out.println("Error launching application: " + e.getMessage());
        }
    }

}