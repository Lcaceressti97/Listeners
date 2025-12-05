package hn.com.tigo.josm.orchestrator.adapter.ms.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ CreateSubscriberMsTaskTest.class, 
				CreateSubscriberProfileMsTakTest.class,		
				GetSubscriberMsTaskTest.class,
				GetSubscriberProfilesMsTaskTest.class,
				GetAtributesByProfileTaskTest.class,
				GetAttributeTaskTest.class,
				GetAttributesValuesTaskTest.class,
				ChangeNumberMsTaskTest.class,
				ChangeStateMsTaskTest.class
				})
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
