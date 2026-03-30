package crypto;

import javax.crypto.Cipher;
import java.security.PublicKey;

public class Cifrado {

    public static byte[] cifrar(String mensaje, PublicKey clavePublica) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, clavePublica);
        return cipher.doFinal(mensaje.getBytes());
    }
}
