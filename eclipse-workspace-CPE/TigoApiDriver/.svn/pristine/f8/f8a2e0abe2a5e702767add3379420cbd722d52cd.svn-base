package hn.com.tigo.josm.tigoapi.driver.test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstansGetUserDetails;
import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;
import hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsrequest.v1.schema.GetUserDetailsRequest;
import hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsrequest.v1.schema.GetUserDetailsRequest.RequestBody;
import hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3.GeneralConsumerInfoType;
import hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3.ObjectFactory;
import hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3.RequestHeader;
import hn.com.tigo.josm.tigoapi.operations.ExistsOnTheFlyOperation;
import hn.com.tigo.josm.tigoapi.operations.GetUserDetailOperation;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBElement;

import org.apache.log4j.Logger;
import org.junit.Assert;
import org.junit.Test;

/**
 * The Class AllTest.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 11/10/2018
 */
public class GetOnTheBalanceTest extends AbstractTest{
	private static final transient Logger LOGGER = Logger.getLogger(GetOnTheBalanceTest.class.getName());


	/**
	 * Instantiates a new driver test.
	 *
	 * @throws Exception the exception
	 */
	public GetOnTheBalanceTest() throws Exception {
		super();
	}
	@Test
	public  void success() {
		try {
			GetUserDetailsRequest request= new GetUserDetailsRequest();
			RequestHeader header= new RequestHeader();
			GeneralConsumerInfoType general= new GeneralConsumerInfoType();
			ObjectFactory of= new ObjectFactory();
			JAXBElement<String> valueTrXid= of.createGeneralConsumerInfoTypeTransactionID("");
			JAXBElement<String> valueConsumerId= of.createGeneralConsumerInfoTypeConsumerID("");
			JAXBElement<String> valueCountry= of.createGeneralConsumerInfoTypeCountry("HND");
			general.setCorrelationID("");
			general.setConsumerID(valueConsumerId);
			general.setCountry(valueCountry);
			general.setTransactionID(valueTrXid);
			header.setGeneralConsumerInformation(general);
			request.setRequestHeader(header);
			RequestBody body= new  RequestBody();
			body.setPin("");
			body.setSubscriberAccount("97446931");
			request.setRequestBody(body);

			TaskResponseType response = driver.executeDriver(new  GetUserDetailOperation(request));
			LOGGER.warn("response.getResponseDescription:"+response.getResponseDescription());
			Assert.assertTrue("The request has been processed successfully.".equalsIgnoreCase(response.getResponseDescription()));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}

	@Test
	public  void error() {
		try {
			GetUserDetailsRequest request= new GetUserDetailsRequest();
			RequestHeader header= new RequestHeader();
			GeneralConsumerInfoType general= new GeneralConsumerInfoType();
			ObjectFactory of= new ObjectFactory();
			JAXBElement<String> valueTrXid= of.createGeneralConsumerInfoTypeTransactionID("");
			JAXBElement<String> valueConsumerId= of.createGeneralConsumerInfoTypeConsumerID("");
			JAXBElement<String> valueCountry= of.createGeneralConsumerInfoTypeCountry("HND");
			general.setCorrelationID("");
			general.setConsumerID(valueConsumerId);
			general.setCountry(valueCountry);
			general.setTransactionID(valueTrXid);
			header.setGeneralConsumerInformation(general);
			request.setRequestHeader(header);
			RequestBody body= new  RequestBody();
			body.setPin("");
			body.setSubscriberAccount("974469312");
			request.setRequestBody(body);

			TaskResponseType response = driver.executeDriver(new  GetUserDetailOperation(request) );
			Assert.assertTrue("false".equalsIgnoreCase(response.getParameters().getParameter().get(0).getValue()));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}

	@Test
	public  void badRequest() {
		try {
			TaskResponseType response = driver.executeDriver(new  GetUserDetailOperation(null));
			response.getResponseDescription();
		} catch (AdapterException e) {
			Assert.assertTrue(e.getErrorCode()==211);
			LOGGER.error(e.getMessage(), e);
		}
	}


	@Test
	public void constantsTest() {
		Constructor<ConstansGetUserDetails> reflectionConstants;
		try {
			reflectionConstants = ConstansGetUserDetails.class.getDeclaredConstructor();
			reflectionConstants.setAccessible(true);
			ConstansGetUserDetails constantes;
			constantes = reflectionConstants.newInstance();
			constantes.getClass();
		}catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			Assert.assertTrue(false);
		} 
	 }
}
