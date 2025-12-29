import javax.mail.*;
import javax.mail.internet.*;
import java.util.*;
import java.util.Properties;

public class EmailService {

    public Queue<email> inbox = new LinkedList<>();
    public Queue<email> sent = new LinkedList<>();
    public PriorityQueue<email> sortedInbox = new PriorityQueue<>();

    // CHANGE THESE
    private final String FROM_EMAIL = "rajdeepsinghvirdi12@gmail.com";
    private final String APP_PASSWORD = "atnj nvau pkjn qzln";

    // REAL SMTP
    public void sendSMTP(email email) {
        try {
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

            Session session = Session.getInstance(props,
                    new Authenticator() {
                        protected PasswordAuthentication
                        getPasswordAuthentication() {
                            return new PasswordAuthentication(
                                    FROM_EMAIL, APP_PASSWORD);
                        }
                    });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(email.to));
            message.setSubject(email.subject);
            message.setText(email.body);

            Transport.send(message);
            sent.add(email);

            System.out.println("✔ Email sent successfully to " + email.to);

        } catch (Exception e) {
            System.out.println("Email sending failed");
            System.out.println(e.getMessage());
        }
    }


    // CHANGE THESE
    private final String TO_EMAIL = "rajdeepsinghvirdi12@gmail.com";
    private final String APPP_PASSWORD = "qlyy yzrz axxy ulll";

    // POP3 (Inbox management)
    public void receivePOP3() {
        try {
            Properties props = new Properties();
            props.put("mail.store.protocol", "pop3s");
            props.put("mail.pop3s.host", "pop.gmail.com");
            props.put("mail.pop3s.port", "995");
            props.put("mail.pop3s.ssl.enable", "true");

            Session session = Session.getInstance(props);
            Store store = session.getStore("pop3s");
            store.connect("pop.gmail.com", FROM_EMAIL, APP_PASSWORD);

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            Message[] messages = inbox.getMessages();

            System.out.println("\n📥 INBOX (" + messages.length + " emails)\n");

            for (int i = messages.length - 1; i >= Math.max(0, messages.length - 5); i--) {
                Message msg = messages[i];
                System.out.println("--------------------------------");
                System.out.println("From    : " + msg.getFrom()[0]);
                System.out.println("Subject : " + msg.getSubject());
                System.out.println("Date    : " + msg.getSentDate());
            }

            inbox.close(false);
            store.close();

        } catch (Exception e) {
            System.out.println("Inbox error: " + e.getMessage());
        }
    }
    public void sortInboxByDate() {

        sortedInbox = new PriorityQueue<>(
                new Comparator<email>() {
                    @Override
                    public int compare(email a, email b) {
                        return b.time.compareTo(a.time); // Newest first
                    }
                }
        );

        sortedInbox.addAll(inbox);
    }
}