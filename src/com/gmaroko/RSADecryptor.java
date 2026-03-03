package com.gmaroko;

import java.math.BigInteger;

public class RSADecryptor {

    // Decrypts a ciphertext (as BigInteger) using private key (d, n)
    public BigInteger decrypt(BigInteger ciphertext, BigInteger d, BigInteger n) {
        return ciphertext.modPow(d, n);
    }

    // Helper method to convert BigInteger back into a string
    public String bigIntegerToString(BigInteger value) {
        return new String(value.toByteArray());
    }

    // test method
    public void testDecryption(BigInteger ciphertext, BigInteger d, BigInteger n) {
        BigInteger plaintext = decrypt(ciphertext, d, n);
        String message = bigIntegerToString(plaintext);
        System.out.println("Ciphertext: " + ciphertext);
        System.out.println("Decrypted Plaintext (numeric): " + plaintext);
        System.out.println("Decrypted Message (string): " + message);
    }
}
