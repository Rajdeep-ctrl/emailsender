import java.util.Timer;
import java.util.TimerTask;

public class schedular {

    public static void scheduleEmail(EmailService service, email email, int delaySeconds) {
        Timer timer = new Timer();

        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                try {
                    service.sendSMTP(email);
                    System.out.println("Email sent successfully!");
                } catch (Exception e) {
                    System.out.println("Failed to send email: " + e.getMessage());
                } finally {
                    timer.cancel(); // Stop the timer after sending
                }
            }
        }, delaySeconds * 1000L); // convert to milliseconds
    }
}
