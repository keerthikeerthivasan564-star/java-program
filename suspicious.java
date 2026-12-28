public class Main {
    public static void main(String[] args) {

        int loginAttempts = 5;
        boolean accountVerified = false;
        boolean unknownDevice = true;

        if ((loginAttempts > 3 && !accountVerified) || unknownDevice) {

            System.out.println("ALERT: Suspicious Login Detected");
            System.out.println("Account Security Warning");

        } else {

            System.out.println("Login Activity Normal");

        }
    }
}