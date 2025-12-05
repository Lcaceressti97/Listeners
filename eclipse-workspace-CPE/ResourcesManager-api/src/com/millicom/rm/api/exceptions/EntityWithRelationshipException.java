package com.millicom.rm.api.exceptions;

import java.io.Serializable;


/**
 * @author gquinones
 *
 */
public class EntityWithRelationshipException extends BasePersistenceException implements Serializable{
	
	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * @param exceptionMessage
	 */
	public EntityWithRelationshipException(String exceptionMessage) {
		super(exceptionMessage);
	}

	/**
	 * @param exceptionMessage
	 * @param originalException
	 * @param messageCode
	 * @param messageParameters
	 */
	public EntityWithRelationshipException(String exceptionMessage,
			Exception originalException, String messageCode,
			Object... messageParameters) {
		super(exceptionMessage, originalException, messageCode, messageParameters);
	}

	/**
	 * @param exceptionMessage
	 * @param originalException
	 */
	public EntityWithRelationshipException(String exceptionMessage,
			Exception originalException) {
		super(exceptionMessage, originalException);
	}

	/**
	 * @param messageCode
	 * @param messageParameters
	 */
	public EntityWithRelationshipException(String messageCode,
			Object... messageParameters) {
		super(messageCode, messageParameters);
	}

	/**
	 * @param exceptionMessage
	 * @param messageCode
	 * @param messageParameters
	 */
	public EntityWithRelationshipException(String exceptionMessage, String messageCode,
			Object... messageParameters) {
		super(exceptionMessage, messageCode, messageParameters);
	}
}
