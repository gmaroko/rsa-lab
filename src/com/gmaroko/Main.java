package com.gmaroko;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        // Step 1: Generate RSA keys
        System.out.print("Enter Key size: ");
        int bitLength = obj.nextInt();  // key size input
        obj.nextLine(); // flush input buffer

        RSAKeyGenerator keyGen = new RSAKeyGenerator(bitLength);
        keyGen.printKeys();

        // Step 2: Create encryptor and decryptor
        RSAEncryptor encryptor = new RSAEncryptor();
        RSADecryptor decryptor = new RSADecryptor();

        // Step 3: Sample message
        System.out.print("Enter plain text: ");
        String message = obj.next(); // secret message
        System.out.println("\nOriginal Message: " + message);
        obj.close();

        // Step 4: Encrypt the message
        BigInteger plaintext = encryptor.stringToBigInteger(message);
        BigInteger ciphertext = encryptor.encrypt(plaintext, keyGen.getE(), keyGen.getN());
        System.out.println("Ciphertext: " + ciphertext);

        // Step 5: Decrypt the message
        BigInteger decryptedPlaintext = decryptor.decrypt(ciphertext, keyGen.getD(), keyGen.getN());
        String decryptedMessage = decryptor.bigIntegerToString(decryptedPlaintext);
        System.out.println("Decrypted Message: " + decryptedMessage);


        // Test and analyze Key Different Key Sizes
//        int[] keySizes = {1024, 2048, 3072, 4096, 5120};
//        PerformanceAnalyzer analyzer = new PerformanceAnalyzer();
//        analyzer.analyze(keySizes, message);
    }
}
