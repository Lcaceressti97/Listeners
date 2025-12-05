package hn.com.tigo.ne.bean;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.StreamSink;

import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.jms.CustomQueue;
import hn.com.tigo.ne.common.utils.EnumPlatform;

/**
 * CancelacionesForwarder.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 10/04/2018 09:03:26 AM 2018
 */
public class CancelacionesForwarder extends AbstractForwarder implements StreamSink {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(CancelacionesForwarder.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "Cancelaciones_Pospago";

	/**
	 * Instantiates a new as 400 bean.
	 */
	public CancelacionesForwarder() {
		super();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);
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
				final CustomQueue queue = new CustomQueue(this.aS400Config,
						EnumPlatform.CANCELACIONES_POSPAGO.getName());
				queue.onInsertEvent(as400Event);
				this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
			} catch (NotificationEngineException e) {
				this.performanceEvent.setResult(false, System.currentTimeMillis() - timeInit);
				LOGGER.error(e.getMessage(), e);
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				LOGGER.info("TPS " + COMPONENT + " :: " + notificationManager.getTPS(performanceEvent.getComponent(),
						performanceEvent.getObjectName()));
			}

		}
	}

}
