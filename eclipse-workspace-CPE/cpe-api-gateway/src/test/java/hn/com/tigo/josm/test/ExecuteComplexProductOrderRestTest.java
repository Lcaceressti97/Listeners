package hn.com.tigo.josm.test;


import java.io.IOException;

import javax.ejb.embeddable.EJBContainer;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.junit.Test;

import hn.com.tigo.josm.gateway.services.rest.ActivateProductRest;
import hn.com.tigo.josm.gateway.services.rest.DeactivateProductRest;
import hn.com.tigo.josm.gateway.services.rest.ExecuteComplexProductOrderRest;
import hn.com.tigo.josm.gateway.services.rest.LoanProductRest;
import hn.com.tigo.josm.gateway.services.rest.PurchaseProductRest;
import hn.com.tigo.josm.gateway.services.rest.SellProductRest;
import hn.com.tigo.josm.gateway.services.rest.TransferProductRest;

public class ExecuteComplexProductOrderRestTest {


	/** Attribute that determine a Constant of LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(ExecuteComplexProductOrderRestTest.class);

	/** Attribute that determine container. */
	protected static EJBContainer container;
	
	public ExecuteComplexProductOrderRestTest() {
		container = EjbContainerContext.INSTANCE.getContainer();
	}
	
	@Test
	public void activateProductTest() throws IOException {
		String str = "{\r\n" + 
				"  \"channelId\" : 1,\r\n" + 
				"  \"subscriberId\": \"95911080\",\r\n" + 
				"  \"productId\": 131,\r\n" + 
				"  \"quantity\": 1,\r\n" + 
				"  \"externalTransacionId\": \"XXXXXXXX\",\r\n" + 
				"  \"additionalParameters\": {\r\n" + 
				"    \"parameter\": [\r\n" + 
				"      {\r\n" + 
				"        \"key\": \"SMSTOKEN\",\r\n" + 
				"        \"value\": \"consulta\"\r\n" + 
				"      }\r\n" + 
				"    ]\r\n" + 
				"  }\r\n" + 
				"}";
		ActivateProductRest activateProductRest = new ActivateProductRest();
		HttpServletRequest httpServletRequest = null;
		String response = activateProductRest.execute(httpServletRequest, str);
	
		System.out.println(response);
	}
	
	@Test
	public void deactivateProductTest() throws IOException {
		String str = "";
		DeactivateProductRest deactivateProductRest = new DeactivateProductRest();
		HttpServletRequest httpServletRequest = null;
		String response = deactivateProductRest.execute(httpServletRequest, str);
	
		System.out.println(response);
	}
	
	@Test
	public void transferProductTest() throws IOException {
		String str = "{\r\n" + 
				"  \"channelId\" : 1,\r\n" + 
				"  \"subscriberId\": \"95911080\",\r\n" + 
				"  \"productId\": 131,\r\n" + 
				"  \"quantity\": 1,\r\n" + 
				"  \"externalTransacionId\": \"XXXXXXXX\",\r\n" + 
				"  \"additionalParameters\": {\r\n" + 
				"    \"parameter\": [\r\n" + 
				"      {\r\n" + 
				"        \"key\": \"SMSTOKEN\",\r\n" + 
				"        \"value\": \"consulta\"\r\n" + 
				"      }\r\n" + 
				"    ]\r\n" + 
				"  }\r\n" + 
				"}";
		TransferProductRest transferProductRest = new TransferProductRest();
		HttpServletRequest httpServletRequest = null;
		String response = transferProductRest.execute(httpServletRequest, str);
	
		System.out.println(response);
	}
	
	@Test
	public void loanProductTest() throws IOException {
		String str = "{\r\n" + 
				"  \"channelId\" : 1,\r\n" + 
				"  \"subscriberId\": \"95911080\",\r\n" + 
				"  \"productId\": 131,\r\n" + 
				"  \"quantity\": 1,\r\n" + 
				"  \"externalTransacionId\": \"XXXXXXXX\",\r\n" + 
				"  \"additionalParameters\": {\r\n" + 
				"    \"parameter\": [\r\n" + 
				"      {\r\n" + 
				"        \"key\": \"SMSTOKEN\",\r\n" + 
				"        \"value\": \"consulta\"\r\n" + 
				"      }\r\n" + 
				"    ]\r\n" + 
				"  }\r\n" + 
				"}";
		LoanProductRest loanProductRest = new LoanProductRest();
		HttpServletRequest httpServletRequest = null;
		String response = loanProductRest.execute(httpServletRequest, str);
	
		System.out.println(response);
	}
	
