package API;

import Utils.APIUtils.ApiService;
import Utils.APIUtils.TokenFetcher;
import Utils.CommonFunctions;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

public class CustomerServiceManager extends CommonFunctions {
    private static CustomerServiceManager instance; // ✅ Singleton instance
    private final ApiService apiService;
    private final String accountId;
    private final Map<String, JSONObject> customerDetailsMap = new HashMap<>();

    // ✅ Private constructor (prevents direct instantiation)
    private CustomerServiceManager() throws Throwable {
        this.apiService = new ApiService();
        TokenFetcher tokenFetcher = new TokenFetcher();
        this.accountId = tokenFetcher.getData()[2];
    }

    // ✅ Singleton Instance Getter (Ensures only one instance)
    public static synchronized CustomerServiceManager getInstance() throws Throwable {
        if (instance == null) {
            instance = new CustomerServiceManager();
        }
        return instance;
    }

    // ✅ Fetch customer list and store details
    public Map<String, String> getCustomerList() {
        Map<String, String> customerMap = new HashMap<>();
        try {
            String url = constructContactUrl("services/data/v2.0/objects/Contact/contactSync") +
                    "&category=person&deleted=false&limit=30&orderBy=DESC";

            String response = apiService.makeAPIRequest("GET", url, null);
            JSONObject jsonResponse = new JSONObject(response);

            if (isSuccessfulResponse(jsonResponse)) {
                JSONArray contacts = jsonResponse.getJSONArray("contact");
                for (int i = 0; i < contacts.length(); i++) {
                    JSONObject contact = contacts.getJSONObject(i);
                    String fullName = contact.optString("fullName", null);
                    String id = contact.optString("id", null);
                    if (fullName != null && id != null) {
                        customerMap.put(fullName, id);
                        customerDetailsMap.put(id, contact);
                    }
                }
            }
            logTrace("DEBUG: CustomerDetailsMap size after fetching: " + customerDetailsMap.size());
        } catch (Throwable e) {
            logError("Error fetching customer list: " + e);
        }
        return customerMap;
    }

    // ✅ Public method to manage customers and ensure at least one exists
    public void manageCustomer() {
        try {
            int customerCount = getCustomerList().size();
            logTrace("Customer count: " + customerCount);

            if (customerCount < 1) {
                logTrace("Customer count is less than 1. Creating a new customer...");
                createCustomer();
            } else {
                logTrace("Customer count is sufficient. No new customer created.");
            }
//            getCustomerList().forEach((name, id) -> logTrace(name));
        } catch (Exception e) {
            logError("Error managing customer" + e);
        }
    }

    // ✅ Creates a new customer and updates details
    public void createCustomer() {
        try {
            String url = constructContactUrl("services/data/v2.0/objects/Contact");
            JSONObject requestBody = buildCustomerRequestBody(randomFullName(), randomEmail());

            JSONObject jsonResponse = new JSONObject(apiService.makeAPIRequest("POST", url, requestBody.toString()));

            if (isSuccessfulResponse(jsonResponse)) {
                JSONArray contactArray = jsonResponse.optJSONArray("contact");
                if (contactArray != null && contactArray.length() > 0) {
                    JSONObject newCustomer = contactArray.getJSONObject(0);
                    String customerId = newCustomer.optString("id", null);
                    if (customerId != null) {
                        customerDetailsMap.put(customerId, newCustomer);
                        logTrace("Customer created successfully with ID: " + customerId);
                    } else {
                        logTrace("Customer creation successful, but no contact ID found.");
                    }
                }
            } else {
                logError("Failed to create customer: " + jsonResponse);
            }
        } catch (Throwable e) {
            logError("Error creating customer: " + e);
        }
    }

    // ✅ Deletes a customer by ID
    public void deleteCustomer(String customerId) {
        try {
            String url = "https://setmore.contacts.setmore.com/api/v3.0/resources/Customer/" + customerId;
            int responseCode = makeDeleteRequest(url, createHeaders());

            if (responseCode == 200) {
                logTrace("Customer deleted successfully: " + customerId);
            } else {
                logWarn("Failed to delete customer. Response code: " + responseCode);
            }
        } catch (IOException e) {
            logError("Error deleting customer" + e);
        }
    }

    // ✅ Retrieves all stored customer IDs
    public List<String> getFirstTwoCustomerIds() {
        logTrace("DEBUG: CustomerDetailsMap size: " + customerDetailsMap.keySet());
        List<String> allCustomerIds = new ArrayList<>(customerDetailsMap.keySet());
        // Ensure we return at most two customer IDs
        return allCustomerIds.size() >= 2 ? allCustomerIds.subList(0, 2) : allCustomerIds;
    }

    // ✅ Retrieves customer name by ID
    public String getCustomerNameById(String customerId) {
        if (!customerDetailsMap.containsKey(customerId)) {
            throw new RuntimeException("Customer ID not found: " + customerId);
        }
        return customerDetailsMap.get(customerId).optString("fullName", "Unknown Customer");
    }

    // ✅ Retrieves customer email by ID
    public String getCustomerEmailById(String customerId) {
        if (!customerDetailsMap.containsKey(customerId)) {
            throw new RuntimeException("Customer ID not found: " + customerId);
        }
        JSONArray methods = customerDetailsMap.get(customerId).optJSONArray("linkedContactMethods");
        if (methods != null) {
            for (int i = 0; i < methods.length(); i++) {
                JSONObject method = methods.getJSONObject(i);
                if ("email".equals(method.optString("type"))) {
                    return method.optString("value", "Unknown Email");
                }
            }
        }
        return "Unknown Email";
    }

