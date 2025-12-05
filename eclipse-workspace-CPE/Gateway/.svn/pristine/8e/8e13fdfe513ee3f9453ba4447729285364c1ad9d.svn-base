package hn.com.tigo.josm.gateway.test;

import org.junit.Test;

import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.order.AdditionalParameters;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.gateway.business.interceptor.GatewayInterceptor;

public class UserResponseTest extends AbstractTest{

	public UserResponseTest() throws Exception {
		super();		
	}
	
	
	@Test
	public void userResponseTest() throws GatewayException{
		
		
		_messageCache.getCacheMessage(361L, 0);
		
		LOGGER.info("Test for get User Response");

		GatewayInterceptor gatewayInterceptor = new GatewayInterceptor();
		MetaOrderRequest metaOrderRequest = new MetaOrderRequest();
		ComplexOrderRequest complexOrderRequest = new ComplexOrderRequest ();
		OrderRequestDetail  orderRequest = new OrderRequestDetail ();
		
		complexOrderRequest.getOrderRequestDetail().add(orderRequest);
		metaOrderRequest.setComplexOrderRequest(complexOrderRequest);		
		complexOrderRequest.setChannelId(1);
		
		orderRequest.setOrderType(EnumOrderType.PURCHASE);
		orderRequest.setQuantity(1);
		orderRequest.setProductId(361);
		orderRequest.setSubscriberId("97501274");
		AdditionalParameters additionalParameter = new AdditionalParameters();			
	
		additionalParameter.getParameter().add(setValueParameter("FROM", "TIGO"));
		additionalParameter.getParameter().add(setValueParameter("TO", "FYI"));
		additionalParameter.getParameter().add(setValueParameter("MESSAGE", "WELCOME"));			
		
		orderRequest.setAdditionalParameters(additionalParameter);
		gatewayInterceptor.setMessageCache(_messageCache);
		gatewayInterceptor.getUserResponse(metaOrderRequest, 0, 0, "MESSAGE", true);		
		
	}
	


}
