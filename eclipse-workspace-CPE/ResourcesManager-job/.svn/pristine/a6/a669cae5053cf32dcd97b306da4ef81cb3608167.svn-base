package com.millicom.rm.job;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

/**
 * 
 * @author stefanini
 *
 */
public abstract class AbstractJob implements Job{
	
	/* (non-Javadoc)
	 * @see org.quartz.Job#execute(org.quartz.JobExecutionContext)
	 */
	public void execute(JobExecutionContext jobExecution) throws JobExecutionException{
		
		JobDataMap mapData = jobExecution.getJobDetail().getJobDataMap();
		
		Map<String, Object> jobParams = new HashMap<String, Object>();
		
		Set<Map.Entry<String, Object>> setMapData = mapData.entrySet();
		
		for(Map.Entry<String, Object> entry : setMapData){
			jobParams.put(entry.getKey(), entry.getValue());
		}
		
		execute(jobParams);
	}
	
	/**
	 * @param mapData
	 * @throws JobExecutionException
	 */
	public abstract void execute(Map<String, Object> jobParams) throws JobExecutionException;
}
