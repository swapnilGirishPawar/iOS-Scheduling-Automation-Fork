package TestSuite.Calendar;

import API.AppointmentServiceManager;
import BaseClass.Config;
import BaseClass.Hooks;
import Pages.Calendar.*;
import Pages.Settings.SettingsPage;
import Utils.CommonUtils;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.*;

import java.lang.reflect.Method;

import static API.OffHoursDoubleBookingManager.enableOffHoursAndDoubleBooking;

public class CalendarPreferenceTests extends CommonUtils {
    private SettingsPage settingsPage;
    private CalendarPreferencePage calendarPreferencePage;
    private CalendarPage calendarPage;
    private AppointmentServiceManager appointmentServiceManager;
    private SummaryPage summaryPage;
    private SelectServicePage selectServicePage;
    private SelectCalenderPage selectCalendarPage;
    private SelectDateAndTimePage selectDateAndTimePage;


    String platform = Config.getInstance().getPlatform();

    private ThreadLocal<String> currentDay = new ThreadLocal<>();

    @BeforeClass
    public void setUp() throws Throwable {
        AppiumDriver driver = Hooks.getDriver();
        settingsPage = new SettingsPage(driver);
        calendarPreferencePage = new Pages.Calendar.CalendarPreferencePage(driver);
        calendarPage = new CalendarPage(driver);
        appointmentServiceManager = AppointmentServiceManager.getInstance();
        summaryPage = new SummaryPage(driver);
        selectServicePage = new SelectServicePage(driver);
        selectCalendarPage = new SelectCalenderPage(driver);
        selectDateAndTimePage = new SelectDateAndTimePage(driver);
        test = extent.createTest("Calendar Preferences");

    }

    @AfterClass()
    public void setCalendarPreferenceToDefault() throws Throwable {
        enableOffHoursAndDoubleBooking();
    }

    @BeforeMethod
    public void setupReportNode(Method method, Object[] testData) {
        if (testData.length > 0 && testData[0] instanceof String) {
            currentDay.set((String) testData[0]);
            node = test.createNode(method.getAnnotation(Test.class).description() + " - " + currentDay.get());
        } else {
            node = test.createNode(method.getAnnotation(Test.class).description());
        }
    }

    @DataProvider(name = "startDays")
    public Object[][] provideStartDays() {
        return new Object[][]{
                {"Tuesday"}, {"Wednesday"},
                {"Thursday"}, {"Friday"}, {"Saturday"}, {"Sunday"}, {"Monday"}
        };
    }

    @Test(enabled = true, priority = 1, dataProvider = "startDays", description = "Verify Calendar Preference - start day")
    public void verifyStartDay(String day) throws Throwable {
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.clickWeekStartsOn();
        switch (day) {
            case "Monday": calendarPreferencePage.clickMonday(); break;
            case "Tuesday": calendarPreferencePage.clickTuesday(); break;
            case "Wednesday": calendarPreferencePage.clickWednesday(); break;
            case "Thursday": calendarPreferencePage.clickThursday(); break;
            case "Friday": calendarPreferencePage.clickFriday(); break;
            case "Saturday": calendarPreferencePage.clickSaturday(); break;
            case "Sunday": calendarPreferencePage.clickSunday(); break;
            default: throw new IllegalArgumentException("Invalid day: " + day);
        }

        if (calendarPreferencePage.isSaveButtonVisible()) {
            calendarPreferencePage.clickSaveButton();
            if(calendarPreferencePage.platform.equalsIgnoreCase("Android")) {
                calendarPreferencePage.clickOnBack();
            }
        } else {
            if(calendarPreferencePage.platform.equalsIgnoreCase("iOS")) {
                calendarPreferencePage.clickOnBack();
            }
        }
        calendarPage.tapOnCalendar();
        calendarPage.validateFirstDay(day);
    }

    @Test(enabled = true,  priority = 2, description = "Set event default duration")
    public void setEventDefaultDuration() throws Throwable {
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.clickEventDefaultDuration();
        calendarPreferencePage.setEventDefaultDuration("15 minutes");
        if (calendarPreferencePage.isSaveButtonVisible()) {
            calendarPreferencePage.clickSaveButton();
            if(calendarPreferencePage.platform.equalsIgnoreCase("Android")) {
                calendarPreferencePage.clickOnBack();
            }
        } else {
            calendarPreferencePage.clickOnBack();
        }
        calendarPreferencePage.validateSelectedEventDefaultDuration();
        calendarPage.tapOnCalendar();
        calendarPage.tapOnGlobalPlusButton();
        calendarPage.clickOnEvent();
        summaryPage.getTimeDifferenceInMinutes();
        summaryPage.clickOnBackButton();
    }

