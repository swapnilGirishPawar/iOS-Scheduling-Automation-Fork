package API;
import Utils.APIUtils.ApiService;
import org.json.JSONObject;

import static Utils.APIUtils.TokenFetcher.accountId;
import static Utils.APIUtils.TokenFetcher.userId;
import static Utils.CommonUtils.Urlscredential;

public class OffHoursDoubleBookingManager {
    private static OffHoursDoubleBookingManager instance;
    public static void enableOffHoursAndDoubleBooking() throws Throwable {
        String brandId = Urlscredential("brandId");
        ApiService apiService = new ApiService();
        String calendarId = userId;
        String url = "https://schedule.setmore.com/api/v1/services/calendar/new/" + accountId + "/" + calendarId + "?isAccount=true";
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", "f9e42794-4a01-412b-863c-c4718f057958");
        requestBody.put("brand", brandId);
        requestBody.put("calendar", calendarId);
        requestBody.put("merchant", accountId);
        requestBody.put("providerId", calendarId);
        requestBody.put("providerType", "STAFF");
        requestBody.put("permission", "PRIVATE");
        requestBody.put("updatedTime", System.currentTimeMillis());
        requestBody.put("createdBy", accountId);

        JSONObject viewSetting = new JSONObject();
        viewSetting.put("weekStartDay", "MONDAY");
        viewSetting.put("duration", 15);
        viewSetting.put("offHoursBooking", true);
        viewSetting.put("doubleBooking", true);
        viewSetting.put("defaultEventDuration", 60);
        requestBody.put("viewSetting", viewSetting);

        JSONObject metaData = new JSONObject();
        metaData.put("showAppointmentStatus", true);
        metaData.put("disableCustomDuration", false);
        metaData.put("disableCustomCost", false);
        requestBody.put("metaData", metaData);

        requestBody.put("type", brandId);
        apiService.makeAPIRequest("PUT", url, requestBody.toString());
    }
    public static void calendarPreferenceForBulkBookings() throws Throwable {
        String brandId = Urlscredential("brandId");
        ApiService apiService = new ApiService();
        String calendarId = userId;
        String url = "https://schedule.setmore.com/api/v1/services/calendar/new/" + accountId + "/" + calendarId + "?isAccount=true";
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", "f9e42794-4a01-412b-863c-c4718f057958");
        requestBody.put("brand", brandId);
        requestBody.put("calendar", calendarId);
        requestBody.put("merchant", accountId);
        requestBody.put("providerId", calendarId);
        requestBody.put("providerType", "STAFF");
        requestBody.put("permission", "PRIVATE");
        requestBody.put("updatedTime", System.currentTimeMillis());
        requestBody.put("createdBy", accountId);

        JSONObject viewSetting = new JSONObject();
        viewSetting.put("weekStartDay", "MONDAY");
        viewSetting.put("duration", 5);
        viewSetting.put("offHoursBooking", true);
        viewSetting.put("doubleBooking", true);
        viewSetting.put("defaultEventDuration", 5);
        requestBody.put("viewSetting", viewSetting);

        JSONObject metaData = new JSONObject();
        metaData.put("showAppointmentStatus", true);
        metaData.put("disableCustomDuration", false);
        metaData.put("disableCustomCost", false);
        requestBody.put("metaData", metaData);

        requestBody.put("type", brandId);
        apiService.makeAPIRequest("PUT", url, requestBody.toString());
    }
    public static void disableOffHoursBooking() throws Throwable {
        String brandId = Urlscredential("brandId");
        ApiService apiService = new ApiService();
        String calendarId = userId;
        String url = "https://schedule.setmore.com/api/v1/services/calendar/new/" + accountId + "/" + calendarId + "?isAccount=true";
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", "f9e42794-4a01-412b-863c-c4718f057958");
        requestBody.put("brand", brandId);
        requestBody.put("calendar", calendarId);
        requestBody.put("merchant", accountId);
        requestBody.put("providerId", calendarId);
        requestBody.put("providerType", "STAFF");
        requestBody.put("permission", "PRIVATE");
        requestBody.put("updatedTime", System.currentTimeMillis());
        requestBody.put("createdBy", accountId);

        JSONObject viewSetting = new JSONObject();
        viewSetting.put("weekStartDay", "MONDAY");
        viewSetting.put("duration", 15);
        viewSetting.put("offHoursBooking", false);
        viewSetting.put("defaultEventDuration", 60);
        requestBody.put("viewSetting", viewSetting);

        JSONObject metaData = new JSONObject();
        metaData.put("showAppointmentStatus", true);
        metaData.put("disableCustomDuration", false);
        metaData.put("disableCustomCost", false);
        requestBody.put("metaData", metaData);

        requestBody.put("type", brandId);
        apiService.makeAPIRequest("PUT", url, requestBody.toString());
    }

