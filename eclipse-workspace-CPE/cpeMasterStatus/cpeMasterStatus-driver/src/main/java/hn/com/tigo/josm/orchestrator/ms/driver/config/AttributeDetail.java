package hn.com.tigo.josm.orchestrator.ms.driver.config;

import java.io.Serializable;

/**
 * This class is a DTO of the subscriber attributes details.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 20/06/2018 11:34:55 AM 2018
 */
public class AttributeDetail implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine name. */
	private String name;

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new attribute detail.
	 */
	public AttributeDetail() {
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name
	 *            the new name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * Sets the value.
	 *
	 * @param value
	 *            the new value
	 */
	public void setValue(String value) {
		this.value = value;
	}

}
