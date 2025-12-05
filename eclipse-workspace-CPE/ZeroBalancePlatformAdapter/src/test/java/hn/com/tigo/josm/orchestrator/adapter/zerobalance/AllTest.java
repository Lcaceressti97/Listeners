package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ RegisterLoanTaskTest.class,
				RegisterLoanMockTaskTest.class,				
				GetActiveLoansTaskTest.class,
				GetActiveLoansMockTaskTest.class,
				RegisterLoanRecoveryTaskTest.class,
				RegisterLoanRecoveryMockTaskTest.class,
				GetActiveLoanChargesTaskTest.class,
				GetActiveLoanChargesMockTaskTest.class,
				CancelLoanRecoveryTaskTest.class,
	            CancelLoanRecoveryMockTaskTest.class,
	            GetPaidLoansChargesTaskTest.class,
				GetPaidLoansChargesMockTaskTest.class,
				GetPaidLoansTaskTest.class,
				GetPaidLoansMockTaskTest.class,
				GetTotalDebtTaskTest.class,
				GetTotalDebtMockTaskTest.class,
				RegisterDefaultScoringTaskTest.class,
				RegisterDefaultScoringMockTaskTest.class,
				CheckDefaultTaskTest.class,
				CheckDefaultMockTaskTest.class,	
				GetAllScoringTaskTest.class,
				GetAllScoringMockTaskTest.class,
				GetFamiliesTaskTest.class,
				GetFamiliesMockTaskTest.class,	
				ChangeStatusTaskTest.class,
				CancelLoanTaskTest.class,
				CancelLoanMockTaskTest.class,
				ChangeNumberTaskTest.class,
				ChangeNumberMockTaskTest.class,
				RecycleSubscriberTaskTest.class,
				RecycleSubscriberMockTaskTest.class,
})
public class AllTest {
	
	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}

}
