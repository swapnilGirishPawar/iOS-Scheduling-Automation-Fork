package API;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;

import Utils.APIUtils.ApiService;
import Utils.APIUtils.TokenFetcher;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static API.OffHoursDoubleBookingManager.*;


import static Utils.CommonUtils.*;

public class EventManager {

    private static final String eventURL = Urlscredential("eventURL");
    private static final String brandId = Urlscredential("brandId");
    private static final String deleteURL = Urlscredential("deleteURL");
    private static EventManager instance;

    private final ApiService apiService;
    private final StaffServiceManager staffServiceManager;
    private final String accountId;
    private String ownerID;
    private final String timezone;
    public String eventId;
    private String bookingId;
    private AppointmentServiceManager appointmentServiceManager;


    private EventManager() throws Throwable {
        this.apiService = new ApiService();
        this.staffServiceManager = StaffServiceManager.getInstance();
        this.appointmentServiceManager = appointmentServiceManager;
        this.accountId = new TokenFetcher().getData()[2];
        this.ownerID = this.accountId;
        this.timezone = getTimezone();
    }

    public static synchronized EventManager getInstance() throws Throwable {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public Map<String, String> createEvent() throws Throwable {
        String staffId = fetchFirst(staffServiceManager.getAllStaffIds());

        ZonedDateTime startDateTime = ZonedDateTime.now(ZoneId.of(timezone)).plusMinutes(5);
        ZonedDateTime endDateTime = startDateTime.plusMinutes(5);

        JSONObject event = new JSONObject()
                .put("calendar", accountId)
                .put("source", "CalendarComponent")
                .put("title", eventTitle())
                .put("type", "EVENT")
                .put("notes", notes())
                .put("rRule", "")
                .put("location", new JSONObject())
                .put("startDateTime", formatDateTime(startDateTime))
                .put("endDateTime", formatDateTime(endDateTime))
                .put("timezone", timezone)
                .put("provider", new JSONArray().put(staffId))
                .put("consumer", new JSONArray())
                .put("createdBy", ownerID);

        JSONObject requestBody = new JSONObject()
                .put("brand", brandId)
                .put("merchant", accountId)
                .put("action", "EVENT_CREATE")
                .put("data", new JSONArray().put(event));

        String response = apiService.makeAPIRequest("POST", eventURL, requestBody.toString());
        JSONObject jsonResponse = new JSONObject(response);
        JSONObject eventData = jsonResponse.getJSONArray("data").getJSONObject(0);

        eventId = eventData.optString("id", "Unknown");
        bookingId = eventData.optString("bookingId", "Unknown");

        Map<String, String> eventDetails = new HashMap<>();
        eventDetails.put("Name", eventData.optString("title", "Unknown"));
        eventDetails.put("Date and Time", formatResponseDateTime(
                event.optString("startDateTime"),
                event.optString("endDateTime")));
        eventDetails.put("Notes", eventData.optString("notes", "Unknown"));

        return eventDetails;
    }

    public Map<String, String> editEvent() throws Throwable {
        String staffId = fetchFirst(staffServiceManager.getAllStaffIds());

        ZonedDateTime startDateTime = ZonedDateTime.now(ZoneId.of(timezone)).plusMinutes(15);
        ZonedDateTime endDateTime = startDateTime.plusMinutes(5);

        JSONObject event = new JSONObject()
                .put("id", eventId)
                .put("calendar", accountId)
                .put("source", "CalendarComponent")
                .put("title", eventTitle())
                .put("type", "EVENT")
                .put("notes", notes())
                .put("location", new JSONObject())
                .put("startDateTime", formatDateTime(startDateTime))
                .put("endDateTime", formatDateTime(endDateTime))
                .put("timezone", timezone)
                .put("provider", new JSONArray().put(staffId))
                .put("consumer", new JSONArray())
                .put("service", new JSONArray())
                .put("resource", new JSONArray())
                .put("createdBy", ownerID)
                .put("bookingId", bookingId)
                .put("cost", 0)
                .put("rRule", "")
                .put("metaData", new JSONObject().put("sendRescheduleMail", true))
                .put("log", new JSONObject().put("changedProperties", new JSONObject()));

        JSONObject requestBody = new JSONObject()
                .put("brand", brandId)
                .put("merchant", accountId)
                .put("action", "EVENT_UPDATE")
                .put("data", new JSONArray().put(event));

        String response = apiService.makeAPIRequest("POST", eventURL, requestBody.toString());
        JSONObject jsonResponse = new JSONObject(response);
        JSONObject eventData = jsonResponse.getJSONArray("data").getJSONObject(0);

        Map<String, String> eventDetails = new HashMap<>();
        eventDetails.put("Name", eventData.optString("title", "Unknown"));
        eventDetails.put("Date and Time", formatResponseDateTime(
                eventData.optString("startDateTime"),
                eventData.optString("endDateTime")));
        eventDetails.put("Notes", eventData.optString("notes", "Unknown"));

        return eventDetails;
    }

    private String formatDateTime(ZonedDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX");
        return dateTime.format(formatter);
    }

    private String formatResponseDateTime(String startDateTime, String endDateTime) {
        DateTimeFormatter inputFormatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("EEE d MMM yyyy ‧ h:mm a");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

        ZonedDateTime startZoned = ZonedDateTime.parse(startDateTime, inputFormatter)
                .withZoneSameInstant(ZoneId.of(timezone));
        ZonedDateTime endZoned = ZonedDateTime.parse(endDateTime, inputFormatter)
                .withZoneSameInstant(ZoneId.of(timezone));

        if (startZoned.toLocalDate().equals(endZoned.toLocalDate())) {
            return startZoned.format(dateFormatter).replace("am", "AM").replace("pm", "PM")
                    + " - " + endZoned.format(timeFormatter).replace("am", "AM").replace("pm", "PM");
        }
        return startZoned.format(dateFormatter).replace("am", "AM").replace("pm", "PM")
                + " - " + endZoned.format(dateFormatter).replace("am", "AM").replace("pm", "PM");
    }

    private String getTimezone() throws Throwable {
        String url = Urlscredential("getTimezone");
        String response = apiService.makeAPIRequest("GET", url, null);
        return new JSONObject(response).getJSONObject("data").getJSONObject("awhours")
                .optString("timezone", "Unknown Timezone");
    }

    private String fetchFirst(java.util.List<String> list) {
        if (list.isEmpty()) throw new RuntimeException("Staff list is empty");
        return list.get(0);
    }

    private String fetchSecondStaff(java.util.List<String> list) {
        if (list.isEmpty()) throw new RuntimeException("Staff list is empty");
        logTrace("Second staff ID: +++++++++++++++++++++++++++++++: " + list.get(1));
        return list.get(1);
    }
    int eventsPerDay = 20;
    public void createBulkEvents(int numberOfEvents, String dateString, String hourString, String baseTitle, String staff) throws Throwable {
        calendarPreferenceForBulkBookings();

        LocalDate baseDate = parseDate(dateString);
        int startHour = parseHour(hourString, 9); // Default to 9 AM
        LocalTime startTime = LocalTime.of(startHour, 0);
        ZoneId zone = ZoneId.of(timezone);
        String staffId = getStaffId(staff);
        int totalDays = calculateTotalDays(numberOfEvents, eventsPerDay);
        Properties props = new Properties();
        List<Thread> threads = createThreadsForEventCreation(numberOfEvents, baseDate, startTime, zone, staffId, totalDays, baseTitle, props);
        waitForThreadsToComplete(threads);
        savePropertiesToFile(props, "events.properties");
    }

    public void editBulkEvents(int numberOfEvents, String dateString, String hourString, String baseTitle, String staff) throws Throwable {
        calendarPreferenceForBulkBookings();
        LocalDate baseDate = parseDate(dateString);
        int startHour = parseHour(hourString, 9) + 2;
        if (startHour > 23) {
            logTrace("Hour + 2 exceeds 23. Wrapping around using modulo 24.");
            startHour = startHour % 24;
        }
        LocalTime startTime = LocalTime.of(startHour, 0);
        ZoneId zone = ZoneId.of(timezone);
        String staffId = getStaffId(staff);
        Properties props = loadPropertiesFromFile("events.properties");
        int totalDays = calculateTotalDays(numberOfEvents, eventsPerDay);
        List<Thread> threads = createThreadsForEventEditing(numberOfEvents, baseDate, startTime, zone, staffId, totalDays, props, baseTitle);
        waitForThreadsToComplete(threads);
    }

    private LocalDate parseDate(String dateString) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("d-M-yyyy");
        return LocalDate.parse(dateString, dateFormatter);
    }

