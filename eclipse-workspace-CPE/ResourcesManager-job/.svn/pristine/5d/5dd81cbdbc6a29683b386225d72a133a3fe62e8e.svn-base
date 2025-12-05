/*
 * Classname: InitialSyncJob.java
 * @version 10/04/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.job;

import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * The Class InitialSyncJob.
 */
public class InitialSyncJob extends AbstractJob {
	
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(InitialSyncJob.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobExecution)
			throws JobExecutionException {
		
		LOGGER.debug("Start initial sync job");
		
		try {
			
			AreaJob areaJob = new AreaJob();
			areaJob.execute(jobExecution);
			
			RegionJob regionJob = new RegionJob();
			regionJob.execute(jobExecution);
			
			DistrictJob districtJob = new DistrictJob();
			districtJob.execute(jobExecution);
			
			ContractTypeJob contractTypeJob = new ContractTypeJob();
			contractTypeJob.execute(jobExecution);
			
			NonAvailabilityTypeJob availabilityTypeJob = new NonAvailabilityTypeJob();
			availabilityTypeJob.execute(jobExecution);
			
			TaskStatusJob statusJob = new TaskStatusJob();
			statusJob.execute(jobExecution);
			
			EngineerTypeJob engineerTypeJob = new EngineerTypeJob();
			engineerTypeJob.execute(jobExecution);
			
		} finally {
			LOGGER.debug("End initial sync job");
		}
		
		
	}

}
