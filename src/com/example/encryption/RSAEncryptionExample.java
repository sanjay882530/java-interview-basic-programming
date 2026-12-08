package com.example.encryption;

import javax.crypto.Cipher;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

public class RSAEncryptionExample {

	public static void main(String[] args) throws Exception {

		String message = "Hello Sanjay";

		// Generate RSA key pair
		KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");

		generator.initialize(2048);

		KeyPair keyPair = generator.generateKeyPair();

		// Encryption using Public Key
		Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");

		cipher.init(Cipher.ENCRYPT_MODE, keyPair.getPublic());

		byte[] encrypted = cipher.doFinal(message.getBytes());

		String encryptedText = Base64.getEncoder().encodeToString(encrypted);

		System.out.println("Encrypted: " + encryptedText);

		// Decryption using Private Key
		cipher.init(Cipher.DECRYPT_MODE, keyPair.getPrivate());

		byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encryptedText));

		System.out.println("Decrypted: " + new String(decrypted));
	}
}