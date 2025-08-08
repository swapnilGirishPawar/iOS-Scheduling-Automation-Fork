package API;

import com.mailosaur.MailosaurClient;
import com.mailosaur.MailosaurException;
import com.mailosaur.models.*;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class MailosaurServiceManager {
    public static MailosaurServiceManager instance; // ✅ Singleton instance
    public static final String APIKEY = System.getenv("MAILOSAUR_APIKEY");
    public static final String SERVERID = "ky6sitcm"; // setmore mobile mailosaur server id
    static MailosaurClient mailosaur = new MailosaurClient(APIKEY);

    // ✅ Singleton Instance Getter (Ensures only one instance)
    public static synchronized MailosaurServiceManager getInstance() throws Throwable {
        if (instance == null) {
            instance = new MailosaurServiceManager();
        }
        return instance;
    }

    public static Message fetchLastMail(String serverId, String emailId) throws MailosaurException, IOException {
        MessageSearchParams params = new MessageSearchParams();
        params.withServer(serverId);
        SearchCriteria searchCriteria = new SearchCriteria();
        searchCriteria.withSentTo(emailId);
        Message message = mailosaur.messages().get(params, searchCriteria);
        return message;
    }

    public static String fetchLastAuthenticationEmail(String serverId, String emailId) throws MailosaurException, IOException {
        MessageListParams params = new MessageListParams();
        params.withServer(serverId);
        MessageListResult result = mailosaur.messages().list(params);
        // Get the most recent message (the first one in the list)
        int count = getCountOfMessages(serverId);
        for (int i = 0; i < count; i++) {
            MessageSummary latestMessage = result.items().get(i);
            if (latestMessage.subject().toLowerCase().contains("authentication")) {
                Message message = mailosaur.messages().getById(latestMessage.id());
                return fetchAuthenticationCodeFromMail(message);
            }
        }
        return null;
    }

    public static int getCountOfMessages(String serverId) throws MailosaurException, IOException {
        MessageListParams params = new MessageListParams();
        params.withServer(serverId);
        MessageListResult result = mailosaur.messages().list(params);
        return result.items().size();
    }

    public static String fetchAuthenticationCodeFromMail(Message message) {
        String regex = "\\b\\d{6}\\b";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(message.text().body().toString());
        if (matcher.find()) {
            return matcher.group();
        } else {
            return null;
        }
    }

    public String getLinkFromMail() throws MailosaurException, IOException {
        MessageListParams params = new MessageListParams();
        params.withServer(SERVERID);
        MessageListResult result = mailosaur.messages().list(params);
        for (int i = 0; i < result.items().size(); i++) {
            MessageSummary latestMessage = result.items().get(i);
            if (latestMessage.subject().toLowerCase().contains("reset your password")) {
                Message message = mailosaur.messages().getById(latestMessage.id());
                if (message.html() != null && message.html().links() != null && !message.html().links().isEmpty()) {
                    String link = message.html().links().get(0).href();
                    return link;
                }
                return null;
            }
        }
        return null;
    }

    /**
     * Opens a link in background and follows redirects to get the final URL
     *
     * @param originalLink The initial link from email
     * @return The final URL after all redirects
     * @throws IOException If there's an error opening the connection
     */
    public String openLinkAndGetFinalUrl(String originalLink) throws IOException {
        if (originalLink == null || originalLink.trim().isEmpty()) {
            return null;
        }

        HttpURLConnection connection = null;
        try {
            URL url = URI.create(originalLink).toURL();
            connection = (HttpURLConnection) url.openConnection();

            // Set user agent to mimic a browser
            connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36");

            // Don't follow redirects automatically, we'll handle them manually
            connection.setInstanceFollowRedirects(false);

            // Set timeout
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);

            // Make the request
            int responseCode = connection.getResponseCode();

            // Follow redirects manually to capture the final URL
            while (responseCode == HttpURLConnection.HTTP_MOVED_TEMP ||
                    responseCode == HttpURLConnection.HTTP_MOVED_PERM ||
                    responseCode == HttpURLConnection.HTTP_SEE_OTHER) {

                String location = connection.getHeaderField("Location");
                if (location == null) {
                    break;
                }

                // Close previous connection
                connection.disconnect();

                // Create new connection for the redirect URL
                url = URI.create(location).toURL();
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36");
                connection.setInstanceFollowRedirects(false);
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(10000);

                responseCode = connection.getResponseCode();
            }

            // Return the final URL
            return connection.getURL().toString();

        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    /**
     * Convenience method that gets the link from mail and opens it to get the final URL
     *
     * @return The final URL after opening the email link
     * @throws MailosaurException If there's an error with Mailosaur
     * @throws IOException        If there's an error opening the connection
     */
    public String getLinkFromMailAndOpen() throws MailosaurException, IOException {
        String originalLink = getLinkFromMail();
        if (originalLink != null) {
            return openLinkAndGetFinalUrl(originalLink);
        }
        return null;
    }

    public static String extractKeyFromUrl(String url) {
        return url.substring(url.indexOf("id=") + 3);
    }

    public static String getKeyFromUrl() throws MailosaurException, IOException {
        MailosaurServiceManager instance = new MailosaurServiceManager();
        String originalLink = instance.getLinkFromMail();
        String finalUrl = instance.openLinkAndGetFinalUrl(originalLink);
        String finalUrl2 = instance.getLinkFromMailAndOpen();
        return extractKeyFromUrl(finalUrl2);
    }
}