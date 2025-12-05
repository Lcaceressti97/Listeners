package com.millicom.rm.ejb.manager.audit;

import java.util.HashMap;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumReturnType;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.MethodData;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.audit.LogAudit;
import com.millicom.rm.interfaces.manager.audit.IManagerLogAuditRemote;

/**
 * Session Bean implementation class ManagerLogAuditBean
 * 
 * @author gquinones
 */
@Stateless(mappedName = "managerLogAuditBean")
public class ManagerLogAuditBean extends ManagerPersistence<LogAudit> implements IManagerLogAuditRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;
	
	 /**
     * 
     */
    private static final RMLogger logger = RMLoggerFactory.getLogger(ManagerLogAuditBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
	
	public LogAudit getLastLogStoredByField(String fieldName, EntityBase entity) throws BasePersistenceException {
		
		HashMap<String, Object> params = new HashMap<String, Object>();
		StringBuilder query = new StringBuilder();
		LogAudit logAudit = new LogAudit();
		
		MethodData methodPK = ReflectionUtil.getInstance().getPrimaryKeyMethod(entity.getClass());
		
		try{
		
			if(!EnumReturnType.PRIMARY_KEY_EMBEDDED.equals(methodPK.getReturnType())){
				logAudit.setPk1(methodPK.getFieldName());
				logAudit.setValuePk1(methodPK.getMethod().invoke(entity).toString());		
			}
			
			query.append("SELECT la ");
			query.append("FROM LogAudit la ");
			query.append("WHERE la.pk1 = :PK1 ");
			query.append("AND la.valuePk1 = :VALUE_PK1 ");			
			query.append("AND la.fieldName = :FIELD_NAME ");		
			query.append("ORDER BY la.dateEvent DESC");
			
			params.put("PK1", logAudit.getPk1());
			params.put("VALUE_PK1", logAudit.getValuePk1());
			params.put("FIELD_NAME", fieldName);		
		
			//Se obtiene el primer registro que se encuentre
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
		}catch(Exception ex){
			logger.error("Ha ocurrido un error tratando de consultar el log mas reciente para el registro del campo: "+fieldName, ex);
			throw new BasePersistenceException(ex.getMessage());
		}
	}
}
