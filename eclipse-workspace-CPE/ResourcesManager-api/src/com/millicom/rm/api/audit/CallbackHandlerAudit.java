package com.millicom.rm.api.audit;

import java.util.Calendar;
import java.util.Date;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumActionPersistence;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.jms.Queue;
import com.millicom.rm.api.jms.SenderQueueMessage;
import com.millicom.rm.api.util.RMUtil;

/**
 * @author gquinones
 *
 */
public final class CallbackHandlerAudit {
	
	/**
	 * Default constructor
	 */
	private CallbackHandlerAudit(){
		
	}
	
	/**
	 * @param entityBase
	 */
	public static void createAuditSave(EntityBase entityBase){
	
		if (!(entityBase instanceof IAudit)){
			//If the entity in not the audit log
			DetailAudit detailAudit = getDetailAudit(EnumActionPersistence.SAVE, entityBase);
			SenderQueueMessage.getInstance().sendMessage(detailAudit, Queue.QUEUE_NAME_LOG_AUDIT);
		}
	}
	
	/**
	 * @param entityBase
	 */
	public static void createAuditEdit(EntityBase entityBase){
		
		if (!(entityBase instanceof IAudit)){
			//If the entity in not the audit log		
			DetailAudit auditDetail = null;
			
			//Checks if there was a deactivation of the log to take as a removal
			if(EnumStatus.INACTIVE.equals(entityBase.getStatus())){
				auditDetail = getDetailAudit(EnumActionPersistence.DELETE, entityBase);
			}else{
				auditDetail = getDetailAudit(EnumActionPersistence.EDIT, entityBase);
			}
			//Sends the object to the queue of audit 
			SenderQueueMessage.getInstance().sendMessage(auditDetail, Queue.QUEUE_NAME_LOG_AUDIT);
		}
		
	}
	
	/**
	 * Makes audit when a register is deleted
	 * 
	 */
	public static void createAuditDelete(EntityBase entityBase){
		
		//If the entity in not the audit log
		if (!(entityBase instanceof IAudit)){			
			DetailAudit auditDetail = getDetailAudit(EnumActionPersistence.DELETE, entityBase);
			SenderQueueMessage.getInstance().sendMessage(auditDetail, Queue.QUEUE_NAME_LOG_AUDIT);
		}
	}

	/**
	 * @param action
	 * @param entityBase
	 * @return
	 */
	private static DetailAudit getDetailAudit(EnumActionPersistence action, EntityBase entityBase) {
		DetailAudit da = new DetailAudit();

		// Sends the current object 
		da.setEntity((EntityBase) entityBase.clone());

		// Sets the system date
		da.setDateEvent(new Date());
		Calendar c = Calendar.getInstance();
		c.set(1970, 0, 1, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE),
				c.get(Calendar.SECOND));
		c.getTime();
		da.setHourEvent(c.getTime());

		// Sets the current action
		da.setTypeAction(action);

		// Finds the IP that throws the event
		da.setSourceHost(RMUtil.getInstance().getIPAddress());

		da.setUserExecutor(RMUtil.getInstance().getUser());

		return da;
	}
}
