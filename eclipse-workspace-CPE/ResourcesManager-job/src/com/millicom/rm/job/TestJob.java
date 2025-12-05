package com.millicom.rm.job;

import java.util.Map;

import org.quartz.DisallowConcurrentExecution;
import org.quartz.JobExecutionException;
import org.quartz.PersistJobDataAfterExecution;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

@PersistJobDataAfterExecution
@DisallowConcurrentExecution
public class TestJob extends AbstractJob{
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(TestJob.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {
		logger.info("++++++++++++++++++++++El job se esta ejecutando+++++++++++++++++++");
		
		for(Map.Entry<String, Object> entry : jobParams.entrySet()){
			logger.info("Key: "+entry.getKey() +" Value:"+entry.getValue());
		}
	}
}
