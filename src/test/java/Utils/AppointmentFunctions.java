package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class AppointmentFunctions extends CommonFunctions {
    public String createdCustomer;
    public String serviceName;
    public String calendarName;
    public String repeatInfo;
    public String overviewRepeatInfo;
    public String repeatType;
    public String interval;
    public String repeatOnMonth;
    public List<String> serviceListLogs = new ArrayList<String>();
    public List<String> serviceEditListLogs = new ArrayList<String>();
    public List<String> serviceList = new ArrayList<String>();
    public List<String> serviceEditList = new ArrayList<String>();
    public List<String> serviceOverViewListLogs = new ArrayList<String>();
    public List<String> serviceEditOverViewListLogs = new ArrayList<String>();
    public List<String> serviceOverViewList = new ArrayList<String>();
    public List<String> serviceEditOverViewList = new ArrayList<String>();
    public List<String> attributeNames = new ArrayList<String>(
            Arrays.asList("Name", "Cost", "Duration", "Buffer", "Date and Time", "Guest", "Notes", "Label"));


    public void fetchServiceOverViewDetails(String label, List<String> list, List<String> list1) throws Throwable {
        getValue("Service.serviceNameOverView",  label + " service name", list, list1);
        getValue("Service.serviceCostOverView",  label + " service cost", list, list1);
        getValue("Booking.duration",  label + " duration", list, list1);
        if (driver.getPageSource().contains("Buffer")||driver.getPageSource().contains("Buffer: ")) {
            getValue("Booking.buffer",  label + " service buffer", list, list1);
            activate=true;
        }
        getValue("Service.serviceDateandTimeOverView",  label + " date and time", list, list1);
        getValue("Service.serviceGuestOverView",  label + " service guest", list, list1);
        getValue("Service.serviceNotesOverView",  label + " service notes", list, list1);
        getValue("Service.serviceLabelOverView",  label + " service label", list, list1);
        groupContent(list1, "Service Appointment Overview Details");
    }

    public void fetchServiceDetail(String label, List<String> list, List<String> list1) throws Throwable {
        getValue("Service.serviceName",   label + " service name", list, list1);
        costValue("Service Appointment");
        list.add(costValue("Service Appointment"));
        list1.add(label + " service cost " + costValue("Service Appointment"));
        if (process.equalsIgnoreCase("Edited")) {
            getValue("Booking.editDuration",  label + " duration", list, list1);
        } else {
            getValue("Booking.duration",  label + " duration", list, list1);
            }
        if (driver.getPageSource().contains("Buffer")||driver.getPageSource().contains("Buffer: ")) {
            getValue("Booking.buffer",  label + " service buffer", list, list1);
            activate=true;
        }
        getValue("Service.serviceDateAndTime",  label + " service date and time", list, list1);
        getValue("Service.serviceGuest",  label + " service guest", list, list1);
        getValue("Booking.extractNotesText",  label + " service notes", list, list1);
        getValue("Service.serviceLabel",  label + " service label", list, list1);
        groupContent(list1, "Service Appointment Details");
    }

    public void createServiceflow() throws Throwable {
        process = "Created";
        currentAppointment = "service appointment";
        driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
        tapOnElement("Booking.globalPlus", "Global plus button");
        tapOnElement("GlobalPlus.serviceButton", "Service button");
        Thread.sleep(3000);
        WebElement firstService = driver.findElement(By.xpath("//XCUIElementTypeCell/child::XCUIElementTypeStaticText[1][contains(@name," + serviceName + ")]"));
        serviceName = firstService.getText();
        System.out.println(serviceName);
        clickIt(firstService, "Service");
        try {
            selectCurrentTime();
        } catch (Exception e) {
            WebElement firstCalendar = driver.findElement(By.xpath("//XCUIElementTypeCell/child::XCUIElementTypeStaticText[1][contains(@name," + calendarName + ")]"));
            calendarName = firstCalendar.getText();
            clickIt(firstCalendar, "Calendar");
            selectCurrentTime();
        }
        node.info("Clicked on [Slot]");
        tapOnElement("Customers.addNewCustomer", "Add new customer");
        addNewCustomerOnlyWithName();
        clickIt("Customers.create");
        passMessage("Customer created successfully");
        type("Service.serviceCost", generateRandomNumber(2,2), "Cost");
        appointmentRepeat();
        driver.findElement(By.xpath("//XCUIElementTypeImage[@name='notes']")).click();
        type("Booking.notesText", eventTitle(), "Notes");
        driver.findElement(By.xpath("//XCUIElementTypeImage[@name='notes']")).click();
        Thread.sleep(2000);
        addLabel();
        fetchServiceDetails("Create page", serviceList, serviceListLogs);
        tapOnElement("Booking.createButton", "Create button");
        passMessage("Service appointment created successfully");
        clickIt(selectCreatedAppointmentByElement(driver, customerName), "-"+customerName+"- appointment in the calendar page");
        fetchServiceOverViewDetails("Overview", serviceOverViewList, serviceOverViewListLogs);
        validateStringList(serviceList, serviceOverViewList, attributeNames);
    }

    public void editServiceflow() throws Throwable {
        process = "Edited";
        clickIt("Booking.editEventButton", "edit button");
        clickIt("Service.serviceName", "Service");

        List<WebElement> elements = driver.findElements(By.xpath("//XCUIElementTypeImage[@name=\"disclosure\"]/preceding-sibling::XCUIElementTypeStaticText[2][not(contains(@name,'" + serviceName + "'))]"));
        if (!elements.isEmpty()) {
            Random rand = new Random();

            int randomIndex = rand.nextInt(elements.size());

            elements.get(randomIndex).click();

        } else {

            driver.findElement(By.xpath("//XCUIElementTypeImage[@name=\"disclosure\"]/preceding-sibling::XCUIElementTypeStaticText[2][contains(@name," + serviceName + ")]")).click();

        }
        selectCurrentTime();
        node.info("Clicked on [Slot]");
        type("Service.serviceCost", generateRandomNumber(2,2), "Service cost");
        tapOnElement("Service.serviceEditGuest", "Select guest");
        tapOnElement("Customers.addNewCustomer", "Add new customer");
        addNewCustomerOnlyWithName();
        clickIt("Customers.create");
        passMessage("Customer created successfully");
        ClearIt("Booking.notesText");
        type("Booking.notesText", eventTitle(), "Notes");
        tapOnElement("easyShare.keyboardDoneButton", "Done");
        appointmentRepeat();
        addLabel();
        fetchServiceDetail("Edit page", serviceEditList, serviceEditListLogs);
        tapOnElement("Booking.saveButton", "Save Button");
        fetchEditServiceOverViewDetails("Edit overview page", serviceEditOverViewList, serviceEditOverViewListLogs);
        validateStringList(serviceEditList, serviceEditOverViewList, attributeNames);
    }

    public void fetchServiceDetails(String label, List<String> list, List<String> list1) throws Throwable {
        getValue("Service.serviceName",  label + " service name", list, list1);
        costValue("Service Appointment");
        list.add(costWithSymbol);
        list1.add(label + " service cost " + costWithSymbol);
        getValue("Booking.duration",  label + " duration", list, list1);
        if (driver.getPageSource().contains("Buffer")||driver.getPageSource().contains("Buffer: ")) {
            getValue("Booking.buffer",  label + "service buffer", list, list1);
            activate=true;
        }
        getValue("Service.serviceDateAndTime",  label + " service date and time", list, list1);
        getValue("Service.serviceGuest",  label + " service guest", list, list1);
        getValue("Booking.extractNotesText",  label + " service notes", list, list1);
        getValue("Service.serviceLabel",  label + " service label", list, list1);
        groupContent(list1, "Service Appointment Details");

    }

    public void fetchEditServiceOverViewDetails(String label, List<String> list, List<String> list1) throws Throwable {
        getValue("Service.serviceNameOverView",  label + " service name", list, list1);
        getValue("Service.serviceCostOverView",  label + " service cost", list, list1);
        getValue("Booking.duration",  label + " duration", list, list1);
        if (driver.getPageSource().contains("Buffer")||driver.getPageSource().contains("Buffer: ")) {
            getValue("Booking.buffer",  label + " service buffer", list, list1);
            activate=true;
        }
        getValue("Service.serviceDateandTimeOverView",  label + " date and time", list, list1);
        getValue("Service.serviceGuestOverView",  label + " service guest", list, list1);
        getValue("Service.serviceNotesOverView",  label + " service notes", list, list1);
        getValue("Service.serviceLabelOverView",  label + " service label", list, list1);
        groupContent(list1, "Service Appointment Overview Details");
    }

    public void appointmentTillRepeat() throws Throwable {
        process = "Created";
        currentAppointment = "service appointment";
        driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
        globalPlusOperation(appointment);
        Thread.sleep(3000);
        WebElement firstService = driver.findElement(By.xpath("//XCUIElementTypeTable/XCUIElementTypeCell[1]"));
        serviceName = firstService.getText();
        System.out.println(serviceName);
        clickIt(firstService, "Service");
        try {
            selectCurrentTime();
        } catch (Exception e) {
            WebElement firstCalendar = driver.findElement(By.xpath("//XCUIElementTypeCell/child::XCUIElementTypeStaticText[1][contains(@name," + calendarName + ")]"));
            calendarName = firstCalendar.getText();
            clickIt(firstCalendar, "Calendar");
            selectCurrentTime();
        }
        node.info("Clicked on [Slot]");
        customerName = getTextOfElement("Customers.firstCustomer");
        tapOnElement("Customers.firstCustomer", "Customer");
    }

    public void repeat(String repeat, String endRepeat) throws Throwable{
        tapOnElement("Booking.repeat", "Repeat");
        if(repeatType.equalsIgnoreCase("Custom")){
            String numberOfDays="2";
            tapOnElement("Booking.Custom", "Custom repeat");
            type("Repeat.customIntervalInNumbers", numberOfDays, "Choose Interval");
            type("Repeat.customIntervalInDays", repeat , "Choose Interval");
            if(interval.equalsIgnoreCase("Weeks")){
                tapOnElement("Repeat."+getCurrentDay(), "Current day");
                tapOnElement("Repeat."+getNextDay(), "Next day");
            } else if(interval.equalsIgnoreCase("Months")){
                repeatOnMonth = getTextOfElement("Repeat.repeatOnMonth");
            }
            tapOnElement("Repeat.Done", "Done");
            validateRepeat(numberOfDays+" "+repeat.toLowerCase());
        }
        else{
            repeatType = getTextOfElement("Booking."+repeat);
            tapOnElement("Booking."+repeat, repeatType);
            validateRepeat(repeatType);
        }
    }

    public void validateRepeat(String repeat) throws Throwable{
        repeatInfo = getTextOfElement("Booking.repeat");
//        String repeatInCreation = getFirstWord(repeatInfo);
        if(repeatType.equalsIgnoreCase("Custom")){
            if(interval.equalsIgnoreCase("Days")){
                validate("Every "+repeat, repeatInfo, "Selected repeat ("+repeatInfo+") in creation page");
            } else if(interval.equalsIgnoreCase("Weeks")){
                validate("Every "+repeat+ " on " +getCurrentAndNextDay(), repeatInfo, "Selected repeat ("+repeatInfo+") in creation page");
            } else if(interval.equalsIgnoreCase("Months")){
                validate("Every "+repeat+" on "+repeatOnMonth.substring(3), repeatInfo, "Selected repeat ("+repeatInfo+") in creation page");
            } else if(interval.equalsIgnoreCase("Years")){
                validate("Every "+repeat+" on "+getCurrentDateWithMonth(), repeatInfo, "Selected repeat ("+repeatInfo+") in creation page");
            }
        }
        else {
            validate(repeat, repeatInfo, "Selected repeat ("+repeatInfo+") in creation page");
        }
    }

    public void overviewValidateRepeat() throws Throwable{
        overviewRepeatInfo = getTextOfElement("Booking.overviewRepeatInfo");
        String repeatInOverview = getLastWord(overviewRepeatInfo);
        validate(repeatInOverview, String.valueOf(Integer.parseInt(getCurrentYear()) + 2), "Repeat information ("+overviewRepeatInfo+") in overview page");
    }

    public void createButton() throws Throwable{
        tapOnElement("Booking.createButton", "Create button");
    }

    public void checkAppointments(String frequency, String endCondition) throws Throwable {
        interval=frequency;
        appointmentTillRepeat();
        repeat(frequency, endCondition);
        createButton();
        recentlyCreatedAppointment(customerName);
        overviewValidateRepeat();
        deleteAllFutureAppointments();
    }

}
