package com.gmaroko;

import java.math.BigInteger;

public class RSAEncryptor {

    // Encrypts a plaintext message (as BigInteger) using public key (e, n)
    public BigInteger encrypt(BigInteger message, BigInteger e, BigInteger n) {
        return message.modPow(e, n);
    }

    // Helper method to convert a string message into BigInteger
    public BigInteger stringToBigInteger(String message) {
        return new BigInteger(message.getBytes());
    }

    // Helper method to convert BigInteger back into a string
    public String bigIntegerToString(BigInteger value) {
        return new String(value.toByteArray());
    }

    // test method
    public void testEncryption(String message, BigInteger e, BigInteger n) {
        BigInteger plaintext = stringToBigInteger(message);
        BigInteger ciphertext = encrypt(plaintext, e, n);
        System.out.println("Plaintext (numeric): " + plaintext);
        System.out.println("Ciphertext: " + ciphertext);
    }
}

