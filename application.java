
class Configuration {

    static String appName;
    static String version;
    static int maxUsers;

    static {
        appName = "CyberSecurity App";
        version = "1.0";
        maxUsers = 100;

        System.out.println("Configuration Loaded");
    }

    static void display() {
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static boolean checkVersion(String v) {
        return version.equals(v);
    }
}

class Main {
    public static void main(String[] args) {

        Configuration.display();

        System.out.println("Version Supported: "
            + Configuration.checkVersion("1.0"));
    }
}