    private int parseHour(String hourString, int defaultHour) {
        try {
            int hour = Integer.parseInt(hourString);
            if (hour < 0 || hour > 23) {
                logTrace("Invalid hour: " + hour + ". Defaulting to " + defaultHour + " AM.");
                return defaultHour;
            }
            return hour;
        } catch (NumberFormatException e) {
            logTrace("Invalid hour format: " + hourString + ". Defaulting to " + defaultHour + " AM.");
            return defaultHour;
        }
    }

    private String getStaffId(String staff) {
        if (staff.equals("loggedinstaff")) {
            return fetchFirst(staffServiceManager.getAllStaffIds());
        } else {
            return fetchSecondStaff(staffServiceManager.getAllStaffIds());
        }
    }

    private int calculateTotalDays(int numberOfEvents, int eventsPerDay) {
        return (int) Math.ceil((double) numberOfEvents / eventsPerDay);
    }

    private List<Thread> createThreadsForEventCreation(int numberOfEvents, LocalDate baseDate, LocalTime startTime,
                                                       ZoneId zone, String staffId, int totalDays, String baseTitle, Properties props) {
        List<Thread> threads = new ArrayList<>();

        for (int day = 0; day < totalDays; day++) {
            final int dayIndex = day;
            Thread thread = new Thread(() -> {
                LocalDate currentDate = baseDate.plusDays(dayIndex);
                ZonedDateTime baseTime = ZonedDateTime.of(currentDate, startTime, zone);
                int startEventIndex = dayIndex * eventsPerDay + 1;
                int endEventIndex = Math.min(startEventIndex + eventsPerDay - 1, numberOfEvents);

                JSONArray eventsArray = new JSONArray();

                for (int i = startEventIndex; i <= endEventIndex; i++) {
                    ZonedDateTime startDateTime = baseTime.plusMinutes((i - startEventIndex) * 5);
                    ZonedDateTime endDateTime = startDateTime.plusMinutes(5);
                    String eventTitle = baseTitle+" event " + i;

                    JSONObject event = createEventJSON(eventTitle, startDateTime, endDateTime, staffId, null, null);
                    eventsArray.put(event);
                }

                try {
                    JSONObject requestBody = createRequestBody("EVENT_CREATE", eventsArray);
                    String response = apiService.makeAPIRequest("POST", eventURL, requestBody.toString());

                    processCreationResponse(response, props, startEventIndex, "event");
                } catch (Throwable e) {
                    logError("Bulk create failed for day " + (dayIndex + 1) + ": " + e.getMessage());
                }
            });

            threads.add(thread);
            thread.start();
        }

        return threads;
    }

