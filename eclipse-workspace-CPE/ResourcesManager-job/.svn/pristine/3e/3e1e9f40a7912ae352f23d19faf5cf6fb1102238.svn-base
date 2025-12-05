package com.millicom.rm.job;

import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.entity.business.ContractType;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;

/**
 * Job to synchronize the contract type
 * 
 * @author stefanini
 *
 */
public class ContractTypeJob extends AbstractJob{
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ContractTypeJob.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {		
		logger.info("++++++++++++++++++++++The Contract type job is running+++++++++++++++++++");
		try {
			getSynchronizer().getData(EnumDataSync.SYNC_CONTRACT_TYPE);
			logger.info("++++++++++++++++++++++The Contrac type job was successful +++++++++++++++++++");
		} catch (SynchronizationException e) {
			throw new JobExecutionException("Error getting the contract type", e);
		}		
	}
	
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private ISynchronizer<ContractType> getSynchronizer() {
		return (ISynchronizer<ContractType>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_CONTRACT_TYPE);
	}

}
