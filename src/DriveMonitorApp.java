import java.io.IOException;

public class DriveMonitorApp {

    private static void triggerAlert(String drivePath,
                                     long actualSize,
                                     long threshold,
                                     String userEmail,
                                     String userPhone) {

        String subject =
                "Drive Size Alert";

        String body =
                "Drive exceeded threshold.\n\n" +
                "Drive: " + drivePath + "\n" +
                "Current Size: " + actualSize + " bytes\n" +
                "Threshold: " + threshold + " bytes";

        System.out.println(
                "\n🚨 ALERT TRIGGERED 🚨");

        if (userEmail != null &&
            !userEmail.isEmpty()) {

            AlertSystem.sendEmailAlert(
                    userEmail,
                    subject,
                    body);
        }

        if (userPhone != null &&
            !userPhone.isEmpty()) {
            SmsAlert smsAlert = new SmsAlert();
            smsAlert.sendSmsAlert(
                    userPhone,
                    body);
        }
    }
    public static void main(String[] args) {

         String TARGET_DRIVE = "D:\\";
        
        final long THRESHOLD =
                500_000_000L;

        final String USER_EMAIL =
                "srini.izumi@gmail.com";

        final String USER_PHONE =
                "+919342433853";

        Configuration config;

        try {

            config = new Configuration(
                    TARGET_DRIVE,
                    THRESHOLD);

            System.out.println(
                    "✅ Configuration Loaded");

            System.out.println(
                    "Target Drive: " +
                    config.getTargetDrivePath());

            System.out.println(
                    "Threshold: " +
                    config.getThresholdBytes());

        } catch (IllegalArgumentException e) {

            System.err.println(
                    "Configuration Error: " +
                    e.getMessage());

            return;
        }

        System.out.println(
                "\n⏳ Calculating drive size...");
        long size =0;
        try {
             size = DriveSizeFinder.calculateTotalSize(TARGET_DRIVE);
            System.out.printf("Successfully calculated the size for: %s\n", TARGET_DRIVE);
            System.out.printf("Total file size found: %,d bytes\n", size);

        } catch (IOException e) {
            System.err.println("\nFATAL ERROR in Module 1:");
            System.err.println("Failed to calculate drive size. Check path and permissions.");
            e.printStackTrace();
        }
        
        if (size >
                config.getThresholdBytes()) {

            System.out.println(
                    "\nThreshold exceeded!");

            triggerAlert(
                    TARGET_DRIVE,
                    size,
                    config.getThresholdBytes(),
                    USER_EMAIL,
                    USER_PHONE);

        } else {

            System.out.println(
                    "\n✅ Drive size is within limits.");
        }
    }
}