    private List<Thread> createThreadsForEventEditing(int numberOfEvents, LocalDate baseDate, LocalTime startTime,
                                                      ZoneId zone, String staffId, int totalDays, Properties props, String baseTitle) {
        List<Thread> threads = new ArrayList<>();

        for (int day = 0; day < totalDays; day++) {
            final int dayIndex = day;
            Thread thread = new Thread(() -> {
                LocalDate currentDate = baseDate.plusDays(dayIndex);
                ZonedDateTime baseTime = ZonedDateTime.of(currentDate, startTime, zone);
                int startEventIndex = dayIndex * eventsPerDay + 1;
                int endEventIndex = Math.min(startEventIndex + eventsPerDay - 1, numberOfEvents);

                JSONArray eventsArray = new JSONArray();

                for (int i = startEventIndex; i <= endEventIndex; i++) {
                    String eventId = props.getProperty("eventId" + i);
                    String bookingId = props.getProperty("bookingId" + i);

                    if (eventId == null || bookingId == null) {
                        logError("Missing event or booking ID for event " + i + ". Skipping.");
                        continue;
                    }

                    ZonedDateTime startDateTime = baseTime.plusMinutes((i - startEventIndex) * 5);
                    ZonedDateTime endDateTime = startDateTime.plusMinutes(5);
                    String updatedTitle = "Edit " + baseTitle + " event " + i;

                    JSONObject event = createEditEventJSON(updatedTitle, startDateTime, endDateTime, staffId, eventId, bookingId);
                    eventsArray.put(event);
                }

                if (eventsArray.length() > 0) {
                    try {
                        JSONObject requestBody = createRequestBody("EVENT_UPDATE", eventsArray);
                        apiService.makeAPIRequest("POST", eventURL, requestBody.toString());

                        for (int j = 0; j < eventsArray.length(); j++) {
                            int eventIndex = startEventIndex + j;
                            logTrace("Edited: " + baseTitle + " event " + eventIndex +
                                    " at " + eventsArray.getJSONObject(j).optString("startDateTime"));
                        }
                    } catch (Throwable e) {
                        logError("Bulk edit failed for day " + (dayIndex + 1) + ": " + e.getMessage());
                    }
                }
            });

            threads.add(thread);
            thread.start();
        }

        return threads;
    }

