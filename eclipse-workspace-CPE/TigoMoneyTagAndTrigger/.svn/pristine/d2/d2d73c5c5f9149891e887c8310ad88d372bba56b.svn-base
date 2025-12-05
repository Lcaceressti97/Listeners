package hn.tigo.money.tag.trigger.util;

import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;

public class WhiteListParametersCache {
	private static LoadingCache<Integer, HashMap<String, String>> paramCache;
    static {
    	paramCache = CacheBuilder.newBuilder()
	       .maximumSize(2000)
	       .expireAfterWrite(1440, TimeUnit.MINUTES)
	       .build(
	           new CacheLoader<Integer, HashMap<String, String>>() {
        	@Override
			public HashMap<String, String> load(Integer id) throws Exception {
				return getWhiteListParameters();
			}
	           }
	       );  
    }
    public static LoadingCache<Integer, HashMap<String, String>> getLoadingCache() {
    	return paramCache;
    }
    
    public static HashMap<String, String> getWhiteListParameters() throws TagAndTriggerException {
    	final DataBaseMethods dbMethods = new DataBaseMethods();
		return dbMethods.extractTigoMoneyWhitelistParameters(); 
    }
}