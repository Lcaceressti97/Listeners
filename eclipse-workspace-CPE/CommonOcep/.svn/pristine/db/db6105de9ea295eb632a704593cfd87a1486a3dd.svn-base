package hn.com.tigo.ne.common.cache;

import java.util.Calendar;

/**
 * Cache.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @param <T>
 *            the generic type
 * @param <E>
 *            the element type
 * @see
 * @since 22/03/2018 09:32:57 AM 2018
 */
public abstract class Cache<T, E extends Exception> {

	/** The cache expiration. */
	protected Calendar cacheExpiration;

	/** The file path. */
	protected String path;

	/** The expiration time. */
	protected int expiration;

	/** The data response. */
	protected T data;

	/**
	 * Instantiates a new cache.
	 */
	protected Cache() {

	}

	/**
	 * Instantiates a new cache.
	 *
	 * @param path
	 *            the path
	 */
	protected Cache(final String path) {
		this.path = path;
	}

	/**
	 * Instantiates a new cache.
	 *
	 * @param expiration
	 *            the expiration
	 * @param path
	 *            the path
	 */
	protected Cache(final int expiration, final String path) {
		this.path = path;
		this.expiration = expiration;
	}

	/**
	 * Loads the data of the current cache.
	 *
	 * @return the t
	 * @throws E
	 *             the e
	 */
	protected abstract T loadData() throws E;

	/**
	 * Retrieve configuration type cache.
	 *
	 * @return the update data type
	 * @throws E
	 *             the generic exception
	 */
	public T retrieve() throws E {

		if (this.cacheExpiration == null || this.cacheExpiration.before(Calendar.getInstance())) {
			this.data = loadData();
			this.cacheExpiration = Calendar.getInstance();
			this.cacheExpiration.add(Calendar.MILLISECOND, this.expiration);
		}

		return data;
	}

	/**
	 * Checks if is expired.
	 *
	 * @return true, if is expired
	 */
	public boolean isExpired() {

		boolean state = false;

		if (this.cacheExpiration == null || this.cacheExpiration.before(Calendar.getInstance())) {
			this.cacheExpiration = Calendar.getInstance();
			this.cacheExpiration.add(Calendar.MILLISECOND, this.expiration);

			state = true;
		}

		return state;
	}

	/**
	 * Reset the cache configuration time.
	 */
	public void reset() {
		this.cacheExpiration = Calendar.getInstance();
	}

	/**
	 * Gets the cache expiration.
	 *
	 * @return the cache expiration
	 */
	public Calendar getCacheExpiration() {
		return this.cacheExpiration;
	}

}
