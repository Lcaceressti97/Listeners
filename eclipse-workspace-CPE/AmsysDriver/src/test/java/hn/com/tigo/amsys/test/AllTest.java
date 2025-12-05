package hn.com.tigo.amsys.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/**
 * AllTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 8/05/2018 05:46:34 PM 2018
 */
@RunWith(Suite.class)
@SuiteClasses({ InactiveNumberOperationTest.class/*, AmsysLowProcessOperationTest.class, GetContractsOperationTest.class,
		GetTagOperationTest.class, LogRechargeOperationTest.class, AmsysNotificationOperationTest.class*/ })
public class AllTest {

	/**
	 * Tear down after class.
	 *
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}

}
