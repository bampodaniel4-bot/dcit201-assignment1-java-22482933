public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your registration is confirmed. Please check your student portal for more details."));

        service.add(new EmailNotification("student@ug.edu.gh",
                "The faculty meeting will take place on Monday at 10:00 AM."));

        service.add(new PushNotification("tok_123456789",
                "A new notice has been posted on your student app."));

        service.add(new SmsNotification("1234567890",
                "This SMS has an invalid recipient."));

        service.add(new SmsNotification("0551234567",
                "This is a very long SMS message that contains more than one hundred and sixty characters. It is used to test the extra SMS charge for every additional 160 characters or part of them."));

        System.out.println("===== STUDENT NOTIFICATION TEST =====");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\n===== SCHEDULED NOTIFICATIONS =====");
        service.scheduleAll("2026-12-28 09:00");
    }
}
