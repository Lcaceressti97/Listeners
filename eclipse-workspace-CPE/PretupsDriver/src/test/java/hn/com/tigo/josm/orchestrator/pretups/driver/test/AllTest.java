package hn.com.tigo.josm.orchestrator.pretups.driver.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;


@RunWith(Suite.class)
@SuiteClasses({ ApplyRechargeOperationTest.class,
	            GetBalancePretupsOperationTest.class,
	            //TransferPretupsOperationTest.class 
	            })

public class AllTest {

	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}
}
