import java.text.NumberFormat;

public class NumberFormatExample {

    public static void main(String[] args) {
        NumberFormat nf = NumberFormat.getInstance();
        System.out.println(nf.format(123456789));

        NumberFormat nf2 = NumberFormat.getCurrencyInstance();
        nf2.setMinimumFractionDigits(2);
        System.out.println(nf2.format(123456789.123));
    }
}
