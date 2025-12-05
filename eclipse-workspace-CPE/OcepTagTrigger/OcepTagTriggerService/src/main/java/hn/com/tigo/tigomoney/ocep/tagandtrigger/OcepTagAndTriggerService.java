package hn.com.tigo.tigomoney.ocep.tagandtrigger;

import hn.com.tigo.tigomoney.ocep.tagandtrigger.driver.OcepTagAndTriggerDriver;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.OrderResponse;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.SimpleOrderRequest;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.xml.ws.RequestWrapper;
import javax.xml.ws.ResponseWrapper;
import javax.xml.ws.Action;

/**
 * The Class OcepTagAndTriggerService.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 14/12/2018
*/
@Stateless
@WebService(portName = "OcepTagAndTriggerService" , name="OcepTagAndTriggerService")
public class OcepTagAndTriggerService {

	@EJB
	private OcepTagAndTriggerDriver driver;

    /**
     * Transfer product.
     *
     * @param simpleOrderRequest the simple order request
     * @return the order response
     */
    @WebMethod
    @WebResult(name = "simpleOrderResponse", targetNamespace = "")
    @RequestWrapper(localName = "transferProduct", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.TransferProduct")
    @ResponseWrapper(localName = "transferProductResponse", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", className = "hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.TransferProductResponse")
    @Action(input = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/transferProductRequest", output = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1/Order/transferProductResponse")
    public OrderResponse transferProduct(@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1")
        SimpleOrderRequest simpleOrderRequest) {
		OrderResponse response= new OrderResponse();
		response=driver.getResponse(simpleOrderRequest);
		return response;
	}
}
