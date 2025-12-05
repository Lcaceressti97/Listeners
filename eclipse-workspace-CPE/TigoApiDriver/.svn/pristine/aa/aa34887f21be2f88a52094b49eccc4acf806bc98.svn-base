package hn.com.tigo.josm.tigoapi.driver.test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;


import hn.com.tigo.josm.constans.ConstansTagAndTrigger;
import hn.com.tigo.josm.constans.TigoApiDriverConstants;
import hn.com.tigo.josm.tigoapi.operations.TagAndTriggerOperation;
import hn.com.tigo.josm.tigoapi.rulesengine.GetRules;
import hn.com.tigo.josm.tigoapi.util.AbstractDriverUtil;
import hn.com.tigo.josm.tigoapi.util.GetOnTheFlyBalanceUtil;
import hn.com.tigo.josm.tigoapi.util.ResponseUtil;
import hn.com.tigo.josm.tigoapi.util.TigoApiUtil;
import hn.tigo.money.tag.trigger.service.Execute;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import org.apache.log4j.Logger;
import org.junit.Assert;
import org.junit.Test;

import com.tigo.tigomoney.tagandtrigger.requesttype.v1.schema.TagAndTriggerRequestType;

/**
 * The Class AllTest.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 11/10/2018
 */
public class TagTriggerTest extends AbstractTest{
	private static final transient Logger LOGGER = Logger.getLogger(TagTriggerTest.class.getName());


	/**
	 * Instantiates a new driver test.
	 *
	 * @throws Exception the exception
	 */
	public TagTriggerTest() throws Exception {
		super();
	}
	//TagAndTriggerTest
	@Test
	public  void tagAndTrigerSuccess() {
		try {
			Execute request= new Execute();
			TagAndTriggerRequestType arg= new TagAndTriggerRequestType();
			arg.setAmount("1");
			arg.setChannelID("1");
			arg.setProductID("550");
			arg.setTransactionID("123");
			arg.setSubscriberID("90000000");
			request.setArg0(arg);
			//final TagAndTriggerRequest operation  = ;
			TaskResponseType response = driver.executeDriver(new  TagAndTriggerOperation(request));
			LOGGER.warn("response.getResponseDescription:"+response.getResponseDescription());
			Assert.assertTrue("Operation Successful".equalsIgnoreCase(response.getResponseDescription()));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}
	
	@Test
	public  void badRequestError() {
		try {
			Execute request= new Execute();
			TagAndTriggerRequestType arg= new TagAndTriggerRequestType();
			arg.setAmount("1");
			arg.setChannelID("1");
			arg.setProductID("5l50");
			arg.setTransactionID("123");
			arg.setSubscriberID("90000000");
			request.setArg0(arg);
			//final TagAndTriggerRequest operation  = ;
			TaskResponseType response = driver.executeDriver(new  TagAndTriggerOperation(request));
		} catch (Exception e) {
			Assert.assertTrue("La solcitud no ha podido ser procesada.".equalsIgnoreCase(e.getMessage()));
			LOGGER.error(e.getMessage(), e);
		}
	}
	@Test
	public  void badRequestError2() {
		try {
			TaskResponseType response = driver.executeDriver(new  TagAndTriggerOperation(null));
		} catch (Exception e) {
			Assert.assertTrue("Failure".equalsIgnoreCase(e.getMessage()));
			LOGGER.error(e.getMessage(), e);
		}
	}

	/*@Test
	public  void tagAndTrigerError() {
		try {
			driver.executeDriver(null);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(true);
		}
	}*/
	@Test
	public void constantsTest() {
		Constructor<ConstansTagAndTrigger> reflectionConstants;
		try {
			reflectionConstants = ConstansTagAndTrigger.class.getDeclaredConstructor();
			reflectionConstants.setAccessible(true);
			ConstansTagAndTrigger constantes;
			constantes = reflectionConstants.newInstance();
			constantes.getClass();
		}catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			Assert.assertTrue(false);
		} 
	 }

	@Test
	public void constantsDriver() {
		Constructor<TigoApiDriverConstants> reflectionConstants;
		try {
			reflectionConstants = TigoApiDriverConstants.class.getDeclaredConstructor();
			reflectionConstants.setAccessible(true);
			TigoApiDriverConstants constantes;
			constantes = reflectionConstants.newInstance();
			constantes.getClass();
		}catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			Assert.assertTrue(false);
		} 
	 }
	@Test
	public void constantsDriverUtil() {
		Constructor<AbstractDriverUtil> c1;
		Constructor<GetOnTheFlyBalanceUtil> c2;
		Constructor<ResponseUtil> c3;
		Constructor<TigoApiUtil> c4;
		Constructor<GetRules> c5;
		try {
			c1 = AbstractDriverUtil.class.getDeclaredConstructor();
			c1.setAccessible(true);
			AbstractDriverUtil con1;
			con1 = c1.newInstance();
			con1.getClass();
			
			c2 = GetOnTheFlyBalanceUtil.class.getDeclaredConstructor();
			c2.setAccessible(true);
			GetOnTheFlyBalanceUtil con2;
			con2 = c2.newInstance();
			con2.getClass();
			
			c3 = ResponseUtil.class.getDeclaredConstructor();
			c3.setAccessible(true);
			ResponseUtil con3;
			con3 = c3.newInstance();
			con3.getClass();
			
			c4 = TigoApiUtil.class.getDeclaredConstructor();
			c4.setAccessible(true);
			TigoApiUtil con4;
			con4 = c4.newInstance();
			con4.getClass();
			
			c5 = GetRules.class.getDeclaredConstructor();
			c5.setAccessible(true);
			GetRules con5;
			con5 = c5.newInstance();
			con5.getClass();
		}catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			Assert.assertTrue(false);
		} 
	 }


}
