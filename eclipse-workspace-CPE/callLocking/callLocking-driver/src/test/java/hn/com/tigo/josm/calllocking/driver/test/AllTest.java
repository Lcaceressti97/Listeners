package hn.com.tigo.josm.calllocking.driver.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/**
 * The class AllTest contains contains the operation test for
 * billingAdapter-driver project.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 04-ago-2017
 */
@RunWith(Suite.class)
@SuiteClasses({ ManagerNumberTest.class,
	           GetListNumbersTest.class })
public final class AllTest {

	/**
	 * Tear down after class.
	 *
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}

}
