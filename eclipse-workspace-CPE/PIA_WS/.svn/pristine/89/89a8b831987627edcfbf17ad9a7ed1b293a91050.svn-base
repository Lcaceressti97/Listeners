package hn.com.tigo.pia.ws.conf;

import hn.com.tigo.pia.ws.model.TokenData;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * The Class TokenCache.
 */
public class TokenCache implements Cloneable  {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(TokenCache.class);

	/** The instance. */
	private static TokenCache instance;

	/** The closed tokens. */
	private List<TokenData> closedTokens;

	/**
	 * Instantiates a new token cache.
	 */
	private TokenCache() {
		this.closedTokens = new ArrayList<TokenData>();
	}

	/**
	 * Gets the single instance of TokenCache.
	 * 
	 * @return single instance of TokenCache
	 */
	public static synchronized  TokenCache getInstance() {
		if (instance == null)
			instance = new TokenCache();
		return instance;
	}

	/**
	 * Checks if is closed token.
	 * 
	 * @param token
	 *            the token
	 * @return true, if is closed token
	 */
	public boolean isClosedToken(TokenData token) {
		return closedTokens.contains(token);
	}

	/**
	 * Adds the token.
	 * 
	 * @param token
	 *            the token
	 */
	public synchronized void addToken(TokenData token) {
		closedTokens.add(token);
	}

	/**
	 * Removes the expired tokens.
	 */
	public synchronized void removeExpiredTokens() {
		for (TokenData item : closedTokens) {
			if (item.getExpirationDate() < System.currentTimeMillis())
				closedTokens.remove(item);
		}
		LOGGER.info("Se han eliminado los tokens vencidos.");
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		return  (TokenCache) super.clone();
	}
}
