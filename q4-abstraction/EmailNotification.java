// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 4: Abstraction (Student Notification Service)

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    // Valid: has an @ and there is a . somewhere after the @
    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        if (address == null) {
            return false;
        }
        int atPosition = address.indexOf('@');
        if (atPosition == -1) {
            return false;                       // no @ at all
        }
        int dotPosition = address.indexOf('.', atPosition + 1);
        if (dotPosition == -1) {
            return false;                       // no . after the @
        }
        return true;
    }

    // Email is free
    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}