package API;

import BaseClass.Hooks;
import Pages.Contacts.ContactSummaryPage;
import Pages.Contacts.ContactsTimeOffPage;
import Utils.APIUtils.ApiService;
import Utils.APIUtils.TokenFetcher;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.*;

import static Utils.CommonUtils.*;

public class StaffServiceManager {
    private static ApiService apiService = null;
    private static String accountId = "";
    private static StaffServiceManager instance;
    private static final String createStaffURL = Urlscredential("createStaffURL");
    private static final String staffCountURL = Urlscredential("staffCountURL");
    private static final String staffListURL = Urlscredential("staffListURL");
    private Map<String, JSONObject> staffDetailsMap = new HashMap<>();
    private Map<String, String> staffCache = new HashMap<>();
    ContactsTimeOffPage contactsTimeOffPage;

    // Private constructor for Singleton
    private StaffServiceManager() throws Throwable {
        this.apiService = new ApiService();
        TokenFetcher tokenFetcher = new TokenFetcher();
        contactsTimeOffPage = new ContactsTimeOffPage(Hooks.getDriver());
        this.accountId = tokenFetcher.getData()[2];
    }

    // Public method to get Singleton instance
    public static synchronized StaffServiceManager getInstance() throws Throwable {
        if (instance == null) {
            instance = new StaffServiceManager();
        }
        return instance;
    }

