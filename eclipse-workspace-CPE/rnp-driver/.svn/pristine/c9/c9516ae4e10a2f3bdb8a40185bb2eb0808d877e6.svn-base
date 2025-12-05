package hn.com.tigo.josm.orchestrator.adapter.rnp.utils;

import java.lang.reflect.InvocationTargetException;

import javax.xml.soap.SOAPBody;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.log4j.Logger;

import hn.com.tigo.josm.orchestrator.adapter.rnp.dto.RnpInformation;

/**
 * The RpnDriverUtils is a class that provides static methods responsible of
 * read and transform XML service response to Java objJects.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 24/05/2019
 */
public final class RnpDriverUtils {
	
	private static final Logger LOGGER = Logger.getLogger(RnpDriverUtils.class);
	
	/**
	 * Construct method responsible to create the RpnDriverUtils.java object.
	 *
	 */
	private RnpDriverUtils() {
		
	}
	
	/**
	 * Method responsible to transform the response service in RNPInformation object.
	 * 
	 * @param body
	 * @return RnpInformation  object.
	 */
	public static RnpInformation generateOutputObject(SOAPBody body) {
		final RnpInformation rnpInformation = new RnpInformation();
		
		for(ElementResponseEnum enumResponseEnum : ElementResponseEnum.values()) {
			getValueFromResponse(body, rnpInformation, enumResponseEnum);
		}
		
		return rnpInformation;
	}
	
	/**
	 * Method responsible to gets the any value from XML service response.
	 * 
	 * @param body
	 * @param rnpInformation
	 * @param enumResponseEnum
	 */
	public static void getValueFromResponse(SOAPBody body, final RnpInformation rnpInformation,	ElementResponseEnum enumResponseEnum) {
		String value = "";
		if(body.getElementsByTagName(enumResponseEnum.getTagName()).item(0) != null) {
			value = body.getElementsByTagName(enumResponseEnum.getTagName()).item(0).getTextContent();
		}
		try {
			BeanUtils.setProperty(rnpInformation, enumResponseEnum.getOutputAtrributeName(), value);
		} catch (IllegalAccessException | InvocationTargetException e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

}
