package com.millicom.rm.ejb.mdb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.audit.DetailAudit;
import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumActionPersistence;
import com.millicom.rm.api.enums.EnumReturnType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.jms.Queue;
import com.millicom.rm.api.jms.SenderQueueMessage;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.MethodData;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.entity.audit.LogAudit;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * Cola de mensajes encarga de registrar los eventos de persistencia sobre las
 * entidades del sistema
 * 
 * @author gquinones
 *
 */
@MessageDriven(activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue"),
		@ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = Queue.QUEUE_NAME_LOG_AUDIT),
		@ActivationConfigProperty(propertyName = "DLQMaxResent", propertyValue = "0") })
public class LogAuditBean implements MessageListener {

	/**
	 * 
	 */
	private static final Long TIME_REQUEUE = 15l;

	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/**
     * 
     */
	private static final RMLogger logger = RMLoggerFactory.getLogger(LogAuditBean.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.jms.MessageListener#onMessage(javax.jms.Message)
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void onMessage(Message message) {
		logger.debug("Starts review of the audit");

		if (message != null && message instanceof ObjectMessage) {
			ObjectMessage objectMessage = (ObjectMessage) message;

			try {
				// Se obtiene el objeto detalle auditoria enviado
				DetailAudit detailAudit = (DetailAudit) objectMessage.getObject();

				// Si el objeto recibido no es nulo
				if (detailAudit != null) {
					// Se obtiene la clase que debe ser auditada

					ClassConfigAudit classAudit = HandlerLookupEjb.getClassConfigAuditManager().getClassConfigAudit(
							detailAudit.getEntity().getClass().getName());

					if (classAudit == null) {
						logger.warn("The class " + detailAudit.getEntity().getClass().getName() + " no audit settings");

					} else if (HandlerLookupEjb.getConfigAuditManager().isEnableAudit(classAudit)) {
						List<LogAudit> logAudit = buildLogAudit(detailAudit, classAudit);

						try {
							HandlerLookupEjb.getLogAuditManager().persist(logAudit);
							logger.debug("Auditoria almacenada correctamente para la entidad "
									+ classAudit.getClassEntity());
						} catch (BasePersistenceException ep) {
							logger.warn("Error...", ep);
							requeueAudit(detailAudit);
						}

					} else {
						logger.debug("The entity " + classAudit.getClassEntity() + " not have audit enabled");
					}
				} else {
					logger.debug("The information sent to the queue is empty");
				}

			} catch (Exception ex) {
				logger.error("An error has occurred registering the audit log.", ex);
			}
		}
		logger.debug("End audit");
	}

	/**
	 * Toma un detalle y construye un log
	 * 
	 * @param detailAudit
	 * @return
	 * @author jahenao
	 */
	private List<LogAudit> buildLogAudit(DetailAudit detailAudit, ClassConfigAudit classConfigAudit) {
		logger.debug("Building the audit to the entity " + classConfigAudit.getClassEntity());

		List<LogAudit> listLogsAudit = new ArrayList<LogAudit>();

		List<String> listFields = null;

		try {
			listFields = HandlerLookupEjb.getDetailConfigAuditManager().getListFieldsAudit(classConfigAudit);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the list of fields for the entity : " + classConfigAudit.getClassEntity(), e);
			return Collections.emptyList();
		}

		List<MethodData> methodsGetters = ReflectionUtil.getInstance().getGettersMethods(
				detailAudit.getEntity().getClass());

		for (MethodData methodData : methodsGetters) {

			if (listFields == null || listFields.contains(methodData.getFieldName())) {
				try {

					Object obj = methodData.getMethod().invoke(detailAudit.getEntity());

					if (EnumReturnType.STANDARD.equals(methodData.getReturnType())) {

						if (obj != null && !StringUtils.EMPTY.equals(obj.toString())) {

							if (EnumActionPersistence.SAVE.equals(detailAudit.getTypeAction())) {
								listLogsAudit.add(buildLog(detailAudit, classConfigAudit, methodData.getFieldName(),
										null, obj.toString()));

							} else if (EnumActionPersistence.DELETE.equals(detailAudit.getTypeAction())) {
								listLogsAudit.add(buildLog(detailAudit, classConfigAudit, methodData.getFieldName(),
										obj.toString(), null));

							} else if (EnumActionPersistence.EDIT.equals(detailAudit.getTypeAction())) {

								LogAudit eb = HandlerLookupEjb.getLogAuditManager().getLastLogStoredByField(
										methodData.getFieldName(), detailAudit.getEntity());

								if (eb != null) {

									Object obj2 = eb.getNewData();

									if (obj2 != null && !StringUtils.EMPTY.equals(obj2.toString())) {
										if (!obj.toString().equals(obj2)) {
											listLogsAudit.add(buildLog(detailAudit, classConfigAudit,
													methodData.getFieldName(), obj2.toString(), obj.toString()));
										}
									} else {
										listLogsAudit.add(buildLog(detailAudit, classConfigAudit,
												methodData.getFieldName(), null, obj.toString()));
									}
								} else {
									listLogsAudit.add(buildLog(detailAudit, classConfigAudit,
											methodData.getFieldName(), null, obj.toString()));
								}
							}

						} else {

							if (EnumActionPersistence.SAVE.equals(detailAudit.getTypeAction())
									|| EnumActionPersistence.DELETE.equals(detailAudit.getTypeAction())) {

								listLogsAudit.add(buildLog(detailAudit, classConfigAudit, methodData.getFieldName(),
										null, null));
							}
						}
					}
				} catch (Exception ex) {
					logger.error("", ex);
				}
			}
		}

		return listLogsAudit;

	}

	/**
	 * @param detailAudit
	 * @param classConfigAudit
	 * @param fieldName
	 * @param beforeData
	 * @param newData
	 * @return
	 */
	private LogAudit buildLog(DetailAudit detailAudit, ClassConfigAudit classConfigAudit, String fieldName,
			String beforeData, String newData) {

		LogAudit logAudit = new LogAudit();
		logAudit.setEntity(classConfigAudit);
		logAudit.setSourceHost(detailAudit.getSourceHost());
		logAudit.setStatus(EnumStatus.ACTIVE);
		logAudit.setDateEvent(detailAudit.getDateEvent());
		logAudit.setTypeAction(detailAudit.getTypeAction());
		logAudit.setUserExecutor(detailAudit.getUserExecutor());
		logAudit.setBeforeData(beforeData);
		logAudit.setNewData(newData);
		logAudit.setFieldName(fieldName);

		try {

			MethodData methodPK = ReflectionUtil.getInstance().getPrimaryKeyMethod(detailAudit.getEntity().getClass());

			EntityBase eb = em.find(detailAudit.getEntity().getClass(),
					methodPK.getMethod().invoke(detailAudit.getEntity()));

			if (eb == null) {
				return logAudit;
			}

			if (!EnumReturnType.PRIMARY_KEY_EMBEDDED.equals(methodPK.getReturnType())) {
				logAudit.setPk1(methodPK.getFieldName());
				logAudit.setValuePk1(methodPK.getMethod().invoke(eb).toString());
			}

		} catch (Exception ex) {
			logger.error("Ha ocurrido un error obteniendo la llave primaria de la entidad "
					+ detailAudit.getEntity().getClass().getSimpleName(), ex);
			return null;
		}

		return logAudit;

	}

	/**
	 * @param detailAudit
	 */
	private void requeueAudit(DetailAudit detailAudit) {
		try {
			synchronized (detailAudit) {
				detailAudit.wait(TIME_REQUEUE * 1000);
			}

			SenderQueueMessage.getInstance().sendMessage(detailAudit, Queue.QUEUE_NAME_LOG_AUDIT);
		} catch (Exception ex) {
			logger.error("An error has occurred trying to requeue the audit " + detailAudit, ex);
		}
	}
}