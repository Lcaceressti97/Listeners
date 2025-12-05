package hn.com.tigo.ocep.cache;

import hn.com.tigo.ocep.common.util.NEConstant;
import hn.com.tigo.ocep.exception.CacheException;

import java.io.IOException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class AgentConfigurationCache extends Cache<FileConfigurationLoader> {

	private static final Log LOGGER = LogFactory.getFactory().getInstance(AgentConfigurationCache.class);
	
	protected FileConfigurationLoader _properties;
	
	public AgentConfigurationCache(final int expirationTime, final String path){
		super(expirationTime, path);
		_properties = new FileConfigurationLoader();
	}
	
	@Override
	protected FileConfigurationLoader loadData() throws CacheException{
		try {
			_properties.load(_path);
			_expiration = Integer.valueOf(_properties.getProperty(NEConstant.EXPIRATION_PROPERTY));
		} catch (IOException e) {
			LOGGER.error(e);
			throw new CacheException(e.getMessage(), e);
		}
		return _properties;
	}

}
