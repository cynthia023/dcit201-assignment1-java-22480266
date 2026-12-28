// Name: Asante Cynthia | Student ID: 22480266 | Question 4
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (isValidRecipient() == false) {
            return "NOT SENT (" + getChannel() + "): invalid recipient " + recipient;
        }
        String text = message.length() <= 30 ? message : message.substring(0, 30) + "...";
        return "SENT (" + getChannel() + ") to " + recipient + ": " + text
                + " [GHS " + String.format("%.2f", getCost()) + "]";
    }
}
