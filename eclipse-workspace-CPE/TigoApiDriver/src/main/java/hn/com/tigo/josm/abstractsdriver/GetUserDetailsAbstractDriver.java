package hn.com.tigo.josm.abstractsdriver;

import java.io.IOException;
import java.io.StringReader;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.constans.ConstansGetUserDetails;
import hn.com.tigo.josm.constans.TigoApiDriverConstants;
import hn.com.tigo.josm.http.HttpConnector;
import hn.com.tigo.josm.tigoapi.util.ResponseUtil;
import hn.com.tigo.josm.tigoapi.util.TigoApiUtil;
import hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsresponse.v1.schema.GetUserDetailsResponse;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.MessageFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.apache.log4j.Logger;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.tigo.xmlns.responseheader.v3.GeneralResponseType;


/**
 * The Class GetUserDetailsAbstractDriver defines the drivers operations instance TigoApiDriver project.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 2/10/2018
 */
public abstract class  GetUserDetailsAbstractDriver<T> {

	protected static final transient Logger LOGGER = Logger.getLogger(GotoMarketExecuterAbstractDriver.class);
	protected static MessageFactory messageFactory = ObjectFactoryCache.getInstance().getMessageFactory();
	protected HttpConnector httpConnector;
	private static final JAXBContext CONTEXT_RESPONSE = initContextResponse();
	protected static final DocumentBuilderFactory DOCUMENT_BUILDER= DocumentBuilderFactory.newInstance();

	/**
	 * Return a new instance JAXBContext response class.
	 * 
	 * @return JAXBContext
	 */
	private static JAXBContext initContextResponse() {
		JAXBContext context = null;
		try {
			context = JAXBContext.newInstance(GetUserDetailsResponse.class,GeneralResponseType.class);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(),e);
		}
		return context;
	}

	/**
	 * Generate response.
	 *
	 * @param resultStr the result str
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType generateResponse(final String resultStr) throws AdapterException{
		TaskResponseType response = null;
		GetUserDetailsResponse resultService= null;
		final DocumentBuilder builder;
		try{
			Unmarshaller unmarshaller = CONTEXT_RESPONSE.createUnmarshaller();
			String description=null;
			if (resultStr.contains(ConstansGetUserDetails.FAULT_TAG)){
				builder = DOCUMENT_BUILDER.newDocumentBuilder();
				StringReader sr = new StringReader(resultStr);
				InputSource is = new InputSource(sr);
				final Document document = builder.parse(is);
				final NodeList nodes = document.getElementsByTagName(ConstansGetUserDetails.BODY_TAG);
				for (int i = 0; i < nodes.getLength(); i++) {
					final Node node = nodes.item(i);
					description = getDescription(node);
				}
				response=TigoApiUtil.errorToTaskResponse(description);
			}else{
				XMLStreamReader xsr = ResponseUtil.getTagResponse(resultStr,ConstansGetUserDetails.TAG_NAME_RESPONSE);
				JAXBElement<GetUserDetailsResponse> jb = unmarshaller.unmarshal(xsr, GetUserDetailsResponse.class);
				resultService=jb.getValue();
				xsr.close();
				response = TigoApiUtil.toTaskResponse(resultService);
			}
		}catch(DOMException |XMLStreamException | JAXBException | ParserConfigurationException | SAXException | IOException e){
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,e.getMessage(), TigoApiDriverConstants.ERROR_CODE_CATCH, e);
		} 
		return response;
	}

	/**
	 * Gets the description.
	 *
	 * @param node the node
	 * @return the description
	 */
	private String getDescription(final Node node) {
		String description=null;
		if (node.getNodeType() == Node.ELEMENT_NODE) {
			final Element element = (Element) node;
			description= getTagValue(ConstansGetUserDetails.DESCRIPTION, element);
		}
		return description;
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
	 * Method that allows to execute a specific driver.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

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
