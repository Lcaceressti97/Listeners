package hn.com.tigo.josm.tigoapi.util;

import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;

import javax.xml.stream.FactoryConfigurationError;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

import com.tigo.xmlns.mfs.getontheflybalanceresponse.v1.schema.GetOnTheFlyBalanceResponse.ResponseBody;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;

/**
 * The Class ResponseUtil returns the response structure of CPE (TaskResponseType).
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 13/10/2018
 */
public class ResponseUtil {

	/**
	 * Instantiates a new response util.
	 */
	private ResponseUtil(){
	}

	/**
	 * Method responsible to build the response for the service.
	 *
	 * @param responseCode the response code
	 * @param responseDescription the response description
	 * @param param the param
	 * @return the task response type
	 */
	public static TaskResponseType createResponse(final int responseCode,final String responseDescription, final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(responseCode);
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}
	
	/**
	 * Generate parameter.
	 * @param name the name
	 * @param value the value
	 * @return the parameter type
	 */
	public static  ParameterType generateParam(final String name, final String value) {
		ParameterType newParam = new ParameterType();
		newParam.setName(name);
		newParam.setValue(value);
		return newParam;
	}

	/**
	 * Process on the fly values.
	 * @param responseBody the response body
	 * @return the parameter array
	 */
	public static ParameterArray processOnTheFlyValues(final ResponseBody responseBody) {
		ParameterArray parameters = new ParameterArray();
		if(responseBody != null){
			//REFERENCE
			parameters.getParameter().add(ResponseUtil.generateParam(ConstansOnTheFlyBalance.ON_THE_FLY_REFERENCE_PARAM, responseBody.getReference()));
			//DATE
			parameters.getParameter().add(ResponseUtil.generateParam(ConstansOnTheFlyBalance.ON_THE_FLY_DATE_PARAM, responseBody.getDate()));
			//STATUS
			parameters.getParameter().add(ResponseUtil.generateParam(ConstansOnTheFlyBalance.ON_THE_FLY_STATUS_PARAM, responseBody.getStatus()));
			//AMOUNT
			parameters.getParameter().add(ResponseUtil.generateParam(ConstansOnTheFlyBalance.ON_THE_FLY_AMOUNT_PARAM, responseBody.getAmount()));
			//SUBSCRIBER_ACCOUNT
			parameters.getParameter().add(ResponseUtil.generateParam(ConstansOnTheFlyBalance.ON_THE_FLY_SUBSCRIBER_ACCOUNT_PARAM, responseBody.getSusbcriberAccount()));
		}
		return parameters;
	}
	
	/**
	 * Gets the tag response.
	 *
	 * @param resultStr the result str
	 * @param tagResponse the tag response
	 * @return the tag response
	 * @throws FactoryConfigurationError the factory configuration error
	 * @throws XMLStreamException the XML stream exception
	 */
	public static XMLStreamReader getTagResponse(final String resultStr, final String tagResponse) throws XMLStreamException {
		XMLInputFactory xif = XMLInputFactory.newFactory();
		ByteArrayInputStream in=new ByteArrayInputStream(resultStr.getBytes(Charset.forName("UTF-8")));
		XMLStreamReader xsr = xif.createXMLStreamReader(in);
		xsr.nextTag();
		while (!xsr.getLocalName().equals(tagResponse)) {
			xsr.nextTag();
		}
		return xsr;
	}
}
