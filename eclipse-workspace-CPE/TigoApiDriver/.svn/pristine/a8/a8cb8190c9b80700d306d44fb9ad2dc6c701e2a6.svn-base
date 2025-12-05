package hn.com.tigo.josm.abstractsdriver;


import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.constans.ConstantsGotoMarket;
import hn.com.tigo.josm.http.HttpConnector;
import hn.com.tigo.josm.tigoapi.util.ResponseUtil;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.soap.MessageFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

import org.apache.log4j.Logger;
import org.w3c.dom.DOMException;

import _17._159._168._192.ConsultarResponse;
import _17._159._168._192.Items;

/**
 * The Class GotoMarketExecuterAbstractDriver, defines the drivers operations instance TigoApiDriver project.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 14/10/2018
 */
public abstract class GotoMarketExecuterAbstractDriver<T> {

	protected static final transient Logger LOGGER = Logger.getLogger(GotoMarketExecuterAbstractDriver.class);
	protected static MessageFactory messageFactory = ObjectFactoryCache.getInstance().getMessageFactory();
	protected HttpConnector httpConnector;
	private static final JAXBContext CONTEXT_RESPONSE = initContextResponse();

	/**
	 * Return a new instance JAXBContext response class.
	 * 
	 * @return JAXBContext
	 */
	private static JAXBContext initContextResponse() {
		JAXBContext context = null;
		try {
			context = JAXBContext.newInstance(ConsultarResponse.class);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(),e);
		}
		return context;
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
	 * Generate response.
	 *
	 * @param resultStr the result str
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType generateResponse(final String resultStr) throws AdapterException{
		TaskResponseType responseDriver = null;
		ConsultarResponse resultService= null;
		ParameterArray params = new ParameterArray();
		try{
			//Obteniendo el objeto response
			XMLStreamReader xsr = ResponseUtil.getTagResponse(resultStr,ConstantsGotoMarket.TAG_NAME_RESPONSE);
			Unmarshaller unmarshaller = CONTEXT_RESPONSE.createUnmarshaller();
			JAXBElement<ConsultarResponse> jb = unmarshaller.unmarshal(xsr, ConsultarResponse.class);
			xsr.close();
			resultService=jb.getValue();
			//OBTENIENDO EL LISTADO DE VALORES DE RESPUESTA
			StringBuilder builder = new StringBuilder();
			for (Items item : resultService.getReturn()) {
				builder.append(item.getCode()).append("#").append(item.getMessage()).append(",");
			}
			String result = builder.toString();
			result = result.substring(0, result.length()-1);
			//COLOCANDO LA RESPUESTA EN LOS PARAMETROS.
			ParameterType param = new ParameterType();
			param.setName(ConstantsGotoMarket.GO_TO_MARKET_RESPONSE_PARAM);
			param.setValue(result);
			params.getParameter().add(param);
			responseDriver = ResponseUtil.createResponse(ConstantsGotoMarket.SUCCESS_RESPONSE_CODE, ConstantsGotoMarket.SUCCESS_RESPONSE_MESSAGE, params);
		}catch(DOMException |XMLStreamException | JAXBException  e){
			LOGGER.error(e.getMessage(), e);
			responseDriver = ResponseUtil.createResponse(ConstantsGotoMarket.CODE_ERROR,ConstantsGotoMarket.ERROR_RESPONSE_MESSAGE_GOTOMARKET, null);
		}
		if(responseDriver.getResponseCode() != 0){
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, responseDriver.getResponseDescription(), String.valueOf(responseDriver.getResponseCode()), null);
		}
		return responseDriver;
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
