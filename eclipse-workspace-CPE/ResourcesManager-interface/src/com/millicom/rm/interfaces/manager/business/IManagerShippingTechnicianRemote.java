package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.ShippingTechnician;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * IManagerShippingTechnicianRemote.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 29-ago-2016 14:16:48 2016
 */
@Remote
public interface IManagerShippingTechnicianRemote extends IManagerPersistence<ShippingTechnician> {
	
}
