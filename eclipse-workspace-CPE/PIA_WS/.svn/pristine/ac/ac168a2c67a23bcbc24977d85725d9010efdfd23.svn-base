package hn.com.tigo.pia.ws.err;

import java.io.Serializable;

import javax.xml.ws.WebFault;


/**
 * The Class InvalidUserFaultException.
 *
 */
@WebFault(name="InvalidUserFault")
public class InvalidUserFaultException extends Exception implements Serializable{

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 8552982410590476665L;

	/** The fault info. */
	private final InvalidUserFaultInfo faultInfo;

	/**
	 * Instantiates a new invalid user fault exception.
	 *
	 * @param faultInfo the fault info
	 */
	public InvalidUserFaultException(InvalidUserFaultInfo faultInfo) {
		this.faultInfo = faultInfo;
	}

	/**
	 * Gets the fault info.
	 *
	 * @return the fault info
	 */
	public InvalidUserFaultInfo getFaultInfo() {
		return this.faultInfo;
	}
}