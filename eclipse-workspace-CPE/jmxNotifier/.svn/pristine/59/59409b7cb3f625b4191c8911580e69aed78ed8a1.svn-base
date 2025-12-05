package hn.com.tigo.ne.jmx.monitoring;

import java.util.concurrent.atomic.AtomicLong;

import javax.management.AttributeChangeNotification;
import javax.management.MBeanNotificationInfo;
import javax.management.Notification;
import javax.management.NotificationBroadcasterSupport;
import javax.management.monitor.MonitorNotification;

import hn.com.tigo.ne.jmx.constants.NotificationConstants;
import hn.com.tigo.ne.jmx.interfaces.NotificationMonitoringMXBean;

/**
 * NotificationMonitoring.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 16/05/2018 01:52:28 PM 2018
 */
public class NotificationMonitoring extends NotificationBroadcasterSupport implements NotificationMonitoringMXBean {

	/** Contains inboundMessages metric value. */
	private final AtomicLong _inboundMessages;

	/** Contains lastInboundMessages metric value. */
	private final AtomicLong _lastInboundMessages;

	/** Contains failedMessages metric value. */
	private final AtomicLong _failedMessages;

	/** Attribute that determine _successMessages. */
	private final AtomicLong _successMessages;

	/** Contains lastTransactionTimeMillis metric value. */
	private final AtomicLong _lastTransactionTimeMillis;

	/** Contains tps metric value. */
	private AtomicLong _tps;

	/** Contains max tps metric value. */
	private AtomicLong _maxTps;

	/** Contains max lastTransactionTimeMillis metric value. */
	private AtomicLong _maxTransactionTimeMillis;

	/**
	 * Instantiates a new notification monitoring.
	 */
	public NotificationMonitoring() {
		_successMessages = new AtomicLong(NotificationConstants.INITIAL_VALUE);
		_inboundMessages = new AtomicLong(NotificationConstants.INITIAL_VALUE);
		_failedMessages = new AtomicLong(NotificationConstants.INITIAL_VALUE);
		_lastTransactionTimeMillis = new AtomicLong(NotificationConstants.INITIAL_VALUE);
		_lastInboundMessages = new AtomicLong(NotificationConstants.INITIAL_VALUE);
		_tps = new AtomicLong(NotificationConstants.INITIAL_VALUE);
		_maxTransactionTimeMillis = new AtomicLong(NotificationConstants.INITIAL_VALUE);
		_maxTps = new AtomicLong(NotificationConstants.INITIAL_VALUE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#getInboundMessages()
	 */
	@Override
	public long getInboundMessages() {
		return _inboundMessages.longValue();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#getFailedMessages()
	 */
	@Override
	public long getFailedMessages() {
		return _failedMessages.longValue();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#getSucessMessages()
	 */
	@Override
	public long getSucessMessages() {
		return _inboundMessages.longValue() - _failedMessages.longValue();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#incrementInboundMessages()
	 */
	@Override
	public void incrementInboundMessages() {
		this._inboundMessages.getAndIncrement();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#incrementFailedMessages()
	 */
	@Override
	public void incrementFailedMessages() {
		_inboundMessages.getAndIncrement();
		final Notification notification = new AttributeChangeNotification(this, _inboundMessages.get(),
				System.currentTimeMillis(), "Failed messages", NotificationConstants.FAILED,
				Long.class.getCanonicalName(), _failedMessages.get(), _failedMessages.incrementAndGet());
		super.sendNotification(notification);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.ne.interfaces.NotificationMonitoringMXBean#
	 * incrementSuccessMessages()
	 */
	@Override
	public void incrementSuccessMessages() {
		_inboundMessages.getAndIncrement();
		final Notification notification = new AttributeChangeNotification(this, _inboundMessages.get(),
				System.currentTimeMillis(), "Success messages", NotificationConstants.SUCCESS,
				Long.class.getCanonicalName(), _successMessages.get(), _successMessages.incrementAndGet());
		super.sendNotification(notification);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#getLastTransactionTimeMillis
	 * ()
	 */
	@Override
	public long getLastTransactionTimeMillis() {
		return _lastTransactionTimeMillis.longValue();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#setLastTransactionTimeMillis
	 * (long)
	 */
	@Override
	public void setLastTransactionTimeMillis(long lastTransactionTimeMillis) {
		this._lastTransactionTimeMillis.set(lastTransactionTimeMillis);

		if (this._lastTransactionTimeMillis.longValue() > this._maxTransactionTimeMillis.longValue()) {
			this._maxTransactionTimeMillis.set(this._lastTransactionTimeMillis.longValue());
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#getTPS()
	 */
	@Override
	public long getTPS() {
		return _tps.longValue();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#calculateTPS()
	 */
	@Override
	public void calculateTPS() {
		_tps.set(_inboundMessages.longValue() - _lastInboundMessages.longValue());
		_lastInboundMessages.set(_inboundMessages.intValue());
		if (this._tps.longValue() > this._maxTps.longValue()) {
			this._maxTps.set(this._tps.longValue());
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#reset()
	 */
	@Override
	public void reset() {
		_inboundMessages.set(NotificationConstants.INITIAL_VALUE);
		_failedMessages.set(NotificationConstants.INITIAL_VALUE);
		_lastTransactionTimeMillis.set(NotificationConstants.INITIAL_VALUE);
		_lastInboundMessages.set(NotificationConstants.INITIAL_VALUE);
		_tps.set(NotificationConstants.INITIAL_VALUE);
		_maxTransactionTimeMillis = new AtomicLong(NotificationConstants.INITIAL_VALUE);
		_maxTps = new AtomicLong(NotificationConstants.INITIAL_VALUE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#getMaxTPS()
	 */
	@Override
	public long getMaxTPS() {
		return this._maxTps.longValue();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean#
	 * getMaxLastTransactionTimeMillis()
	 */
	@Override
	public long getMaxLastTransactionTimeMillis() {
		return _maxTransactionTimeMillis.longValue();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.management.NotificationBroadcasterSupport#getNotificationInfo()
	 */
	@Override
	public MBeanNotificationInfo[] getNotificationInfo() {
		final String[] types = new String[] { MonitorNotification.THRESHOLD_HIGH_VALUE_EXCEEDED };
		final String description = "OCEP notification listener - Breaker product";
		final MBeanNotificationInfo info = new MBeanNotificationInfo(types, AttributeChangeNotification.class.getName(),
				description);

		return new MBeanNotificationInfo[] { info };
	}

}
