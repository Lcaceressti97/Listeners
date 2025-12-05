package hn.com.tigo.pia.ws.model;

import java.io.Serializable;
import java.util.Date;

/**
 * The Class TokenData.
 */
public class TokenData implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 373084934689409583L;

	/** The username. */
	private String username;

	/** The ip address. */
	private String ipAddress;

	/** The expiration date. */
	private Long expirationDate;

	/**
	 * Instantiates a new token data.
	 *
	 * @param username the username
	 * @param ipAddress the ip address
	 * @param expirationDate the expiration date
	 */
	public TokenData(String username, String ipAddress, Long expirationDate) {
		this.username = username;
		this.ipAddress = ipAddress;
		this.expirationDate = expirationDate;
	}

	/**
	 * Sets the username.
	 *
	 * @param username the new username
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * Gets the username.
	 *
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * Sets the ip address.
	 *
	 * @param ipAddress the new ip address
	 */
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	/**
	 * Gets the ip address.
	 *
	 * @return the ip address
	 */
	public String getIpAddress() {
		return ipAddress;
	}

	/**
	 * Sets the expiration date.
	 *
	 * @param expirationDate the new expiration date
	 */
	public void setExpirationDate(Long expirationDate) {
		this.expirationDate = expirationDate;
	}

	/**
	 * Gets the expiration date.
	 *
	 * @return the expiration date
	 */
	public Long getExpirationDate() {
		return expirationDate;
	}

	/**
	 * Gets the expiration date as date.
	 *
	 * @return the expiration date as date
	 */
	public Date getExpirationDateAsDate() {
		return new Date(expirationDate);
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		StringBuilder  buf = new StringBuilder ();
		buf.append(this.expirationDate);
		buf.append("|");
		buf.append(this.username);
		buf.append("|");
		buf.append(this.ipAddress);
		return buf.toString();
	}

}
