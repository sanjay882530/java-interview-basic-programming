package com.example.encryption;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class AesExample {

	public static void main(String[] args) throws Exception {

		String message = "Hello Sanjay";

		// Generate AES key
		KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
		keyGenerator.init(256);
		SecretKey secretKey = keyGenerator.generateKey();

		// Encryption
		Cipher cipher = Cipher.getInstance("AES");
		cipher.init(Cipher.ENCRYPT_MODE, secretKey);

		byte[] encrypted = cipher.doFinal(message.getBytes());

		String encryptedText = Base64.getEncoder().encodeToString(encrypted);

		System.out.println("Encrypted: " + encryptedText);

		// Decryption
		cipher.init(Cipher.DECRYPT_MODE, secretKey);

		byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encryptedText));

		System.out.println("Decrypted: " + new String(decrypted));
	}
}