    public static void disableDoubleBooking() throws Throwable {
        String brandId = Urlscredential("brandId");
        ApiService apiService = new ApiService();
        String calendarId = userId;
        String url = "https://schedule.setmore.com/api/v1/services/calendar/new/" + accountId + "/" + calendarId + "?isAccount=true";
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", "f9e42794-4a01-412b-863c-c4718f057958");
        requestBody.put("brand", brandId);
        requestBody.put("calendar", calendarId);
        requestBody.put("merchant", accountId);
        requestBody.put("providerId", calendarId);
        requestBody.put("providerType", "STAFF");
        requestBody.put("permission", "PRIVATE");
        requestBody.put("updatedTime", System.currentTimeMillis());
        requestBody.put("createdBy", accountId);

        JSONObject viewSetting = new JSONObject();
        viewSetting.put("weekStartDay", "MONDAY");
        viewSetting.put("duration", 15);
        viewSetting.put("doubleBooking", false);
        viewSetting.put("defaultEventDuration", 60);
        requestBody.put("viewSetting", viewSetting);

        JSONObject metaData = new JSONObject();
        metaData.put("showAppointmentStatus", true);
        metaData.put("disableCustomDuration", false);
        metaData.put("disableCustomCost", false);
        requestBody.put("metaData", metaData);

        requestBody.put("type", brandId);
        apiService.makeAPIRequest("PUT", url, requestBody.toString());
    }

    public static void enableOffHoursBooking() throws Throwable {
        String brandId = Urlscredential("brandId");
        ApiService apiService = new ApiService();
        String calendarId = userId;
        String url = "https://schedule.setmore.com/api/v1/services/calendar/new/" + accountId + "/" + calendarId + "?isAccount=true";
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", "f9e42794-4a01-412b-863c-c4718f057958");
        requestBody.put("brand", brandId);
        requestBody.put("calendar", calendarId);
        requestBody.put("merchant", accountId);
        requestBody.put("providerId", calendarId);
        requestBody.put("providerType", "STAFF");
        requestBody.put("permission", "PRIVATE");
        requestBody.put("updatedTime", System.currentTimeMillis());
        requestBody.put("createdBy", accountId);

        JSONObject viewSetting = new JSONObject();
        viewSetting.put("weekStartDay", "MONDAY");
        viewSetting.put("duration", 15);
        viewSetting.put("offHoursBooking", true);
        viewSetting.put("defaultEventDuration", 60);
        requestBody.put("viewSetting", viewSetting);

        JSONObject metaData = new JSONObject();
        metaData.put("showAppointmentStatus", true);
        metaData.put("disableCustomDuration", false);
        metaData.put("disableCustomCost", false);
        requestBody.put("metaData", metaData);

        requestBody.put("type", brandId);
        apiService.makeAPIRequest("PUT", url, requestBody.toString());
    }

    public static void enableDoubleBooking() throws Throwable {
        String brandId = Urlscredential("brandId");
        ApiService apiService = new ApiService();
        String calendarId = userId;
        String url = "https://schedule.setmore.com/api/v1/services/calendar/new/" + accountId + "/" + calendarId + "?isAccount=true";
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", "f9e42794-4a01-412b-863c-c4718f057958");
        requestBody.put("brand", brandId);
        requestBody.put("calendar", calendarId);
        requestBody.put("merchant", accountId);
        requestBody.put("providerId", calendarId);
        requestBody.put("providerType", "STAFF");
        requestBody.put("permission", "PRIVATE");
        requestBody.put("updatedTime", System.currentTimeMillis());
        requestBody.put("createdBy", accountId);

        JSONObject viewSetting = new JSONObject();
        viewSetting.put("weekStartDay", "MONDAY");
        viewSetting.put("duration", 15);
        viewSetting.put("doubleBooking", true);
        viewSetting.put("defaultEventDuration", 60);
        requestBody.put("viewSetting", viewSetting);

        JSONObject metaData = new JSONObject();
        metaData.put("showAppointmentStatus", true);
        metaData.put("disableCustomDuration", false);
        metaData.put("disableCustomCost", false);
        requestBody.put("metaData", metaData);

        requestBody.put("type", brandId);
        apiService.makeAPIRequest("PUT", url, requestBody.toString());
    }

    public static synchronized OffHoursDoubleBookingManager getInstance() throws Throwable {
        if (instance == null) {
            instance = new OffHoursDoubleBookingManager();
        }
        return instance;
    }

}