	@Test
	public void purchaseProductTest() throws IOException {
		String str = "{\r\n" + 
				"  \"channelId\" : 1,\r\n" + 
				"  \"subscriberId\": \"95911080\",\r\n" + 
				"  \"productId\": 131,\r\n" + 
				"  \"quantity\": 1,\r\n" + 
				"  \"externalTransacionId\": \"XXXXXXXX\",\r\n" + 
				"  \"additionalParameters\": {\r\n" + 
				"    \"parameter\": [\r\n" + 
				"      {\r\n" + 
				"        \"key\": \"SMSTOKEN\",\r\n" + 
				"        \"value\": \"consulta\"\r\n" + 
				"      }\r\n" + 
				"    ]\r\n" + 
				"  }\r\n" + 
				"}";
		PurchaseProductRest purchaseProductRest = new PurchaseProductRest();
		HttpServletRequest httpServletRequest = null;
		String response = purchaseProductRest.execute(httpServletRequest, str);
	
		System.out.println(response);
	}
	
	@Test
	public void sellProductTest() throws IOException {
		String str = "{\r\n" + 
				"  \"channelId\" : 1,\r\n" + 
				"  \"subscriberId\": \"95911080\",\r\n" + 
				"  \"productId\": 131,\r\n" + 
				"  \"quantity\": 1,\r\n" + 
				"  \"externalTransacionId\": \"XXXXXXXX\",\r\n" + 
				"  \"additionalParameters\": {\r\n" + 
				"    \"parameter\": [\r\n" + 
				"      {\r\n" + 
				"        \"key\": \"SMSTOKEN\",\r\n" + 
				"        \"value\": \"consulta\"\r\n" + 
				"      }\r\n" + 
				"    ]\r\n" + 
				"  }\r\n" + 
				"}";
		SellProductRest sellProductRest = new SellProductRest();
		HttpServletRequest httpServletRequest = null;
		String response = sellProductRest.execute(httpServletRequest, str);
	
		System.out.println(response);
	}
	
	@Test
	public void executeComplexOrderTest() throws IOException {
		String str = "{\r\n" + 
				"	\"channelId\": 1,\r\n" + 
				"	\"externalTransacionId\": \"777\",\r\n" + 
				"	\"comment\": \"Prueba 0101QA1\",\r\n" + 
				"	\"allOrNothing\": true,\r\n" + 
				"	\"orderRequestDetail\": [{\r\n" + 
				"		\"subscriberId\": \"959110805466655554\",\r\n" + 
				"		\"productId\": 131,\r\n" + 
				"		\"quantity\": 1,\r\n" + 
				"		\"orderType\": \"ACTIVATE\",\r\n" + 
				"		\"additionalParameters\": {\r\n" + 
				"			\"parameter\" : [{\r\n" + 
				"				\"key\": \"SMSTOKEN\",\r\n" + 
				"				\"value\": \"consulta\"\r\n" + 
				"			}]\r\n" + 
				"		}\r\n" + 
				"	}]\r\n" + 
				"}";
		ExecuteComplexProductOrderRest executeComplexProductOrderRest = new ExecuteComplexProductOrderRest();
		HttpServletRequest httpServletRequest = null;
		String response = executeComplexProductOrderRest.execute(httpServletRequest, str);
	
		System.out.println(response);
	}
	
	@Test
	public void executeComplexOrderFailedTest() throws IOException {
		String str = "{\r\n" + 
				"	\"channeslId\": 1,\r\n" + 
				"	\"externalTransacionId\": \"777\",\r\n" + 
				"	\"comment\": \"Prueba 0101QA1\",\r\n" + 
				"	\"allOrNothing\": 1,\r\n" + 
				"	\"orderRequestDetail\": [{\r\n" + 
				"		\"subscriberId\": \"959110805466655554\",\r\n" + 
				"		\"productId\": 131,\r\n" + 
				"		\"quantity\": 1,\r\n" + 
				"		\"orderType\": \"ACTIVATE\",\r\n" + 
				"		\"additionalParameters\": {\r\n" + 
				"			\"parameter\" : [{\r\n" + 
				"				\"key\": \"SMSTOKEN\",\r\n" + 
				"				\"value\": \"consulta\"\r\n" + 
				"			}]\r\n" + 
				"		}\r\n" + 
				"	}]\r\n" + 
				"}";
		ExecuteComplexProductOrderRest executeComplexProductOrderRest = new ExecuteComplexProductOrderRest();
		HttpServletRequest httpServletRequest = null;
		String response = executeComplexProductOrderRest.execute(httpServletRequest, str);
	
		System.out.println(response);
	}
}
