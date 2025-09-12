import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.*;
import java.util.Scanner;

public class Checker {

    public static String hashFile(String filePath, String algorithm)
            throws IOException, NoSuchAlgorithmException {
        byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));
        MessageDigest digest = MessageDigest.getInstance(algorithm);
        byte[] hash = digest.digest(fileBytes);

        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public static byte[] signFile(String filePath, PrivateKey privateKey) throws Exception {
        byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(privateKey);
        signature.update(fileBytes);
        return signature.sign();
    }

    public static boolean verifyFile(String filePath, byte[] signatureBytes, PublicKey publicKey) throws Exception {
        byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(publicKey);
        signature.update(fileBytes);
        return signature.verify(signatureBytes);
    }

    public static void main(String[] args) {
        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter a main file:");
            String file1 = scan.nextLine();

            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
            keyGen.initialize(2048);
            KeyPair keyPair = keyGen.generateKeyPair();

            byte[] signature = signFile(file1, keyPair.getPrivate());

            String mainMD5 = hashFile(file1, "MD5");
            String mainSHA256 = hashFile(file1, "SHA-256");

            System.out.println("Main MD5:    " + mainMD5);
            System.out.println("Main SHA-256: " + mainSHA256);

            System.out.println("Enter a test file:");
            String file2 = scan.nextLine();

            String testerMD5 = hashFile(file2, "MD5");
            String testerSHA256 = hashFile(file2, "SHA-256");

            System.out.println("Tester MD5:  " + testerMD5);
            System.out.println("Tester SHA-256: " + testerSHA256);

            boolean valid = verifyFile(file2, signature, keyPair.getPublic());
            System.out.println("Signature valid for test file ? " + valid);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
