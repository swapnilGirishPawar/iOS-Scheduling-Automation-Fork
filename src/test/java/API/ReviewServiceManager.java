package API;

import Utils.APIUtils.ApiService;
import Utils.APIUtils.TokenFetcher;
import Utils.CommonFunctions;
import com.aventstack.extentreports.Status;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class ReviewServiceManager extends CommonFunctions {

    private ApiService apiService;
    private String accountId;
    private static final String REVIEW_COMMON_ID = "bc20a72f-ce16-422e-b4b1-fe14ed847e37";

    /**
     * Constructor that initializes APIHandler and retrieves account ID from TokenFetcher.
     */
    public ReviewServiceManager() throws Throwable {
        this.apiService = new ApiService();

        // Fetch account ID from TokenFetcher
        TokenFetcher tokenFetcher = new TokenFetcher();
        this.accountId = tokenFetcher.getData()[2];
    }

    /**
     * Activates the review feature for the account.
     * @return true if the review activation is successful; otherwise, false.
     */
    public boolean activateReview() {
        return setReviewActivationStatus(true);
    }

    /**
     * Deactivates the review feature for the account.
     * @return true if the review deactivation is successful; otherwise, false.
     */
    public boolean deactivateReview() {
        return setReviewActivationStatus(false);
    }

    /**
     * Sets the review activation status for the account.
     * @param status The desired activation status (true for activate, false for deactivate).
     * @return true if the operation is successful; otherwise, false.
     */
    private boolean setReviewActivationStatus(boolean status) {
        try {
            // Determine the URL based on the activation status
            String urlString = "https://" + Urlscredential("setReviewActivationStatusUrl") + (status ? "activateSetmoreReviews/" : "deactivateSetmoreReviews/")
                    + accountId + "/" + REVIEW_COMMON_ID;
            // Prepare headers
            Map<String, String> headers = new HashMap<>();
            headers.put("Authorization", "Bearer " + apiService.getAccessToken());
            headers.put("Content-Type", "application/json");

            // Prepare the request body
            JSONObject requestBody = new JSONObject();
            requestBody.put("activationStatus", status);
            requestBody.put("userId", credential("username"));
            requestBody.put("updatedTime", getCurrentTimestamp());
            String method = status ? "POST" : "PUT";
            // Make the PUT request using APIHandler
            String response = apiService.makeAPIRequest(method, urlString, requestBody.toString());

            // Parse the JSON response
            JSONObject jsonResponse = new JSONObject(response);
            // Check if the activation/deactivation was successful
            String expectedMessage = status ? "Setmore Reviews Activated" : "Setmore Reviews Disconnected";
            if (jsonResponse.getString("message").equalsIgnoreCase(expectedMessage)) {
                passMessage(expectedMessage);
                return true;
            } else {
                node.log(Status.FAIL,"Failed to change Setmore Reviews status: " + jsonResponse.optString("message", "Unknown error"));
                return false;
            }
        } catch (Throwable e) {
            node.log(Status.FAIL,"Error changing Setmore Reviews status: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Triggers a review with random data and returns the author, rating, and reviewText values.
     * @return String[] containing author, rating, and reviewText values used in the review creation.
     */
    public String[] triggerReview() throws Throwable {
        String url = "https://" + Urlscredential("triggerReviewUrl");

        // Generate random data for the review
        String author = randomFullName();
        String email = randomEmail();
        String rating = String.valueOf(randomRating());
        String reviewText = randomDescription();
        String companyId = accountId;

        // Prepare the request body
        JSONObject requestBody = new JSONObject();
        requestBody.put("operationName", "CreateReview");
        requestBody.put("variables", new JSONObject()
                .put("author", author)
                .put("email", email)
                .put("rating", rating)
                .put("review", reviewText)
                .put("companyId", companyId)
        );
        requestBody.put("query", "mutation CreateReview($author: String!, $companyId: ID!, $email: String!, $rating: String!, $review: String!) {"
                + " createReview(data: {author: $author, companyId: $companyId, email: $email, rating: $rating, review: $review}) {"
                + " response __typename }}");

        // Make the API request and validate response
        String response = apiService.makeAPIRequest("POST", url, requestBody.toString());
        JSONObject jsonResponse = new JSONObject(response);
        if (jsonResponse.has("data") && jsonResponse.getJSONObject("data").has("createReview")) {
            passMessage("Review triggered successfully.");
        } else {
            node.log(Status.FAIL,"Failed to trigger review.");
        }

        return new String[]{author, rating, reviewText};
    }

    /**
     * Checks the status of a review by matching author name and review text in the response.
     *
     * @param authorName The name of the author to match.
     * @param reviewText The review text to match.
     * @return The status of the review if found, otherwise null.
     */
    public String reviewStatus(String authorName, String reviewText) throws Throwable {
        String url = "https://reviews.setmore.com/v1/admin/accounts/"+ accountId + "/reviews?sort=updatedDate&order=desc&page=1";
        // Fetch the list of reviews
        String response = apiService.makeAPIRequest("GET", url, null);
        JSONArray reviewsArray = new JSONArray(response);

        // Iterate through each review to find a matching author name and review text
        for (int i = 0; i < reviewsArray.length(); i++) {
            JSONObject reviewObject = reviewsArray.getJSONObject(i);
            String name = reviewObject.getJSONObject("reviewer").getString("name");
            String description = reviewObject.getString("description");

            if (name.equals(authorName) && description.equals(reviewText)) {
                // Return the status if a match is found
                return reviewObject.getString("status");
            }
        }
        return null;
    }
}