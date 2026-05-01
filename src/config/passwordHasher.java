
package config;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;


public class passwordHasher {
    public static String hashPassword(String password) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hashBytes);
    }

    public static boolean checkPassword(String rawInput, String storedHash) throws NoSuchAlgorithmException {
        String hashedInput = hashPassword(rawInput.trim());
        return hashedInput.equals(storedHash);
    }
}
