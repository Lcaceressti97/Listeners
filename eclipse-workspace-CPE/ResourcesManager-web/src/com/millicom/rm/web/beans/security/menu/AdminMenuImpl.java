package com.millicom.rm.web.beans.security.menu;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.security.Menu;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * @author gquinones
 *
 */

public class AdminMenuImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit, BehaviorSave, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminMenuImpl.class);

	/**
	 * 
	 */
	private MenuList menuList;

	/**
	 * 
	 */
	private List<DetailError> listValidations;
	
	
	/**
	 * 
	 */
	private List<Menu> menuListEdit;

	/**
	 * 
	 */
	private Menu menu;

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formAdminMenus:tableAdminMenus:%:outputName";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_MODULE= "formAdminMenus:tableAdminMenus:%:outputModule";
	
	/**
	 * 
	 */
	private static final String ID_FIELD_ACTION= "formAdminMenus:tableAdminMenus:%:outputAction";
	
	/**
	 * 
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME,"name"),
			new DetailValidationRequiredField(ID_FIELD_MODULE,"module"),
			new DetailValidationRequiredField(ID_FIELD_ACTION,"action"));
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		menu = new Menu();
		menu.setStatus(EnumStatus.ACTIVE);
		menuList = new MenuList();		
		menuList.populateQueryParams(menu);		
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		menuList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {		
		menu = (Menu)menuList.getObjNewRow().clone();		
		menu.setStatus(EnumStatus.ACTIVE);
		menuList = new MenuList();		
		menuList.populateQueryParams(menu);
		// Se revisa si la consulta arrojo algun resultado
		return !menuList.isEmptyResultList();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();
		
		List<Menu> listSelectedMenus = menuList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedMenus ==null || listSelectedMenus.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(Menu selected: listSelectedMenus){
			
			String menuName= selected.getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_MENU_INACTIVE, menuName);
			}
		
			try {
				HandlerLookupEjb.getMenuManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The menu can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_MENU_INFO_ASSOCIATED, menuName);
			}
			
			init();
			
			resultMessage.addResultMessage(KeyMessages.INFO_MENU_SUCCESS_DELETE, menuName);
		}
		
		return resultMessage;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		
		if (listValidations.isEmpty()) {
			
			// Se comprueba que se hallan modificado algún registro
			if (!menuListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(menuListEdit.size());
				menuListEdit = HandlerLookupEjb.getMenuManager().update(menuListEdit);
				init();
				return new ResultMessage(KeyMessages.INFO_MENU_SUCCESS_UPDATE,	new Object[] { modified });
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
		
		// Se obtiene la lista de registros modificados 
		Collection<Menu> modifiedRecords = menuList.getModifiedRecords();

		// Se comprueba que se las actividades no esten vacias
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			
			menuListEdit = new ArrayList<Menu>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();
			
			//se obtienen los registros modificados para validar campos requeridos
			for (Menu menu : menuListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(menu);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}
			
			//se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (Menu menuValidation : menuListEdit) {				
				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getMenuManager().existMenu(menuValidation);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_MENU_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(menuValidation,ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			menuListEdit = new ArrayList<Menu>();
		}
		
		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		// se obtiene el registro nuevo a ingresar
		menu = menuList.getNewRecord();

		if (menu != null && listValidations.isEmpty()) {			
			menu = HandlerLookupEjb.getMenuManager().persist(menu);
			String menuName = menu.getName();			
			init();
			
			// Se retorna mensaje de exito
			return new ResultMessage(KeyMessages.INFO_MENU_SUCCESS_PERSIST, menuName);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {

		listValidations = new ArrayList<DetailError>();
		
		menu = menuList.getNewRecord();

		if (menu != null) {
		
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(menu, listRequiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}
			
			if (!RMUtil.getInstance().isValidAlphanumeric(menu.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(menu, ID_FIELD_NAME));
				listValidations.add(de);
			} else {
				
				Boolean existMenu = Boolean.FALSE;

				try {
					existMenu= HandlerLookupEjb.getMenuManager().existMenu(menu);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}	
				
				if (existMenu) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_MENU_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(menu, ID_FIELD_NAME));
					listValidations.add(de);
				}
			}
		}
		
		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {
		menu = menuList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(menu != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_MENU, menu.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}
		
		return messageConfirmation.toString();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {		
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(menuListEdit != null && !menuListEdit.isEmpty()){
			
			for(Menu menu : menuListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_MENU, menu.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		List<Menu> listSelectedMenus = menuList.getSelectedRows();
		
		if(listSelectedMenus != null && !listSelectedMenus.isEmpty()){
			
			for(Menu menu : listSelectedMenus){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_MENU, menu.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}
	
	/**
	 * @param idCampo
	 */
	public void setFocus(String idCampo){
		FacesUtil.setVariableSesion(SessionVariable.FIELD_FOCUS, idCampo);
	}

	/**
	 * @return
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * @param listValidations
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}	

	/**
	 * @return
	 */
	public MenuList getMenuList() {
		return menuList;
	}

	/**
	 * @param menuList
	 */
	public void setMenuList(MenuList menuList) {
		this.menuList = menuList;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();		
	}
}
