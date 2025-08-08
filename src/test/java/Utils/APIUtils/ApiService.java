package Utils.APIUtils;

import Utils.CommonFunctions;
import Utils.CommonUtils;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class ApiService extends CommonFunctions {
    private static final int HTTP_OK = 200;
    private static final int HTTP_UNAUTHORIZED = 401;
    private static final int HTTP_SERVICE_UNAVAILABLE = 503;
    private static final int HTTP_GATEWAY_TIMEOUT = 504;

    private static final int MAX_RETRIES = 3;
    private static final int INITIAL_BACKOFF_TIME = 1000; // 1 second

    private String accessToken;

    public ApiService() throws Throwable {
        refreshToken(); // Initialize the access token
    }

    public String getAccessToken() {
        return accessToken;
    }

    /**
     * Makes an API request with optional token refresh and retry logic.
     */
    public String makeAPIRequest(String requestMethod, String urlString, String requestBody) throws Throwable {
        int retryCount = 0;
        int backoffTime = INITIAL_BACKOFF_TIME;

        while (retryCount < MAX_RETRIES) {
            try {
                HttpURLConnection connection = createConnection(requestMethod, urlString, requestBody);
                int responseCode = connection.getResponseCode();

                if (responseCode == HTTP_OK) {
                    return readResponse(connection);
                } else if (responseCode == HTTP_UNAUTHORIZED) {
                    logInfo("Token expired. Refreshing token...");
                    refreshToken();
                    retryCount++;
                } else if (responseCode == HTTP_SERVICE_UNAVAILABLE || responseCode == HTTP_GATEWAY_TIMEOUT) {
                    logInfo("Transient error: ResponseCode=" + responseCode +
                            ". Retrying after " + backoffTime + "ms...");
                    Thread.sleep(backoffTime);
                    backoffTime *= 2;
                    retryCount++;
                } else {
                    logApiError(requestMethod, urlString, responseCode, connection);
                    throw new RuntimeException("API request failed with response code: " + responseCode);
                }
            } catch (Exception e) {
                System.err.println("Exception during API request: " + e.getMessage());
                throw e;
            }
        }

        throw new RuntimeException("Max retries exceeded for API request");
    }

    /**
     * Refreshes the access token using TokenFetcher.
     */
    public void refreshToken() throws Throwable {
        TokenFetcher tokenFetcher = new TokenFetcher();
        String token = tokenFetcher.getData()[0];
        String maskedToken = token.length() > 8
                ? token.substring(0, 4) + "..." + token.substring(token.length() - 4)
                : "****"; // fallback if token is too short
        logInfo("Fetching new access token... Masked: " + maskedToken);
        this.accessToken = tokenFetcher.getData()[0];
    }

    /**
     * Creates an HTTP connection for the API request.
     */
    private HttpURLConnection createConnection(String method, String urlString, String body) throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(urlString).openConnection();
        connection.setRequestMethod(method);
        connection.setRequestProperty("Authorization", "Bearer " + accessToken);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setDoOutput(true);

        if (body != null && !body.isEmpty()) {
            byte[] input = body.getBytes("utf-8");
            connection.setRequestProperty("Content-Length", String.valueOf(input.length)); // Set Content-Length
            try (OutputStream os = connection.getOutputStream()) {
                os.write(input, 0, input.length);
            }
        }

        return connection;
    }

    /**
     * Reads the response from the API.
     */
    private String readResponse(HttpURLConnection connection) throws IOException {
        try (Scanner scanner = new Scanner(connection.getInputStream()).useDelimiter("\\A")) {
            return scanner.hasNext() ? scanner.next() : "";
        }
    }

    /**
     * Logs API errors for non-retryable responses.
     */
    private void logApiError(String method, String url, int responseCode, HttpURLConnection connection) throws IOException {
        System.err.println("API request failed:");
        System.err.println("Method: " + method);
        System.err.println("URL: " + url);
        System.err.println("Response Code: " + responseCode);
        System.err.println("Response Body: " + readResponse(connection));
    }
}
