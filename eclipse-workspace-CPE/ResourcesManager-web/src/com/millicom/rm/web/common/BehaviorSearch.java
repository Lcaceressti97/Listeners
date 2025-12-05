package com.millicom.rm.web.common;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;



/**
 * Interface to be implemented by the EJBs to include the search action
 * 
 * @author stefanini
 *
 */
public interface BehaviorSearch {

	/**
	 * Searches the registers with the selected criteria. If a register was found, 
	 * returns true, if no, false 
	 * 
	 * @throws BaseException ValidationException
	 */
	public Boolean search() throws BaseException, ValidationException;
}
