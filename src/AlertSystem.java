import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;
import io.github.cdimascio.dotenv.Dotenv;
public class AlertSystem {
    public static void sendEmailAlert(String toAddress,
                                       String subject,
                                       String body) {

        System.out.println("\n--- Sending Email Alert ---");
Dotenv dotenv = Dotenv.load();
        String host = dotenv.get("host");
        String port = dotenv.get("port");
        String username = "srini1057a@gmail.com";
        String password = dotenv.get("password");

        Properties props = new Properties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);

        Session session = Session.getInstance(
                props,
                new jakarta.mail.Authenticator() {

                    @Override
                    protected PasswordAuthentication
                    getPasswordAuthentication() {

                        return new PasswordAuthentication(
                                username,
                                password);
                    }
                });

        try {

            MimeMessage message =
                    new MimeMessage(session);

            message.setFrom(
                    new InternetAddress(username));

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toAddress));

            message.setSubject(subject);

            message.setText(body);

            Transport.send(message);

            System.out.println("✅ Email sent successfully!");

        } catch (MessagingException e) {

            System.err.println(
                    "❌ Failed to send email.");

            e.printStackTrace();
        }
    }
}
