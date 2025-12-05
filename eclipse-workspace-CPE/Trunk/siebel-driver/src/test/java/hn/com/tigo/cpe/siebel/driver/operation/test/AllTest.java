package hn.com.tigo.cpe.siebel.driver.operation.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;


@RunWith(Suite.class)
@SuiteClasses({CreateAssetTest.class,
	           UpdateStatusNotificationTest.class,
	           GetPersonalInformationTest.class,
	           GetScoringTest.class,
	           GetSimcardInfoTest.class,
	           AssetManagementQueryTest.class,
	           AssetManagementUpdateTest.class,
	           UpsertServiceRequestTest.class
})
public class AllTest {

	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}
}
