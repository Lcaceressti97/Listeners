package hn.com.tigo.josm.abstractsdriver;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.constans.ConstansTagAndTrigger;
import hn.com.tigo.josm.constans.TigoApiDriverConstants;
import hn.com.tigo.josm.http.HttpConnector;
import hn.com.tigo.josm.tigoapi.util.ResponseUtil;

import java.io.IOException;
import java.io.StringReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.MessageFactory;

import org.apache.log4j.Logger;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/**
 * The Class TTAbstractDriver, defines the drivers operations instance TigoApiDriver project.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 2/10/2018
 */
public abstract class TTAbstractDriver<T> {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(TTAbstractDriver.class);

	/** The message factory. */
	protected static MessageFactory messageFactory = ObjectFactoryCache.getInstance().getMessageFactory();

	/** The http connector. */
	protected HttpConnector httpConnector;

	/**
	 * The {@link DocumentBuilderFactory} instance, it's used for create a
	 * {@link Document} objects from a specific XML string.
	 */
	protected static final DocumentBuilderFactory DOCUMENT_BUILDER= DocumentBuilderFactory.newInstance();


	/**
	 * Method that allows to execute a specific driver.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;


	/**
	 * Generate a response for a CPE's adapter compliance.
	 *
	 * @param serviceResponse the service response
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	protected TaskResponseType generateResponse(final String serviceResponse) throws AdapterException {
		final TaskResponseType taskResponseType = new TaskResponseType();
		final DocumentBuilder builder;
		String txid=null;
		String code =null;
		String message=null;
		ParameterArray arrayParam = new ParameterArray();
		try {
			builder = DOCUMENT_BUILDER.newDocumentBuilder();
			StringReader sr = new StringReader(serviceResponse);
			InputSource is = new InputSource(sr);
			final Document document = builder.parse(is);
			final NodeList nodes = document.getElementsByTagName(ConstansTagAndTrigger.TAG_NAME_BODY);
			for (int i = 0; i < nodes.getLength(); i++) {
				final Node node = nodes.item(i);
				if (node.getNodeType() == Node.ELEMENT_NODE) {
					final Element element = (Element) node;
					code = getTagValue(ConstansTagAndTrigger.TAG_CODE, element);
					message = getTagValue(ConstansTagAndTrigger.TAG_MESSAGE, element);
					txid = getTagValue(ConstansTagAndTrigger.TAG_TRXID, element);
				}
			}
			if (code!= null){
				if (code.equals(ConstansTagAndTrigger.CODE_SUCESS_TT)){
					taskResponseType.setResponseCode(0);
					taskResponseType.setResponseDescription(ConstansTagAndTrigger.OPERATION_SUCCESS);
					arrayParam.getParameter().add(ResponseUtil.generateParam(ConstansTagAndTrigger.NAME_CODE_SERVICE_REPONSE, code));
					arrayParam.getParameter().add(ResponseUtil.generateParam(ConstansTagAndTrigger.NAME_MESSAGE_SERVICE_REPONSE, message));
					arrayParam.getParameter().add(ResponseUtil.generateParam(ConstansTagAndTrigger.NAME_TXID_SERVICE_REPONSE, txid));
					taskResponseType.setParameters(arrayParam);
				}else{
					throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,message, code, null);
				}

			} else {
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,TigoApiDriverConstants.FAILURE, TigoApiDriverConstants.ERROR_CODE_NODATA, null);
			}
		} catch (ParserConfigurationException | SAXException | IOException |DOMException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,e.getMessage(), TigoApiDriverConstants.ERROR_CODE_CATCH, e);
		}
		return taskResponseType;
	}


	/**
	 * Method responsible to get the tag value to element.
	 *
	 * @param tagName
	 *            the tag name
	 * @param element
	 *            the element
	 * @return the tag value
	 */
	private static String getTagValue(final String tagName,final Element element) {
		final Node tagNode = element.getElementsByTagName(tagName).item(0);
		if (tagNode == null) {
			return null;
		}
		final NodeList nodes = tagNode.getChildNodes();
		final Node node = nodes.item(0);
		return node.getNodeValue();
	}

	/**
	 * Sets the http connector.
	 *
	 * @param httpConnector
	 *            the new http connector
	 */
	public void setHttpConnector(final HttpConnector httpConnector) {
		this.httpConnector = httpConnector;
	}
}
