package crypto;

import javax.crypto.Cipher;
import java.security.PrivateKey;

public class Descifrado {

    public static String descifrar(byte[] datos, PrivateKey clavePrivada) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, clavePrivada);
        return new String(cipher.doFinal(datos));
    }
}
