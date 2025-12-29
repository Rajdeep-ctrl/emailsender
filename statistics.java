public class statistics {
    public int sent = 0;
    public int received = 0;
    public int drafts = 0;

    public void show() {
        System.out.println("\n--- Email Statistics Dashboard ---");
        System.out.println("Sent Emails     : " + sent);
        System.out.println("Received Emails : " + received);
        System.out.println("Draft Emails    : " + drafts);
    }
}
