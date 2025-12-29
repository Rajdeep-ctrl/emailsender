import java.util.*;

public class main {

    static Scanner sc = new Scanner(System.in);
    static Stack<email> drafts = new Stack<>();

    static EmailService service = new EmailService();
    static contactmanager contacts = new contactmanager();
    static statistics stats = new statistics();
    static inboxreader inboxreader = new inboxreader();

    static email current = null;

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n========= BASIC EMAIL SYSTEM =========");
            System.out.println("1. Compose Email");
            System.out.println("2. Send Email");
            System.out.println("3. Save Draft");
            System.out.println("4. Undo Draft");
            System.out.println("5. Sent Email History");
            System.out.println("6. Inbox Check (POP3)");
            System.out.println("7. Sorted Inbox");
            System.out.println("8. Contact Search");
            System.out.println("9. Scheduled Email");
            System.out.println("10. Email Statistics");
            System.out.println("11. User Guide");
            System.out.println("12. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    compose();
                    break;
                case 2:
                    send();
                    break;
                case 3:
                    saveDraft();
                    break;
                case 4:
                    undoDraft();
                    break;
                case 5:
                    history();
                    break;
                case 6:
                    inbox();
                    break;
                case 7:
                    sortedInbox();
                    break;
                case 8:
                    search();
                    break;
                case 9:
                    schedule();
                    break;
                case 10:
                    stats.show();
                    break;
                case 11:
                    guide();
                    break;
                case 12:
                    exit();
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        }

    }

    static void compose() {
        System.out.print("To: ");
        String to = sc.nextLine();
        if (!utils.isValidEmail(to)) {
            System.out.println("Invalid email");
            return;
        }
        System.out.print("Subject: ");
        String sub = sc.nextLine();
        System.out.print("Message: ");
        String body = sc.nextLine();
        current = new email(to, sub, body);
        System.out.println("Email composed successfully");
    }

    static void send() {
        if (current == null) return;
        service.sendSMTP(current);
        stats.sent++;
        current = null;
    }

    static void saveDraft() {
        if (current == null) return;
        drafts.push(current);
        stats.drafts++;
        System.out.println("Draft saved");
    }

    static void undoDraft() {
        if (drafts.isEmpty()) {
            System.out.println("No drafts available");
            return;
        }
        drafts.pop();
        stats.drafts--;
        System.out.println("Draft undone");
    }

    static void history() {
        System.out.println("\n--- Sent Email History ---");
        for (email e : service.sent)
            System.out.println(e.to + " | " + e.subject + " | " + e.time);
    }

    static void inbox() {
        service.receivePOP3();
        stats.received += service.inbox.size();
    }

    static void sortedInbox() {
        service.sortInboxByDate();

        if (service.sortedInbox == null || service.sortedInbox.isEmpty()) {
            System.out.println("Inbox is empty");
            return;
        }

        System.out.println("\n--- SORTED INBOX (Newest First) ---");
        for (email e : service.sortedInbox) {
            System.out.println(
                    e.time + " | " + e.from + " | " + e.subject
            );
        }
    }

    static void search() {
        System.out.print("Enter email: ");
        contacts.searchContact(sc.nextLine());
    }

    static void schedule() {
        if (current == null) return;
        System.out.print("Send after (seconds): ");
        int sec = sc.nextInt();
        schedular.scheduleEmail(service, current, sec);
        current = null;
    }

    static void guide() {
        System.out.println("\nUSER GUIDE:");
        System.out.println("SMTP → Send emails");
        System.out.println("POP3 → Receive emails");
        System.out.println("Stack → Draft system");
        System.out.println("Queue → Inbox & Sent");
        System.out.println("PriorityQueue → Sorting");
    }

    static void exit() {
        System.out.println("Thank you for using Basic Email System");
        System.exit(0);
    }
}
