package com.gmaroko;

import java.math.BigInteger;

public class PerformanceAnalyzer {

    public void analyze(int[] keySizes, String message) {
        RSAEncryptor encryptor = new RSAEncryptor();
        RSADecryptor decryptor = new RSADecryptor();

        for (int size : keySizes) {
            System.out.println("\n=== Key Size: " + size + " bits ===");

            // Measure key generation time
            long startKeyGen = System.nanoTime();
            RSAKeyGenerator keyGen = new RSAKeyGenerator(size);
            long endKeyGen = System.nanoTime();
            long keyGenTime = (endKeyGen - startKeyGen) / 1_000_000; // ms
            System.out.println("Key Generation Time: " + keyGenTime + " ms");

            // Prepare plaintext
            BigInteger plaintext = encryptor.stringToBigInteger(message);

            // Measure encryption time
            long startEnc = System.nanoTime();
            BigInteger ciphertext = encryptor.encrypt(plaintext, keyGen.getE(), keyGen.getN());
            long endEnc = System.nanoTime();
            long encTime = (endEnc - startEnc) / 1_000_000; // ms
            System.out.println("Encryption Time: " + encTime + " ms");

            // Measure decryption time
            long startDec = System.nanoTime();
            BigInteger decryptedPlaintext = decryptor.decrypt(ciphertext, keyGen.getD(), keyGen.getN());
            long endDec = System.nanoTime();
            long decTime = (endDec - startDec) / 1_000_000; // ms
            System.out.println("Decryption Time: " + decTime + " ms");

            // Verify correctness
            String decryptedMessage = decryptor.bigIntegerToString(decryptedPlaintext);
            System.out.println("Decrypted Message: " + decryptedMessage);
        }
    }
}