    // ✅ Refresh customer data
    public void reloadCustomerDetails() {
        getCustomerList();
    }

    // ✅ Constructs API request URL
    private String constructContactUrl(String endpoint) {
        return "https://sync.contacts.anywhere.co/" + endpoint + "?apikey=" + accountId;
    }

    // ✅ Builds customer request body
    private JSONObject buildCustomerRequestBody(String fullName, String email) {
        return new JSONObject()
                .put("isVerified", true)
                .put("verifiedSource", "client")
                .put("fullName", fullName)
                .put("firstName", fullName)
                .put("lastName", "")
                .put("middleName", "")
                .put("linkedContactMethods", new JSONArray().put(new JSONObject()
                        .put("type", "email")
                        .put("value", email)
                        .put("deleted", false)
                        .put("primary", true)));
    }

    // ✅ Checks if API response is successful
    private boolean isSuccessfulResponse(JSONObject jsonResponse) {
        return jsonResponse.optBoolean("success", false);
    }

    // ✅ Sends a DELETE request
    private int makeDeleteRequest(String urlString, Map<String, String> headers) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) new URL(urlString).openConnection();
        connection.setRequestMethod("DELETE");
        headers.forEach(connection::setRequestProperty);

        int responseCode = connection.getResponseCode();
        connection.disconnect();
        return responseCode;
    }

    // ✅ Creates API request headers
    private Map<String, String> createHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + apiService.getAccessToken());
        headers.put("account-id", accountId);
        headers.put("Content-Type", "application/json");
        return headers;
    }

    public String fetchAndCheckCustomer(String name, String phoneNumber, String dialingCode) {
        for (JSONObject customer : customerDetailsMap.values()) {
            if (name.contains(customer.optString("firstName", ""))) {
                JSONArray contactMethods = customer.optJSONArray("linkedContactMethods");
                if (contactMethods != null) {
                    for (int i = 0; i < contactMethods.length(); i++) {
                        JSONObject method = contactMethods.getJSONObject(i);
                        String formattedPhone = "+" + dialingCode + phoneNumber;
                        if (formattedPhone.equals(method.optString("value"))) {
                            return customer.optString("id", null);
                        }
                    }
                }
            }
        }
        // If not found in the map, fall back to API call
        return fetchCustomerFromAPI(name, phoneNumber, dialingCode);
    }

    private String fetchCustomerFromAPI(String name, String phoneNumber, String dialingCode) {
        try {
            // Construct the API URL
            String url = constructContactUrl("services/data/v2.0/objects/Contact/contactSync") +
                    "&category=person&deleted=false&limit=30&orderBy=DESC";

            // Make the API request
            String response = apiService.makeAPIRequest("GET", url, null);
            JSONObject jsonResponse = new JSONObject(response);

            // Parse the response
            if (isSuccessfulResponse(jsonResponse)) {
                JSONArray contacts = jsonResponse.optJSONArray("contact");

                // Iterate over the contacts and find a match
                for (int i = 0; i < contacts.length(); i++) {
                    JSONObject contact = contacts.getJSONObject(i);
                    String firstName = contact.optString("firstName", "");

                    // Check if the name matches
                    if (name.contains(firstName)) {
                        JSONArray contactMethods = contact.optJSONArray("linkedContactMethods");

                        // Check if the phone number matches
                        if (contactMethods != null) {
                            for (int j = 0; j < contactMethods.length(); j++) {
                                JSONObject method = contactMethods.getJSONObject(j);
                                String formattedPhone = "+" + dialingCode + phoneNumber;
                                if (formattedPhone.equals(method.optString("value"))) {
                                    // Add to customerDetailsMap for future use
                                    String customerId = contact.optString("id", null);
                                    if (customerId != null) {
                                        customerDetailsMap.put(customerId, contact);
                                    }
                                    return customerId;
                                }
                            }
                        }
                    }
                }
            } else {
                logWarn("No matching customer found in the API response.");
            }
        } catch (Throwable e) {
            logError("Error fetching customer from API: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    /**
     * Finds a customer by name and phone number from the given contacts array.
     *
     * @param contacts    The array of contacts to search.
     * @param name        The name to match.
     * @param phoneNumber The phone number to match.
     * @param dialingCode The dialing code for the phone number.
     * @return The ID of the matching customer, or null if not found.
     */
    private String findCustomerByNameAndPhone(JSONArray contacts, String name, String phoneNumber, String dialingCode) {
        if (contacts == null) return null;

        for (int i = 0; i < contacts.length(); i++) {
            JSONObject contact = contacts.getJSONObject(i);

            // Match by name
            if (name.contains(contact.optString("firstName", ""))) {
                JSONArray contactMethods = contact.optJSONArray("linkedContactMethods");

                // Match by phone number
                if (contactMethods != null) {
                    for (int j = 0; j < contactMethods.length(); j++) {
                        JSONObject method = contactMethods.getJSONObject(j);
                        String formattedPhone = "+" + dialingCode + phoneNumber;
                        if (formattedPhone.equals(method.optString("value"))) {
                            passMessage("Customer name and phone number are matched successfully in the DB.");
                            return method.optString("contactID", null);
                        }
                    }
                }
            }
        }
        return null;
    }

}