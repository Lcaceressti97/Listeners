package hn.com.tigo.josm.drivers.as400.entity.test;

import javax.ejb.embeddable.EJBContainer;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({ 
	/*GetDepositOperationTest.class,
	GetSubscribersBasicInfoOperationTest.class,
	GetSubscribersByClientOperationTest.class,
	IndexedQueueWriteOperationTest.class, 
	IndexedQueueReadOperationTest.class, 
	QueueWritterOperationTest.class,*/
	QueueReaderOperationTest.class,
	//ExecuteProgramOperationTest.class,
	})
public class AllTests {
	
	protected EJBContainer ejbContainer = EjbContainerContext.INSTANCE.getContainer();
}
