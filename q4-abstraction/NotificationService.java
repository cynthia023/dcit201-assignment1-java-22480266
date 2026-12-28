// Name: Asante Cynthia | Student ID: 22480266 | Question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> list = new ArrayList<>();

    public void add(Notification n) {
        list.add(n);
    }

    public double sendAll() {
        double total = 0;
        for (Notification n : list) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : list) {
            if (n.isValidRecipient() && n instanceof Schedulable item) {
                System.out.println(item.schedule(dateTime));
            }
        }
    }
}
