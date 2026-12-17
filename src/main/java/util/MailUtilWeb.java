package util;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import jakarta.mail.MessagingException;

public class MailUtilWeb {

    private static final String SCRIPT_URL = "https://script.google.com/macros/s/AKfycby1upVCh8-h1TRblPn9Bqftw2QJtvqX2PmTW55R-Mf49xDJmFKkV1_uVLJgz_dxZLI2rg/exec";
    private static final String SECRET = "haidat2207_1676";

    public static void sendMail(String to, String from,
                                String subject, String body, boolean bodyIsHTML)
            throws MessagingException {
        try {
            String json = "{"
                    + "\"secret\":\"" + escape(SECRET) + "\","
                    + "\"to\":\"" + escape(to) + "\","
                    + "\"subject\":\"" + escape(subject) + "\","
                    + "\"body\":\"" + escape(body) + "\""
                    + "}";

            HttpURLConnection conn = (HttpURLConnection) new URL(SCRIPT_URL).openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes(StandardCharsets.UTF_8));
            }

            int code = conn.getResponseCode();
            if (code >= 400) {
                throw new MessagingException("Apps Script returned HTTP " + code);
            }
        } catch (IOException e) {
            throw new MessagingException("Unable to call Apps Script: " + e.getMessage());
        }
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }
}