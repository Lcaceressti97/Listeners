
package com.millicom.rm.api.jms;

/**
 * Queue.
 *
 * @author gquinones
 */
public class Queue {
	
	/**
	 * Default constructor.
	 */
	private Queue(){
		
	}
	
	/** The QUEUE_NAME_LOG_AUDIT. */
	public static final String QUEUE_NAME_LOG_AUDIT= "jms/AuditQueue";
	
	
	/** Attribute that determine a Constant of QUEUE_NAME_ASYNCHRONOUS_REPORTS. */
	public static final String QUEUE_NAME_ASYNCHRONOUS_REPORTS= "jms/asynchronousReportsQueue";
	
	/** Attribute that determine a Constant of QUEUE_NAME_ASYNCHRONOUS_REPORTS. */
	public static final String QUEUE_NAME_EMAIL_CARRIER= "jms/EmailCarrierQueue";

}
