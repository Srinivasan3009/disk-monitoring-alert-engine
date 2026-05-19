import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import io.github.cdimascio.dotenv.Dotenv;
public class SmsAlert {
Dotenv dotenv = Dotenv.load();
    String ACCOUNT_SID =
            dotenv.get("ACCOUNT_SID");

    String AUTH_TOKEN =
            dotenv.get("AUTH_TOKEN");

    String TWILIO_PHONE =
            dotenv.get("TWILIO_PHONE");

    public void sendSmsAlert(
            String toPhone,
            String message) {

        System.out.println(
                "\n--- Sending SMS ---");

        try {

            String url =
                    "https://api.twilio.com/2010-04-01/Accounts/"
                    + ACCOUNT_SID
                    + "/Messages.json";

            String auth =
                    ACCOUNT_SID + ":" + AUTH_TOKEN;

            String encodedAuth =
                    Base64.getEncoder()
                          .encodeToString(
                                  auth.getBytes());

            String form =
                    "To=" +
                    URLEncoder.encode(
                            toPhone,
                            StandardCharsets.UTF_8)

                    + "&From=" +

                    URLEncoder.encode(
                            TWILIO_PHONE,
                            StandardCharsets.UTF_8)

                    + "&Body=" +

                    URLEncoder.encode(
                            message,
                            StandardCharsets.UTF_8);

            HttpRequest request =
                    HttpRequest.newBuilder()

                    .uri(URI.create(url))

                    .header(
                            "Authorization",
                            "Basic " + encodedAuth)

                    .header(
                            "Content-Type",
                            "application/x-www-form-urlencoded")

                    .POST(
                            HttpRequest.BodyPublishers
                                    .ofString(form))

                    .build();



            HttpClient client =
                    HttpClient.newHttpClient();



            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers
                                    .ofString());


            if (response.statusCode() == 201) {

                System.out.println(
                        "✅ SMS sent successfully!");

            } else {

                System.out.println(
                        "❌ SMS failed");

                System.out.println(
                        "Status Code: "
                        + response.statusCode());

                System.out.println(
                        response.body());
            }

        } catch (IOException |
                 InterruptedException e) {

            e.printStackTrace();
        }
    }

}