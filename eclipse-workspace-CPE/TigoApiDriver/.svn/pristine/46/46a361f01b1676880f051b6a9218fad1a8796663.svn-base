package hn.com.tigo.josm.abstractsdriver;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;
import hn.com.tigo.josm.http.HttpConnector;
import hn.com.tigo.josm.tigoapi.util.GetOnTheFlyBalanceUtil;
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

import com.tigo.xmlns.mfs.getontheflybalanceresponse.v1.schema.GetOnTheFlyBalanceResponse;

/**
 * The Class ExistsOnTheFlyAbstractDriver, defines the drivers operations instance TigoApiDriver project.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 13/10/2018
 */
public abstract class ExistsOnTheFlyAbstractDriver<T> {

	protected static final transient Logger LOGGER = Logger.getLogger(ExistsOnTheFlyAbstractDriver.class);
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
			context = JAXBContext.newInstance(GetOnTheFlyBalanceResponse.class);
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
		GetOnTheFlyBalanceResponse resultService= null;
		ParameterArray params = new ParameterArray();
		try{
			//Obteniendo el objeto response
			XMLStreamReader xsr = ResponseUtil.getTagResponse(resultStr,ConstansOnTheFlyBalance.TAG_NAME_RESPONSE);
			Unmarshaller unmarshaller = CONTEXT_RESPONSE.createUnmarshaller();
			JAXBElement<GetOnTheFlyBalanceResponse> jb = unmarshaller.unmarshal(xsr, GetOnTheFlyBalanceResponse.class);
			xsr.close();
			resultService=jb.getValue();
			//Evaluando si la respuesta es exitosa
			boolean hasOnTheFly = GetOnTheFlyBalanceUtil.evaluateOnTheFly(resultService.getResponseHeader());
			if(hasOnTheFly){
				params = ResponseUtil.processOnTheFlyValues(resultService.getResponseBody());
			}
			//COLOCANDO LA RESPUESTA DE SI TIENE O NO ON THE FLY
			ParameterType param = new ParameterType();
			param.setName(ConstansOnTheFlyBalance.ON_THE_FLY_RESPONSE_PARAM);
			param.setValue(String.valueOf(hasOnTheFly));
			params.getParameter().add(param);
			//GENERANDO LA RESPUESTA FINAL
			responseDriver = ResponseUtil.createResponse(ConstansOnTheFlyBalance.SUCCESS_RESPONSE_CODE, ConstansOnTheFlyBalance.SUCCESS_RESPONSE_MESSAGE, params);
		}catch(DOMException |XMLStreamException | JAXBException e){
			LOGGER.error(e.getMessage(), e);
			ParameterType param = new ParameterType();
			param.setName(ConstansOnTheFlyBalance.ON_THE_FLY_RESPONSE_PARAM);
			param.setValue(String.valueOf(Boolean.FALSE));
			params.getParameter().add(param);
			responseDriver = ResponseUtil.createResponse(ConstansOnTheFlyBalance.SUCCESS_RESPONSE_CODE, ConstansOnTheFlyBalance.SUCCESS_RESPONSE_MESSAGE, params);
		}
		GetOnTheFlyBalanceUtil.validateErrorPlatform(responseDriver);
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
