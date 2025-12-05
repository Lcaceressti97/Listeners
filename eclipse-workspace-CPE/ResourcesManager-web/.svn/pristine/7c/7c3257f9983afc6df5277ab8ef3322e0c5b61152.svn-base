package com.millicom.rm.web.common;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.validations.ResultMessage;

/**
 * Interface to be implemented by the EJBs to include the edit action
 * 
 * @author stefanini
 *
 */
public interface BehaviorEdit {

	/**
	 * Updated the data of the current register.
	 * 
	 * @throws ExcepcionBase
	 */
	public ResultMessage edit() throws BaseException;
	
	/**
	 * Makes the business validations for the edition. For example: 
	 * required fields, date range.<br/>
	 * If this method throws an exception, the operation is not valid and proceeds
	 * with the revision of the contents messages  in the exception	
	 * <br/>
	 * If the process has not validations, only do a logger.info,not throws  an exception.
	 * 
	 * @throws ValidationException
	 */
	public void validateEdit() throws ValidationException;
	
		
	/**
	 * @return
	 */
	public String preConfirmationEdit();
}
