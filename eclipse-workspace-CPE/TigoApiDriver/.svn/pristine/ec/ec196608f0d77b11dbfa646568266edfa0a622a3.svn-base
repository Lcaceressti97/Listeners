package hn.com.tigo.josm.tigoapi.driver.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/**
 * The Class AllTest.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 10/10/2018
 */
@RunWith(Suite.class)
@SuiteClasses({TagTriggerTest.class,RuleExecuterTest.class, GotoMarketTest.class, GetOnTheBalanceTest.class, GetOnTheFlyTest.class})
public class AllTest {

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
