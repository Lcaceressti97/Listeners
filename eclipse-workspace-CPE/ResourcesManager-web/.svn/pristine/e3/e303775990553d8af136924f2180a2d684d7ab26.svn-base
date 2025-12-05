package com.millicom.rm.web.beans.security.role;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.primefaces.model.DualListModel;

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
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.entity.security.RoleMenu;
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

public class AdminRoleImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit, BehaviorSave, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminRoleImpl.class);

	/**
	 * 
	 */
	private RoleList roleList;

	/**
	 * 
	 */
	private List<DetailError> listValidations;
	
	
	/**
	 * 
	 */
	private List<Role> roleListEdit;

	/**
	 * 
	 */
	private Role role;
	
	/**
	 * 
	 */
	private List<Menu> menuOriginalList;

	/**
	 * 
	 */
	private DualListModel<Menu> menuDualList;

	/**
	 * 
	 */
	private static final String ID_FIELD_NAME = "formAdminRoles:tableAdminRoles:%:outputName";
	
	/**
	 * 
	 */
	private List<DetailValidationRequiredField> listRequiredFields= Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME,"name"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		role = new Role();
		role.setStatus(EnumStatus.ACTIVE);
		roleList = new RoleList();		
		roleList.populateQueryParams(role);		
		listValidations = new ArrayList<DetailError>();
		menuOriginalList = new ArrayList<Menu>();
		menuDualList = new DualListModel<Menu>(new ArrayList<Menu>(), new ArrayList<Menu>());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		roleList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {		
		role = (Role)roleList.getObjNewRow().clone();		
		role.setStatus(EnumStatus.ACTIVE);
		roleList = new RoleList();		
		roleList.populateQueryParams(role);
		// Se revisa si la consulta arrojo algun resultado
		return !roleList.isEmptyResultList();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();
		
		List<Role> listSelectedRoles = roleList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();
		
		if(listSelectedRoles ==null || listSelectedRoles.isEmpty()){
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
			
		for(Role selected: listSelectedRoles){
			
			String rolename= selected.getName();
			
			if(EnumStatus.INACTIVE.equals(selected.getStatus())){				
				resultMessage.addResultMessage(KeyMessages.ERROR_ROLE_INACTIVE, rolename);
			}
		
			try {
				HandlerLookupEjb.getRoleManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {						
				logger.debug("The role can not be deleted, has information related", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_ROLE_INFO_ASSOCIATED, rolename);
			}
			
			init();
			
			resultMessage.addResultMessage(KeyMessages.INFO_ROLE_SUCCESS_DELETE, rolename);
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
			if (!roleListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(roleListEdit.size());
				roleListEdit = HandlerLookupEjb.getRoleManager().update(roleListEdit);
				init();
				return new ResultMessage(KeyMessages.INFO_ROLE_SUCCESS_UPDATE,	new Object[] { modified });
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
		Collection<Role> modifiedRecords = roleList.getModifiedRecords();

		// Se comprueba que se las actividades no esten vacias
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {
			
			roleListEdit = new ArrayList<Role>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();
			
			//se obtienen los registros modificados para validar campos requeridos
			for (Role role : roleListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(role);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}
			
			//se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (Role roleValidation : roleListEdit) {
				Boolean existName = Boolean.FALSE;

				try {
					existName = HandlerLookupEjb.getRoleManager().existRole(roleValidation);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				if (existName) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_ROLE_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(roleValidation,ID_FIELD_NAME));
					listValidations.add(de);
				}
			}

		} else {
			roleListEdit = new ArrayList<Role>();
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
		role = roleList.getNewRecord();

		if (role != null && listValidations.isEmpty()) {
			role = HandlerLookupEjb.getRoleManager().persist(role);
			String rolename = role.getName();			
			init();
			
			return new ResultMessage(KeyMessages.INFO_ROLE_SUCCESS_PERSIST, rolename);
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
		
		role = roleList.getNewRecord();

		if (role != null) {
		
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(role, listRequiredFields));
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}
			
			if (!RMUtil.getInstance().isValidAlphanumeric(role.getName())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(role, ID_FIELD_NAME));
				listValidations.add(de);
			} else {
				
				Boolean existRole = Boolean.FALSE;

				try {
					existRole= HandlerLookupEjb.getRoleManager().existRole(role);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}	
				
				if (existRole) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_ROLE_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(role, ID_FIELD_NAME));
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
		role = roleList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(role != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_ROLE, role.getName());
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
		
		if(roleListEdit != null && !roleListEdit.isEmpty()){
			
			for(Role role : roleListEdit){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_ROLE, role.getName());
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
		
		List<Role> listSelectedRoles = roleList.getSelectedRows();
		
		if(listSelectedRoles != null && !listSelectedRoles.isEmpty()){
			
			for(Role role : listSelectedRoles){				
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_ROLE, role.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}
	
	/**
	 * @throws BasePersistenceException
	 * 
	 */
	@SuppressWarnings("unchecked")
	public void initAssignMenu(Role role) throws BaseException {
		
		this.role = role;
		
		List<Menu> menuSourceList = HandlerLookupEjb.getMenuManager().getActiveCompleteList();
		menuOriginalList = HandlerLookupEjb.getMenuManager().getMenusByRole(role);
		menuSourceList.removeAll(menuOriginalList);
		menuDualList = new DualListModel<Menu>(menuSourceList, (List<Menu>) RMUtil.getInstance().cloneList(
				menuOriginalList));
	}

	/**
	 * @return
	 * @throws BaseException
	 */
	public ResultMessage assignMenu() throws BaseException {

		List<RoleMenu> newMenuList = new ArrayList<RoleMenu>();
		
		for (Menu menu : menuDualList.getTarget()) {
			
			if(!menuOriginalList.contains(menu)){
				RoleMenu roleMenu = new RoleMenu();
				roleMenu.setRole(role);
				roleMenu.setMenu(menu);
				newMenuList.add(roleMenu);				
			}
		}
		
		Boolean change = false;
		
		for (Menu menu : menuDualList.getSource()) {
			
			if(menuOriginalList.contains(menu)){
				RoleMenu roleMenu = HandlerLookupEjb.getRoleMenuManager().getRoleMenu(role, menu);	
				HandlerLookupEjb.getRoleMenuManager().markAsDisabled(roleMenu);	
				change = true;
			}
		}
		
		if(!newMenuList.isEmpty()){
			HandlerLookupEjb.getRoleMenuManager().persist(newMenuList);
			change = true;
		}
		
		if(change){
			return new ResultMessage(KeyMessages.INFO_USER_SUCCESS_ASSIGN_MENU, role.getName());			
		}
		
		return new ResultMessage(KeyMessages.WARN_WITHOUT_CHANGES);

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

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();		
	}

	/**
	 * @return
	 */
	public Role getRole() {
		return role;
	}

	/**
	 * @param role
	 */
	public void setRole(Role role) {
		this.role = role;
	}

	/**
	 * @return
	 */
	public RoleList getRoleList() {
		return roleList;
	}

	/**
	 * @param roleRoleList
	 */
	public void setRoleList(RoleList roleList) {
		this.roleList = roleList;
	}

	/**
	 * @return
	 */
	public List<Menu> getMenuOriginalList() {
		return menuOriginalList;
	}

	/**
	 * @param menuOriginalList
	 */
	public void setMenuOriginalList(List<Menu> menuOriginalList) {
		this.menuOriginalList = menuOriginalList;
	}

	/**
	 * @return
	 */
	public DualListModel<Menu> getMenuDualList() {
		return menuDualList;
	}

	/**
	 * @param menuDualList
	 */
	public void setMenuDualList(DualListModel<Menu> menuDualList) {
		this.menuDualList = menuDualList;
	}
}
