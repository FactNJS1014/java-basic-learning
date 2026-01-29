import java.io.File;
import java.io.IOException;
import java.io.FileWriter;

public class RenameFile {
    public static void main(String[] args) {
        File file = new File("test.txt");
        if (file.exists()) {
            file.renameTo(new File("test2.txt"));
            System.out.println("File renamed successfully");
        } else {
            try {
                file.createNewFile();
                FileWriter fw = new FileWriter(file);
                fw.write("Hello Java");
                fw.close();
                System.out.println("File created successfully");
            } catch (IOException e) {
                System.out.println("An error occurred.");
                e.printStackTrace();
            }
        }
    }
}
