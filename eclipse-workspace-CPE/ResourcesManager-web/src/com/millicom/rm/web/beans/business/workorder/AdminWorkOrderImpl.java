/**
 * 
 */
package com.millicom.rm.web.beans.business.workorder;

import java.io.Serializable;
import java.util.List;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.business.ContractType;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorGlobal;

/**
 * @author jdsoto@stefanini.com
 *
 */
public class AdminWorkOrderImpl implements Serializable, BehaviorGlobal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static RMLogger logger = RMLoggerFactory.getLogger(AdminWorkOrderImpl.class);

	/**
	 * The ContractType attribute
	 */
	private ContractType contractType;
	/**
	 * The selected ContractType attribute
	 */
	private ContractType selectedContractType;

	/**
	 * The ContractType List
	 */
	private List<ContractType> listContracts;

	/**
	 * @return the contractType
	 */
	public ContractType getContractType(){
		if(contractType == null) {
			contractType = new ContractType();
		}
		return contractType;
	}

	/**
	 * @param contractType the contractType to set
	 */
	public void setContractType(ContractType contractType) {
		this.contractType = contractType;
	}

	/**
	 * @return the selectedContractType
	 */
	public ContractType getSelectedContractType() {
		if(selectedContractType== null) {
			selectedContractType = new ContractType();
		}
		return selectedContractType;
	}

	/**
	 * @param selectedContractType the selectedContractType to set
	 */
	public void setSelectedContractType(ContractType selectedContractType) {
		this.selectedContractType = selectedContractType;
	}

	/**
	 * @return the listContracts
	 */
	public List<ContractType> getListContracts() {
			try {
				listContracts = HandlerLookupEjb.getContractTypeManager().getContractTypeById();
			} catch (BasePersistenceException e) {
			
				logger.debug(e.getStackTrace());
			}
		return listContracts;
	}

	/**
	 * @param listContracts the listContracts to set
	 */
	public void setListContracts(List<ContractType> listContracts) {
	this.listContracts = listContracts;
	}

	@Override
	public void init() throws BaseException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancel() throws BaseException {
		// TODO Auto-generated method stub
		
	}
}
