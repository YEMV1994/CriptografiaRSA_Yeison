package crypto;

import java.security.KeyPair;

public class Main {

    public static void main(String[] args) throws Exception {

        KeyPair claves = GeneradorClaves.generar();

        String mensaje = "Hola, este es un mensaje secreto";

        byte[] cifrado = Cifrado.cifrar(mensaje, claves.getPublic());
        String descifrado = Descifrado.descifrar(cifrado, claves.getPrivate());

        byte[] firma = FirmaDigital.firmar(mensaje, claves.getPrivate());
        boolean valido = FirmaDigital.verificar(mensaje, firma, claves.getPublic());

        System.out.println("Mensaje original: " + mensaje);
        System.out.println("Mensaje descifrado: " + descifrado);
        System.out.println("Firma válida: " + valido);
    }
}
