// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 4: Abstraction (Student Notification Service)

// This class does NOT implement Schedulable, so push notifications cannot be scheduled.
public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    // Valid: the device token starts with tok_ and is at least 12 characters long
    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        if (token == null) {
            return false;
        }
        if (!token.startsWith("tok_")) {
            return false;
        }
        if (token.length() < 12) {
            return false;
        }
        return true;
    }

    // Push is free
    @Override
    public double getCost() {
        return 0.0;
    }
}