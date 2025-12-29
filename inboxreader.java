import javax.mail.*;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class inboxreader {

    private final String EMAIL = "rajdeepsinghvirdi12@gmail.com";
    private final String APP_PASSWORD = "atnj nvau pkjn qzln";

    public void checkInbox() {
        try {
            Properties props = new Properties();
            props.put("mail.store.protocol", "pop3s");
            props.put("mail.pop3s.host", "pop.gmail.com");
            props.put("mail.pop3s.port", "995");
            props.put("mail.pop3s.ssl.enable", "true");

            Session session = Session.getInstance(props);
            Store store = session.getStore("pop3s");
            store.connect("pop.gmail.com", EMAIL, APP_PASSWORD);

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
}
