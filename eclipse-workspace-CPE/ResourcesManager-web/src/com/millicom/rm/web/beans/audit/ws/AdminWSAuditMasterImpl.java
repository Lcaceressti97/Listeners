package com.millicom.rm.web.beans.audit.ws;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.audit.WSAuditMaster;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * @author stefanini
 *
 */
public class AdminWSAuditMasterImpl implements BehaviorGlobal, BehaviorEdit, BehaviorSearch,BehaviorClear, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listValidations
	 */
	private List<DetailError> listValidations;

	/**
	 * The wsAuditMaster
	 */
	private WSAuditMasterList wsAuditMasterList;
	
	/**
	 * 
	 */
	private List<WSAuditMaster> wsAuditMasterListEdit;

	/**
	 * 
	 */
	private static final String ID_FIELD_IS_AUDITABLE = "formWSAuditMaster:tableWSAuditMaster:%:outputIsAuditable";
	
	/**
	 * The wsAuditMaster
	 */
	private WSAuditMaster wsAuditMaster;
	
	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_IS_AUDITABLE,"isAuditable"));
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		wsAuditMaster = new WSAuditMaster();
		wsAuditMaster.setStatus(EnumStatus.ACTIVE);
		wsAuditMasterList = new WSAuditMasterList();
		wsAuditMasterList.populateQueryParams(wsAuditMaster);
		listValidations = new ArrayList<DetailError>();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		wsAuditMasterList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		wsAuditMaster = (WSAuditMaster)wsAuditMasterList.getObjNewRow().clone();		
		wsAuditMaster.setStatus(EnumStatus.ACTIVE);
		wsAuditMasterList = new WSAuditMasterList();		
		wsAuditMasterList.populateQueryParams(wsAuditMaster);
		return !wsAuditMasterList.isEmptyResultList();		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty()) {

			if (!wsAuditMasterListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(wsAuditMasterListEdit.size());
				wsAuditMasterListEdit = HandlerLookupEjb.getWSAuditMasterManager().update(wsAuditMasterListEdit);
				init();
				return new ResultMessage(KeyMessages.INFO_WS_AUDIT_MASTER_SUCCESS_UPDATE, new Object[] { modified });
			}
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
	 */
	@Override
	public void validateEdit() throws ValidationException {
		
		listValidations = new ArrayList<DetailError>();

		Collection<WSAuditMaster> modifiedRecords = wsAuditMasterList.getModifiedRecords();
		
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {

			wsAuditMasterListEdit = new ArrayList<WSAuditMaster>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();			
			
			for (WSAuditMaster wsAuditMaster : wsAuditMasterListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(wsAuditMaster);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));
		} else {
			wsAuditMasterListEdit = new ArrayList<WSAuditMaster>();
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/**
	 * @return the listValidations
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * @param listValidations the listValidations to set
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}

	/**
	 * @return the wsAuditMasterList
	 */
	public WSAuditMasterList getWSAuditMasterList() {
		return wsAuditMasterList;
	}

	/**
	 * @param wsAuditMasterList the wsAuditMasterList to set
	 */
	public void setWSAuditMasterList(WSAuditMasterList wsAuditMasterList) {
		this.wsAuditMasterList = wsAuditMasterList;
	}

	/**
	 * @return
	 */
	public WSAuditMasterList getWsAuditMasterList() {
		return wsAuditMasterList;
	}

	/**
	 * @param wsAuditMasterList
	 */
	public void setWsAuditMasterList(WSAuditMasterList wsAuditMasterList) {
		this.wsAuditMasterList = wsAuditMasterList;
	}

	/**
	 * @return
	 */
	public WSAuditMaster getWsAuditMaster() {
		return wsAuditMaster;
	}

	/**
	 * @param wsAuditMaster
	 */
	public void setWsAuditMaster(WSAuditMaster wsAuditMaster) {
		this.wsAuditMaster = wsAuditMaster;
	}

	/**
	 * @return the listRequiredFields
	 */
	public List<DetailValidationRequiredField> getListRequiredFields() {
		return listRequiredFields;
	}

	/**
	 * @param listRequiredFields the listRequiredFields to set
	 */
	public void setListRequiredFields(List<DetailValidationRequiredField> listRequiredFields) {
		this.listRequiredFields = listRequiredFields;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(wsAuditMasterListEdit != null && !wsAuditMasterListEdit.isEmpty()){
			
			for(WSAuditMaster wsAuditMaster : wsAuditMasterListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_WS_AUDIT_MASTER, wsAuditMaster.getWebService());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();		
	}
}
