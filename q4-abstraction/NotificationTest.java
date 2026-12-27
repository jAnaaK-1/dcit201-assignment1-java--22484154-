//Jethro Adjei-Anim - 22484154 - q4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh",
                "Your exam timetable is now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "Fees deadline is Friday."));
        service.add(new SmsNotification("12345", "This number is invalid."));

        // 200 characters, so this SMS is charged as 2 parts
        service.add(new SmsNotification("0201234567", "A".repeat(200)));

        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-11 08:00");
    }
}