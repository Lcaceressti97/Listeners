/*
 * Copyright 2017 (C) ${company}
 */
package hn.com.tigo.cpe.cassandra.common;


import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;

import hn.com.tigo.cpe.cassandra.exception.CassandraException;

/**
 * The Class SecurityManager, this class provides the functionality of a
 * cryptographic cipher for encryption and decryption.
 *
 * @author harold.castillo
 * @since 03-16-2017 09:20:11 AM
 */
public class SecurityManager {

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
	public static String encrypt(final String value) throws CassandraException {

		String result = null;

		try {
			iv = new IvParameterSpec(Security.RANDOM_INIT_VECTOR.getValue().getBytes(StandardCharsets.UTF_8));
			skeySpec = new SecretKeySpec(Security.KEY.getValue().getBytes(StandardCharsets.UTF_8),
					Security.AES.getValue());
			cipher = Cipher.getInstance(Security.CIPHER_AES.getValue());
			cipher.init(Cipher.ENCRYPT_MODE, skeySpec, iv);
			final byte[] encrypted = cipher.doFinal(value.getBytes());
			result = new String(Base64.encodeBase64(encrypted));
		} catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException
				| InvalidAlgorithmParameterException | IllegalBlockSizeException | BadPaddingException e) {
			throw new CassandraException(e.getMessage(), e);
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
	public static String decrypt(final byte[] encrypted) throws CassandraException {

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
		} catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException
				| InvalidAlgorithmParameterException | IllegalBlockSizeException | BadPaddingException e) {
			throw new CassandraException(e.getMessage(), e);
		}

		return result;
	}

}
