package com.millicom.rm.interfaces.manager.audit;

import javax.ejb.Remote;

import com.millicom.rm.entity.audit.WSAuditMaster;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 *
 */
@Remote
public interface IManagerWSAuditMasterRemote extends IManagerPersistence<WSAuditMaster>{

}
