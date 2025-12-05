package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ RegisterLoanOperationTest.class,
				GetActiveLoansOperationTest.class, 
				RegisterLoanRecoveryOperationTest.class,
				GetActiveLoanChargesOperationTest.class,
				CancelLoanRecoveryOperationTest.class, 
				GetPaidLoansChargesOperationTest.class,
				GetPaidLoansOperationTest.class,
				GetTotalDebtOperationTest.class,
				RegisterDefaultScoringOperationTest.class,
				CheckDefaultOperationTest.class, 
				GetAllScoringOperationTest.class, 
				GetFamiliesOperationTest.class,				
				ChangeStatusOperationTest.class, 
				CancelLoanOperationTest.class, 				
				ChangeNumberOperationTest.class,	
				RecycleSubscriberOperationTest.class, 
				 })
public class AllTest {

	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}

}
