package Utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Instant;
import java.util.List;
import java.util.Random;

public class CommonFunctions extends CommonUtils {
	public String event = "GlobalPlus.eventButton";
	public String appointment = "GlobalPlus.serviceButton";
	public String class_ = "GlobalPlus.classButton";
	public String label;
	public static String previousCustomer;
//	public static String process;
	
	

	public void globalPlusOperation(String appointment) throws Throwable {
		System.out.println(appointment);
		tapOnElement("Booking.globalPlus", "Global plus button");
		tapOnElement(appointment, globalPlusStringConversion(appointment));
	  }
	  public String globalPlusStringConversion(String typeOfAppointment){
		String extract = typeOfAppointment.substring(typeOfAppointment.indexOf('.'),typeOfAppointment.indexOf("Button"));
          return extract.substring(1, 2).toUpperCase() + extract.substring(2);
	  }

	public static String guest(String type) throws Throwable {
	logInfo("Starting guest creation process with type: " + type);
	if (type == "edit") {
		WebElement removePreviousGuest = driver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"capsule close\"]"));
		if (removePreviousGuest.isDisplayed()) {
			logInfo("Removing previous guest");
			removePreviousGuest.click();
		}
	}
	tapOnElement("Customers.addNewCustomer", "Add new customer");
	customerName = randomFullName();
	type("Customers.fullName", customerName, "Customer Name");
	logInfo("Customer name set to: " + customerName);
//    type("Customers.phoneNumber", randomPhoneNumber(), "Customer Phone number");
//    type("Customers.email", randomEmail(), "Customer email");
	tapOnElement("Customers.create", "Create");
	node.pass("<b>Customer created successfully</b>" + greenTick());
	logInfo("Customer created successfully");
	try {
		visibilityOfElement("Customer.loaderCheck", driver);
//        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		WebElement nextButton = driver.findElement(By.xpath("//XCUIElementTypeButton[@label=\"Next\"]"));
		if (nextButton.isDisplayed()) {
			logInfo("Clicking next button");
			nextButton.click();
			previousCustomer = customerName;
		}
	} catch (Exception e) {
		logError("Exception occurred while creating guest: " + e.getMessage());
	}
	return customerName;
}
	public static int randomRating() {
		return new Random().nextInt(5) + 1; // Generates a number between 1 and 5 inclusive
	}
//public String costWithSymbol;
//	 // Common Functions:-=
	public String costWithSymbol;
	// Common Functions:-=
	public String costValue(String appointment) throws Throwable {
		logInfo("Starting cost value calculation for appointment: " + appointment);
		String currencySymbol;
		if (appointment.equalsIgnoreCase("Service Appointment")) {
			currencySymbol = getTextOfElement("Service.serviceCurrencySymbol");
			logInfo("Currency symbol for Service Appointment: " + currencySymbol);
		} else {
			currencySymbol = getTextOfElement("Class.currencySymbol");
			logInfo("Currency symbol for Class: " + currencySymbol);
		}
		String cost = getTextOfElement("Service.serviceCost");
		logInfo("Service cost: " + cost);
		if (process.equalsIgnoreCase("Created")) {
			costWithSymbol = currencySymbol + cost;
		} else {
			costWithSymbol = currencySymbol + cost;
		}
		logInfo("Cost with symbol: " + costWithSymbol);
		return costWithSymbol;
	}
    public static String getCurrentClassName() {
        // Get the current stack trace
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();

        // The class name is the second element in the stack trace
        // (index 0 is Thread, index 1 is the method that called getStackTrace)
        String fullClassName = stackTrace[2].getClassName();

        // Extract only the class name without the package
        int lastDotIndex = fullClassName.lastIndexOf('.');
        if (lastDotIndex != -1) {
            return fullClassName.substring(lastDotIndex + 1);
        } else {
            return fullClassName;
        }
    }

public String addNotes(String note, String type) throws Throwable {
	logInfo("Starting to add notes with type: " + type);
	if (type.equalsIgnoreCase("edit")) {
		logInfo("Clearing existing notes");
		ClearIt("Booking.extractNotesText");
	}
	logInfo("Typing note: " + note);
	type("Booking.notesText", note, "Notes");
	logInfo("Tapping on Done button");
	tapOnElement("easyShare.keyboardDoneButton", "Done");
	logInfo("Note added successfully");
	return note;
}

	public void recentlyCreatedAppointment(String appointmentTitle) throws Throwable {
		logInfo("Starting recently created appointment check for: " + appointmentTitle);
		try {
			// Thread.sleep(3000);
			System.out.println("recently created func");
			clickIt(selectCreatedAppointmentByElement(driver, appointmentTitle), "-" + appointmentTitle + "- appointment in the calendar page");
			logInfo("Successfully located and clicked on the appointment: " + appointmentTitle);
		} catch (Exception e) {
			logError("Unable to locate the element [ " + appointmentTitle + " ]: " + e.getMessage());
			node.log(Status.FAIL, "Unable to locate the element [ " + appointmentTitle + " ]", MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64(driver), "Failed image").build());
		}
	}


    public void saveButton() throws Throwable {
		  tapOnElement("Booking.saveButton", "Save button");
	  }
    
    public String newGuest(String type) throws Throwable {   	  
	    tapOnElement("Service.serviceEditGuest", "Select guest");
	    return guest(type);
	  }
    
    public void editAppointmentButton() throws Throwable {		
  	  Thread.sleep(3000);
  	  tapOnElement("Booking.editEventButton", "Edit button");
  	 }
    
    public void createButton(String appointmentType) throws Throwable {
		  tapOnElement("Booking.createButton", "Create button");
		  node.pass("<b>"+appointmentType+" created successfully</b>"+greenTick());
	  }
    
    public String addLabel() throws Throwable {
		tapOnElement("Booking.addLabel", "Label");
		List<WebElement> CheckBoxList = driver.findElements(By.xpath("//XCUIElementTypeImage[@name=\"radioUnselectedBlack\"]"));
		List<WebElement> labelList = driver.findElements(By.xpath("//XCUIElementTypeImage[@name=\"radioUnselectedBlack\"]/preceding-sibling::XCUIElementTypeStaticText[1]"));
		Random rand = new Random();
		int randomIndex = 1 + rand.nextInt(CheckBoxList.size()-2);
		label=labelList.get(randomIndex).getText();
		System.out.println(label);
		CheckBoxList.get(randomIndex).click();
		logInfo("Clicked on ["+label+"] label");
		return label;
	 }

	public String editCost() throws Throwable {
		Random random = new Random();
		boolean result = random.nextBoolean();
		String cost = "";
		WebElement element = mobileElement("Service.serviceCost");
		if (result) {
			element.sendKeys("\b");
			element.sendKeys("\b");
			cost = String.valueOf(random.nextInt(100));
			element.sendKeys(cost);
		} else {
			cost = String.valueOf(random.nextInt(100));
			type("Service.serviceCost", cost, "Cost");
		}
		return cost;
	}

	public void appointmentRepeat() throws Throwable{
		String repeat = getValue("Booking.repeat", "Repeat");
		highlightInformation(currentAppointment+" : "+repeat);
	}

	public void deleteAllFutureAppointments() throws Throwable{
		tapOnElement("Booking.threeDotsEventButton", "Three dots in the overview page");
		tapOnElement("Booking.deleteEventButton", "Delete button");
		tapOnElement("Booking.allFutureAppointments", "Yes, Delete");
		visibilityOfElement("BottomNavBar.calendar", driver);
	}

	public static String getCurrentTimestamp() {
		return String.valueOf(Instant.now().toEpochMilli());
	}
	public void selectRecurringDays(){

	}
}