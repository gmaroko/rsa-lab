package com.gmaroko;

import java.math.BigInteger;
import java.security.SecureRandom;

public class RSAKeyGenerator {
    private BigInteger p;       // First prime
    private BigInteger q;       // Second prime
    private BigInteger n;       // Modulus
    private BigInteger phi;     // Euler's totient
    private BigInteger e;       // Public exponent
    private BigInteger d;       // Private exponent
    private int keyLength;      // Key size in bits
    private SecureRandom random;

    public RSAKeyGenerator(int bitLength) {
        this.keyLength = bitLength;
        this.random = new SecureRandom();
        generateKeys();
    }

    private void generateKeys() {
        // Step 1: Generate two distinct random primes p and q
        p = BigInteger.probablePrime(keyLength / 2, random);
        do {
            q = BigInteger.probablePrime(keyLength / 2, random);
        } while (q.equals(p));

        // Step 2: Compute n = p * q
        n = p.multiply(q);

        // Step 3: Compute phi(n) = (p-1)(q-1)
        phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));

        // Step 4: Choose e such that gcd(e, phi) = 1
        e = BigInteger.valueOf(65537); // Common choice for e
        if (!phi.gcd(e).equals(BigInteger.ONE)) {
            // If 65537 is not valid, choose another random e
            do {
                e = new BigInteger(keyLength / 2, random);
            } while (!phi.gcd(e).equals(BigInteger.ONE));
        }

        // Step 5: Compute d = e^(-1) mod phi
        d = e.modInverse(phi);
    }

    public BigInteger getN() {
        return n;
    }

    public BigInteger getE() {
        return e;
    }

    public BigInteger getD() {
        return d;
    }

    // display keys
    public void printKeys() {
        System.out.println("Public Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");
    }
}
