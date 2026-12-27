// Priscilla Adzoa Yeboah, 22437370, Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your registration has been approved. Check the portal."));
        service.add(new PushNotification("tok_abc123456", "New notice posted."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0207654321", "Reminder. ".repeat(20)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-10 09:00");
    }
}
