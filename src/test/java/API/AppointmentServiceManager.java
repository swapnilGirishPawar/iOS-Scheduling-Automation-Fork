package API;

import Utils.APIUtils.ApiService;
import Utils.APIUtils.TokenFetcher;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static Utils.CommonUtils.*;

public class AppointmentServiceManager {

    private static final String appointmentURL = Urlscredential("appointmentURL");
    private static final String deleteURL = Urlscredential("deleteURL");
    private static final String brandId = Urlscredential("brandId");

    private static AppointmentServiceManager instance;

    private final ApiService apiService;
    private final StaffServiceManager staffServiceManager;
    private final CustomerServiceManager customerServiceManager;
    private final ServiceClassManager serviceClassManager;
    private final String accountId;
    private String ownerID;
    private final String timezone;

    private final Map<String, JSONObject> appointmentCache = new HashMap<>();
    private final Map<String, JSONObject> sessionCache = new HashMap<>();

    private AppointmentServiceManager() throws Throwable {
        this.apiService = new ApiService();
        this.staffServiceManager = StaffServiceManager.getInstance();
        this.customerServiceManager = CustomerServiceManager.getInstance();
        this.serviceClassManager = ServiceClassManager.getInstance();
        this.accountId = new TokenFetcher().getData()[2];
        this.timezone = getTimezone();
    }

    public static synchronized AppointmentServiceManager getInstance() throws Throwable {
        if (instance == null) {
            instance = new AppointmentServiceManager();
        }
        return instance;
    }

    public void appointmentCRUD() throws Throwable {
        Map<String, String> createdAppointment = createAppointment();
        logTrace("Created Appointment: " + createdAppointment);
        Map<String, String> editAppointment =editAppointment(createdAppointment.get("bookingId"));
        logTrace("Edited Appointment: " + editAppointment);
        deleteAppointment(createdAppointment.get("id"));
    }

    public void sessionCRUD() throws Throwable {
        Map<String, String> createdSession = createClass();
        logTrace("Created Session: " + createdSession);
        Map<String, String> editClass = editClass(createdSession.get("id"));
        logTrace("Edited Session: " + editClass);
        deleteClass(createdSession.get("id"));
    }

    public Map<String, String> createAppointment() throws Throwable {
        String serviceId = fetchFirst(serviceClassManager.getAllServiceIds());
        String staffId = fetchFirst(staffServiceManager.getAllStaffIds());
        String customerId = fetchFirst(customerServiceManager.getFirstTwoCustomerIds());
        ownerID = staffId;

        JSONObject requestBody = buildRequest(false, null, serviceId, staffId, new JSONArray().put(customerId), "APPOINTMENT");
        return sendRequest("POST", appointmentURL, requestBody, appointmentCache);
    }

    public Map<String, String> createAppointmentWithCost() throws Throwable {
        String serviceId = fetchFirst(serviceClassManager.getAllServiceIds());
        String staffId = fetchFirst(staffServiceManager.getAllStaffIds());
        String customerId = fetchFirst(customerServiceManager.getFirstTwoCustomerIds());
        ownerID = staffId;

        JSONObject requestBody = buildRequestWithCost(false, null, serviceId, staffId, new JSONArray().put(customerId), "APPOINTMENT");
        return sendRequest("POST", appointmentURL, requestBody, appointmentCache);
    }

    public Map<String, String> editAppointment(String bookingId) throws Throwable {
        JSONObject cachedData = appointmentCache.get(bookingId);
        String serviceId = fetchSecond(serviceClassManager.getAllServiceIds());
        String staffId = fetchSecond(staffServiceManager.getAllStaffIds());
        String customerId = fetchSecond(customerServiceManager.getFirstTwoCustomerIds());

        JSONObject requestBody = buildRequest(true, bookingId, serviceId, staffId, new JSONArray().put(customerId), "APPOINTMENT");
        addCachedData(requestBody, cachedData);
        return sendRequest("POST", appointmentURL, requestBody, appointmentCache);
    }

    public void deleteAppointment(String appointmentId) throws Throwable {
        sendDeleteRequest(appointmentId, appointmentCache);
    }

