// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 4: Abstraction (Student Notification Service)

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods have no body here.
    // Every subclass MUST write its own version of each one.
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: no subclass can change how send() works.
    // It uses the abstract methods, so it works for every channel.
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "]: invalid recipient (" + recipient + ")";
        }

        // Show only the first 30 characters of the message
        String preview;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        } else {
            preview = message;
        }

        return "SENT [" + getChannel() + "] To: " + recipient
                + " | Message: " + preview
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}