    @Test(enabled = true,  priority = 3, description = "Verify appointment slot size")
    public void verifyAppointmentSlotFrequency() throws Throwable {
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.clickAppointmentSlotFrequency();
        calendarPreferencePage.setAppointmentSlot();
        if (calendarPreferencePage.isSaveButtonVisible()) {
            calendarPreferencePage.clickSaveButton();
            if(calendarPreferencePage.platform.equalsIgnoreCase("Android")) {
                calendarPreferencePage.clickOnBack();
            }
        } else {
            calendarPreferencePage.clickOnBack();
        }
        calendarPreferencePage.validateSelectedAppointmentSlot();
        calendarPage.tapOnCalendar();
        appointmentType = "service";
        calendarPage.tapOnGlobalPlusButton();
        calendarPage.tapOnService();
        selectServicePage.selectService("create");
        selectCalendarPage.selectStaffCalendar("create");
        selectDateAndTimePage.getSlotFrequencyDifference();
        summaryPage.clickOnBackButton();
        summaryPage.clickOnBackButton();
        summaryPage.clickOnBackButton();
    }

    @Test(enabled = true,  priority = 4, description = "Verify class slot size")
    public void verifyClassSlotFrequency() throws Throwable {
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.clickAppointmentSlotFrequency();
        calendarPreferencePage.setAppointmentSlot();
        if (calendarPreferencePage.isSaveButtonVisible()) {
            calendarPreferencePage.clickSaveButton();
            if(calendarPreferencePage.platform.equalsIgnoreCase("Android")) {
                calendarPreferencePage.clickOnBack();
            }
        } else {
            calendarPreferencePage.clickOnBack();
        }
        calendarPreferencePage.validateSelectedAppointmentSlot();
        calendarPage.tapOnCalendar();
        appointmentType = "class";
        calendarPage.tapOnGlobalPlusButton();
        calendarPage.tapOnClass();
        selectServicePage.selectService("create");
        selectCalendarPage.selectStaffCalendar("create");
        selectDateAndTimePage.getSlotFrequencyDifference();
        summaryPage.clickOnBackButton();
        summaryPage.clickOnBackButton();
        summaryPage.clickOnBackButton();
    }

    @Test(enabled = true, priority = 5, description = "Disable income stats")
    public void disableIncomeStats() {
        String status = "disable";
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.showIncomeStats(status);
        calendarPage.tapOnCalendar();
        calendarPage.validateIncomeStats(status);
    }

    @Test(enabled = true, priority = 6, description = "Enable income stats")
    public void enableIncomeStats() {
        String status = "enable";
        settingsPage.clickSettings();
        settingsPage.clickCalendarPreferences();
        calendarPreferencePage.showIncomeStats(status);
        calendarPage.tapOnCalendar();
        calendarPage.validateIncomeStats(status);
    }

    @Test(enabled = true, priority = 7, description = "Verify cost in income stats")
    public void verifyIncomeFromAppointments() throws Throwable {
        String previousCostInCalendarPage = calendarPage.getIncomeCost("Before Appointment Creation");
        summaryPageDetail= appointmentServiceManager.createAppointmentWithCost();
        String id = summaryPageDetail.get("id");
        String currentCostInCalendarPage = calendarPage.getIncomeCost("After Appointment Creation");
        calendarPage.validateTheWeekInfo(previousCostInCalendarPage, currentCostInCalendarPage);
        appointmentServiceManager.deleteAppointment(id);
    }

    @Test(enabled = true, priority = 8, description = "Verify Staff in income stats")
    public void verifyStaffInIncomeStats(){
        settingsPage.clickSettings();
        String nameInMyProfile = settingsPage.contactName.getText();
        calendarPage.tapOnCalendar();
        calendarPage.tapOnIncome();
        calendarPage.validateStaffInIncomeStats(nameInMyProfile);
        calendarPage.tapOnIncomeStatsClose();
    }

}
