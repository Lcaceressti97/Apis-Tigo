/*
 * Copyright 2017 (C) ${company}
 */
package hn.com.tigo.security.util;


import java.nio.charset.StandardCharsets;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;


/**
 * The Class SecurityManager, this class provides the functionality of a
 * cryptographic cipher for encryption and decryption.
 *
 * @author harold.castillo
 * @since 03-16-2017 09:20:11 AM
 */
public class SecurityManagerCass {

	/** The initialization vector . */
	private static IvParameterSpec iv;

    /** The secret key. */
    private static SecretKeySpec skeySpec;

    /** The {@link Cipher} instance. */
    private static Cipher cipher;

	/**
	 * Method that allows to encrypt a string.
	 *
	 * @param value the value
	 * @return the string
	 * @throws CassandraException 
	 */
	public static String encrypt(final String value) {

		String result = null;

		try {
			iv = new IvParameterSpec(Security.RANDOM_INIT_VECTOR.getValue().getBytes(StandardCharsets.UTF_8));
			skeySpec = new SecretKeySpec(Security.KEY.getValue().getBytes(StandardCharsets.UTF_8),
					Security.AES.getValue());
			cipher = Cipher.getInstance(Security.CIPHER_AES.getValue());
			cipher.init(Cipher.ENCRYPT_MODE, skeySpec, iv);
			final byte[] encrypted = cipher.doFinal(value.getBytes());
			result = new String(Base64.encodeBase64(encrypted));
		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * Method that allows to  decrypt a string.
	 *
	 * @param encrypted the encrypted
	 * @return the string
	 * @throws CassandraException 
	 */
	public static String decrypt(final byte[] encrypted) {

		String result = null;

		try {
			iv = new IvParameterSpec(Security.RANDOM_INIT_VECTOR.getValue().getBytes(StandardCharsets.UTF_8));
			skeySpec = new SecretKeySpec(Security.KEY.getValue().getBytes(StandardCharsets.UTF_8),
					Security.AES.getValue());
			cipher = Cipher.getInstance(Security.CIPHER_AES.getValue());
			cipher.init(Cipher.DECRYPT_MODE, skeySpec, iv);
			byte[] decodeBase64 = Base64.decodeBase64(encrypted);
			final byte[] original = cipher.doFinal(decodeBase64);
			result = new String(original);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

}
