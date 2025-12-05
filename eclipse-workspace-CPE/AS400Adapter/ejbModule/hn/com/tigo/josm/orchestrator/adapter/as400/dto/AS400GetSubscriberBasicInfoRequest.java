/**
 * Copyright (c) Tigo Honduras.
 */

package hn.com.tigo.josm.orchestrator.adapter.as400.dto;

/**
 * The AS400GetSubscriberBasicInfoRequest class is a DTO that contains request
 * information.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 6/06/2016 11:35:22
 */
public class AS400GetSubscriberBasicInfoRequest {

	/** Attribute that determine subscriber MSISDN. */
	private String msisdn;
	
	/** Attribute that determine fetch time. */
	private boolean fetchTime;
	
	/**
	 * Instantiates a new a s400 get subscriber basic info request.
	 */
	public AS400GetSubscriberBasicInfoRequest(){
		
	}

	/**
	 * Method responsible to gets the subscriber MSISDN.
	 *
	 * @return the MSISDN
	 */
	public String getMsisdn() {
		return msisdn;
	}

	/**
	 * Method responsible to sets the MSISDN.
	 *
	 * @param msisdn the new MSISDN
	 */
	public void setMsisdn(final String msisdn) {
		this.msisdn = msisdn;
	}

	/**
	 * Method responsible to checks if is fetch time.
	 *
	 * @return true, if is fetch time
	 */
	public boolean isFetchTime() {
		return fetchTime;
	}

	/**
	 * Method responsible to sets the fetch time.
	 *
	 * @param fetchTime the new fetch time
	 */
	public void setFetchTime(final boolean fetchTime) {
		this.fetchTime = fetchTime;
	}
	
}
