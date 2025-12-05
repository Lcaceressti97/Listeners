package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.component.interfaces.MessageBundleComponent;
import hn.com.tigo.josm.component.interfaces.MessageBundleService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 *
 * EJB class that consumes the web service that manage the operations of the
 * Message Bundles.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 30/05/2016 15:32:51
 *
 */
@Stateless(name = "MessageBundleEjb", mappedName = "ejb/MessageBundleEjb")
@LocalBean
public class MessageBundleEjb extends AbstractConsumerEjb<MessageBundleComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(MessageBundleEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = MessageBundleEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public MessageBundleEjb() {
	}

	/**
	 * Gets all the messages from the service.
	 *
	 * @param partitionFile
	 *            the partition file
	 * @return the response with the list.
	 * @throws CacheException
	 */
	public JOSMResponse getMessageBundle(final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getMessageBundles(partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;

	}

	/**
	 * Creates a new message using the service.
	 *
	 * @param messageText
	 *            the text of the message
	 * @param messageFrom
	 *            the from of the message
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation.
	 * @throws CacheException
	 */
	public JOSMResponse createMessagBundle(final String messageText, final String messageFrom, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().createMessageBundle(messageText.trim(), messageFrom.trim(), partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;

	}

	/**
	 * Edits a message using the service.
	 *
	 * @param idMessage
	 *            the id of the message
	 * @param messageText
	 *            the text of the message
	 * @param messageFrom
	 *            the from of the message
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 */
	public JOSMResponse editMessagBundle(final String idMessage, final String messageText, final String messageFrom, final String partitionFile)
			throws CacheException {

		final JOSMResponse resp = getPort().editMessageBundle(idMessage.trim(), messageText.trim(), messageFrom.trim(), partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Deletes a message using the service.
	 *
	 * @param idMessage
	 *            the id of the message
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 */
	public JOSMResponse deleteMessagBundle(final String idMessage, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().deleteMessageBundle(idMessage, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public MessageBundleComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.MESSAGE_BUNDLE_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = MessageBundleService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final MessageBundleService service = new MessageBundleService(url);
		final MessageBundleComponent port = service.getMessageBundleImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
