// Name: Asante Cynthia | Student ID: 22480266 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "SMS"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null || r.length() != 10 || r.charAt(0) != '0') {
            return false;
        }
        for (int i = 1; i < r.length(); i++) {
            if (!Character.isDigit(r.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int chars = getMessage().length();
        int blocks = (int) Math.ceil(chars / 160.0);
        return blocks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " queued for " + dateTime;
    }
}
