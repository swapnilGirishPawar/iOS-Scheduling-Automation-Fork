package API;

import Utils.APIUtils.ApiService;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import static API.MailosaurServiceManager.getKeyFromUrl;
import static Utils.APIUtils.TokenFetcher.*;
import static Utils.CommonUtils.Urlscredential;
import static Utils.SheetsQuickstart.updatePasswordInSheet;

public class AccountManager {
    private static final String billingStatusURL = Urlscredential("billingStatusURL");
    private static final String resetPasswordURL = Urlscredential("resetPasswordURL");

    public static JSONObject activeAccountPlanCheckAPI() throws Throwable {
        ApiService apiService = new ApiService();
        String brandId = Urlscredential("brandId");
        String url = billingStatusURL + accountId + "/brandId/" + brandId;
        Response response = RestAssured
                .given()
                .header("Host", "billing.full.io")
                .header("Origin", "https://go.staging.setmore.com")
                .header("User-Agent", "Setmore/11 CFNetwork/3826.500.131 Darwin/24.5.0")
                .header("Connection", "keep-alive")
                .header("Accept", "*/*")
                .header("Accept-Language", "en-US,en;q=0.9")
                .header("accountpin", accountId)
                .header("Authorization", "Bearer " + accessToken)
                .header("Content-Type", "application/json")
                .header("Cookie", "JSESSIONID=belyIGTm2SlPxYnJNYwh5Q; JSESSIONID=dcWSav8R1rImMgvRSQKrMQ.node0")
                .when()
                .get(url)
                .then()
                .extract()
                .response();
        // Convert response to JSONObject for further usage
        JSONObject jsonResponse = new JSONObject(response.asString());
        return jsonResponse;
    }

    public static boolean isPremiumAccount() {
        try {
            JSONObject jsonResponse = activeAccountPlanCheckAPI();
            JSONObject data = jsonResponse.optJSONObject("data");
            if (data == null || data.isEmpty()) {
                logInfo("Account Type: free (no data)");
                return false;
            }
            String status = data.optString("status", "").toLowerCase();
            if ("active".equals(status)) {
                logInfo("Account Type: premium (status: active)");
                return true;
            } else {
                logInfo("Account Type: free (status: " + status + ")");
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false; // Default to free on error
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public static void resetPassword() throws Throwable {
        String password = generateRandomPassword(9); // this will generate a random password of length 9.
        String key = getKeyFromUrl();
        try {
            URL Newurl = new URL(resetPasswordURL);
            HttpURLConnection conn = (HttpURLConnection) Newurl.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("accept", "*/*");
            conn.setRequestProperty("accept-language", "en-GB,en-US;q=0.9,en;q=0.8");
            conn.setRequestProperty("content-type", "application/json");
            conn.setRequestProperty("dnt", "1");
            conn.setRequestProperty("origin", "https://onboard.setmore.app");
            conn.setRequestProperty("priority", "u=1, i");
            conn.setRequestProperty("referer", String.format("https://onboard.setmore.app/reset-password?id=%s", key));
            conn.setRequestProperty("sec-ch-ua", "\"Chromium\";v=\"137\", \"Not/A)Brand\";v=\"24\"");
            conn.setRequestProperty("sec-ch-ua-mobile", "?1");
            conn.setRequestProperty("sec-ch-ua-platform", "\"Android\"");
            conn.setRequestProperty("sec-fetch-dest", "empty");
            conn.setRequestProperty("sec-fetch-mode", "cors");
            conn.setRequestProperty("sec-fetch-site", "same-origin");
            conn.setRequestProperty("user-agent", "Mozilla/5.0 (Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36");
            conn.setRequestProperty("x-requested-with", "XMLHttpRequest");

            conn.setDoOutput(true);

            String jsonInputString = String.format("{\"key\":\"%s\",\"password\":\"%s\"}", key, password);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }
            int responseCode = conn.getResponseCode();
            logInfo("Response Code: " + responseCode);
            if (responseCode == HttpURLConnection.HTTP_OK) {
                passMessage("Password reset successfully using the reset link");
                updatePasswordInSheet(password, "Login Credentials");
                updatePasswordInPropertiesFile(LocatorPropertiesFile3, password);
            }else {
                failMessage("Failed to reset password, response code: " + responseCode);
            }

        } catch (Exception e) {
            logError("An error occurred while resetting the password = " + e);
        }
    }
}
