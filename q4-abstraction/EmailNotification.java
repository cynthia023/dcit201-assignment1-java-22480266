// Name: Asante Cynthia | Student ID: 22480266 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Email"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int at = r.indexOf('@');
        if (at <= 0) {
            return false;
        }
        return r.indexOf('.', at) > at;
    }

    @Override
    public double getCost() { return 0; }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " queued for " + dateTime;
    }
}
