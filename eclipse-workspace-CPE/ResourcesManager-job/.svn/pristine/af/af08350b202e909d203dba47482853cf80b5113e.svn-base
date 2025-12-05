package com.millicom.rm.job;

import java.util.List;
import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * The Class MaterialTypeUpdateCodeJob.
 */
public class MaterialTypeUpdateCodeJob extends AbstractJob {
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(MaterialTypeUpdateCodeJob.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {
		LOGGER.debug("Start MaterialTypeUpdateCode");
		
		try {
			
			List<Material> activeCompleteList = HandlerLookupEjb.getMaterialManager().getActiveCompleteList();
			LOGGER.debug("Update "+activeCompleteList.size()+" material type");
			
			HandlerLookupEjb.getMaterialManager().sincronizeUpdate(activeCompleteList);
			
		} catch (Exception e) {
			LOGGER.error("Error on sincronized code material type "+e.getMessage(), e);
			throw new JobExecutionException("Error on sincronized code material type "+e.getMessage(), e);
		} finally {
			LOGGER.debug("End MaterialTypeUpdateCode");
		}

	}

}
