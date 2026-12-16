
class Notification {
    String recipient, message;

    Notification(String r, String m) {
        recipient = r;
        message = m;
    }

    void send() {
        System.out.println("To: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String r, String m, String s, boolean a) {
        super(r, m);
        subject = s;
        attachment = a;
    }

    EmailNotification(EmailNotification e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        super.send();
        System.out.println("Email Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String r, String m, String p, int l) {
        super(r, m);
        phone = p;
        limit = l;
    }

    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message, s.phone, s.limit);
    }

    void send() {
        super.send();

        String shortMsg = message;
        if (shortMsg.length() > limit)
            shortMsg = shortMsg.substring(0, limit);

        System.out.println("Phone: " + phone);
        System.out.println("SMS: " + shortMsg);
    }
}

class PushNotification extends Notification {
    String deviceId, priority;

    PushNotification(String r, String m, String d, String p) {
        super(r, m);
        deviceId = d;
        priority = p;
    }

    PushNotification(PushNotification p) {
        this(p.recipient, p.message, p.deviceId, p.priority);
    }

    void send() {
        super.send();
        System.out.println("Device: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class Main {
    public static void main(String[] args) {
        String msg = "Your order has been successfully delivered";

        EmailNotification e =
            new EmailNotification("Arun", msg, "Order Update", true);

        SMSNotification s =
            new SMSNotification("Arun", msg, "9876543210", 20);

        PushNotification p =
            new PushNotification("Arun", msg, "DEV101", "High");

        System.out.println("--- EMAIL ---");
        e.send();

        System.out.println("--- SMS ---");
        s.send();

        System.out.println("--- PUSH ---");
        p.send();

        // Copy constructors preserve all channel-specific details.
        EmailNotification e2 = new EmailNotification(e);
        SMSNotification s2 = new SMSNotification(s);
        PushNotification p2 = new PushNotification(p);
    }
}
