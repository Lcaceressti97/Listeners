package hn.com.tigo.cpe.siebel.adapter.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({SiebelCreateAssetTaskTest.class,
	SiebelUpdateStatusNotificationTaskTest.class,
	SiebelCreateAssetMockTaskTest.class,
	SiebelUpdateStatusNotificationMockTaskTest.class,
	SiebelGetSimcardInfoTaskTest.class,
	SiebelGetPersonalInformationTaskTest.class,
	SiebelGetScoringTaskTest.class,
	SiebelGetSimcardInfoMockTaskTest.class,
	SiebelGetPersonalInformationMockTaskTest.class,
	SiebelGetScoringMockTaskTest.class,
	SiebelAssetManagementQueryTaskTest.class,
	SiebelAssetManagementUpdateTaskTest.class,
	SiebelUpsertServiceRequestTaskTest.class,
	SiebelAssetManagementQueryMockTaskTest.class,
	SiebelAssetManagementUpdateMockTaskTest.class,
	SiebelUpsertServiceRequestMockTaskTest.class
})
public class AllTest {

	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}
}
