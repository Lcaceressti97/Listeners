package com.millicom.rm.interfaces.sync;

import javax.ejb.Remote;

import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.TaskTypeMaterial;

/**
 * ISyncTaskTypeMaterialRemote.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 18-jul-2016 12:34:29 2016
 */
@Remote
public interface ISyncTaskTypeMaterialRemote extends ISynchronizer<TaskTypeMaterial> {

}
