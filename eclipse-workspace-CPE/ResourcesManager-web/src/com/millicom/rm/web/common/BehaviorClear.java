package com.millicom.rm.web.common;

import com.millicom.rm.api.exceptions.BaseException;

/**
 * Interface to be implemented by the EJBs to include the clear action
 * 
 * @author stefanini
 *
 */
public interface BehaviorClear {

	/**
	 * Contains the logic to manage the clear event.
	 * 
	 * @throws ExcepcionBase
	 */
	public void clear() throws BaseException;
}
