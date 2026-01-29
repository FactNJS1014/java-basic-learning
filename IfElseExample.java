public class IfElseExample {
    public static void main(String[] args) {
        int number = 10;
        if (number > 0) {
            System.out.println("Number is positive");
        } else {
            System.out.println("Number is zero");
        }

        int score = 75;

        if (score >= 80) {
            System.out.println("Grade A");
        } else if (score >= 70) {
            System.out.println("Grade B");
        } else if (score >= 60) {
            System.out.println("Grade C");
        } else if (score >= 50) {
            System.out.println("Grade D");
        } else {
            System.out.println("Grade F");
        }

        int age = 20;
        boolean hasID = true;

        if (age >= 18 && hasID) {
            System.out.println("You are eligible to vote");
        } else {
            System.out.println("You are not eligible to vote");
        }

        String dayOfWeek = "Saturday";
        if (dayOfWeek.equals("Saturday") || dayOfWeek.equals("Sunday")) {
            System.out.println("Weekend");
        } else {
            System.out.println("Weekday");
        }

    }
}
