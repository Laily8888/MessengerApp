package security;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class EncryptionUtil {

    private static final String SECRET_KEY =
            "1234567890123456";

    public static String encrypt(String message) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(
                            SECRET_KEY.getBytes(),
                            "AES");

            Cipher cipher =
                    Cipher.getInstance("AES");

            cipher.init(
                    Cipher.ENCRYPT_MODE,
                    key);

            byte[] encrypted =
                    cipher.doFinal(
                            message.getBytes());

            return Base64
                    .getEncoder()
                    .encodeToString(encrypted);

        } catch (Exception e) {

            return null;
        }
    }

    public static String decrypt(String encrypted) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(
                            SECRET_KEY.getBytes(),
                            "AES");

            Cipher cipher =
                    Cipher.getInstance("AES");

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    key);

            byte[] decoded =
                    Base64.getDecoder()
                            .decode(encrypted);

            return new String(
                    cipher.doFinal(decoded));

        } catch (Exception e) {

            return null;
        }
    }
}