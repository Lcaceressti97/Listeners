package com.millicom.rm.interfaces.manager.async;

import javax.ejb.Remote;

import com.millicom.rm.entity.async.JobLog;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerJobLogRemote extends IManagerPersistence<JobLog>{

}
