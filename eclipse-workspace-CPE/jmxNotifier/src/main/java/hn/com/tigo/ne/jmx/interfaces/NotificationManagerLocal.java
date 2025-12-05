package hn.com.tigo.ne.jmx.interfaces;

import hn.com.tigo.ne.jmx.events.NotificationEvent;

/**
 * NotificationManagerLocal.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 16/05/2018 02:07:05 PM 2018
 */
public interface NotificationManagerLocal {

	/**
	 * Receive event to monitoring with your result info.
	 *
	 * @param event
	 *            the event
	 */
	void receiveEvent(final NotificationEvent event);

	/**
	 * Gets the tps.
	 *
	 * @param component
	 *            the component
	 * @param objectName
	 *            the object name
	 * @return the tps
	 */
	long getTPS(final String component, final String objectName);

	/**
	 * Unregister from jmx.
	 *
	 * @param component
	 *            the component
	 * @param objectName
	 *            the object name
	 */
	public void unregisterFromJMX(final String component, final String objectName);

}
