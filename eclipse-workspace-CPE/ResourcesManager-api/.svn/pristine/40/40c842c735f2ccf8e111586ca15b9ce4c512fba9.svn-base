package com.millicom.rm.api.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.enums.EnumCryptoType;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * Class to generate an encrypted key, given an input text.
 * 
 * @author gquinones
 */
public final class EncryptionUtil {
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(EncryptionUtil.class);

	/**
	 * 
	 */
	private static EncryptionUtil instance;
	
	/**
	 * 
	 */
	private EncryptionUtil(){		
	}
	
	/**
	 * Gets the unique instance of the class
	 * 
	 * @return
	 */
	public static EncryptionUtil getInstance() {
		if(instance == null){
			instance = new EncryptionUtil();
		}
		return instance;
	}
	
	/***
	 * Converts a byte array to a String using hexadecimal values
	 * 
	 * @param digest
	 *           byte array to convert
	 * @return String created from <code>digest</code>
	 */
	private String toHexadecimal(byte[] digest) {
		StringBuilder hash = new StringBuilder();
		
		for (byte aux : digest) {
			int b = aux & 0xff;
			
			if (Integer.toHexString(b).length() == 1){
				hash.append("0");
			}
			
			hash.append(Integer.toHexString(b));
		}
		
		return hash.toString();
	}

	/***
	 * Encrypts a text message using message digest algorithm.
	 * 
	 * @param message
	 *            text to encrypt
	 * @param cryptoType
	 *           encryption algorithm, can be: MD2, MD5, SHA-1,
	 *            SHA-256, SHA-384, SHA-512
	 * @return encrypted message
	 */
	public String getStringMessageDigest(String message, EnumCryptoType cryptoType) {
		byte[] digest = null;
		byte[] buffer = message.getBytes();
		try {
			MessageDigest messageDigest = MessageDigest.getInstance(cryptoType.getAlgorithm());
			messageDigest.reset();
			messageDigest.update(buffer);
			digest = messageDigest.digest();
		} catch (NoSuchAlgorithmException ex) {
			logger.error("Error creating Digest", ex);
		}
		return toHexadecimal(digest);
	}
	
	/**
	 * Converts a string with the SHA-256
	 * 
	 * @param message
	 * @return
	 */
	public String getProcesedPasword(String message){
		return getStringMessageDigest(message, EnumCryptoType.SHA256);
	}
}