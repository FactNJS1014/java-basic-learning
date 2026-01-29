public class LoopAvgNumber {
    public static void main(String[] args) {
        int[] numbers = { 1, 2, 3, 4, 5 };
        int sum = 0;
        for (int i : numbers) {
            sum += i;
        }
        double avg = sum / numbers.length;
        System.out.println("Average of numbers: " + avg);
    }
}
