package hn.com.tigo.ne.jmx.test;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.Test;

import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;

public class NotificationManagerTest {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(NotificationManagerTest.class);

	@Test
	public void test() {
		final long timeInit = System.currentTimeMillis();
		final NotificationManager notificationManager = new NotificationManager();
		final PerformanceEvent performanceEvent = new PerformanceEvent();
		performanceEvent.setComponent(NotificationManagerTest.class.getSimpleName());
		performanceEvent.setObjectName(NotificationManagerTest.class.getSimpleName());
		performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
		notificationManager.receiveEvent(performanceEvent);

		performanceEvent.setResult(false, System.currentTimeMillis() - timeInit);
		notificationManager.run();
		notificationManager.receiveEvent(performanceEvent);

		LOGGER.info("TPS :: "
				+ notificationManager.getTPS(performanceEvent.getComponent(), performanceEvent.getObjectName()));

		notificationManager.unregisterFromJMX(performanceEvent.getComponent(), performanceEvent.getObjectName());

		notificationManager.suspend();
	}

}