    private JSONObject createEventJSON(String eventTitle, ZonedDateTime startDateTime, ZonedDateTime endDateTime,
                                       String staffId, String eventId, String bookingId) {
        JSONObject event = new JSONObject()
                .put("calendar", accountId)
                .put("source", "CalendarComponent")
                .put("title", eventTitle)
                .put("type", "EVENT")
                .put("notes", notes())
                .put("rRule", "")
                .put("location", new JSONObject())
                .put("startDateTime", formatDateTime(startDateTime))
                .put("endDateTime", formatDateTime(endDateTime))
                .put("timezone", timezone)
                .put("provider", new JSONArray().put(staffId))
                .put("consumer", new JSONArray())
                .put("createdBy", staffId);

        return event;
    }

    private JSONObject createEditEventJSON(String eventTitle, ZonedDateTime startDateTime, ZonedDateTime endDateTime,
                                           String staffId, String eventId, String bookingId) {
        JSONObject event = createEventJSON(eventTitle, startDateTime, endDateTime, staffId, eventId, bookingId);

        event.put("id", eventId)
                .put("service", new JSONArray())
                .put("resource", new JSONArray())
                .put("bookingId", bookingId)
                .put("cost", 0)
                .put("metaData", new JSONObject().put("sendRescheduleMail", true))
                .put("log", new JSONObject().put("changedProperties", new JSONObject()));

        return event;
    }

    private JSONObject createRequestBody(String action, JSONArray data) {
        return new JSONObject()
                .put("brand", brandId)
                .put("merchant", accountId)
                .put("action", action)
                .put("data", data);
    }

    private void processCreationResponse(String response, Properties props, int startEventIndex, String baseTitle) {
        JSONObject jsonResponse = new JSONObject(response);
        JSONArray responseData = jsonResponse.getJSONArray("data");

        for (int j = 0; j < responseData.length(); j++) {
            int eventIndex = startEventIndex + j;
            JSONObject createdEvent = responseData.getJSONObject(j);

            synchronized (props) {
                props.setProperty("eventId" + eventIndex, createdEvent.optString("id"));
                props.setProperty("bookingId" + eventIndex, createdEvent.optString("bookingId"));
            }

            logTrace("Created: " + baseTitle + " event " + eventIndex +
                    " at " + createdEvent.optString("startDateTime"));
        }
    }

    private void waitForThreadsToComplete(List<Thread> threads) throws InterruptedException {
        for (Thread t : threads) {
            t.join();
        }
    }

    private void savePropertiesToFile(Properties props, String filePath) {
        try (FileOutputStream out = new FileOutputStream(filePath)) {
            props.store(out, "Event and Booking IDs");
        } catch (IOException e) {
            logError("Failed to save properties: " + e.getMessage());
        }
    }

    private Properties loadPropertiesFromFile(String filePath) {
        Properties props = new Properties();
        try (FileInputStream input = new FileInputStream(filePath)) {
            props.load(input);
        } catch (IOException e) {
            logError("Failed to load properties: " + e.getMessage());
        }
        return props;
    }

    public void deleteBulkEvents(int numberOfEvents) throws Throwable {
        calendarPreferenceForBulkBookings();
        Properties props = new Properties();
        try (FileInputStream input = new FileInputStream("events.properties")) {
            props.load(input);
        } catch (IOException e) {
            logError("Failed to load properties file: " + e.getMessage());
            return;
        }
        int eventsPerThread = 4;
        int threadsCount = (int) Math.ceil((double) numberOfEvents / eventsPerThread);
        List<Thread> threads = new ArrayList<>();
        for (int threadIndex = 0; threadIndex < threadsCount; threadIndex++) {
            final int start = threadIndex * eventsPerThread + 1;
            final int end = Math.min(start + eventsPerThread - 1, numberOfEvents);
            Thread thread = new Thread(() -> {
                for (int i = start; i <= end; i++) {
                    String eventId = props.getProperty("eventId" + i);
                    if (eventId != null && !eventId.isEmpty()) {
                        try {
                            JSONObject requestBody = new JSONObject()
                                    .put("brand", brandId)
                                    .put("merchant", accountId)
                                    .put("actionType", "EVENT")
                                    .put("key", eventId);

                            apiService.makeAPIRequest("DELETE", deleteURL, requestBody.toString());
                            logTrace("Deleted event ID: " + eventId);
                        } catch (Throwable e) {
                            logError("Failed to delete event ID " + eventId + ": " + e.getMessage());
                        }
                    }
                }
            });
            threads.add(thread);
            thread.start();
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logError("Thread interrupted: " + e.getMessage());
            }
        }
    }


    public void sendDeleteRequest(String id) throws Throwable {
        JSONObject requestBody = new JSONObject()
                .put("brand", brandId)
                .put("merchant", accountId)
                .put("actionType", "EVENT")
                .put("key", id);
        apiService.makeAPIRequest("DELETE", deleteURL, requestBody.toString());

    }

}
