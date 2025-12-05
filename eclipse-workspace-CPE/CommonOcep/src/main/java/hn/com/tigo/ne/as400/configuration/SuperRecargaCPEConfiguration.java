package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;

/**
 * SuperRecargaCPEConfiguration.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 04-10-2019 05:14:20 PM 2019
 */
public class SuperRecargaCPEConfiguration implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine productID. */
	private String productID;

	/**
	 * Instantiates a new super recarga CPE configuration.
	 */
	public SuperRecargaCPEConfiguration() {
	}

	/**
	 * Gets the product ID.
	 *
	 * @return the product ID
	 */
	public String getProductID() {
		return productID;
	}

	/**
	 * Sets the product ID.
	 *
	 * @param productID the new product ID
	 */
	public void setProductID(String productID) {
		this.productID = productID;
	}

}
