package authentication;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordHasher {
    private static final String ALGORITHM = "SHA-256";
    private static final int SALT_LENGTH = 16;

    public static String hashPassword(String password) {
        try {
            SecureRandom sr = new SecureRandom();
            byte[] salt = new byte[SALT_LENGTH];
            sr.nextBytes(salt);

            MessageDigest md = MessageDigest.getInstance(ALGORITHM);
            md.update(salt);
            byte[] hashedPassword = md.digest(password.getBytes());

            byte[] saltedHash = new byte[SALT_LENGTH + hashedPassword.length];
            System.arraycopy(salt, 0, saltedHash, 0, SALT_LENGTH);
            System.arraycopy(hashedPassword, 0, saltedHash, SALT_LENGTH, hashedPassword.length);

            return Base64.getEncoder().encodeToString(saltedHash);
       } catch (NoSuchAlgorithmException e) {
           throw new RuntimeException("Error hashing password: " + e.getMessage());
        }
    }

    public static boolean verifyPassword(String password, String storedHash) {
        try {
            byte[] saltedHash = Base64.getDecoder().decode(storedHash);
            byte[] salt = new byte[SALT_LENGTH];
            System.arraycopy(saltedHash, 0, salt, 0, SALT_LENGTH);

            MessageDigest md = MessageDigest.getInstance(ALGORITHM);
            md.update(salt);
            byte[] hashedPassword = md.digest(password.getBytes());

            byte[] awaitedHash = new byte[hashedPassword.length];
            System.arraycopy(saltedHash, SALT_LENGTH, awaitedHash, 0, hashedPassword.length);

            return MessageDigest.isEqual(hashedPassword, awaitedHash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error verifying password: " + e.getMessage());
        }
    }
}
