// Name: Asante Cynthia | Student ID: 22480266 | Question 4
public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Push"; }

    @Override
    public boolean isValidRecipient() {
        String t = getRecipient();
        if (t == null) {
            return false;
        }
        return t.startsWith("tok_") && t.length() >= 12;
    }

    @Override
    public double getCost() { return 0; }
}
