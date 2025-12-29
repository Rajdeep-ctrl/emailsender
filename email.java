import java.time.LocalDateTime;

public class email implements Comparable<email> {
    public String from;
    public String to;
    public String subject;
    public String body;
    public LocalDateTime time;

    public email(String to, String subject, String body) {
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.body = body;
        this.time = LocalDateTime.now();
    }

    @Override
    public int compareTo(email e) {
        return this.time.compareTo(e.time);
    }
}
