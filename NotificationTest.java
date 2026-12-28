// Name: Gyimah Jesse Kofi
// Student ID: 22481485
// Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0209876543", "Reminder: ".repeat(20)));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your assignment one has been posted on Sakai."));
        service.add(new EmailNotification("student.ug@edu", "Invalid address test"));
        service.add(new PushNotification("tok_abc12345", "Lab is open."));

        System.out.printf("Total cost: GHS %.2f%n", service.sendAll());
        service.scheduleAll("2027-01-11 08:00");
    }
}
