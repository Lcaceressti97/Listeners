package com.millicom.rm.web.beans.asyncReport;

import java.io.File;
import java.io.Serializable;
import java.util.Map;

import javax.faces.application.FacesMessage;

import org.primefaces.context.RequestContext;

import com.millicom.rm.api.dto.AsynchronousReportDTO;
import com.millicom.rm.api.enums.EnumAsyncReportStatus;
import com.millicom.rm.api.enums.EnumAsyncReportType;
import com.millicom.rm.api.enums.EnumAttachmentType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.jms.Queue;
import com.millicom.rm.api.jms.SenderQueueMessage;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.FileUtil;
import com.millicom.rm.entity.async.AsynchronousReport;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * AdminAsyncReportImpl.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-jun-2016 15:51:35 2016
 */
public class AdminAsyncReportImpl implements BehaviorGlobal, BehaviorSearch, Serializable {

	/** The serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	private static final String FORM_ID = ":formAdminAsyncReport";

	/** The taskList. */
	private AsyncReportList asyncReportList;

	/** The type. */
	private AsynchronousReport asyncReport;

	/** The taskTarget. */
	private AsynchronousReport asyncreportTarget;

	/** The taskTarget. */
	private AsynchronousReportDTO asyncReportFilter;
	

	/** Attribute that determine logger. */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminAsyncReportImpl.class);


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {

		asyncReportFilter = new AsynchronousReportDTO();
		asyncReportList = new AsyncReportList(Boolean.TRUE, Boolean.FALSE);
		asyncReport = new AsynchronousReport();
		asyncReport.setStatus(EnumStatus.ACTIVE);
		asyncReport.setUser((User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED));
		asyncReportList.populateQueryParams(asyncReport);
	}
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	public Boolean search() throws BaseException, ValidationException {
		asyncReport = new AsynchronousReport();
		asyncReport.setStatus(EnumStatus.ACTIVE);
		asyncReport.setUser((User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED));

		if (asyncReportFilter.getId() != null) {
			asyncReport.setId(asyncReportFilter.getId());
		}

		if (asyncReportFilter.getType() != null) {
			asyncReport.setType(asyncReportFilter.getType());
		}
		
		asyncReportList = new AsyncReportList(Boolean.TRUE, Boolean.FALSE);
		asyncReportList.populateQueryParams(asyncReport);
		return !asyncReportList.isEmptyResultList();
		
	}
	

	/**
	 * Cleans the filter.
	 */
	public void cleanFilter() {

		try {
			asyncReport = new AsynchronousReport();
			asyncReportFilter = new AsynchronousReportDTO();
			asyncReportList = new AsyncReportList(Boolean.FALSE, Boolean.FALSE);
		} catch (Exception e) {
			logger.error("Error cleaning the filter", e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
	}

	/**
	 * Download report.
	 */
	public void downloadReport() {

		try {
			//Getting a file report from server path
			String filePath = Constants.ASYNC_REPORT_SUFFIX + asyncreportTarget.getId() + "."
					+ EnumAttachmentType.XLSX.getExtension();
			File file = new File(filePath);
			if (file.exists()) {
				
				String fileName = file.getName();
				if (fileName.endsWith(".xlsx")) {
					fileName = fileName.substring(0, fileName.indexOf(".xlsx"));
				}
				// Downloading report generated
				FileUtil.getInstance().downloadFile(file,fileName, EnumAttachmentType.XLSX,
						FacesUtil.getResponse());

				// Updating asynReport status to inactive after download
				AsynchronousReport asynchronousReport = HandlerLookupEjb.getAsyncRepotManager().findById(asyncreportTarget.getId());
				HandlerLookupEjb.getAsyncRepotManager().disable(asynchronousReport);
				//Updating view
				RequestContext.getCurrentInstance().update(FORM_ID);
				//Remove downloaded file from server path
				FileUtil.getInstance().deleteFile(filePath);
				//Updating data 
				cleanFilter();
				search();
		
			} else {
				// Error message
				logger.error("File : " + file.getName() + " does not exist");
			}
		} catch (BasePersistenceException e) {
			// Error message
			logger.error("Error...", e);
		} catch (Exception e) {
			// Error message
			logger.error("Error...", e);
		}
	}
	

	/**
	 * Send message to queue.
	 *
	 * @param reportList the report list
	 * @param className the class name
	 * @param reportType the report type
	 */
	public void sendMessageToQueue(Map<String, Object> asyncQueryParams, Class<?> className,
			EnumAsyncReportType reportType, User user) {
			
			//Creating a pending asynReport record
			AsynchronousReportDTO asynchronousReportDTO = new AsynchronousReportDTO();
			AsynchronousReport asynchronousReport = new AsynchronousReport();
			asynchronousReport.setStatus(EnumStatus.ACTIVE);
			asynchronousReport.setType(reportType);
			asynchronousReport.setReportStatus(EnumAsyncReportStatus.PENDING);
			asynchronousReport.setUser(user);
			
			try {
				asynchronousReport = HandlerLookupEjb.getAsyncRepotManager().persist(asynchronousReport);
				if (asynchronousReport.getId() != null) {
					//Creating report queue message
					asynchronousReportDTO.setId(asynchronousReport.getId());
					asynchronousReportDTO.setType(asynchronousReport.getType());
					asynchronousReportDTO.setReportStatus(asynchronousReport.getReportStatus());
					asynchronousReportDTO.setEntity(className);
					asynchronousReportDTO.setAsyncQueryParams(asyncQueryParams);
					//Sending report message to queue
					SenderQueueMessage.getInstance().sendMessage(asynchronousReportDTO,
							Queue.QUEUE_NAME_ASYNCHRONOUS_REPORTS);
					//Asynchronous report message info
					FacesMessages.printMessageBundle(null, KeyMessages.ASYNC_REPORT_GENERATED_MESSAGE, FacesMessage.SEVERITY_INFO,asynchronousReport.getId());
				}
			} catch (BasePersistenceException e) {
				// Error message
				FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
				logger.error("Error...", e);
			}
	}
	
	public Boolean getFileExist(){
		return false;
	}

	/**
	 * Gets the async report list.
	 *
	 * @return the async report list
	 */
	public AsyncReportList getAsyncReportList() {
		return asyncReportList;
	}

	/**
	 * Sets the async report list.
	 *
	 * @param asyncReportList
	 *            the new async report list
	 */
	public void setAsyncReportList(AsyncReportList asyncReportList) {
		this.asyncReportList = asyncReportList;
	}

	/**
	 * Gets the async report filter.
	 *
	 * @return the async report filter
	 */
	public AsynchronousReportDTO getAsyncReportFilter() {
		return asyncReportFilter;
	}

	/**
	 * Sets the async report filter.
	 *
	 * @param asyncReportFilter
	 *            the new async report filter
	 */
	public void setAsyncReportFilter(AsynchronousReportDTO asyncReportFilter) {
		this.asyncReportFilter = asyncReportFilter;
	}

	/**
	 * Gets the asyncreport target.
	 *
	 * @return the asyncreport target
	 */
	public AsynchronousReport getAsyncreportTarget() {
		return asyncreportTarget;
	}

	/**
	 * Sets the asyncreport target.
	 *
	 * @param asyncreportTarget the new asyncreport target
	 */
	public void setAsyncreportTarget(AsynchronousReport asyncreportTarget) {
		this.asyncreportTarget = asyncreportTarget;
	}
}
