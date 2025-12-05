package hn.com.tigo.ne.bean;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.StreamSink;

import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.jms.CustomQueue;
import hn.com.tigo.ne.common.utils.EnumPlatform;

/**
 * CpeForwarder.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 4/04/2018 08:38:00 AM 2018
 */
public class CpeForwarder extends AbstractForwarder implements StreamSink {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(CpeForwarder.class);

	/**
	 * Instantiates a new as 400 bean.
	 */
	public CpeForwarder() {
		super();
		this.performanceEvent.setComponent(CpeForwarder.class.getSimpleName());
		this.performanceEvent.setObjectName(CpeForwarder.class.getSimpleName());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
	 */
	public void onInsertEvent(Object event) {
		if (event instanceof As400Event) {
			final As400Event as400Event = (As400Event) event;
			final long timeInit = System.currentTimeMillis();
			try {
				final CustomQueue queue = new CustomQueue(this.aS400Config, EnumPlatform.CPE.getName());
				queue.onInsertEvent(as400Event);
				this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
			} catch (NotificationEngineException e) {
				this.performanceEvent.setResult(false, System.currentTimeMillis() - timeInit);
				LOGGER.error(e.getMessage(), e);
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				LOGGER.info("TPS " + CpeForwarder.class.getSimpleName() + " :: " + notificationManager
						.getTPS(performanceEvent.getComponent(), performanceEvent.getObjectName()));
			}

		}
	}

}
