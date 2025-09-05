import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class lab1 {

    public static String readFile(String filePath) throws Exception {
        try {
            // Read entire file content as a String using UTF-8
            String content = Files.readString(Paths.get(filePath), StandardCharsets.UTF_8);
            System.out.println("Файл амжилттай уншлаа!\n");
            System.out.println(content);
            return content;

        } catch (java.nio.file.NoSuchFileException e) {
            throw new IOException("Файл олдсонгүй: " + filePath, e);

        } catch (java.nio.file.AccessDeniedException e) {
            throw new SecurityException("Файлд хандах зөвшөөрөлгүй: " + filePath, e);

        } catch (IOException e) {
            throw new IOException("Алдаа гарлаа: " + e.getMessage(), e);
        }
    }

    public static void main(String[] args) {
        String filePath;
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Файлаа оруулна уу.");
            filePath = scanner.nextLine();
        }

        try {
            readFile(filePath);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
