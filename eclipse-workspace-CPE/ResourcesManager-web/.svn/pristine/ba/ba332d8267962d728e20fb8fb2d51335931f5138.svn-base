/**
 * 
 */
package com.millicom.rm.web.common;

import com.millicom.rm.api.exceptions.BaseException;

/**
 * Interface to be implemented by the EJBs to include the forwarding actions
 * 
 * @author stefanini
 *
 */
public interface BehaviorForward {
	
	/**
	 * Contains the logic to manage the forward event for the creation of the entity.
	 * @return
	 * @throws BaseException
	 */
	public String forwardCreate() throws BaseException;
	
	/**
	 * Contains the logic to manage the forward event for the edition of the entity.
	 * @return
	 * @throws BaseException
	 */
	public String forwardEdit() throws BaseException;
	
	/**
	 * Contains the logic to manage the forward event for the cancellation.
	 * @return
	 * @throws BaseException
	 */
	public String forwardBack() throws BaseException;
	
}
