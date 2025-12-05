package hn.com.tigo.pia.ws.err;

import java.io.Serializable;

import javax.xml.ws.WebFault;

/**
 * The Class InvalidTokenFaultException.
 *
 */
@WebFault(name="InvalidTokenFault")
public class InvalidTokenFaultException extends Exception implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -4844392577966627445L;

	/** The fault info. */
	private final InvalidTokenFaultInfo faultInfo;

	/**
	 * Instantiates a new invalid token fault exception.
	 *
	 * @param faultInfo the fault info
	 */
	public InvalidTokenFaultException(InvalidTokenFaultInfo faultInfo) {
		this.faultInfo = faultInfo;
	}

	/**
	 * Gets the fault info.
	 *
	 * @return the fault info
	 */
	public InvalidTokenFaultInfo getFaultInfo() {
		return this.faultInfo;
	}

}