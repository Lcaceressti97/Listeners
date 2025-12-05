package hn.com.tigo.josm.tigoapi.driver.test;

import hn.com.tigo.josm.abstractsdriver.ExistsOnTheFlyAbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;


import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;
import hn.com.tigo.josm.constans.ConstansTagAndTrigger;
import hn.com.tigo.josm.tigoapi.operations.ExistsOnTheFlyOperation;
import hn.com.tigo.josm.tigoapi.operations.TagAndTriggerOperation;
import hn.tigo.money.tag.trigger.service.Execute;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import org.apache.log4j.Logger;
import org.junit.Assert;
import org.junit.Test;

import com.tigo.tigomoney.tagandtrigger.requesttype.v1.schema.TagAndTriggerRequestType;
import com.tigo.xmlns.mfs.getontheflybalancerequest.v1.schema.GetOnTheFlyBalanceRequest;
import com.tigo.xmlns.mfs.getontheflybalancerequest.v1.schema.GetOnTheFlyBalanceRequest.RequestBody;
import com.tigo.xmlns.requestheader.v3.GeneralConsumerInfoType;
import com.tigo.xmlns.requestheader.v3.RequestHeader;

/**
 * The Class AllTest.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 11/10/2018
 */
public class GetOnTheFlyTest extends AbstractTest{
	private static final transient Logger LOGGER = Logger.getLogger(GetOnTheFlyTest.class.getName());


	/**
	 * Instantiates a new driver test.
	 *
	 * @throws Exception the exception
	 */
	public GetOnTheFlyTest() throws Exception {
		super();
	}
	@Test
	public  void success() {
		try {
			GetOnTheFlyBalanceRequest request= new GetOnTheFlyBalanceRequest();
			RequestHeader header= new RequestHeader();
			GeneralConsumerInfoType generalInfo= new GeneralConsumerInfoType();
			generalInfo.setTransactionID("");
			generalInfo.setCorrelationID("");
			generalInfo.setCountry("HND");
			generalInfo.setConsumerID("");
			header.setGeneralConsumerInformation(generalInfo);

			request.setRequestHeader(header);

			RequestBody body= new RequestBody();
			body.setSubscriberAccount("97446931");
			body.setUserID("PT121201.1341.E00001");
			request.setRequestBody(body);

			TaskResponseType response = driver.executeDriver(new  ExistsOnTheFlyOperation(request) );
			Assert.assertTrue("success".equalsIgnoreCase(response.getResponseDescription()));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}

	@Test
	public  void error() {
		try {
			GetOnTheFlyBalanceRequest request= new GetOnTheFlyBalanceRequest();
			RequestHeader header= new RequestHeader();
			GeneralConsumerInfoType generalInfo= new GeneralConsumerInfoType();
			generalInfo.setTransactionID("");
			generalInfo.setCorrelationID("");
			generalInfo.setCountry("HND");
			generalInfo.setConsumerID("");
			header.setGeneralConsumerInformation(generalInfo);

			request.setRequestHeader(header);

			RequestBody body= new RequestBody();
			body.setSubscriberAccount("97446931");
			body.setUserID("PT121201.1341.E0000156");
			request.setRequestBody(body);
			TaskResponseType response = driver.executeDriver(new  ExistsOnTheFlyOperation(request) );
			Assert.assertTrue("false".equalsIgnoreCase(response.getParameters().getParameter().get(0).getValue()));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}



	@Test
	public void constantsTest() {
		Constructor<ConstansOnTheFlyBalance> reflectionConstants;
		try {
			reflectionConstants = ConstansOnTheFlyBalance.class.getDeclaredConstructor();
			reflectionConstants.setAccessible(true);
			ConstansOnTheFlyBalance constantes;
			constantes = reflectionConstants.newInstance();
			constantes.getClass();
		}catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			Assert.assertTrue(false);
		} 
	 }



}
