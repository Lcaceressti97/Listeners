package hn.com.tigomoney.configuration.ws;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

import hn.com.tigo.adapter.dto.ParameterArray;
import hn.com.tigo.adapter.dto.ParameterType;
import hn.com.tigo.adapter.dto.TaskRequestType;
import hn.com.tigo.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.adapter.util.AdapterException;
import hn.com.tigo.josm.adapter.util.AdapterValidationType;
import hn.com.tigo.josm.adapter.util.ValidateRequest;
import hn.com.tigomoney.configuration.constans.TigoMoneyConfigurationConstants;
import hn.com.tigomoney.configuration.driver.QueryDriver;
import hn.com.tigomoney.configuration.driver.TigoMoneyConfigurationRequest;



@Stateless
@WebService(portName = "TigoMoneyQuery" , name="TigoMoneyQuery")
public class TigoMoneyQuery {

	/** The driver. */
	@EJB
	private QueryDriver driver;

	/**
	 * Method main responsible to execute TigoMoneyQuery task. This method
	 * executes queries to retrieve a single message to deliver at subscriber
	 * @param driver the driver.
	 * @return taskResponse is a object response with Code and Description attributes.
	 */
	 @WebMethod(operationName = "execute")
	public TaskResponseType execute(@WebParam(name = "request", targetNamespace="http://adapter.josm.tigo.com.hn/RequestType/V1") TaskRequestType arg) throws AdapterException  {
		 TaskResponseType response = new TaskResponseType();
		 final TigoMoneyConfigurationRequest request = new TigoMoneyConfigurationRequest();
			final String msisdn = ValidateRequest.getParameterValue(TigoMoneyConfigurationConstants.ATTRIBUTE_MSISDN, arg);
			final String productId = ValidateRequest.getParameterValue(TigoMoneyConfigurationConstants.ATTRIBUTE_PRODUCTID, arg);
			final String keyword = ValidateRequest.getParameterValue(TigoMoneyConfigurationConstants.ATTRIBUTE_KEYWORD, arg);
			ValidateRequest.validateParameter(TigoMoneyConfigurationConstants.ATTRIBUTE_MSISDN, msisdn, AdapterValidationType.NUMERIC, true);
			ValidateRequest.validateParameter(TigoMoneyConfigurationConstants.ATTRIBUTE_PRODUCTID, productId, AdapterValidationType.NUMERIC, true);
			ValidateRequest.validateParameter(TigoMoneyConfigurationConstants.ATTRIBUTE_KEYWORD, keyword, AdapterValidationType.ALFANUMERIC, true);
			request.setMsisdn(Long.parseLong(msisdn));
			request.setProductID(Long.parseLong(productId));
			request.setKeyword(keyword);
			request.setParameters(sendParams(arg));
			response=driver.executeQueries(request);
		return response;
	}

	 /**
	 * Send parameters. Convert a TaskRequestType parameters to a ParameterArray object.
	 * @param taskType is a object response with the necessary parameters what we need to send to driver
	 * @return ParameterArray a simplified array object with the parameters to consume
	 */
	private ParameterArray sendParams(final TaskRequestType taskType) {
		ParameterArray array = new ParameterArray();
		for (ParameterType param : taskType.getParameters().getParameter()) {
			array.getParameter().add(param);
		}
		return array;
	}
}