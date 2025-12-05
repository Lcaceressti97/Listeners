package com.millicom.rm.web.common;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.validations.ResultMessage;

/**
 * Interface to be implemented by the EJBs to include the save action
 * 
 * @author gquinones
 *
 */
public interface BehaviorSave {

	/**
	 * Persist the data of the current register.
	 * 
	 * @return
	 * @throws BaseException
	 */
	public ResultMessage save() throws BaseException;
	
	/**
	 * Makes the business validations for the insertion. For example: 
	 * required fields, date range.<br/>
	 * If this method throws an exception, the operation is not valid and proceeds
	 * with the revision of the contents messages  in the exception	
	 * <br/>
	 * If the process has not validations, only do a logger.info,not throws  an exception.
	 * 
	 * @throws ValidationException
	 */
	public void validateSave() throws ValidationException;
	
	
	/**
	 * @return
	 */
	public String preConfirmationSave();
	
}
