public class OperatingInfo {
    public static void main(String[] args) {
        System.out.println("OS version: " + System.getProperty("os.version"));
        System.out.println("OS name: " + System.getProperty("os.name"));
        System.out.println("OS architecture: " + System.getProperty("os.arch"));
        System.out.println("Username: " + System.getProperty("user.name"));
        System.out.println("User home: " + System.getProperty("user.home"));
        System.out.println("User directory: " + System.getProperty("user.dir"));
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("Java vendor: " + System.getProperty("java.vendor"));
        System.out.println("Java vendor URL: " + System.getProperty("java.vendor.url"));
        System.out.println("Java home: " + System.getProperty("java.home"));
        System.out.println("Java class path: " + System.getProperty("java.class.path"));

    }
}
