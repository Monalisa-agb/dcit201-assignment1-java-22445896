// Name: Monalisa Akosua Mankosah Asamoah
// Student ID: 22445896
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lecture moved to 2pm."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 6pm today."));
        service.add(new SmsNotification("12345", "This should fail."));
        // "A".repeat(200) makes a message of 200 characters
        service.add(new SmsNotification("0209876543", "A".repeat(200)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
