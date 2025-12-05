package hn.com.tigo.ne.jmx.events;

import java.io.Serializable;

/**
 * NotificationEvent.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 16/05/2018 01:43:34 PM 2018
 */
public class NotificationEvent implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine type. */
	private final NotificationEventType type;

	/** Attribute that determine _mxBeanType. */
	private final MXBeanType mxBeanType;

	/** Attribute that determine component event. */
	private String component;

	/** Attribute that determine objectName event. */
	private String objectName;

	/**
	 * Instantiates a new notification event.
	 */
	public NotificationEvent(final NotificationEventType type) {
		this.type = type;
		this.mxBeanType = MXBeanType.BASIC;
	}

	/**
	 * Gets the component.
	 *
	 * @return the component
	 */
	public String getComponent() {
		return component;
	}

	/**
	 * Sets the component.
	 *
	 * @param component
	 *            the new component
	 */
	public void setComponent(String component) {
		this.component = component;
	}

	/**
	 * Gets the object name.
	 *
	 * @return the object name
	 */
	public String getObjectName() {
		return objectName;
	}

	/**
	 * Sets the object name.
	 *
	 * @param objectName
	 *            the new object name
	 */
	public void setObjectName(String objectName) {
		this.objectName = objectName;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public NotificationEventType getType() {
		return type;
	}

	/**
	 * Gets the mx bean type.
	 *
	 * @return the mx bean type
	 */
	public MXBeanType getMxBeanType() {
		return mxBeanType;
	}

}