    public Map<String, String> createClass() throws Throwable {
        String classId = fetchFirst(serviceClassManager.getAllClassIds());
        String staffId = fetchFirst(staffServiceManager.getAllStaffIds());
        ownerID = staffId;

        JSONArray consumers = new JSONArray(customerServiceManager.getFirstTwoCustomerIds());
        JSONObject requestBody = buildRequest(false, null, classId, staffId, consumers, "SESSION");

        return sendRequest("POST", appointmentURL, requestBody, sessionCache);
    }

    public Map<String, String> editClass(String classId) throws Throwable {
        JSONObject cachedData = sessionCache.get(classId);
        String newClassId = fetchSecond(serviceClassManager.getAllClassIds());
        String staffId = fetchSecond(staffServiceManager.getAllStaffIds());
        JSONArray consumers = new JSONArray(customerServiceManager.getFirstTwoCustomerIds());

        JSONObject requestBody = buildRequest(true, null, newClassId, staffId, consumers, "SESSION");
        addCachedData(requestBody, cachedData);

        return sendRequest("POST", appointmentURL, requestBody, sessionCache);
    }

    public void deleteClass(String classId) throws Throwable {
        sendDeleteRequest(classId, sessionCache);
    }

    private JSONObject buildRequest(boolean isEditMode, String bookingId, String serviceId, String staffId, JSONArray consumers, String type) {
        ZonedDateTime startDateTime = ZonedDateTime.now(ZoneId.of(timezone))
                .plusMinutes(isEditMode ? 30 : 0);
        int duration = serviceClassManager.getServiceOrClassDurationById(serviceId);
        int buffer = serviceClassManager.getServiceOrClassBufferById(serviceId);
        double cost=serviceClassManager.getServiceOrClassCostById(serviceId);
        ZonedDateTime endDateTime = startDateTime.plusMinutes(duration + buffer);

        JSONObject eventObject = new JSONObject()
                .put("calendar", accountId)
                .put("source", "CalendarComponent")
                .put("title", serviceClassManager.getServiceOrClassTitleById(serviceId))
                .put("type", type)
                .put("notes", notes())
                .put("startDateTime", formatDateTime(startDateTime))
                .put("endDateTime",formatDateTime(endDateTime))
                .put("timezone", timezone)
                .put("cost", cost)
                .put("service", new JSONArray().put(serviceId))
                .put("provider", new JSONArray().put(staffId))
                .put("consumer", consumers)
                .put("createdBy", ownerID)
                .put("isSlotCheck", true)
                .put("slotParams", new JSONObject().put("isWorkingHours", true).put("isDoubleBooking", false))
                .put("location", new JSONObject()  // ✅ Added Location Field
                    .put("videoType", new JSONArray()
                        .put(new JSONObject().put("type", "google-meet")))
                        .put("type", new JSONArray().put("videoType")));

        // ✅ **Handle session-specific fields**
        if ("SESSION".equals(type)) {
            eventObject.put("maxSeats", serviceClassManager.getClassMaxSeatsById(serviceId));
        } else {
            eventObject.put("label", "No label"); // Only for APPOINTMENTS
        }

        // ✅ **Handle Edit Mode for Appointments**
        if (isEditMode && "APPOINTMENT".equals(type)) {
            eventObject.put("bookingId", bookingId);
        }

        return new JSONObject()
                .put("brand", brandId)
                .put("merchant", accountId)
                .put("action", isEditMode ? "EVENT_UPDATE" : "EVENT_CREATE")
                .put("data", new JSONArray().put(eventObject));
    }

