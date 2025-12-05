/*
 * Classname: AsynchronousReportsMDB.java
 * @version Mar 21, 2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager.async;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.sql.DataSource;

import com.millicom.rm.api.dto.AsynchronousReportDTO;
import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumAsyncReportStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.jms.Queue;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.ejb.manager.util.ExportDataModelUtil;
import com.millicom.rm.entity.async.AsynchronousReport;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.view.ViewLaborTask;
import com.millicom.rm.entity.business.view.ViewMaterialTask;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.async.IManagerAsynchronousReportRemote;
import com.millicom.rm.interfaces.manager.business.IManagerViewLaborTaskRemote;
import com.millicom.rm.interfaces.manager.business.IManagerViewMaterialTaskRemote;

/**
 * AsynchronousReportsMDB.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 16-jun-2016 15:24:43 2016
 */
@MessageDriven(activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue"),
		@ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = Queue.QUEUE_NAME_ASYNCHRONOUS_REPORTS),
		@ActivationConfigProperty(propertyName = "DLQMaxResent", propertyValue = "0") })
public class AsynchronousReportsMDB implements MessageListener {

	private static final String CALL_ASYNC_MATERIAL_REPORT = "call async material report";

	private static final String CALL_ASYNC_LABOR_REPORT = "call async labor report";

	private static final String CALL_ASYNC_TASK_REPORT = "call async task report";

	private static final String CALL_ASYNC_REPORT = "call async report";

	/** The exportDataModelImpl. */
	private ExportDataModelUtil exportDataModelImpl;

	/** Attribute that determine em. */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/** Attribute that determine ds. */
	@Resource(name = "RM_DS")
	private DataSource ds;

	/** Attribute that determine a Constant of logger. */
	private static final RMLogger logger = RMLoggerFactory.getLogger(AsynchronousReportsMDB.class);

