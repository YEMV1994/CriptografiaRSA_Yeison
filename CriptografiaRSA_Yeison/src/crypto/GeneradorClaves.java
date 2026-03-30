package crypto;

import java.security.*;

public class GeneradorClaves {

    public static KeyPair generar() throws Exception {
        KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");
        gen.initialize(2048);
        return gen.generateKeyPair();
    }
}
