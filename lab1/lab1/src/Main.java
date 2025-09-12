import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.NoSuchFileException;
import java.nio.file.AccessDeniedException;
import java.util.Scanner;

public class Main {

    public static String readFile(String filePath) throws IOException, SecurityException {
        try {
            String content = Files.readString(Paths.get(filePath), StandardCharsets.UTF_8);
            System.out.println("Файл амжилттай уншлаа!\n");
            System.out.println(content);
            return content;

        } catch (NoSuchFileException e) {
            throw new IOException("Файл олдсонгүй: " + filePath, e);

        } catch (AccessDeniedException e) {
            throw new SecurityException("Файлд хандах зөвшөөрөлгүй: " + filePath, e);

        } catch (IOException e) {
            throw new IOException("Алдаа гарлаа: " + e.getMessage(), e);
        }
    }

    public static void main(String[] args) {
        String filePath;
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Файлын замыг оруулна уу: ");
            filePath = scanner.nextLine();
        }

        try {
            readFile(filePath);
        } catch (IOException | SecurityException e) {
            System.err.println(e.getMessage());
        }
    }
}
