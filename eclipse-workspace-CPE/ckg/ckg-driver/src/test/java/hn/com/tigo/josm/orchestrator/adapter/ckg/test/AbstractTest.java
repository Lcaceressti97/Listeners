package hn.com.tigo.josm.orchestrator.adapter.ckg.test;

import java.util.HashMap;
import java.util.Map;

import javax.xml.soap.SOAPException;

import org.apache.log4j.Logger;
import org.junit.BeforeClass;

import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.CkgDriver;

public class AbstractTest {

	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	protected static CkgDriver driver;

	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDriver.class);

	@BeforeClass
	public static void config() throws SOAPException {
		EjbContainerContext.INSTANCE.getContainer();
		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "text/xml; charset=utf-8");
		httpProperties.put("Connection", "Keep-Alive");
		driver = new CkgDriver("http://192.168.128.105:8003/CKG/PS/CKGService?wsdl");
	}

}
