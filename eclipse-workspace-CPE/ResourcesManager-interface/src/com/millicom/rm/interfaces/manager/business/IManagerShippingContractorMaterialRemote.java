package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.ShippingContractWarehouseMaterial;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * IManagerShippingContractorMaterialRemote.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 31-ago-2016 11:10:59 2016
 */
@Remote
public interface IManagerShippingContractorMaterialRemote extends IManagerPersistence<ShippingContractWarehouseMaterial>{

}
