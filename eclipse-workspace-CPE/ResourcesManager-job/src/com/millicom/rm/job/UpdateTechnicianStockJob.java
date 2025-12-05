package com.millicom.rm.job;

import java.util.List;
import java.util.Map;

import org.quartz.JobExecutionException;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote;

/**
 * The Class UpdateTechnicianStockJob.
 */
public class UpdateTechnicianStockJob extends AbstractJob {
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(UpdateTechnicianStockJob.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.job.AbstractJob#execute(java.util.Map)
	 */
	@Override
	public void execute(Map<String, Object> jobParams) throws JobExecutionException {
		
		LOGGER.debug("Start UpdateTechnicianStockJob");
		
		try {
			List<Engineer> activeCompleteList = HandlerLookupEjb.getEngineerManager().getActiveCompleteList();
			
			LOGGER.info("Update "+activeCompleteList.size()+" stock engineers");
			
			IManagerWarehouseMaterialRemote warehouseMaterial = HandlerLookupEjb.getWarehouseMaterial();
			
			for (Engineer engineer : activeCompleteList) {
				
				LOGGER.info("Update "+engineer.getId()+" engineer id stock ");
				
				warehouseMaterial.updateTechnicianQuantityStock(engineer.getId());
				warehouseMaterial.consumeAllTechnicianSerialMaterial(engineer.getId());
				
				LOGGER.info("End update "+engineer.getId()+" engineer id stock ");
			}
			
			
		} catch (BasePersistenceException e) {
			LOGGER.error("Error on UpdateTechnicianStockJob "+e.getMessage(), e);
			throw new JobExecutionException("Error on query engineer list ", e);

		} catch (BaseException e) {
			LOGGER.error("Error on UpdateTechnicianStockJob "+e.getMessage(), e);
			throw new JobExecutionException("Error on search engineer stock ", e);
		} finally {
			LOGGER.debug("End UpdateTechnicianStockJob");
		}
		
	}

}
