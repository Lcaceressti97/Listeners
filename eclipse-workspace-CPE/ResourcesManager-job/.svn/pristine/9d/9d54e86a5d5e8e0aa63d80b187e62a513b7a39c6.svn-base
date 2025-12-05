package com.millicom.rm.job;

import java.util.Map;

import org.quartz.DisallowConcurrentExecution;
import org.quartz.JobExecutionException;
import org.quartz.PersistJobDataAfterExecution;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * @author gquinones
 *
 */
@PersistJobDataAfterExecution
@DisallowConcurrentExecution
public class TestJobException extends AbstractJob{
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(TestJobException.class);

	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException{
		logger.info("++++++++++++++++++++++El job se esta ejcutando con excepcion+++++++++++++++++++");
		
		if(jobParams == null){
			throw new JobExecutionException("Se ha lanzado una exception. Ha ocurrido un error");
		}
	}

}
