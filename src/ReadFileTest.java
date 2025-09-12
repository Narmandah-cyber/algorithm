import org.junit.jupiter.api.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyPair;
import java.security.KeyPairGenerator;

import static org.junit.jupiter.api.Assertions.*;

public class ReadFileTest {

    private static final String MAIN_FILE = "main.txt";
    private static final String TESTER_FILE = "tester.txt";

    @BeforeEach
    void setupFiles() throws IOException {
        Files.write(Paths.get(MAIN_FILE), "Hello, world!".getBytes());
        Files.write(Paths.get(TESTER_FILE), "Hello, world!".getBytes());
    }

    @Test
    void testMatchingFiles() throws Exception {
        String mainMD5 = Checker.hashFile(MAIN_FILE, "MD5");
        String testerMD5 = Checker.hashFile(TESTER_FILE, "MD5");
        assertEquals(mainMD5, testerMD5, "MD5 hashes should match");

        String mainSHA256 = Checker.hashFile(MAIN_FILE, "SHA-256");
        String testerSHA256 = Checker.hashFile(TESTER_FILE, "SHA-256");
        assertEquals(mainSHA256, testerSHA256, "SHA-256 hashes should match");
    }

    @Test
    void testDifferentFiles() throws Exception {
        Files.write(Paths.get(TESTER_FILE), "Goodbye!".getBytes());

        String mainMD5 = Checker.hashFile(MAIN_FILE, "MD5");
        String testerMD5 = Checker.hashFile(TESTER_FILE, "MD5");
        assertNotEquals(mainMD5, testerMD5, "MD5 hashes should NOT match");

        String mainSHA256 = Checker.hashFile(MAIN_FILE, "SHA-256");
        String testerSHA256 = Checker.hashFile(TESTER_FILE, "SHA-256");
        assertNotEquals(mainSHA256, testerSHA256, "SHA-256 hashes should NOT match");
    }

    @Test
    void testSignatureVerification() throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair keyPair = keyGen.generateKeyPair();

        byte[] signature = Checker.signFile(MAIN_FILE, keyPair.getPrivate());

        assertTrue(Checker.verifyFile(MAIN_FILE, signature, keyPair.getPublic()));

        Files.write(Paths.get(TESTER_FILE), "Tampered content".getBytes());
        assertFalse(Checker.verifyFile(TESTER_FILE, signature, keyPair.getPublic()));
    }

}
