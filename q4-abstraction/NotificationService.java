// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 4: Abstraction (Student Notification Service)

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    // The list holds Notification objects. Each one can really be an
    // SmsNotification, EmailNotification or PushNotification.
    private List<Notification> notifications = new ArrayList<>();

    // Adds a notification to the list
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Sends every notification, prints each result, and returns the total cost.
    // Only valid notifications are added to the total.
    public double sendAll() {
        double totalCost = 0;
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                totalCost = totalCost + n.getCost();
            }
        }
        return totalCost;
    }

    // Schedules only the notifications that are valid AND Schedulable.
    // Push notifications are skipped because they are not Schedulable.
    public void scheduleAll(String dateTime) {
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}