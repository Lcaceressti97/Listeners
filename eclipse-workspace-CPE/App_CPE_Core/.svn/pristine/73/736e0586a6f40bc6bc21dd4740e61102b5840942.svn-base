package hn.com.tigo.ocep.common.util;

public class PropertiesCommon extends ConfigurationLoader{
    
    public static final String CONNECTION_TIMEOUT = "connectionTimeOut.ws";
    public static final String READ_TIMEOUT = "readTimeOut.ws";
    public static final String FAILOVER = "failover";
    public static final String THROUGHPUT = "throughput";
    public static final String RETRY_ATTEMPTS = "retry.retryAttempts";
    
    private static PropertiesCommon loader = new PropertiesCommon();
    
    private PropertiesCommon(){       
    }
    
    public static PropertiesCommon getInstance(){
        return loader;
    }
}