package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * EventAgent.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 03:29:52 PM 2018
 */
public class EventAgent implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine name. */
	private String name;

	/** Attribute that determine platform. */
	private String platform;

	/** Attribute that determine defualtProduct. */
	private String defaultProduct;

	/** Attribute that determine defualtOrder. */
	private String defaultOrder;

	/** Attribute that determine endpoint. */
	private String endpoint;

	/** Attribute that determine subevents. */
	private List<SubeventsAgent> subevents;

	/**
	 * Instantiates a new event agent.
	 */
	public EventAgent() {
	}

	/**
	 * Gets the subevents.
	 *
	 * @return the subevents
	 */
	public List<SubeventsAgent> getSubevents() {
		if (subevents == null) {
			subevents = new ArrayList<>();
		}
		return subevents;
	}

	/**
	 * Sets the subevents.
	 *
	 * @param subevents
	 *            the new subevents
	 */
	public void setSubevents(List<SubeventsAgent> subevents) {
		this.subevents = subevents;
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
	 * Gets the endpoint.
	 *
	 * @return the endpoint
	 */
	public String getEndpoint() {
		return endpoint;
	}

	/**
	 * Sets the endpoint.
	 *
	 * @param endpoint
	 *            the new endpoint
	 */
	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}

	/**
	 * Gets the default product.
	 *
	 * @return the default product
	 */
	public String getDefaultProduct() {
		return defaultProduct;
	}

	/**
	 * Sets the default product.
	 *
	 * @param defaultProduct
	 *            the new default product
	 */
	public void setDefaultProduct(String defaultProduct) {
		this.defaultProduct = defaultProduct;
	}

	/**
	 * Gets the default order.
	 *
	 * @return the default order
	 */
	public String getDefaultOrder() {
		return defaultOrder;
	}

	/**
	 * Sets the default order.
	 *
	 * @param defaultOrder
	 *            the new default order
	 */
	public void setDefaultOrder(String defaultOrder) {
		this.defaultOrder = defaultOrder;
	}

	/**
	 * Gets the platform.
	 *
	 * @return the platform
	 */
	public String getPlatform() {
		return platform;
	}

	/**
	 * Sets the platform.
	 *
	 * @param platform
	 *            the new platform
	 */
	public void setPlatform(String platform) {
		this.platform = platform;
	}

}