    private JSONObject buildRequestWithCost(boolean isEditMode, String bookingId, String serviceId, String staffId, JSONArray consumers, String type) {
        ZonedDateTime startDateTime = ZonedDateTime.now(ZoneId.of(timezone))
                .plusMinutes(isEditMode ? 30 : 0);
        int duration = serviceClassManager.getServiceOrClassDurationById(serviceId);
        int buffer = serviceClassManager.getServiceOrClassBufferById(serviceId);
        double cost=serviceClassManager.getServiceOrClassCostById(serviceId);
        ZonedDateTime endDateTime = startDateTime.plusMinutes(duration + buffer);

        JSONObject eventObject = new JSONObject()
                .put("calendar", accountId)
                .put("source", "CalendarComponent")
                .put("title", serviceClassManager.getServiceOrClassTitleById(serviceId))
                .put("type", type)
                .put("notes", notes())
                .put("startDateTime", formatDateTime(startDateTime))
                .put("endDateTime",formatDateTime(endDateTime))
                .put("timezone", timezone)
                .put("cost", 10)
                .put("service", new JSONArray().put(serviceId))
                .put("provider", new JSONArray().put(staffId))
                .put("consumer", consumers)
                .put("createdBy", ownerID)
                .put("isSlotCheck", true)
                .put("slotParams", new JSONObject().put("isWorkingHours", true).put("isDoubleBooking", false))
                .put("location", new JSONObject()  // ✅ Added Location Field
                        .put("videoType", new JSONArray()
                                .put(new JSONObject().put("type", "google-meet")))
                        .put("type", new JSONArray().put("videoType")));

        // ✅ **Handle session-specific fields**
        if ("SESSION".equals(type)) {
            eventObject.put("maxSeats", serviceClassManager.getClassMaxSeatsById(serviceId));
        } else {
            eventObject.put("label", "No label"); // Only for APPOINTMENTS
        }

        // ✅ **Handle Edit Mode for Appointments**
        if (isEditMode && "APPOINTMENT".equals(type)) {
            eventObject.put("bookingId", bookingId);
        }

        return new JSONObject()
                .put("brand", brandId)
                .put("merchant", accountId)
                .put("action", isEditMode ? "EVENT_UPDATE" : "EVENT_CREATE")
                .put("data", new JSONArray().put(eventObject));
    }

    private Map<String, String> sendRequest(String method, String url, JSONObject requestBody, Map<String, JSONObject> cache) throws Throwable {
        String response = apiService.makeAPIRequest(method, url, requestBody.toString());
        JSONObject jsonResponse = new JSONObject(response).getJSONArray("data").getJSONObject(0);
        String id = jsonResponse.optString("bookingId", jsonResponse.optString("id", null));
        if (id != null) cache.put(id, jsonResponse);
        return parseResponse(jsonResponse);
    }

    private void sendDeleteRequest(String id, Map<String, JSONObject> cache) throws Throwable {
        JSONObject requestBody = new JSONObject()
                .put("brand", brandId)
                .put("merchant", accountId)
                .put("actionType", "EVENT")
                .put("key", id);

        apiService.makeAPIRequest("DELETE", deleteURL, requestBody.toString());
        cache.remove(id);
    }

    private void addCachedData(JSONObject requestBody, JSONObject cachedData) {
        JSONObject event = requestBody.getJSONArray("data").getJSONObject(0);

        event.put("cost", cachedData.optInt("cost", 0))
                .put("location", cachedData.optJSONObject("location", new JSONObject()))
                .put("id", cachedData.optString("id", ""))
                .put("resource", cachedData.optJSONArray("resource", new JSONArray()))
                .put("createdTime", cachedData.optLong("createdTime", 0))
                .put("updatedTime", System.currentTimeMillis() / 1000) // Convert to seconds
                .put("cancelEventId", cachedData.optString("cancelEventId", ""))
                .put("log", cachedData.optJSONObject("log", new JSONObject()))
                .put("isAllDay", cachedData.optBoolean("isAllDay", false))
                .put("startTime", cachedData.optLong("startTime", 0))
                .put("endTime", cachedData.optLong("endTime", 0))
                .put("maxSeats", cachedData.optInt("maxSeats", 0))
                .put("isExternal", cachedData.optBoolean("isExternal", false))
                .put("isDeleted", cachedData.optBoolean("isDeleted", false))
                .put("rRule", cachedData.optString("rRule", ""))
                .put("metaData", cachedData.optJSONObject("metaData", new JSONObject()));
    }

