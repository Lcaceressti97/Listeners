package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import javax.ejb.embeddable.EJBContainer;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ AS400QueueTaskTest.class, 
		AS400ExecuteProgramTaskTest.class, 
		AS400IndexedQueueTaskTest.class,
		AS400GetDepositTaskTest.class,
		AS400ExecuteProgramMockTaskTest.class,
		AS400GetDepositMockTaskTest.class,
		AS400QueueMockTaskTest.class,
		AS400IndexedQueueMockTaskTest.class,
		AS400AdapterSubscriberInfoTest.class,
		AS400GetSubscriberBasicInfoMockTaskTest.class,
		AS400AdapterConfigTest.class
		})
public class AllTests {

	protected EJBContainer ejbContainer = EjbContainerContext.INSTANCE.getContainer();
}
