package hn.com.tigo.josm.gateway.test;

import org.junit.Test;

import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.order.EnumOrderType;

public class ComplexOrderTest extends AbstractTest{
	
	

	public ComplexOrderTest() throws Exception {
		super();		
	}
	
	
	
	@Test
	public void complexOrderTest() throws GatewayException{
		LOGGER.info("Executing complex order test");		

		//Cargar 2 veces en cache el producto a utilizar en Complex Order!
		_policyCache.getCachePolicies(361, EnumOrderType.ACTIVATE );
		_policyCache.getCachePolicies(361, EnumOrderType.ACTIVATE );
		
		RawSoapClient.processRequest("http://localhost:7001/ExecuteComplexOrder/ExecuteComplexOrderService?wsdl", 
				getDataRequest("ComplexOrderRequest", Boolean.TRUE));
	}	


}