    /**
     * Fetches the total count of staff members.
     *
     * @return The count of staff members or -1 in case of an error.
     */
    public int getStaffCount() {
        try {
            String url = staffCountURL + accountId + "/user/count";
            String response = apiService.makeAPIRequest("GET", url, null);
            JSONObject jsonResponse = new JSONObject(response);

            if (jsonResponse.getBoolean("ok")) {
                return jsonResponse.getJSONObject("data").getInt("count");
            } else {
                logError("Failed to fetch staff count: " + jsonResponse.optString("message", "Unknown error"));
            }
        } catch (Throwable e) {
            logError("Error fetching staff count: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    /**
     * Creates a new staff member with the specified role.
     *
     * @param role The role of the staff member (e.g., "NO_ACCESS").
     * @return An array containing the staff ID and name, or null if creation fails.
     */
    public String[] createStaff(String role) {
        String staffFirstName = randomName();
        String staffLastName = randomName();
        ContactSummaryPage.createdCustomerName = staffFirstName + " " + staffLastName;
        String staffEmail = randomEmail();
        try {
            JSONArray requestBody = new JSONArray();
            JSONObject staffDetails = new JSONObject();
            staffDetails.put("email", staffEmail);
            staffDetails.put("firstName", staffFirstName);
            staffDetails.put("lastName", staffLastName);
            staffDetails.put("role", role);
            requestBody.put(staffDetails);

            String url = createStaffURL + accountId + "/add/member";
            String response = apiService.makeAPIRequest("POST", url, requestBody.toString());
            JSONObject jsonResponse = new JSONObject(response);

            if (jsonResponse.getBoolean("ok")) {
                JSONObject invitation = jsonResponse.getJSONObject("data")
                        .getJSONArray("invitations")
                        .getJSONObject(0)
                        .getJSONObject("invitation");
                String id = invitation.getString("id");
                return new String[]{id, staffFirstName + " " + staffLastName};
            } else {
                logError("Failed to create staff: " + jsonResponse.optString("message", "Unknown error"));
            }
        } catch (Throwable e) {
            logError("Error creating staff: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public void manageStaffCount() {
        try {
            int count = getStaffCount();
            if (count <= 1) {
                logTrace("Staff count is " + count + ". Creating a new staff member...");
                createStaff("NO_ACCESS");
            } else {
                logTrace("Staff count is " + count + ". No new staff member created.");
            }

            // Store staff list in staffCache for reuse
            staffCache = getStaffList();
            staffCache.forEach((name, id) -> logTrace(name));
        } catch (Throwable e) {
            logError("Error setting staff count: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Map<String, String> getStaffList() throws Throwable {
        Map<String, String> staffMap = new LinkedHashMap<>(); // Preserve order
        List<String> orderedStaffIds = new ArrayList<>();
        String ownerId = fetchOwnerUserId(); // Fetch the owner user ID

        try {
            String url = staffListURL + "?apikey=SEN42&category=Person&linkedAccounts=" + accountId + "&orderBy=DESC&limit=30";
            String response = apiService.makeAPIRequest("GET", url, null);
            JSONObject jsonResponse = new JSONObject(response);

            if (jsonResponse.optBoolean("success") && jsonResponse.has("contact")) {
                JSONArray contacts = jsonResponse.getJSONArray("contact");

                for (int i = 0; i < contacts.length(); i++) {
                    JSONObject contact = contacts.getJSONObject(i);
                    String firstName = contact.optString("firstName", null);
                    String lastName = contact.optString("lastName", null);
                    String id = contact.optString("id", null);

                    if (firstName != null && id != null) {
                        String name = (lastName == null || lastName.isEmpty()) ? firstName : firstName + " " + lastName;

                        // Populate staffDetailsMap
                        staffDetailsMap.put(id, contact);

                        // Prioritize the owner by adding them first
                        if (id.equals(ownerId)) {
                            orderedStaffIds.add(0, id); // Add owner at the top
                        } else {
                            orderedStaffIds.add(id); // Add others normally
                        }
                    }
                }

                // Maintain order with owner at the top
                for (String staffId : orderedStaffIds) {
                    JSONObject staffDetails = staffDetailsMap.get(staffId);
                    String fullName = staffDetails.optString("fullName", staffDetails.optString("firstName", "Unknown Staff"));
                    staffMap.put(fullName, staffId);
                }
            }
        } catch (Throwable e) {
            logError("Error fetching staff list: " + e.getMessage());
            e.printStackTrace();
        }

        return staffMap;
    }

    public String getStaffNameById(String staffId) {
        if (!staffDetailsMap.containsKey(staffId)) {
            throw new RuntimeException("Staff ID not found: " + staffId);
        }
        JSONObject staffDetails = staffDetailsMap.get(staffId);
        return staffDetails.optString("fullName", staffDetails.optString("firstName", "Unknown Staff"));
    }

    public List<String> getAllStaffIds() {
        logTrace("get All Staff ID :" + staffCache.values());
        return new ArrayList<>(staffCache.values());
    }

    public JSONObject getStaffDetailsById(String staffId) {
        if (!staffDetailsMap.containsKey(staffId)) {
            throw new RuntimeException("Staff ID not found: " + staffId);
        }
        return staffDetailsMap.get(staffId);
    }

    private static String fetchOwnerUserId() throws Throwable {
        ApiService apiService = new ApiService();
        try {
            String url = Urlscredential("fetchOwnerUserIdURL") + accountId + "/owner";
            String response = apiService.makeAPIRequest("GET", url, null);
            JSONObject jsonResponse = new JSONObject(response);

            return jsonResponse.optJSONObject("data").optString("ownerId", null);
        } catch (Throwable e) {
            logError("Error fetching owner user ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    public boolean checkTwoFactorAuthenticationStatus() throws Throwable {
        String ownerId = fetchOwnerUserId();
        String url = Urlscredential("userUpdateURL") + ownerId + "/mfa";
        String response = apiService.makeAPIRequest("GET", url, null);
        JSONObject jsonResponse = new JSONObject(response);
        String mfaStatus = jsonResponse.optJSONObject("data").optString("enabled", null);
        if(mfaStatus.equals("false")) {
            logInfo("MFA is not enabled for the user.");
            return false;
        }else {
            logInfo("MFA is already enabled for the user.");
            return true;
        }
    }

    public static void checkAndEnableUserLevelTwoFactorAuthentication() throws Throwable {
        String ownerId = fetchOwnerUserId();
        String url = Urlscredential("userUpdateURL") + ownerId + "/mfa";
        String response = apiService.makeAPIRequest("GET", url, null);
        JSONObject jsonResponse = new JSONObject(response);
        String mfaStatus = jsonResponse.optJSONObject("data").optString("enabled", null);
        if(mfaStatus.equals("false")) {
            url = Urlscredential("userUpdateURL") + ownerId + "/mfa?enable=true";
            response = apiService.makeAPIRequest("POST", url, " ");
            apiService.refreshToken();
            jsonResponse = new JSONObject(response);
            if (jsonResponse.getBoolean("ok")) {
                passMessage("User level 2 Factor Authentication enabled");
            } else {
                failMessage("Failed to enable MFA: " + jsonResponse.optString("message", "Unknown error"));
            }
        }else {
            logInfo("MFA is already enabled for the user.");
        }
    }


    public String createException(String timeOffType) {
        String startsAtDate = getTodaysDate();
        String endsAtDate = getTomorrowsDate();
        contactsTimeOffPage.timeOffTitle = randomCity();

        try {
            JSONObject requestBody = new JSONObject();
            requestBody.put("startsAtDate", startsAtDate);
            requestBody.put("endsAtDate", endsAtDate);
            requestBody.put("startsAtTimezone", "Asia/Calcutta");
            requestBody.put("endsAtTimezone", "Asia/Calcutta");
            requestBody.put("timezone", "Asia/Calcutta");
            requestBody.put("description", contactsTimeOffPage.timeOffTitle);
            requestBody.put("sourceType", "USER");
            if (timeOffType == "FullDay") {
                requestBody.put("allDay", true);
            }
            requestBody.put("recurring", (Object) null); // Explicitly casting null to Object for JSONObject
            logInfo("createException: " + requestBody);
            String url = "https://api.anywhereworks.com/api/v1/awhours/exceptions";
            String response = apiService.makeAPIRequest("POST", url, requestBody.toString());
            return contactsTimeOffPage.timeOffTitle;
        } catch (Throwable e) {
            logError("Error creating exception: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
