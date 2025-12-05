package hn.com.tigo.josm.tigoapi.util;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.constans.ConstansGetUserDetails;
import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;
import hn.com.tigo.josm.constans.ConstansTagAndTrigger;
import hn.com.tigo.josm.constans.ConstantsGotoMarket;
import hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsrequest.v1.schema.GetUserDetailsRequest;
import hn.tigo.money.tag.trigger.service.Execute;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

import org.apache.log4j.Logger;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import _17._159._168._192.Consultar;

import com.tigo.xmlns.mfs.getontheflybalancerequest.v1.schema.GetOnTheFlyBalanceRequest;

/**
 * The Class AbstractDriverUtil.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 14/10/2018
 */
public class AbstractDriverUtil {
	private static final Map<String, String> TARGET_SPACE=getNamespaces();
	private static final transient Logger LOGGER = Logger.getLogger(AbstractDriverUtil.class);
	private static final JAXBContext CONTEXT_REQUEST = initContextRequest();
	private static final DocumentBuilderFactory DOCUMENT_BUILDER= DocumentBuilderFactory.newInstance();

	/**
	 * Instantiates a new abstract driver util.
	 */
	private AbstractDriverUtil(){

	}

	/**
	 * Return a new instance JAXBContext request class.
	 * 
	 * @return JAXBContext
	 */
	private static JAXBContext initContextRequest() {
		JAXBContext context = null;
		try {
			context = JAXBContext.newInstance(GetOnTheFlyBalanceRequest.class, Execute.class, Consultar.class);
			context = JAXBContext.newInstance(GetOnTheFlyBalanceRequest.class, Execute.class, Consultar.class, GetUserDetailsRequest.class);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(),e);
		}
		return context;
	}


	/**
	 * Gets the namespaces.
	 *
	 * @return the namespaces
	 */
	private static Map<String, String> getNamespaces(){
		Map<String, String> map= new HashMap<String, String>();
		map.put(ConstansOnTheFlyBalance.METHOD, ConstansOnTheFlyBalance.NAMESPACE_OFB);
		map.put(ConstansTagAndTrigger.METHOD,ConstansTagAndTrigger.NAMESPACE_TT_URI);
		map.put(ConstantsGotoMarket.METHOD,ConstantsGotoMarket.NAMESPACE_GOTO_MARKET);
		map.put(ConstansGetUserDetails.METHOD, ConstansGetUserDetails.NAMESPACE_GET_USER_DETAIL);
		return map;
	}

	/**
	 * Gets a document from a driver type and operation specific.
	 *
	 * @param <A>
	 *            the generic type
	 * @param genericType
	 *            the generic type
	 * @param operationClass
	 *            the operation class
	 * @param nameMethod
	 *            the name method
	 * @return the document
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static <A> Document getDocument(final A genericType,final Class<A> operationClass, final String nameMethod)throws AdapterException {
		Document document = null;
		try {
			DOCUMENT_BUILDER.setNamespaceAware(true);
			document = DOCUMENT_BUILDER.newDocumentBuilder().newDocument();
			final Marshaller marshaller = CONTEXT_REQUEST.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			final JAXBElement<A> jaxbElement = new JAXBElement<A>(new QName(TARGET_SPACE.get(nameMethod), nameMethod, ConstansOnTheFlyBalance.PREFIX_JAX_ELEMENT), operationClass, genericType);
			marshaller.marshal(jaxbElement, document);
		} catch (JAXBException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,e.getMessage());
		} catch (ParserConfigurationException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,e.getMessage());
		}
		return document;
	}

	/**
	 * Gets the request.
	 * @param <T>
	 *
	 * @param genericType the generic type
	 * @param operationClass the operation class
	 * @param nameMethod the name method
	 * @return the request
	 * @throws AdapterException the adapter exception
	 */
	public static <T> String getRequest(final T genericType, Class<T> operationClass,final String nameMethod) throws AdapterException {
		String result = null;
		final ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try {
			final SOAPMessage soapMessage = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage();
			final SOAPEnvelope soapEnvelope = soapMessage.getSOAPPart().getEnvelope();
			final SOAPBody soapBody = soapEnvelope.getBody();
			final Document requestDoc = AbstractDriverUtil.getDocument(genericType,operationClass, nameMethod);
			final NodeList nodelist = requestDoc.getChildNodes();
			for (int i = 0; i < nodelist.getLength(); i++) {
				final Node node = soapBody.getOwnerDocument().importNode(nodelist.item(i), true);
				soapBody.appendChild(node);
			}
			soapMessage.writeTo(baos);
			result = new String(baos.toByteArray(), StandardCharsets.UTF_8);
		} catch (DOMException | SOAPException | IOException e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,
					e.getMessage());
		} finally {
			try {
				baos.close();
			} catch (IOException e) {
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,e.getMessage());
			}
		}
		return result;
	}
}
