package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ /*CancelLoanOperationTest.class, 
				CancelLoanRecoveryOperationTest.class, 
				ChangeNumberOperationTest.class,
				ChangeStatusOperationTest.class, 
				CheckDefaultOperationTest.class, 
				GetActiveLoanChargesOperationTest.class,*/
				GetActiveLoansOperationTest.class, 
				/*GetAllScoringOperationTest.class, 
				GetFamiliesOperationTest.class,
				GetPaidLoansChargesOperationTest.class,
				GetPaidLoansOperationTest.class,
				GetTotalDebtOperationTest.class,
				RecycleSubscriberOperationTest.class, 
				RegisterDefaultScoringOperationTest.class,
				RegisterLoanOperationTest.class,
				RegisterLoanRecoveryOperationTest.class*/ })
public class AllTest {

	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}

}
