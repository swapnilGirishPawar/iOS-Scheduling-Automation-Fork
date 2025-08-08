package API;

import Utils.APIUtils.ApiService;
import Utils.APIUtils.TokenFetcher;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static Utils.CommonUtils.*;

public class ServiceClassManager {

    private static final String serviceBaseURL =  Urlscredential("serviceBaseURL");
    private static final String TYPE_URL = serviceBaseURL + "type";
    private static final String BRAND_ID = Urlscredential("brandId");

    private static ServiceClassManager instance;
    private final StaffServiceManager staffServiceManager;
    private final ApiService apiService;
    private final String accountId;
    private final Random random = new Random();
    private final Map<String, JSONObject> serviceDetailsMap = new HashMap<>();
    private final Map<String, JSONObject> classDetailsMap = new HashMap<>();

    private ServiceClassManager() throws Throwable {
        this.staffServiceManager = StaffServiceManager.getInstance();
        this.apiService = new ApiService();
        this.accountId = new TokenFetcher().getData()[2];
    }

    public static synchronized ServiceClassManager getInstance() throws Throwable {
        if (instance == null) {
            instance = new ServiceClassManager();
        }
        return instance;
    }

    /**
     * ✅ Ensures there are at least two schedules per type.
     */
    public void validateAndCreateSchedules() throws Throwable {
        JSONArray scheduleCategories = fetchCategories();

        for (int i = 0; i < scheduleCategories.length(); i++) {
            JSONObject category = scheduleCategories.getJSONObject(i);
            JSONArray keys = category.optJSONArray("keys");

            if (keys == null || keys.length() <= 1) {
                for (int j = 0; j < (keys == null ? 2 : 1); j++) {
                    createAndUpdateCategory(category.getString("categoryType"));
                }
            }
        }

        fetchAllServicesAndClasses();
    }

    public void fetchAllServicesAndClasses() throws Throwable {
        fetchAndStoreDetails(extractServiceKeys(fetchCategories(), "SERVICE"), "SERVICE", serviceDetailsMap);
        fetchAndStoreDetails(extractServiceKeys(fetchCategories(), "CLASS"), "CLASS", classDetailsMap);
    }

    public void assignFirstTwoServicesToAllStaff() throws Throwable {
        List<String> serviceIds = extractServiceKeys(fetchCategories(), "SERVICE");

        if (serviceIds.size() < 2) {
            throw new RuntimeException("Insufficient services available for assignment.");
        }

        fetchAndStoreDetails(serviceIds.subList(0, 2), "SERVICE", serviceDetailsMap);

        for (String serviceId : serviceIds.subList(0, 2)) {
            updateServiceWithProviders(serviceDetailsMap.get(serviceId));
        }
    }

    /**
     * ✅ **Creates a schedule and updates the respective category with the new schedule ID.**
     *
     * @param scheduleType The type of schedule to create (SERVICE or CLASS).
     * @throws Throwable If an error occurs during the process.
     */
    public void createAndUpdateCategory(String scheduleType) throws Throwable {
        // Step 1: Create Schedule and extract ID
        String createdScheduleId = createScheduleAndGetId(scheduleType);

        // Step 2: Fetch Categories and find the relevant one
        JSONObject categoryToUpdate = fetchCategories().toList().stream()
                .map(obj -> new JSONObject((Map<?, ?>) obj))
                .filter(category -> scheduleType.equals(category.optString("categoryType")))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Category not found for scheduleType: " + scheduleType));

        // Step 3: Get or initialize the keys array
        JSONArray keys = categoryToUpdate.optJSONArray("keys");
        if (keys == null) {
            keys = new JSONArray();
            categoryToUpdate.put("keys", keys);
        }

        // Step 4: Add the ID to the keys array only if not already present
        if (!keys.toList().contains(createdScheduleId)) {
            keys.put(createdScheduleId);
        }

        // Step 5: Make the PUT request to update the category
        String url = serviceBaseURL + "category?brand=" + BRAND_ID + "&merchantId=" + categoryToUpdate.getString("merchantId");
        apiService.makeAPIRequest("PUT", url, categoryToUpdate.toString());

        logTrace("Category updated successfully for scheduleType: " + scheduleType);
    }

    private JSONArray fetchCategories() throws Throwable {
        String url = serviceBaseURL + "category?merchantId=" + accountId + "&brand=" + BRAND_ID + "&isDeleted=false";
        return new JSONObject(apiService.makeAPIRequest("GET", url, null))
                .getJSONObject("data")
                .getJSONArray("scheduleCategories");
    }

    private List<String> extractServiceKeys(JSONArray scheduleCategories, String categoryType) {
        return scheduleCategories.toList().stream()
                .map(obj -> new JSONObject((Map<?, ?>) obj))
                .filter(category -> categoryType.equals(category.optString("categoryType")))
                .flatMap(category -> category.optJSONArray("keys") != null ? category.optJSONArray("keys").toList().stream() : Stream.empty())
                .map(Object::toString)
                .collect(Collectors.toList());
    }

