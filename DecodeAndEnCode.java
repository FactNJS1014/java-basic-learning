import java.util.Base64;

public class DecodeAndEnCode {
    public static void main(String[] args) {
        try {
            String text = "Hello Java";
            byte[] encodedText = Base64.getEncoder().encode(text.getBytes());
            System.out.println("Encoded Text: " + new String(encodedText));
            byte[] decodedText = Base64.getDecoder().decode(encodedText);
            System.out.println("Decoded Text: " + new String(decodedText));
        } catch (Exception e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