    private Map<String, String> parseResponse(JSONObject event) {
        Map<String, String> details = new HashMap<>();

        details.put("Name", event.optString("title", "Unknown"));
        details.put("Date and Time", formatResponseDateTime(event.optString("startDateTime"), event.optString("endDateTime")));
        details.put("Notes", event.optString("notes", ""));

        // Handle consumer(s) based on type
        String type = event.optString("type", "APPOINTMENT");
        JSONArray consumers = event.optJSONArray("consumer");

        if (consumers != null && consumers.length() > 0) {
            List<String> sortedConsumerNames = consumers.toList().stream()
                    .map(id -> customerServiceManager.getCustomerNameById(id.toString()))
                    .sorted(String::compareToIgnoreCase)
                    .collect(Collectors.toList());

            for (int i = 0; i < sortedConsumerNames.size(); i++) {
                details.put("Guest Name" + (i + 1), sortedConsumerNames.get(i));
            }
        }

        // Handle label for APPOINTMENT only
        if ("APPOINTMENT".equals(type)) {
            details.put("Label", event.optString("label", "No label"));
            details.put("Booking ID", event.optString("bookingId", "Unknown"));
        }

        details.put("Calendar Name", staffServiceManager.getStaffNameById(event.getJSONArray("provider").getString(0)));
        details.put("Repeat Info", event.optString("repeat", "Does not repeat"));
        int bufferTime = serviceClassManager.getServiceOrClassBufferById(event.getJSONArray("service").getString(0));
        details.put("Buffer Time", bufferTime > 0 ? bufferTime + " minutes" : String.valueOf(bufferTime));
        details.put("Cost", event.optDouble("cost", 0.0) > 0 ? serviceClassManager.getCurrency() + formatCost(event.optDouble("cost", 0.0)) : "0");
        details.put("Duration", serviceClassManager.getServiceOrClassDurationById(event.getJSONArray("service").getString(0)) + " minutes");
        details.put("id", event.optString("id", "Unknown"));

        return details;
    }

    private String fetchFirst(List<String> list) {
        if (list.isEmpty()) throw new RuntimeException("Data missing");
        return list.get(0);
    }

    private String fetchSecond(List<String> list) {
        if (list.size() < 2) throw new RuntimeException("Insufficient data");
        return list.get(1);
    }

    /**
     * Formats a LocalDateTime object to the required string format.
     */
    private String formatDateTime(ZonedDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX");
        return dateTime.format(formatter);
    }
    /**
     * Formats the start and end date-times in the desired format.
     */
    private String formatResponseDateTime(String startDateTime, String endDateTime) {

        // Formatters
        DateTimeFormatter inputFormatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("EEE d MMM yyyy ‧ h:mm a"); // Removes leading 0 from date
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

        // Convert from GMT to specified timezone
        ZonedDateTime startZoned = ZonedDateTime.parse(startDateTime, inputFormatter)
                .withZoneSameInstant(ZoneId.of(timezone)); // Replace with your timezone
        ZonedDateTime endZoned = ZonedDateTime.parse(endDateTime, inputFormatter)
                .withZoneSameInstant(ZoneId.of(timezone)); // Replace with your timezone

        // If start and end are on the same day, show only the time for the end time
        if (startZoned.toLocalDate().equals(endZoned.toLocalDate())) {
            return startZoned.format(dateFormatter).replace("am", "AM").replace("pm", "PM") + " - " + endZoned.format(timeFormatter).replace("am", "AM").replace("pm", "PM");
        }

        // If start and end are on different days, show full date and time for both
        return startZoned.format(dateFormatter).replace("am", "AM").replace("pm", "PM") + " - " + endZoned.format(dateFormatter).replace("am", "AM").replace("pm", "PM");
    }

    /**
     * Formats the cost to remove unnecessary decimals.
     */
    private String formatCost(double cost) {
        return cost % 1 == 0 ? String.valueOf((int) cost) : String.valueOf(cost);
    }
    public String getTimezone() throws Throwable {
        String url = Urlscredential("getTimezone");
        String response = apiService.makeAPIRequest("GET", url, null);
        return new JSONObject(response).getJSONObject("data").getJSONObject("awhours").optString("timezone", "Unknown Timezone");
    }

 }