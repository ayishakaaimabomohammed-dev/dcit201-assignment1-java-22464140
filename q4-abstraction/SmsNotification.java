// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 4: Abstraction (Student Notification Service)

public class SmsNotification extends Notification implements Schedulable {

    // Cost for every 160 characters (or part of 160)
    private static final double COST_PER_SEGMENT = 0.05;
    private static final int SEGMENT_LENGTH = 160;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    // Valid: exactly 10 digits and starts with 0
    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        if (phone == null) {
            return false;
        }
        if (phone.length() != 10) {
            return false;
        }
        if (phone.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // 1 to 160 characters = 1 segment, 161 to 320 = 2 segments, and so on
    @Override
    public double getCost() {
        int length = getMessage().length();
        int segments = length / SEGMENT_LENGTH;
        if (length % SEGMENT_LENGTH != 0) {
            segments++;   // a part of 160 still counts as a whole segment
        }
        return segments * COST_PER_SEGMENT;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}