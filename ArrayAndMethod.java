import java.util.Arrays;

public class ArrayAndMethod {
    public static void main(String[] args) {
        int[] numbers = { 1, 6, 3, 4, 5 };
        System.out.println(numbers.length);

        System.out.println("Array elements: " + Arrays.toString(numbers));

        Arrays.sort(numbers);
        System.out.println("Sorted array: " + Arrays.toString(numbers));

        int[] newArray = new int[5];
        Arrays.fill(newArray, 10);
        System.out.println("New array elements: " + Arrays.toString(newArray));

        int[] copyArray = Arrays.copyOf(numbers, 5);
        System.out.println("Copied array elements: " + Arrays.toString(copyArray));
    }
}
