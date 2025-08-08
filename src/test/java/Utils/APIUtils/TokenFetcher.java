package Utils.APIUtils;


import Utils.CommonFunctions;
import com.google.gson.Gson;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class TokenFetcher extends CommonFunctions {

    public static String accountId = null;
    public static String accessToken = null;
    public static String userId = null;

    /**
     * Fetches token data and returns it as [access_token, user_id, acct_id].
     */
    public String[] getData() throws Throwable {
        Map<String, String> tokenData = getToken();
        this.accessToken = tokenData.get("access_token");
        this.userId = tokenData.get("user_id");
        this.accountId = tokenData.get("acct_id");
        return new String[]{this.accessToken, this.userId, this.accountId};
    }

    /**
     * Sends a token request and returns the parsed response as a Map.
     */
    private Map<String, String> getToken() throws Throwable {
        String requestBody = buildRequestBody();

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://" + credential("TOKEN_URL")))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to fetch token: HTTP " + response.statusCode() + " - " + response.body());
        }

        return parseResponse(response.body());
    }

    /**
     * Builds the request body for the token request.
     */
    private String buildRequestBody() throws Throwable {
        return "grant_type=password&" +
                "username=" + URLEncoder.encode(credential("username"), StandardCharsets.UTF_8) + "&" +
                "password=" + URLEncoder.encode(credential("password"), StandardCharsets.UTF_8) + "&" +
                "client_id=" + URLEncoder.encode(credential("CLIENT_ID"), StandardCharsets.UTF_8) + "&" +
                "client_secret=" + URLEncoder.encode(credential("CLIENT_SECRET"), StandardCharsets.UTF_8) + "&" +
                "scope=" + URLEncoder.encode(
                "setmore.apis-internal.fullaccess contacts-api.full_access awapis.fullaccess anywherecontacts.read "
                        + "fullhistory.read fullhistory.client.read anywherecontacts.write scheduling.events.read "
                        + "scheduling.events.manage scheduling.assets.read scheduling.assets.manage", StandardCharsets.UTF_8);
    }

    private String buildUrls() throws Throwable {
        String one = Urlscredential("setmoreApiInternal");
        String two = Urlscredential("fullHistory");
        String three = Urlscredential("schedulingEvents");
        return one+two+three;
    }

    /**
     * Parses the JSON response string into a Map.
     */
    private Map<String, String> parseResponse(String response) {
        Gson gson = new Gson();
        return gson.fromJson(response, Map.class);
    }

}