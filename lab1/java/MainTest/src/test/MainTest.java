package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @TempDir
    Path tempDir;  // JUnit will create a temporary directory for testing

    @Test
    void testReadFileSuccess() throws Exception {
        // Arrange: create a temporary file with some content
        Path testFile = tempDir.resolve("test.txt");
        String expectedContent = "Hello, world!";
        Files.writeString(testFile, expectedContent);

        // Act
        String actualContent = Main.readFile(testFile.toString());

        // Assert
        assertEquals(expectedContent, actualContent.trim());
    }

    @Test
    void testReadFile_FileNotFound() {
        // Arrange: point to a non-existent file
        String nonExistentFile = tempDir.resolve("no_such_file.txt").toString();

        // Act & Assert
        Exception ex = assertThrows(IOException.class, () -> Main.readFile(nonExistentFile));
        assertTrue(ex.getMessage().contains("Файл олдсонгүй"));
    }

    @Test
    void testReadFile_AccessDenied() {
        // Arrange: create a file and remove read permissions
        Path restrictedFile = tempDir.resolve("restricted.txt");
        try {
            Files.writeString(restrictedFile, "Secret content");
            restrictedFile.toFile().setReadable(false);

            // Act & Assert
            assertThrows(SecurityException.class, () -> Main.readFile(restrictedFile.toString()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            // Ensure cleanup by making file readable again
            restrictedFile.toFile().setReadable(true);
        }
    }
}
