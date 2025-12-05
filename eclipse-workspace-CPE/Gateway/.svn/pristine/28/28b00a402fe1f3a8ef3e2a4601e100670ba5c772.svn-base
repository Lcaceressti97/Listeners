package hn.com.tigo.josm.gateway.test;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.MessageFormat;
import java.util.Iterator;
import java.util.Properties;
import java.util.UUID;
import java.util.Map.Entry;

import javax.ejb.EJB;
import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.interfaces.GatewayRemote;
import hn.com.tigo.josm.common.interfaces.MessageCacheRemote;
import hn.com.tigo.josm.common.order.Parameter;
import hn.com.tigo.josm.gateway.services.gateway.cache.MessageCache;
import hn.com.tigo.josm.gateway.services.gateway.cache.PolicyCache;

/**
 * The class AbstractTest contains the <Usage of this class> for PromotionEngine
 * project.
 *  
 *  
 */
public abstract class AbstractTest {
	
	/** The Constant LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(AbstractTest.class);
	
	/** The container. */
	private static EJBContainer container;
	
	protected static GatewayRemote _gatewayRemote;
	
	protected static MessageCacheRemote _messageCacheRemote;	
	
	protected static MessageCache _messageCache;
	
	protected static PolicyCache _policyCache;
	
	
	
	/** Attribute that determine the test parameters. */
	private  Properties _parametersProperties;


	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest() throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();	
		_gatewayRemote = (GatewayRemote) AbstractTest.container.getContext().lookup("java:global/Gateway/Gateway!hn.com.tigo.josm.common.interfaces.GatewayRemote");
		_messageCache = (MessageCache) AbstractTest.container.getContext().lookup("java:global/Gateway/MessageCache!hn.com.tigo.josm.gateway.services.gateway.cache.MessageCache");
		_messageCacheRemote = (MessageCacheRemote) AbstractTest.container.getContext().lookup("java:global/Gateway/MessageCache!hn.com.tigo.josm.common.interfaces.MessageCacheRemote");
		_policyCache = (PolicyCache) AbstractTest.container.getContext().lookup("java:global/Gateway/PolicyCache!hn.com.tigo.josm.gateway.services.gateway.cache.PolicyCache");
		factoryParametersProperties();
	
	}
	
	/**
	 * Gets the data request.
	 * 
	 * @param nameFile
	 *            the name file
	 * @param format
	 *            the format
	 * @return the data request
	 */
	@SuppressWarnings("resource")
	protected String getDataRequest(final String nameFile, final Boolean format) {

		String anyValue = null;

		try {
			final FileInputStream fileInputStream = new FileInputStream("./src/test/resources/services/".concat(
					nameFile).concat(".xml"));
			final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "utf-8"));
			final StringBuilder stringBuilder = new StringBuilder();

			while ((anyValue = bufferedReader.readLine()) != null) {
				stringBuilder.append(anyValue);
				stringBuilder.append("\n");
			}

			if (format) {
				anyValue = formatParameterFile(stringBuilder.toString());
			} else {
				anyValue = stringBuilder.toString();
			}

			LOGGER.info("\n".concat(anyValue));

		} catch (IOException e) {
			LOGGER.error("Failed to get data of the request ", e);
		}

		return anyValue;

	}
	
	/**
	 * Format parameter file.
	 * 
	 * @param strFile
	 *            the string file
	 * @return the string
	 */
	protected  String formatParameterFile(final String strFile) {

		final MessageFormat messageFormat = new MessageFormat(strFile);
		final Object[] args = new Object[_parametersProperties.entrySet().size()];
		final Iterator<Entry<Object, Object>> itr = _parametersProperties.entrySet().iterator();

		while (itr.hasNext()) {
			final Entry<Object, Object> element = itr.next();
			args[(Integer) element.getKey()] = element.getValue();
		}

		return messageFormat.format(args);

	}
	
	
	/**
	 * Factory properties parameters.
	 * 
	 * @return the properties
	 */
	private  Properties factoryParametersProperties() {

		_parametersProperties = new Properties();

		// channelId
				_parametersProperties.put(0, "1");
				// externalTransacionId
				_parametersProperties.put(1, "E".concat(UUID.randomUUID().toString()));
				// comment
				_parametersProperties.put(2, "Junit test Gateway");
				// subscriberId
				_parametersProperties.put(3, "97501274");
				// Generl Id
				_parametersProperties.put(4, "361");
				// quantity
				_parametersProperties.put(5, "1");
				// orderType
				_parametersProperties.put(6, "ACTIVATE");
				// additionalParameters key
				_parametersProperties.put(7, "FROM");
				// additionalParameters value
				_parametersProperties.put(8, "TEST");
				// product_family name
				_parametersProperties.put(9, "JUNIT PRODUCT FAMILY");
				// product_family description
				_parametersProperties.put(10, "JUNIT PRODUCT FAMILY TEST");
				// product name
				_parametersProperties.put(11, "JUNIT PRODUCT");
				// product description
				_parametersProperties.put(12, "JUNIT PRODUCT TEST");
				// Ip
				_parametersProperties.put(13, "localhost");
				// Transaction Id
				_parametersProperties.put(14, UUID.randomUUID().toString());
				// User
				_parametersProperties.put(15, "JUNIT TEST GATEWAY USER");
				// Policy name
				_parametersProperties.put(16, "JUNIT TEST POLICY NAME");
				// Policy instance name
				_parametersProperties.put(17, "TEST");
				// General Id
				_parametersProperties.put(18, "9000002");
				// IpAcl plugin
				//_parametersProperties.put(19, JNDI_IP_ACL_REMOTE);
				// SubscriberAcl plugin
			//	_parametersProperties.put(20, JNDI_SUBSCRIBER_ACL)
				//additionalParameters 
				_parametersProperties.put(19, "TO");
				//additionalParameters 
				_parametersProperties.put(20, "MESSAGE");
				// orderType
				_parametersProperties.put(21, "PURCHASE");
		

		return _parametersProperties;
	}
	
	protected Parameter setValueParameter(String key, String value){
		Parameter parameter = new Parameter();
		parameter.setKey(key);
		parameter.setValue(value);
		return parameter;
	}


}
