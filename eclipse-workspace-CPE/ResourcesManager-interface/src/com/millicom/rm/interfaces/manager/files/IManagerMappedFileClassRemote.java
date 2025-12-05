package com.millicom.rm.interfaces.manager.files;

import javax.ejb.Remote;

import com.millicom.rm.entity.files.MappedFileClass;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 * 
 */
@Remote
public interface IManagerMappedFileClassRemote extends IManagerPersistence<MappedFileClass> {
	
}
