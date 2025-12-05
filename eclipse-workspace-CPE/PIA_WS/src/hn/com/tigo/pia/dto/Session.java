package hn.com.tigo.pia.dto;

/**
 * The Class Session.
 */
public class Session extends GenericDTO {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -2426539868561441857L;

	/** The id session. */
	private int idSession;

	/** The token. */
	private String token;

	/** The created millis. */
	private long createdMillis;

	/** The expiration millis. */
	private long expirationMillis;

	/**
	 * Instantiates a new session.
	 */
	public Session() {
	}

	/**
	 * Gets the id session.
	 *
	 * @return the id session
	 */
	public int getIdSession() {
		return idSession;
	}

	/**
	 * Sets the id session.
	 *
	 * @param idSession the new id session
	 */
	public void setIdSession(int idSession) {
		this.idSession = idSession;
	}

	/**
	 * Gets the token.
	 *
	 * @return the token
	 */
	public String getToken() {
		return token;
	}

	/**
	 * Sets the token.
	 *
	 * @param token the new token
	 */
	public void setToken(String token) {
		this.token = token;
	}

	/**
	 * Gets the created millis.
	 *
	 * @return the created millis
	 */
	public long getCreatedMillis() {
		return createdMillis;
	}

	/**
	 * Sets the created millis.
	 *
	 * @param createdMillis the new created millis
	 */
	public void setCreatedMillis(long createdMillis) {
		this.createdMillis = createdMillis;
	}

	/**
	 * Gets the expiration millis.
	 *
	 * @return the expiration millis
	 */
	public long getExpirationMillis() {
		return expirationMillis;
	}

	/**
	 * Sets the expiration millis.
	 *
	 * @param expirationMillis the new expiration millis
	 */
	public void setExpirationMillis(long expirationMillis) {
		this.expirationMillis = expirationMillis;
	}
}
