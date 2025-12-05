package com.millicom.rm.api.enums;

/**
 * @author gquinones
 *
 */
public enum EnumCryptoType {

	MD2("MD2"),
	MD5("MD5"),
	SHA1("SHA-1"),
	SHA256("SHA-256"),
	SHA384("SHA-384"),
	SHA512("SHA-512");
	
	/**
	 * @param algorithm
	 */
	EnumCryptoType(String algorithm){
		this.algorithm = algorithm;
	}
	
	/**
	 * The algorithm
	 */
	private String algorithm;
	
	/**
	 * @return
	 */
	public String getAlgorithm() {
		return algorithm;
	}
	
}
