package hn.com.tigo.josm.monitor.test;

import org.junit.Test;

import hn.com.tigo.josm.common.dto.JOSMEvent;
import hn.com.tigo.josm.common.jmx.event.ConnectionRefusedEvent;
import hn.com.tigo.josm.common.jmx.event.ConnectionRefusedEventType;
import hn.com.tigo.josm.common.jmx.event.CreateDriverEvent;
import hn.com.tigo.josm.common.jmx.event.EndpointEvent;
import hn.com.tigo.josm.common.jmx.event.MXBeanType;
import hn.com.tigo.josm.common.jmx.event.PerformanceEvent;
import hn.com.tigo.josm.common.jmx.event.UseDriverEvent;

/**
 * The MonitoringManagerTest is a test cases that allow executes general test in
 * MonitoringManager component.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 21/11/2016 04:46:20 PM
 */
public class MonitoringManagerTest extends AbstractTest {

	/**
	 * Construct method that instantiates a new monitoring manager test.
	 * 
	 * @throws Exception
	 */
	public MonitoringManagerTest() throws Exception {
		super();
	}

	/**
	 * Test.
	 */
	@Test
	public void test() {
		final JOSMEvent event = this.getPerformanceEvent(true);
		monitoringManagerRemote.receiveEvent(event);		
		monitoringListenerCacheMXBean.resetCache();
		monitoringManagerRemote.receiveEvent(event);
		final PerformanceEvent eventFailed = getPerformanceEvent(false);
		for (int i = 0; i > 5; i++) {
			monitoringManagerRemote.receiveEvent(eventFailed);
		}

		monitoringManagerRemote.receiveEvent(getEndpointEvent());
		monitoringManagerRemote.receiveEvent(getUseDriverEvent());
		monitoringManagerRemote.receiveEvent(getCreateDriverEvent());
		monitoringManagerRemote.receiveEvent(getCreateDriverEvent());
		monitoringManagerRemote.receiveEvent(getConnectionRefusedEvent(ConnectionRefusedEventType.DRIVER));
		
		monitoringManagerRemote.receiveEvent(getConnectionRefusedEvent(ConnectionRefusedEventType.THROUGHPUT));
		monitoringManagerRemote.getTPS(COMPONENT, COMPONENT);		
		monitoringManagerRemote.unregisterFromJMX(COMPONENT, COMPONENT);
		
	}

	/**
	 * Method responsible to gets the performance event.
	 *
	 * @param result
	 *            the result
	 * @return the performance event
	 */
	private PerformanceEvent getPerformanceEvent(final boolean result) {
		final PerformanceEvent event = new PerformanceEvent(MXBeanType.DRIVER);
		event.setComponent("bpmn.product");
		event.setObjectName("Product_21_PURCHASE");
		event.setResult(result, 1);
		return event;
	}

	/**
	 * Method responsible to gets the endpoint event.
	 *
	 * @return the endpoint event
	 */
	private EndpointEvent getEndpointEvent() {
		final EndpointEvent event = new EndpointEvent();
		event.setComponent(COMPONENT);
		event.setObjectName(COMPONENT);
		return event;
	}

	/**
	 * Method responsible to gets the use driver event.
	 *
	 * @return the use driver event
	 */
	private UseDriverEvent getUseDriverEvent() {
		final UseDriverEvent event = new UseDriverEvent();
		event.setComponent(COMPONENT);
		event.setObjectName(COMPONENT);
		return event;
	}

	/**
	 * Method responsible to gets the creates the driver event.
	 *
	 * @return the creates the driver event
	 */
	private CreateDriverEvent getCreateDriverEvent() {
		final CreateDriverEvent event = new CreateDriverEvent();
		event.setComponent(COMPONENT);
		event.setObjectName(COMPONENT);
		return event;
	}

	/**
	 * Method responsible to gets the connection refused event.
	 *
	 * @param type
	 *            the type
	 * @return the connection refused event
	 */
	private ConnectionRefusedEvent getConnectionRefusedEvent(final ConnectionRefusedEventType type) {
		final ConnectionRefusedEvent event = new ConnectionRefusedEvent(type);
		event.setComponent(COMPONENT);
		event.setObjectName(COMPONENT);
		return event;
	}

}
