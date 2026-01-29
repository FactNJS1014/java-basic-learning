public class StringAndMethod {
    public static void main(String[] args) {
        String str = "Hello Moon";
        System.out.println(str.length());
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

        System.out.println(str.replace("Moon", "Earth"));

        System.out.println(str.substring(0, 5));
        System.out.println(str.charAt(0));

        System.out.println(str.indexOf("Moon"));
        System.out.println(str.contains("Moon"));

        System.out.println(str.isEmpty());
        System.out.println(str.trim());
    }
}
