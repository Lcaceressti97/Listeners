package hn.com.tigo.josm.cbs.test;

import javax.ejb.embeddable.EJBContainer;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;

/**
 * The class AllTest contains the TEST for FieldServiceStatusAdapter-driver
 * project.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 09-may-2017
 */
@RunWith(Suite.class)
@SuiteClasses({CreateCustomerOperationTest.class,				
				CreateSubscriberOperationTest.class,
				CreateAccountOperationTest.class,
				CreateGroupOperationsTest.class,
				AddGroupMemberOperationTest.class,
				DelGroupMemberOperationTest.class,
				ChangeSubOfferingOperationTest.class,
				ChangeCustOfferingOperationTest.class,
				BalanceAdjustmentOperationTest.class,
				FeeDeductionOperationTest.class,
				FeeDeductionJsonOperationTest.class,
				FeeDeductionRollBackOperationTest.class,
				ChangeSubIdentityOperationTest.class,
				ChangeSubStatusTest.class,
				ChangeSubInfoOperationTest.class,
				ChangeAcctBillCycleOperationTest.class,					
				QueryUnbilledAmountOperationTest.class,
				QueryAdjustLogOperationTest.class,
				QueryBalanceOperationTest.class,
				QueryCustomerInfoByIdentityOperationTest.class,
				QueryCustomerInfoByOfferingOperationTest.class,
				QueryCustomerInfoBySubsKeyOperationTest.class,
				QueryFreeUnitAcumulatedOperationTest.class,
				QueryFreeUnitByOfferingOperationTest.class,
				QueryFreeUnitOperationTest.class,
				QueryInvoiceOperationTest.class,
				QueryOfferingOperationTest.class,
				QueryRechargeLogOperationTest.class,
				QueryPaymentRelationOperationTest.class,
				SubDeactivationTest.class,
				ChangeGroupOfferingOperationTest.class,
				ChangeOfferingPropertyOperationTest.class,
				HttpCBSTesting.class,
				ChangeCustInfoOperationTest.class,
				CustDeactivationOperationTest.class,
				ChangeSubPaymentModeOperationTest.class,
	})
public class AllTest {
	
	private static final boolean JUNIT_TEST = true;

	private static EJBContainer container;
	
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		
		if(JUNIT_TEST) {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE="java:global/Common-Configuration-1.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		} else {	
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE="java:global/Common-Configuration-1.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager-1.0.4/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		}
		
		container = EJBContainer.createEJBContainer();		
	}

	@AfterClass
	public static void tearDownAfterClass() {

		if (container != null) {
			container.close();
		}
	}

}
