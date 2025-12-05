package hn.com.tigo.ocep.cache;

import hn.com.tigo.ocep.exception.CacheException;

import java.util.Calendar;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public abstract class Cache<T> {
	
	private static final Log LOGGER = LogFactory.getFactory().getInstance(Cache.class);
	

	/** The _cache expiration. */
	protected Calendar _cacheExpiration;
	
	/** The _path. */
	protected String _path;
	
	/** The _expiration. */
	protected int _expiration;
	
	/** The _data. */
	protected T _data;
	
	protected Cache() {
		
	}
	
	/**
	 * Instantiates a new cache.
	 *
	 * @param path the path
	 */
	protected Cache(final String path) {
		_path = path;
	}

	/**
	 * Instantiates a new cache.
	 *
	 * @param expiration the expiration
	 * @param path the path
	 */
	protected Cache(final int expiration, final String path) {
		_path = path;
		_expiration = expiration;
	}

	/**
	 * Load data.
	 *
	 * @return the t
	 * @throws E the e
	 */
	protected abstract T loadData() throws CacheException;

	/**
     * Retrieve configuration type cache.
     *
     * @return the t
     * @throws hn.com.tigo.ocep.exception.CacheException
     * @throws E the e
     */
	public T retrieve() throws CacheException {
		LOGGER.info("Loading cache data");
		if (_cacheExpiration == null || _cacheExpiration.before(Calendar.getInstance())) {
			LOGGER.info("Loading cache data due _cacheExpiration is null");
			_data = loadData();
			_cacheExpiration = Calendar.getInstance();
			_cacheExpiration.add(Calendar.MILLISECOND, _expiration);
		}

		LOGGER.info("Cache data returned");
		return _data;
	}

	
	/**
	 * Checks if is expired.
	 *
	 * @return true, if is expired
	 */
	public boolean isExpired() {

		boolean state = false;

		if (_cacheExpiration == null
				|| _cacheExpiration.before(Calendar.getInstance())) {
			_cacheExpiration = Calendar.getInstance();
			_cacheExpiration.add(Calendar.MILLISECOND, _expiration);

			state = true;
		}

		return state;
	}

	/**
	 * Reset.
	 */
	public void reset() {
		_cacheExpiration = Calendar.getInstance();
	}

}
