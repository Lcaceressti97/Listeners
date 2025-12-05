package hn.com.tigo.josm.dataservices;

import hn.com.tigo.josm.common.interfaces.CrudServiceAsyncLocal;
import hn.com.tigo.josm.common.util.JOSMConstants;
import hn.com.tigo.josm.dataservices.constants.DataServicesConstants;
import hn.com.tigo.josm.jdbc.entities.GatewayLog;
import hn.com.tigo.josm.jdbc.entities.GatewayLogDetail;
import hn.com.tigo.josm.jdbc.entities.TaskLogger;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.net.InetAddress;
import java.net.UnknownHostException;

import javax.ejb.Asynchronous;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

import org.apache.log4j.Logger;

/**
 * CrudLogger.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 5/05/2015 03:26:57 PM 2015
 */
@Stateless(mappedName = "CrudServiceLogger")
@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
public class CrudServiceLogger implements CrudServiceAsyncLocal{

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(CrudServiceLogger.class);

	/** Attribute that determine the service session. */
	@EJB
	private ServiceSession serviceSession;
	
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CrudServiceAsyncLocal#createAsyncHeader(java.lang.Object)
	 */
	@Override
	public <T> void createAsyncHeader(T t) {
		final GatewayLog log = (GatewayLog) t;

		
		final String subscriberId = log.getGatewayLogDetails().get(0).getSubscriberId();
		SessionBase sessionBase = null;
		try {
			final String localIp = InetAddress.getLocalHost().getHostAddress();
			sessionBase = serviceSession.getSessionBase(Long.valueOf(subscriberId), DataServicesConstants.PARTITION_FILE_LOG);
			log.setHostIp(localIp);
			final Object[] params = log.createSQLParameters();
			final GatewayLog entityLog = new GatewayLog(sessionBase);
			entityLog.executeInsertStatement(GatewayLog.QUERY_INSERT_LOG, params);


		} catch (PersistenceException | UnknownHostException e) {
			LOGGER.error("Header Failed store GatewayLog :: Transaction Id:: " + log.getTransactionId()  + " Message:: " + log.getResponseMessage());
			LOGGER.error(e.getMessage(),e);
		} finally {
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}
	}

	

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CrudServiceAsyncLocal#createAsync(java.lang.Object)
	 */
	@Override
	@Asynchronous
	public <T> void createAsync(T t) {
		final GatewayLog log = (GatewayLog) t;

		
		final String subscriberId = log.getGatewayLogDetails().get(0).getSubscriberId();

		SessionBase sessionBase = null;
		try {
			final String localIp = InetAddress.getLocalHost().getHostAddress();
			sessionBase = serviceSession.getSessionBase(Long.valueOf(subscriberId), DataServicesConstants.PARTITION_FILE_LOG);
			log.setHostIp(localIp);
			final Object[] params = log.createUpdateSQLParameters();
			final GatewayLog entityLog = new GatewayLog(sessionBase);
			entityLog.executeUpdateStatement(GatewayLog.QUERY_UPDATE_LOG, params);
		} catch (PersistenceException | UnknownHostException e) {
			LOGGER.error(e.getMessage(),e);
			LOGGER.error(log.getResponseCode() + " : " +  log.getResponseMessage());
			LOGGER.error("Detail Failed store GatewayLog :: Transaction Id:: " + log.getTransactionId());
			
		} finally {
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}
		
		try {
			sessionBase = serviceSession.getSessionBase(Long.valueOf(subscriberId), DataServicesConstants.PARTITION_FILE_LOG);
			for(GatewayLogDetail detailLog : log.getGatewayLogDetails()){
				final Object[] paramsDetail = detailLog.createSQLParameters(log.getTransactionId());
				final GatewayLogDetail entityDetail = new GatewayLogDetail(sessionBase);
				entityDetail.executeInsertStatement(GatewayLogDetail.QUERY_INSERT, new String[]{"DETAIL_ID"}, paramsDetail);
			}
		} catch (PersistenceException e) {
			LOGGER.error("Detail Failed store GatewayLog :: Transaction Id:: " + log.getTransactionId());
			LOGGER.error(e.getMessage(),e);
		} finally {
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}
	}
	
	
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CrudServiceAsyncLocal#createTransactionLogger(java.lang.Object)
	 */
	@Asynchronous
	@Override
	public <T> void createTransactionLogger(T t) {
		final TaskLogger log = (TaskLogger) t;
		SessionBase sessionBase = null;
		try {
			sessionBase = serviceSession.getSessionBase(0,  JOSMConstants.PARTITION_FILE);
			final Object[] params = {log.getTransactionId(),log.getTaskName(),log.getTime()};
			final TaskLogger entityLog = new TaskLogger(sessionBase);
			entityLog.executeInsertStatement(TaskLogger.QUERY_INSERT_LOG, params);
		} catch (PersistenceException  e) {
			LOGGER.error("Failed to store TaskLogger :: Transaction Id:: " + log.getTransactionId()  + " Message:: " + log.getTransactionId());
			LOGGER.error(e.getMessage(),e);
		} finally {
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}
	}

}
