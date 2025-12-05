package hn.com.tigo.josm.orchestrator.adapter.test;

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
 * @since 10/05/2018 03:33:56 PM 2018
 */
@RunWith(Suite.class)
@SuiteClasses({ /*AmsysGetInactiveNumberByMSISDNTaskTest.class, AmsysGetContractsTaskTest.class,
		AmsysGetTagTaskTest.class, AmsysLogRecargaTaskTest.class, AmsysLowProcessTaskTest.class,*/
		AmsysNotificationTaskTest.class })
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