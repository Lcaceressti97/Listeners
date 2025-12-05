package hn.com.tigo.josm.orchestrator.driver.ms.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ CreateSubscriberOperationTest.class, 
				CreateSubscriberProfielOperationTest.class,												 
				GetSubscriberOperationTest.class,
				GetSubscriberByProfileOperationTest.class,
				GetSubscriberProfilesTest.class,
				ChangeNumberOperationTest.class,
				ChangeStateOperationTest.class })
public class AllTests {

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
