package hn.com.tigomoney.configuration.driver;

import hn.com.tigo.adapter.dto.ParameterArray;

/**
 * The Class TigoMoneyConfigurationRequest is used to store the request for the database service.
 * @author ana.sorto
 * @version 2.0.0
 * @since 12/10/2018
 */
public class TigoMoneyConfigurationRequest {

	/** Attribute MSISDN. */
	private long msisdn;

	/** Attribute PRODUCTID. */
	private long productID;

	/** Attribute KEYWORD. */
	private String keyword;

	/** Attribute PARAMETERS. */
	private ParameterArray parameters;

	/**
	 * Gets the subscriber number.
	 * @return the subscriber number.
	 */
	public long getMsisdn() {
		return msisdn;
	}

	/**
	 * Sets the subscriber number.
	 * @param msisdn the subscriber number.
	 */
	public void setMsisdn(long msisdn) {
		this.msisdn = msisdn;
	}

	/**
	 * Gets the ProductId of the request.
	 * @return the ProductId of the request.
	 */
	public long getProductID() {
		return productID;
	}

	/**
	 * Sets the productID the id of the product to use in the service.
	 * @param productID the id of the product to use in the service.
	 */
	public void setProductID(long productID) {
		this.productID = productID;
	}

	/**
	 * Gets the keyword to use for the driver.
	 * @return the keyword to use for the driver.
	 */
	public String getKeyword() {
		return keyword;
	}

	/**
	 * Sets the keyword the word to evaluate if apply to consume the service.
	 * @param keyword the word to evaluate if apply to consume the service.
	 */
	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	/**
	 * Gets the consumed Parameters.
	 * @return the consumed Parameters.
	 */
	public ParameterArray getParameters() {
		return parameters;
	}

	/**
	 * Sets the parameters to consume for the Driver.
	 * @param parameters to consume for the Driver.
	 */
	public void setParameters(ParameterArray parameters) {
		this.parameters = parameters;
	}
}