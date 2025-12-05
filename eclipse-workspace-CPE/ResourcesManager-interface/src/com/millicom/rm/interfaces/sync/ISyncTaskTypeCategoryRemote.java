package com.millicom.rm.interfaces.sync;

import javax.ejb.Remote;

import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.TaskTypeCategory;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface ISyncTaskTypeCategoryRemote extends ISynchronizer<TaskTypeCategory>{

}
