package TestSuite.Regressions;

import BaseClass.Capabilities;
import TestSuite.Contacts.CountryCodeValidationTests;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class CountryCodeUpdateCustomerTests extends Capabilities {
    CountryCodeValidationTests countryCodeValidationTests = new CountryCodeValidationTests();

    public CountryCodeUpdateCustomerTests() throws Throwable {
    }

    @BeforeClass
    public void setup() throws Throwable {
//        extentReports();
        test = extent.createTest("Check_Country_Code");
    }


    @Test
    public void testBusinessProfile() throws Throwable {
        countryCodeValidationTests.updateAndValidateCountryCode();
    }

    @AfterSuite
    public void tearDown() {
        extent.flush();
    }

    public static void extentReports() {
        spark = new ExtentSparkReporter(reportFolderPath + "/iOS_Setmore" + getCurrentDateTime() + ".html");
        spark.config().setDocumentTitle("Country_code_update");
        spark.config().setReportName("Android Setmore");
        extent.attachReporter(spark);
    }

    public static String getCurrentDateTime() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH:mm:ss");
        return currentDateTime.format(formatter);
    }
}
