// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 4: Abstraction (Student Notification Service)

public class NotificationTest {

    public static void main(String[] args) {

        // A message longer than 160 characters (it costs 2 SMS segments)
        String longMessage = "Dear students, the Faculty of Science will hold a compulsory orientation "
                + "meeting on Monday at 9am in the main auditorium. Please arrive early with your "
                + "student ID card and bring a pen and notebook for the session.";

        NotificationService service = new NotificationService();

        // One of each type
        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Fees deadline is Friday."));
        service.add(new PushNotification("tok_abcdefgh", "New timetable is out."));

        // An SMS longer than 160 characters
        service.add(new SmsNotification("0271234567", longMessage));

        // Notifications with an invalid recipient
        service.add(new SmsNotification("12345", "This phone number is too short."));
        service.add(new PushNotification("tok_123", "This device token is too short."));

        // Send everything and print the total cost
        System.out.println("--- Sending all notifications ---");
        double totalCost = service.sendAll();
        System.out.println();
        System.out.println("Total cost of valid notifications: GHS " + String.format("%.2f", totalCost));

        // Schedule everything that can be scheduled
        System.out.println();
        System.out.println("--- Scheduling for 2026-12-25 08:00 ---");
        service.scheduleAll("2026-12-25 08:00");
    }
}