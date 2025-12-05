package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ /*ChangeCustInfoTaskTest.class,
	            ChangeCustInfoMockTaskTest.class,
	            CustDeactivationTaskTest.class,
	            CustDeactivationMockTaskTest.class,
	            CreateCustomerTaskTest.class, 
				CreateSubscriberCBSTaskTest.class,
				CreateAccountTaskTest.class, 
		        CreateCUGTaskTest.class, 
		        AddGroupMemberTaskTest.class,
		        AddGroupMemberMockTaskTest.class,
		        DelGroupMemberTaskTest.class,
		        DelGroupMemberMockTaskTest.class,
		        ChangeSubOfferingTaskTest.class,
		        AddSuplementaryOfferingTaskTest.class,	        
		        ModSuplementaryOfferingTaskTest.class,
		        ChangeGroupOfferingTaskTest.class,		        
		        AddChangeOfferingPropertyTaskTest.class,	        
		        DelChangeOfferingPropertyTaskTest.class,
		        BalanceAdjustmentBySubTaskTest.class,
		        FreeUnitAdjustmentBySubTaskTest.class,
		        FeeDeductionTaskTest.class,
		        FeeDeductionJsonTaskTest.class,
		        FeeDeductionRollBackTaskTest.class,
		        ChangeSubIdentityTaskTest.class,
		        ChangeSubStatusTaskTest.class,
		        ChangeSubInfoTaskTest.class,
		        ChangeBillCycleTaskTest.class,
		        QueryUnbilledAmountTaskTest.class,
		        QueryAdjustLogTaskTest.class,
		        GetBalanceBySubIdentityTaskTest.class,
		        SubscriberInfoByIdentityTaskTest.class,
		        GetOfferingsBySubscriberTaskTest.class,
		        SubscriberInfoByOfferingTaskTest.class,
		        QueryCustomerInfoBySusbKeyTaskTest.class,
		        GetOfferingAcumulatedTaskTest.class,
		        GetFreeUnitsByOfferingTaskTest.class,
		        QueryFreeUnitTaskTest.class,
		        QueryInvoiceTaskTest.class,
		        QueryRentCycleTaskTest.class,
		        GetRechargeLogTaskTest.class,
		        SubDeactivationTaskTest.class,
		        AddSuplementaryOfferingMockTaskTest.class,
		        AddChangeOfferingProperMockTaskTest.class,
		        BalanceAdjustmentBySubMockTaskTest.class,
		        ChangeSubStatusMockTaskTest.class,
		        CreateSubscriberCBSMockTaskTest.class, 
		        DelChangeOfferingProperMockTaskTest.class,
		        DelSuplementaryOfferingMockTaskTest.class,
		        FeeDeductionMockTaskTest.class,
		        FeeDeductionJsonMockTaskTest.class,
		        FeeDeductionRollBackMockTaskTest.class,
		        FreeUnitAdjustmentBySubMockTaskTest.class,
		        GetBalanceBySubIdentityMockTaskTest.class,
		        GetFreeUnitsByOfferingMockTaskTest.class,
		        GetOfferingAcumulatedMockTaskTest.class,
		        GetOfferingsBySubscriberMockTaskTest.class,
		        GetRechargeLogMockTaskTest.class,
		        ModSuplementaryOfferingMockTaskTest.class,
		        QueryAdjustLogMockTaskTest.class,
		        QueryCustomerInfoBySusbKeyMockTaskTest.class,
		        QueryFreeUnitMockTaskTest.class,
		        QueryInvoiceMockTaskTest.class,
		        QueryRentCycleMockTaskTest.class,
		        QueryUnbilledAmountMockTaskTest.class,*/
		        QueryPaymentRelationTaskTest.class,
		        QueryPaymentRelationMockTaskTest.class,
		        /*SubscriberInfoByIdentityMockTaskTest.class,
		        SubscriberInfoByOfferingMockTaskTest.class,
		        SubDeactivationMockTaskTest.class,
		        ChangeSubInfoMockTaskTest.class,
		        ChangeSubIdentityMockTaskTest.class,
		        CreateCustomerMockTaskTest.class,
		        CreateCUGMockTaskTest.class,
		        ChangeSubOfferingMockTaskTest.class,
		        CreateAccountMockTaskTest.class,
		        ChangeBillCycleMockTaskTest.class,		        
		        ChangeGroupOfferingMockTaskTest.class,
		        DelChangeOfferingPropertyByGroupTaskTest.class,
		        DelChangeOfferingPropertyByGroupMockTaskTest.class,
		        ChangeCustOfferingTaskTest.class,
		        ChangeSubPaymentModeTaskTest.class,
		        ChangeSubPaymentModeMockTaskTest.class*/
		        })
public class AllTest {

	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}
}
