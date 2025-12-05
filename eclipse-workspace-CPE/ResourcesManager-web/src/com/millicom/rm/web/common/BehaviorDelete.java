package com.millicom.rm.web.common;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.validations.ResultMessage;

/**
 * Interface to be implemented by the EJBs to include the delete action
 * 
 * @author stefanini
 *
 */
public interface BehaviorDelete {

	/**
	 * Contains the logic to manage the delete event.
	 * 
	 * @throws ValidationException
	 * @throws BaseException
	 */
	public ResultMessage delete() throws BaseException, ValidationException;
	
	
	/**
	 * @return
	 */
	public String preConfirmationDelete();
}
