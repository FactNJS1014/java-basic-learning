import java.util.Arrays;

public class Array2D {
    public static void main(String[] args) {
        int[][] numbers = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        int[][] scores = new int[2][3];
        scores[0][0] = 1;
        scores[0][1] = 2;
        scores[0][2] = 3;
        scores[1][0] = 4;
        scores[1][1] = 5;
        scores[1][2] = 6;

        System.out.println("Numbers elements: " + Arrays.deepToString(numbers));
        System.out.println("Scores elements: " + Arrays.deepToString(scores));
        System.out.println(numbers[2][2]);
        System.out.println(scores.length);

    }
}