    private void fetchAndStoreDetails(List<String> ids, String type, Map<String, JSONObject> detailsMap) throws Throwable {
        if (ids.isEmpty()) return;

        String url = TYPE_URL + "?brand=" + BRAND_ID + "&isDeleted=false&limit=2000&scheduleType=" + type.toUpperCase() + "&merchantId=" + accountId;
        JSONArray scheduleTypes = new JSONObject(apiService.makeAPIRequest("GET", url, null))
                .getJSONObject("data")
                .getJSONArray("scheduleTypes");

        for (int i = 0; i < scheduleTypes.length(); i++) {
            JSONObject item = scheduleTypes.getJSONObject(i);
            if (ids.contains(item.getString("id"))) {
                detailsMap.put(item.getString("id"), item);
            }
        }
    }

    private void updateServiceWithProviders(JSONObject service) throws Throwable {
        service.put("provider", getProviderList());
        apiService.makeAPIRequest("PUT", TYPE_URL, service.toString());
    }

    private JSONArray getProviderList() throws Throwable {
        return new JSONArray(staffServiceManager.getStaffList().values());
    }

    /**
     * ✅ **Creates a new service or class**
     */
    private String createScheduleAndGetId(String scheduleType) throws Throwable {
        JSONObject requestBody = buildRequestBody(scheduleType);
        String responseString = apiService.makeAPIRequest("POST", TYPE_URL, requestBody.toString());

        JSONObject response = new JSONObject(responseString);
        if (!response.optBoolean("response") || response.optJSONObject("data") == null) {
            throw new RuntimeException("Failed to create schedule: " + response.optString("msg"));
        }

        return response.getJSONObject("data").getString("id");
    }

    /**
     * ✅ **Builds request body for schedule creation**
     */
    private JSONObject buildRequestBody(String scheduleType) throws Throwable {
        JSONObject requestBody = new JSONObject();

        requestBody.put("brand", BRAND_ID)
                .put("buffer", buildBuffer(scheduleType))
                .put("provider", scheduleType.equals("SERVICE") ? getProviderList() : new JSONArray())
                .put("location", new JSONObject())
                .put("colour", "#fc4c4c")
                .put("isPrivate", false)
                .put("merchantId", accountId)
                .put("price", String.valueOf(random.nextInt(500)))
                .put("referrerId", accountId)
                .put("referrerType", "MERCHANT")
                .put("scheduleType", scheduleType)
                .put("currency", "INR")
                .put("category", buildCategory(scheduleType))
                .put("title", "Sample " + scheduleType)
                .put("duration", randomSlotNumber())
                .put("slotSize", slotSize(scheduleType))
                .put("description", "Generated description for " + scheduleType);

        return requestBody;
    }

    private JSONObject buildBuffer(String scheduleType) {
        JSONObject buffer = new JSONObject();
        buffer.put("after", scheduleType.equals("SERVICE") ? 15 : 0);
        return buffer;
    }

    private JSONArray buildCategory(String scheduleType) {
        JSONArray categoryArray = new JSONArray();
        categoryArray.put(scheduleType.toLowerCase() + "-category-" + accountId);
        return categoryArray;
    }

    public String getCurrency() {
        return serviceDetailsMap.values().stream()
                .findFirst()
                .map(service -> Currency.getInstance(service.optString("currency", "USD")).getSymbol())
                .orElse("$");
    }

    public String getServiceOrClassTitleById(String id) {
        return serviceDetailsMap.getOrDefault(id, classDetailsMap.getOrDefault(id, new JSONObject()))
                .optString("title", "Unknown");
    }

    public int getServiceOrClassDurationById(String id) {
        return serviceDetailsMap.getOrDefault(id, classDetailsMap.getOrDefault(id, new JSONObject()))
                .optInt("duration", 15);
    }

    public int getServiceOrClassBufferById(String id) {
        return serviceDetailsMap.getOrDefault(id, classDetailsMap.getOrDefault(id, new JSONObject()))
                .optJSONObject("buffer", new JSONObject()).optInt("after", 0);
    }
    public double getServiceOrClassCostById(String id) {
        return serviceDetailsMap.getOrDefault(id, classDetailsMap.getOrDefault(id, new JSONObject()))
                .optInt("price", 0);
    }

    public int getClassMaxSeatsById(String classId) {
        return classDetailsMap.getOrDefault(classId, new JSONObject()).optInt("maxSeats", random.nextInt(50) + 1);
    }

    public List<String> getAllServiceIds() {
        return new ArrayList<>(serviceDetailsMap.keySet());
    }

    public List<String> getAllClassIds() {
        return new ArrayList<>(classDetailsMap.keySet());
    }
    /**
     * ✅ **Generates a random slot number between 5 and 35 minutes (in multiples of 5).**
     */
    public int randomSlotNumber() {
        int min = 5;
        int max = 35;
        int range = (max - min) / 5 + 1; // Calculate the range of multiples of 5
        return min + (random.nextInt(range) * 5); // Generate a random multiple of 5
    }

    /**
     * ✅ **Returns a slot size for SERVICE as 0, otherwise generates a random slot size.**
     */
    private int slotSize(String scheduleType) {
        return scheduleType.equals("SERVICE") ? 0 : randomSlotNumber();
    }
}