package crypto;

import java.security.*;

public class FirmaDigital {

    public static byte[] firmar(String mensaje, PrivateKey clavePrivada) throws Exception {
        Signature firma = Signature.getInstance("SHA256withRSA");
        firma.initSign(clavePrivada);
        firma.update(mensaje.getBytes());
        return firma.sign();
    }

    public static boolean verificar(String mensaje, byte[] firma, PublicKey clavePublica) throws Exception {
        Signature verificador = Signature.getInstance("SHA256withRSA");
        verificador.initVerify(clavePublica);
        verificador.update(mensaje.getBytes());
        return verificador.verify(firma);
    }
}
