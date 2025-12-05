package hn.com.tigo.josm.orchestrator.adapter.ckg;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;



@RunWith(Suite.class)
@SuiteClasses({CkgGetKeyTaskTest.class,
			   CkgGetTaskTest.class,
			   CkgSetTaskTest.class,
			   CkgGetKeyMockTaskTest.class,
			   CkgGetMockTaskTest.class,
			   CkgSetMockTaskTest.class,
			   ConfigurationTest.class
})
public class AllTest {
	

}
