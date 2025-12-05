package com.millicom.rm.interfaces.sync;

import javax.ejb.Remote;

import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.District;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface ISyncDistrictRemote extends ISynchronizer<District>{

}