	/**
	 * The time logger.
	 */
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory
			.getTimeLogger(AsynchronousReportsMDB.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.jms.MessageListener#onMessage(javax.jms.Message)
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void onMessage(Message message) {
		logger.debug("Starts asynchronous report generation");


		if (message != null && message instanceof ObjectMessage) {
			ObjectMessage objectMessage = (ObjectMessage) message;
			Object object = null;

			try {
				object = objectMessage.getObject();
			} catch (JMSException e1) {
				logger.error("Error on get object MDB message", e1);

				return;
			}

			if(object != null && object instanceof AsynchronousReportDTO){

				AsynchronousReportDTO asyncReport = (AsynchronousReportDTO) object;
				
				Long id = asyncReport.getId();

				if (exportDataModelImpl == null) {
					exportDataModelImpl = new ExportDataModelUtil();
				}

				logger.debug("asynchronous report id : " + id);

				List<? extends EntityBase> reportList = new ArrayList<EntityBase>();

				// Getting report data
				reportList=searchReportData(asyncReport.getAsyncQueryParams(),
						asyncReport.getEntity(), id);
				// create report file
				try {
					int n = 100;
					if(reportList.size()>n) {
					
						int sizeReport = (int) Math.ceil(reportList.size()/ Double.valueOf(n));
						for(int i = 1; i <= sizeReport; i++ ) {
							
							List<? extends EntityBase> subReporList = new ArrayList<EntityBase>();
							if (i == sizeReport) {
								
								subReporList =  reportList.subList((i*n)-n, (subReporList.size()));	
								exportDataModelImpl.asyncrhonousExport(subReporList, asyncReport.getEntity(), id, i);
								updateReport(Long.parseLong(id+"_"+i));
							 }else {
							   
							    subReporList =  reportList.subList((i*n)-n, (i*n));
							    exportDataModelImpl.asyncrhonousExport(subReporList, asyncReport.getEntity(), id, i);
							    updateReport(Long.parseLong(id+"_"+i));
							 }
						}					
					}else {
						exportDataModelImpl.asyncrhonousExport(reportList, asyncReport.getEntity(), id, 0);
						// update report status to generated
						updateReport(id);
				  }
					
				} catch (BaseException e) {
					
					logger.error("Error on generate reporte", e);
					
					updateReportError(id);
					
				}

			} else {
				logger.error("Object instance is not valid or null ");
			}

		}


		logger.debug("End asynchronous report generation, id : ");

	}

	/**
	 * Update report error.
	 *
	 * @param id
	 *            the id
	 */
	private void updateReportError(Long id) {
		try {
			IManagerAsynchronousReportRemote asynchronousReportRemote = HandlerLookupEjb.getAsyncRepotManager();
			
			AsynchronousReport asynchronousReport = null;

			if (id != null){
				// If an error occurs, update report status to error
				asynchronousReport = asynchronousReportRemote.findById(id);

			}else{
				//If error was cached after server re-start
				asynchronousReport = asynchronousReportRemote.findLastRegister();
			}

			if(EnumAsyncReportStatus.PENDING.equals(asynchronousReport.getReportStatus())){						
				asynchronousReport.setReportStatus(EnumAsyncReportStatus.ERROR);
				asynchronousReportRemote.update(asynchronousReport);
			}
		} catch (Exception e) {
			logger.error("Error on update state report ", e);
		}
	}

	/**
	 * Update report.
	 *
	 * @param asynchronousReportRemote
	 *            the asynchronous report remote
	 * @param id
	 *            the id
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	private void updateReport(Long id) {
		try {
			
			IManagerAsynchronousReportRemote asynchronousReportRemote = HandlerLookupEjb.getAsyncRepotManager();
			
			AsynchronousReport asynchronousReport = asynchronousReportRemote.findById(id);
			asynchronousReport.setReportStatus(EnumAsyncReportStatus.GENERATED);
			asynchronousReportRemote.update(asynchronousReport);
		} catch (Exception e) {
			logger.error("Error on update state report "+id, e);
		}
	}

	/**
	 * Search report data.
	 *
	 * @param asyncQueryParams the async query params
	 * @param entity the entity
	 * @param reportId the report id
	 * @return the list<? extends entity base>
	 */
	@SuppressWarnings("unchecked")
	private List<? extends EntityBase> searchReportData(
			Map<String, Object> asyncQueryParams, Class<?> entity, Long reportId) {

		List<? extends EntityBase> reportList = new ArrayList<EntityBase>();

		TimerLogLatch latch = TIME_LOGGER.startTimeLog(CALL_ASYNC_REPORT);

		try {

			if (Task.class.isAssignableFrom(entity)) {
				List<String> restrictions = (List<String>)asyncQueryParams.get(Constants.ASYNC_VIEW_LIST_RESTRICTIONS);
				Map<String, Object> params = (Map<String, Object>)asyncQueryParams.get(Constants.ASYNC_VIEW_MAP_PARAMS);

				latch = TIME_LOGGER.startTimeLog(CALL_ASYNC_TASK_REPORT);

				reportList =  HandlerLookupEjb.getTaskManager().getDataForAsyncReport(restrictions, params);


			}

			if (ViewLaborTask.class.isAssignableFrom(entity)) {

				IManagerViewLaborTaskRemote managerViewLabor = (IManagerViewLaborTaskRemote) HandlerLookupEjb
						.getManagerInstance(IManagerViewLaborTaskRemote.EJB_NAME,
								IManagerViewLaborTaskRemote.class);

				List<String> restrictions = (List<String>)asyncQueryParams.get(Constants.ASYNC_VIEW_LIST_RESTRICTIONS);
				Map<String, Object> params = (Map<String, Object>)asyncQueryParams.get(Constants.ASYNC_VIEW_MAP_PARAMS);

				latch = TIME_LOGGER.startTimeLog(CALL_ASYNC_LABOR_REPORT);
				reportList =  managerViewLabor.getDataForAsyncReport(restrictions, params);
			}

			if (ViewMaterialTask.class.isAssignableFrom(entity)) {

				IManagerViewMaterialTaskRemote managerViewMaterial = (IManagerViewMaterialTaskRemote) HandlerLookupEjb
						.getManagerInstance(IManagerViewMaterialTaskRemote.EJB_NAME,
								IManagerViewMaterialTaskRemote.class);

				List<String> restrictions = (List<String>)asyncQueryParams.get(Constants.ASYNC_VIEW_LIST_RESTRICTIONS);
				Map<String, Object> params = (Map<String, Object>)asyncQueryParams.get(Constants.ASYNC_VIEW_MAP_PARAMS);

				latch = TIME_LOGGER.startTimeLog(CALL_ASYNC_MATERIAL_REPORT);
				reportList =  managerViewMaterial.getDataForAsyncReport(restrictions, params);
			}

		} catch (Exception e) {
			logger.error(
					"An error has occurred getting  data för asynchronous report  with id : " + reportId, e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return reportList;
	}
}
