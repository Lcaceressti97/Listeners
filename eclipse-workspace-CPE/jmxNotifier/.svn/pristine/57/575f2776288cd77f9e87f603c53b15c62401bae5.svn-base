package hn.com.tigo.ne.jmx.interfaces;

/**
 * NotificationMonitoringMXBean.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 16/05/2018 01:45:32 PM 2018
 */
public interface NotificationMonitoringMXBean {

	/**
	 * Gets the inbound messages.
	 *
	 * @return the inbound messages
	 */
	long getInboundMessages();

	/**
	 * Gets the failed messages.
	 *
	 * @return the failed messages
	 */
	long getFailedMessages();

	/**
	 * Gets the sucess messages.
	 *
	 * @return the sucess messages
	 */
	long getSucessMessages();

	/**
	 * Increment inbound messages.
	 */
	void incrementInboundMessages();

	/**
	 * Increment failed messages.
	 */
	void incrementFailedMessages();

	/**
	 * Increment success messages.
	 */
	void incrementSuccessMessages();

	/**
	 * Gets the last transaction time millis.
	 *
	 * @return the last transaction time millis
	 */
	long getLastTransactionTimeMillis();

	/**
	 * Sets the last transaction time millis.
	 *
	 * @param lastTransactionTimeMillis
	 *            the new last transaction time millis
	 */
	void setLastTransactionTimeMillis(long lastTransactionTimeMillis);

	/**
	 * Gets the tps.
	 *
	 * @return the tps
	 */
	long getTPS();

	/**
	 * Calculate tps.
	 */
	void calculateTPS();

	/**
	 * Reset monitoring variables for JMX service.
	 */
	void reset();

	/**
	 * Gets the tps.
	 *
	 * @return the max tps
	 */
	long getMaxTPS();

	/**
	 * Gets the max transaction time millis.
	 *
	 * @return the max transaction time millis
	 */
	long getMaxLastTransactionTimeMillis();

}
