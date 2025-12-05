package hn.com.tigo.josm.orchestrator.adapter.calllocking.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ LockNumberListTaskTest.class, 
	            GetListByNumberTaskTest.class, 
	            UnlockNumberTaskTest.class,
		        GetNumberListTaskTest.class })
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
