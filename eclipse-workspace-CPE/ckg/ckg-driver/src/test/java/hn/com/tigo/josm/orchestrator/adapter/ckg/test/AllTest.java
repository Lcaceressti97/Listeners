package hn.com.tigo.josm.orchestrator.adapter.ckg.test;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({CkgGetKeyOperationTest.class,
			   CkgGetOperationTest.class,
			   CkgSetOperationTest.class,
			   HttpCkgTest.class
})
public class AllTest {

}
