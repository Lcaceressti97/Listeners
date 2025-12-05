package com.millicom.rm.web.beans.system.params;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * @author stefanini
 *
 */
public class AdminSystemParameterImpl implements BehaviorGlobal, BehaviorEdit, BehaviorSearch,BehaviorClear, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listValidations
	 */
	private List<DetailError> listValidations;

	/**
	 * The systemParameter
	 */
	private SystemParameterList systemParameterList;
	
	/**
	 * 
	 */
	private List<SystemParameter> systemParameterListEdit;

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formAdminSystemParameters:tableAdminSystemParameters:%:outputName";

	/**
	 * 
	 */
	private static final String ID_FIELD_VALUE = "formAdminSystemParameters:tableAdminSystemParameters:%:outputValue";
	
	/**
	 * The systemParameter
	 */
	private SystemParameter systemParameter;
	
	
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminSystemParameterImpl.class);
	
	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME,"name"),
			new DetailValidationRequiredField(ID_FIELD_VALUE,"value"));
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		systemParameter = new SystemParameter();
		systemParameter.setStatus(EnumStatus.ACTIVE);
		systemParameterList = new SystemParameterList();
		systemParameterList.populateQueryParams(systemParameter);
		systemParameterList.setSortFields(Arrays.asList(new DataSortField("name", Boolean.TRUE)));
		listValidations = new ArrayList<DetailError>();
		setFocus(ID_FIELD_NAME.replace("%", String.valueOf(systemParameterList.getRowCount() - 1)));
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		systemParameterList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
		setFocus(ID_FIELD_NAME.replace("%", String.valueOf(0)));
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		systemParameter = (SystemParameter)systemParameterList.getObjNewRow().clone();		
		systemParameter.setStatus(EnumStatus.ACTIVE);
		systemParameterList = new SystemParameterList();		
		systemParameterList.populateQueryParams(systemParameter);
		// Se revisa si la consulta arrojo algun resultado
		return !systemParameterList.isEmptyResultList();		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty()) {

			if (!systemParameterListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(systemParameterListEdit.size());
				systemParameterListEdit = HandlerLookupEjb.getSystemParameterManager().update(systemParameterListEdit);
				return new ResultMessage(KeyMessages.INFO_SYSTEM_PARAMETER_SUCCESS_UPDATE, new Object[] { modified });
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

		Collection<SystemParameter> modifiedRecords = systemParameterList.getModifiedRecords();
		
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			systemParameterListEdit = new ArrayList<SystemParameter>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();			
			
			for (SystemParameter systemParameter : systemParameterListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(systemParameter);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (SystemParameter systemParameter : systemParameterListEdit) {
				Boolean existItem = Boolean.FALSE;

				try {
					existItem = HandlerLookupEjb.getSystemParameterManager().existSystemParameterItem(systemParameter, "name",systemParameter.getName());
				} catch (BasePersistenceException e) {
					LOGGER.debug("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if(existItem) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_SYSTEM_PARAMETER_NAME_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(systemParameter, ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			systemParameterListEdit = new ArrayList<SystemParameter>();
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/**
	 * @param field
	 */
	public void setFocus(String field) {
		FacesUtil.setVariableSesion(SessionVariable.FIELD_FOCUS, field);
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
	 * @return the systemParameterList
	 */
	public SystemParameterList getSystemParameterList() {
		return systemParameterList;
	}

	/**
	 * @param systemParameterList the systemParameterList to set
	 */
	public void setSystemParameterList(SystemParameterList systemParameterList) {
		this.systemParameterList = systemParameterList;
	}

	/**
	 * @return the systemParameter
	 */
	public SystemParameter getSystemParameter() {
		return systemParameter;
	}

	/**
	 * @param systemParameter the systemParameter to set
	 */
	public void setSystemParameter(SystemParameter systemParameter) {
		this.systemParameter = systemParameter;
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

	/**
	 * @return
	 */
	public List<SystemParameter> getSystemParameterListEdit() {
		return systemParameterListEdit;
	}

	/**
	 * @param systemParameterListEdit
	 */
	public void setSystemParameterListEdit(List<SystemParameter> systemParameterListEdit) {
		this.systemParameterListEdit = systemParameterListEdit;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(systemParameterListEdit != null && !systemParameterListEdit.isEmpty()){
			
			for(SystemParameter systemParameter : systemParameterListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_SYSTEM_PARAM, systemParameter.getName());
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
