// Name: Asante Cynthia | Student ID: 22480266 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        String longMessage = "Please note that the library will close early on Friday for stocktaking. "
                + "All borrowed books must be returned before noon, and any student with an overdue "
                + "book should settle the fine at the counter before the end of the week.";
        System.out.println("Characters in the long SMS: " + longMessage.length());

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0244000111", "Library closes at 12 on Friday."));
        service.add(new SmsNotification("0501234567", longMessage));
        service.add(new SmsNotification("1244000111", "Starts with 1, so invalid."));
        service.add(new EmailNotification("library@ug.edu.gh", "Return your books before Friday noon."));
        service.add(new EmailNotification("library@ugedugh", "No dot after the at sign."));
        service.add(new PushNotification("tok_Qw3rTy7uIo90", "Library closes early on Friday."));
        service.add(new PushNotification("device_99", "This is not a token."));

        System.out.println("\nSENDING");
        double cost = service.sendAll();
        System.out.println("Total cost of valid notifications: GHS " + String.format("%.2f", cost));

        System.out.println("\nSCHEDULING");
        service.scheduleAll("2026-12-30 06:15");
    }
}
