package hn.com.tigo.josm.tigoapi.driver.test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstantsGotoMarket;
import hn.com.tigo.josm.tigoapi.operations.GotoMarketOperation;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import org.apache.log4j.Logger;
import org.junit.Assert;
import org.junit.Test;

import _17._159._168._192.Consultar;

/**
 * The Class AllTest.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 11/10/2018
 */
public class GotoMarketTest extends AbstractTest{
	private static final transient Logger LOGGER = Logger.getLogger(GotoMarketTest.class.getName());


	/**
	 * Instantiates a new driver test.
	 *
	 * @throws Exception the exception
	 */
	public GotoMarketTest() throws Exception {
		super();
	}
	@Test
	public  void goToMarketSuccess() {
		try {
			Consultar request= new Consultar();
			request.setProduct("11");
			request.setSubscriberID("974469312");
			request.setExternalTransactionId("1");
			request.setChannelID("1");
			TaskResponseType response = driver.executeDriver(new  GotoMarketOperation(request));
			LOGGER.warn("goToMarketSuccess :"+response.getResponseDescription());
			Assert.assertTrue("success".equalsIgnoreCase(response.getResponseDescription()));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}

	@Test
	public void constantsTest() {
		Constructor<ConstantsGotoMarket> reflectionConstants;
		try {
			reflectionConstants = ConstantsGotoMarket.class.getDeclaredConstructor();
			reflectionConstants.setAccessible(true);
			ConstantsGotoMarket constantes;
			constantes = reflectionConstants.newInstance();
			constantes.getClass();
		}catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			Assert.assertTrue(false);
		} 
	 }



}
