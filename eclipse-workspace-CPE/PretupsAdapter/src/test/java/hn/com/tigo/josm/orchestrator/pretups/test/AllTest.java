package hn.com.tigo.josm.orchestrator.pretups.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ ApplyRechargeTaskTest.class,
	            ApplyRechargeMockTaskTest.class,
	            GetBalancePretupsTaskTest.class,
	            GetBalancePretupsMockTaskTest.class,
	            //PretupsDirectTransferTaskTest.class,
	            PretupsDirectTransferMockTaskTest.class         
})


public class AllTest {

	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}
}
