package hn.com.tigo.pia.ws.util;

import java.io.UnsupportedEncodingException;

import org.apache.log4j.Logger;
import org.spongycastle.crypto.digests.SHA256Digest;
import org.spongycastle.crypto.generators.PKCS5S2ParametersGenerator;
import org.spongycastle.crypto.params.KeyParameter;


/**
 * The Class Encryption.
 */
public class Encryption {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(Encryption.class);
	/**
	 * Encrypt.
	 *
	 * @param s the s
	 * @return the string
	 */
	public String encrypt(String s){
		String digest = null;
		try {
			PKCS5S2ParametersGenerator gen = new PKCS5S2ParametersGenerator(new SHA256Digest());
			gen.init(s.getBytes("UTF-8"), s.getBytes(),4096);
			byte[] digestByte = ((KeyParameter) gen.generateDerivedParameters(256)).getKey();
			digest=toHexadecimal(digestByte);
		} catch (UnsupportedEncodingException e) {
			LOGGER.error("Error encriptando cadena.", e);
		}
		return digest;
	}

	/**
	 * To hexadecimal.
	 *
	 * @param digest the digest
	 * @return the string
	 */
	private String toHexadecimal(byte[] digest) {
		String hash = "";
		for (byte aux : digest) {
			int b = aux & 0xff;
			if (Integer.toHexString(b).length() == 1)
				hash += "0";
			hash += Integer.toHexString(b);
		}
		return hash;
	}
}
