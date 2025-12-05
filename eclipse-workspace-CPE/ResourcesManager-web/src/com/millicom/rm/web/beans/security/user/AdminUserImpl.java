package com.millicom.rm.web.beans.security.user;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.RandomStringUtils;
import org.primefaces.model.DualListModel;

import com.millicom.rm.api.enums.EnumAuthMode;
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
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.EncryptionUtil;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.RequiredFieldEntity;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.security.Password;
import com.millicom.rm.entity.security.Permission;
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.entity.security.RoleMenu;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.entity.security.UserRole;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * @author gquinones
 *
 */

public class AdminUserImpl implements BehaviorGlobal, BehaviorClear,
		BehaviorSearch, BehaviorDelete, BehaviorEdit, BehaviorSave,
		Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(AdminUserImpl.class);

	/**
	 * 
	 */
	private UserList userList;

	/**
	 * 
	 */
	private List<DetailError> listValidations;

	/**
	 * 
	 */
	private List<User> userListEdit;

	/**
	 * 
	 */
	private List<Role> roleOriginalList;

	/**
	 * 
	 */
	private Set<String> permissionOriginalList;

	/**
	 * 
	 */
	private DualListModel<Role> roleDualList;

	/**
	 * 
	 */
	private DualListModel<String> permissionDualList;

	/**
	 * 
	 */
	private List<RoleMenu> rolesMenuUser;

	/**
	 * 
	 */
	private Map<String, RoleMenu> mapRolesMenu;

	/**
	 * 
	 */
	private User user;

	/**
	 * 
	 */
	private UserRole userRole;

	/**
	 * 
	 */
	public Password newPassword;

	/**
	 * 
	 */
	private String textCont;

	/**
	 * 
	 */
	private static final String ID_FIELD_EMAIL = "formAdminUsers:tableAdminUsers:%:outputEmail";

	/**
	 * 
	 */
	private static final String ID_FIELD_USERNAME = "formAdminUsers:tableAdminUsers:%:outputUsername";

	/**
	 * 
	 */
	private static final String ID_FIELD_FIRST_NAME = "formAdminUsers:tableAdminUsers:%:outputFirstName";

	/**
	 * 
	 */
	private static final String ID_FIELD_LAST_NAME = "formAdminUsers:tableAdminUsers:%:outputLastName";

	/**
	 * 
	 */
	private static final String ID_FIELD_SURNAME = "formAdminUsers:tableAdminUsers:%:outputSurname";

	/**
	 * 
	 */
	private static final String ID_FIELD_AUTH_MODE = "formAdminUsers:tableAdminUsers:%:outputAuthMode";

	/**
	 * 
	 */
	private static final int SIZE_PASSWORD = 6;

	/**
	 * 
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays
			.asList(new DetailValidationRequiredField(ID_FIELD_EMAIL, "email"),
					new DetailValidationRequiredField(ID_FIELD_USERNAME,
							"username"), new DetailValidationRequiredField(
							ID_FIELD_FIRST_NAME, "firstName"),
					new DetailValidationRequiredField(ID_FIELD_LAST_NAME,
							"lastName"), new DetailValidationRequiredField(
							ID_FIELD_SURNAME, "surname"),
					new DetailValidationRequiredField(ID_FIELD_AUTH_MODE,
							"authMode"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		user = new User();
		user.setStatus(EnumStatus.ACTIVE);
		userList = new UserList();
		userList.populateQueryParams(user);
		listValidations = new ArrayList<DetailError>();
		roleOriginalList = new ArrayList<Role>();
		permissionOriginalList = new HashSet<String>();
		roleDualList = new DualListModel<Role>(new ArrayList<Role>(),
				new ArrayList<Role>());
		permissionDualList = new DualListModel<String>(new ArrayList<String>(),
				new ArrayList<String>());
		textCont = "";
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		userList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		user = (User) userList.getObjNewRow().clone();
		user.setStatus(EnumStatus.ACTIVE);
		userList = new UserList();
		userList.populateQueryParams(user);
		return !userList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<User> listSelectedUsers = userList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (listSelectedUsers == null || listSelectedUsers.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (User selected : listSelectedUsers) {

			String username = selected.getUsername();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_USER_INACTIVE,
						username);
			}

			try {
				HandlerLookupEjb.getUserManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {
				logger.debug("The user can not be deleted, has information related", e);
				resultMessage.addResultMessage(
						KeyMessages.ERROR_USER_INFO_ASSOCIATED, username);
			}

			init();

			resultMessage.addResultMessage(
					KeyMessages.INFO_USER_SUCCESS_DELETE, username);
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
			if (!userListEdit.isEmpty()) {
				Integer modified = Integer.valueOf(userListEdit.size());
				userListEdit = HandlerLookupEjb.getUserManager().update(
						userListEdit);
				init();
				return new ResultMessage(KeyMessages.INFO_USER_SUCCESS_UPDATE,
						new Object[] { modified });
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
		Collection<User> modifiedRecords = userList.getModifiedRecords();

		// Se comprueba que se las actividades no esten vacias
		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {

			userListEdit = new ArrayList<User>(modifiedRecords);
			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();

			// se obtienen los registros modificados para validar campos
			// requeridos
			for (User user : userListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(user);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			// se validan los campos requeridos de los registros modificados
			listValidations.addAll(HandlerValidationFormFields.getInstance()
					.validateRequiredFields(requiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (User userValidation : userListEdit) {
				Boolean existEmail = Boolean.FALSE;

				try {
					existEmail = HandlerLookupEjb.getUserManager()
							.existEmailUser(userValidation);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action edit", e);
					throw new ValidationException("Error validating action edit");
				}

				// se verifica que el email este bien formado
				if (!RMUtil.getInstance().isValidEmail(
						userValidation.getEmail())) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_EMAIL_MALFORMED);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(
							userValidation, ID_FIELD_EMAIL));
					listValidations.add(de);
				} else if (existEmail) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_USER_EMAIL_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(
							userValidation, ID_FIELD_EMAIL));
					listValidations.add(de);
				}
			}

		} else {
			userListEdit = new ArrayList<User>();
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
		user = userList.getNewRecord();

		if (user != null && listValidations.isEmpty()) {

			// Se realiza la insercion del user en la base de datos
			user = HandlerLookupEjb.getUserManager().persist(user);
			String username = user.getUsername();
			init();
			return new ResultMessage(KeyMessages.INFO_USER_SUCCESS_PERSIST,
					username);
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

		user = userList.getNewRecord();

		if (user != null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance()
					.validateRequiredFields(user, listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			if (!RMUtil.getInstance().isValidAlphanumeric(user.getUsername())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(user,
						ID_FIELD_USERNAME));
				listValidations.add(de);
			} else {

				Boolean existEmail = Boolean.FALSE;

				try {
					existEmail = HandlerLookupEjb.getUserManager()
							.existEmailUser(user);
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}

				Boolean existUser = Boolean.FALSE;

				try {
					existUser = HandlerLookupEjb.getUserManager()
							.existUsername(user.getUsername());
				} catch (BasePersistenceException e) {
					logger.error("Error validating action save", e);
					throw new ValidationException("Error validating action save");
				}

				if (existUser) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_USER_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(
							user, ID_FIELD_USERNAME));
					listValidations.add(de);
				}
				// se verifica que el email este bien formado
				if (!RMUtil.getInstance().isValidEmail(user.getEmail())) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_EMAIL_MALFORMED);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(
							user, ID_FIELD_EMAIL));
					listValidations.add(de);

				} else if (existEmail) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_USER_EMAIL_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(
							user, ID_FIELD_EMAIL));
					listValidations.add(de);
				}
			}
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {
		user = userList.getNewRecord();

		StringBuilder messageConfirmation = new StringBuilder();

		if (user != null) {
			String message = MessagesProperties.getProperty(
					KeyMessages.INFO_CONFIRM_CREATE_USER, user.getUsername());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (userListEdit != null && !userListEdit.isEmpty()) {

			for (User user : userListEdit) {
				String message = MessagesProperties.getProperty(
						KeyMessages.INFO_CONFIRM_EDIT_USER, user.getUsername());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}

		return messageConfirmation.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {

		StringBuilder messageConfirmation = new StringBuilder();

		List<User> listSelectedUsers = userList.getSelectedRows();

		if (listSelectedUsers != null && !listSelectedUsers.isEmpty()) {

			for (User user : listSelectedUsers) {
				String message = MessagesProperties.getProperty(
						KeyMessages.INFO_CONFIRM_DELETE_USER,
						user.getUsername());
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
	public void initAssignRole(User user) throws BaseException {

		this.user = user;

		List<Role> roleSourceList = HandlerLookupEjb.getRoleManager()
				.getActiveCompleteList();
		roleOriginalList = HandlerLookupEjb.getRoleManager().getRolesByUser(
				user);
		roleSourceList.removeAll(roleOriginalList);
		roleDualList = new DualListModel<Role>(roleSourceList,
				(List<Role>) RMUtil.getInstance().cloneList(roleOriginalList));
	}

	/**
	 * @return
	 * @throws BaseException
	 */
	public ResultMessage assignRole() throws BaseException {

		List<UserRole> newRoleList = new ArrayList<UserRole>();

		for (Role role : roleDualList.getTarget()) {

			if (!roleOriginalList.contains(role)) {
				UserRole userRole = new UserRole();
				userRole.setUser(user);
				userRole.setRole(role);
				newRoleList.add(userRole);
			}
		}

		Boolean change = false;

		for (Role role : roleDualList.getSource()) {

			if (roleOriginalList.contains(role)) {
				UserRole userRole = HandlerLookupEjb.getUserRoleManager()
						.getUserRole(user, role);
				HandlerLookupEjb.getUserRoleManager().markAsDisabled(userRole);
				change = true;
			}
		}

		if (!newRoleList.isEmpty()) {
			HandlerLookupEjb.getUserRoleManager().persist(newRoleList);
			change = true;
		}

		if (change) {
			return new ResultMessage(KeyMessages.INFO_USER_SUCCESS_ASSIGN_ROLE,
					user.getUsername());
		}

		return new ResultMessage(KeyMessages.WARN_WITHOUT_CHANGES);

	}

	/**
	 * @throws BasePersistenceException
	 * 
	 */
	public void initAssignPermission(User user) throws BaseException {

		this.user = user;

		rolesMenuUser = HandlerLookupEjb.getRoleMenuManager()
				.getRoleMenuByUser(user);

		mapRolesMenu = new HashMap<String, RoleMenu>();

		Set<String> rolesMenu = new HashSet<String>();

		for (RoleMenu roleMenu : rolesMenuUser) {
			String actionMenu = roleMenu.getMenu().getAction().getName();

			String insert = actionMenu + Constants.SUFFIX_INSERT;
			String modify = actionMenu + Constants.SUFFIX_MODIFY;
			String search = actionMenu + Constants.SUFFIX_SEARCH;
			String delete = actionMenu + Constants.SUFFIX_DELETE;

			rolesMenu.add(insert);
			mapRolesMenu.put(insert, roleMenu);

			rolesMenu.add(modify);
			mapRolesMenu.put(modify, roleMenu);

			rolesMenu.add(search);
			mapRolesMenu.put(search, roleMenu);

			rolesMenu.add(delete);
			mapRolesMenu.put(delete, roleMenu);
		}

		List<Permission> permissions = HandlerLookupEjb.getPermissionManager()
				.getPermissionsUser(user.getId());

		permissionOriginalList = new HashSet<String>();

		for (Permission per : permissions) {
			String action = per.getRoleMenu().getMenu().getAction().getName();

			if (Boolean.TRUE.equals(per.getAllowSearch())) {
				permissionOriginalList.add(action + Constants.SUFFIX_SEARCH);
			}

			if (Boolean.TRUE.equals(per.getAllowInsert())) {
				permissionOriginalList.add(action + Constants.SUFFIX_INSERT);
			}

			if (Boolean.TRUE.equals(per.getAllowModify())) {
				permissionOriginalList.add(action + Constants.SUFFIX_MODIFY);
			}

			if (Boolean.TRUE.equals(per.getAllowDelete())) {
				permissionOriginalList.add(action + Constants.SUFFIX_DELETE);
			}
		}

		rolesMenu.removeAll(permissionOriginalList);

		List<String> sourceList = new ArrayList<String>(rolesMenu);
		List<String> targetList = new ArrayList<String>(permissionOriginalList);

		Collections.sort(sourceList);
		Collections.sort(targetList);

		permissionDualList = new DualListModel<String>(sourceList, targetList);
	}

	/**
	 * @return
	 * @throws BaseException
	 */
	public ResultMessage assignPermission() throws BaseException {

		Boolean change = false;

		Map<String, Permission> permisionsAdded = new HashMap<String, Permission>();

		for (String per : permissionDualList.getTarget()) {

			if (!permissionOriginalList.contains(per)) {

				String action = mapRolesMenu.get(per).getMenu().getAction()
						.getName();

				if (!permisionsAdded.containsKey(action)) {
					Permission permission = new Permission();
					permission.setUser(user);
					permission.setRoleMenu(mapRolesMenu.get(per));
					permisionsAdded.put(action, permission);
				}

				Permission permission = permisionsAdded.get(action);

				if (per.contains(Constants.SUFFIX_SEARCH)) {
					permission.setAllowSearch(Boolean.TRUE);
				}

				if (per.contains(Constants.SUFFIX_INSERT)) {
					permission.setAllowInsert(Boolean.TRUE);
				}

				if (per.contains(Constants.SUFFIX_MODIFY)) {
					permission.setAllowModify(Boolean.TRUE);
				}

				if (per.contains(Constants.SUFFIX_DELETE)) {
					permission.setAllowDelete(Boolean.TRUE);
				}
			}
		}
		
		for (String per : permissionDualList.getTarget()) {
			if (permissionOriginalList.contains(per)) {
				String action = mapRolesMenu.get(per).getMenu().getAction()
						.getName();

				if (permisionsAdded.containsKey(action)) {
					Permission permission = permisionsAdded.get(action);

					if (per.contains(Constants.SUFFIX_SEARCH)) {
						permission.setAllowSearch(Boolean.TRUE);
					}

					if (per.contains(Constants.SUFFIX_INSERT)) {
						permission.setAllowInsert(Boolean.TRUE);
					}

					if (per.contains(Constants.SUFFIX_MODIFY)) {
						permission.setAllowModify(Boolean.TRUE);
					}

					if (per.contains(Constants.SUFFIX_DELETE)) {
						permission.setAllowDelete(Boolean.TRUE);
					}
				}
			}
		}

		Map<String, Permission> permisionsDeleted = new HashMap<String, Permission>();

		for (String per : permissionDualList.getSource()) {

			if (permissionOriginalList.contains(per)) {

				String action = mapRolesMenu.get(per).getMenu().getAction()
						.getName();

				if (!permisionsDeleted.containsKey(action)) {
					RoleMenu roleMenu = mapRolesMenu.get(per);
					Permission permission = HandlerLookupEjb
							.getPermissionManager().getPermission(user,
									roleMenu);
					permisionsDeleted.put(action, permission);
				}

				Permission permission = permisionsDeleted.get(action);

				if (per.contains(Constants.SUFFIX_SEARCH)) {
					permission.setAllowSearch(Boolean.FALSE);
				}

				if (per.contains(Constants.SUFFIX_INSERT)) {
					permission.setAllowInsert(Boolean.FALSE);
				}

				if (per.contains(Constants.SUFFIX_MODIFY)) {
					permission.setAllowModify(Boolean.FALSE);
				}

				if (per.contains(Constants.SUFFIX_DELETE)) {
					permission.setAllowDelete(Boolean.FALSE);
				}
			}
		}

		if (!permisionsAdded.isEmpty()) {
			for (Permission p : permisionsAdded.values()) {
				if (p.getAllowDelete() == null) {
					p.setAllowDelete(Boolean.FALSE);
				}
				if (p.getAllowInsert() == null) {
					p.setAllowInsert(Boolean.FALSE);
				}
				if (p.getAllowModify() == null) {
					p.setAllowModify(Boolean.FALSE);
				}
				if (p.getAllowSearch() == null) {
					p.setAllowSearch(Boolean.FALSE);
				}

				Permission permission = HandlerLookupEjb.getPermissionManager()
						.getPermission(user, p.getRoleMenu());

				if (permission != null && permission.getId() != null) {
					p.setId(permission.getId());
					p.setStatus(EnumStatus.ACTIVE);
					p.setVersion(permission.getVersion());
					HandlerLookupEjb.getPermissionManager().update(p);
				} else {
					HandlerLookupEjb.getPermissionManager().persist(p);
				}

			}
			change = true;
		}

		if (!permisionsDeleted.isEmpty()) {
			for (Permission p : permisionsDeleted.values()) {
				 p = getPermissionValues(p);

				if(!p.getAllowDelete() && !p.getAllowInsert() && !p.getAllowModify() && !p.getAllowSearch()){
					HandlerLookupEjb.getPermissionManager().markAsDisabled(p);
				}else if (p != null && p.getId() != null) {
					
					HandlerLookupEjb.getPermissionManager().update(p);
				} else {
					HandlerLookupEjb.getPermissionManager().persist(p);
				}

			}
			change = true;
		}

		if (change) {
			return new ResultMessage(
					KeyMessages.INFO_USER_SUCCESS_ASSIGN_PERMISSION,
					user.getUsername());
		}

		return new ResultMessage(KeyMessages.WARN_WITHOUT_CHANGES);

	}
	
	private Permission getPermissionValues(Permission p){
		if (p.getAllowDelete() == null) {
			p.setAllowDelete(Boolean.FALSE);
		}
		if (p.getAllowInsert() == null) {
			p.setAllowInsert(Boolean.FALSE);
		}
		if (p.getAllowModify() == null) {
			p.setAllowModify(Boolean.FALSE);
		}
		if (p.getAllowSearch() == null) {
			p.setAllowSearch(Boolean.FALSE);
		}
		return p;
	}
	

	/**
	 * @param user
	 */
	public void initGeneratePassword(User user) throws ValidationException,
			BaseException {

		this.user = user;

		listValidations = new ArrayList<DetailError>();

		if (EnumAuthMode.LDAP.equals(user.getAuthMode())) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.WARN_GENERATE_CONT_LDAP);
			de.setErrorType(EnumErrorType.CUSTOM);
			listValidations.add(de);
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

		textCont = RandomStringUtils.random(SIZE_PASSWORD, Boolean.TRUE,
				Boolean.TRUE);

	}

	/**
	 * @return
	 */
	public ResultMessage confirmPassword() throws BaseException {

		List<Password> passwordsUser = HandlerLookupEjb.getPasswordManager().getPasswordsByUser(user);
		
		newPassword = new Password();
		newPassword.setUser(user);
		newPassword.setDateCreation(new Date());

		newPassword.setPassword(EncryptionUtil.getInstance()
				.getProcesedPasword(textCont));

		newPassword = HandlerLookupEjb.getPasswordManager()
				.persist(newPassword);

		user.setLastPasswordChange(new Date());
		user = HandlerLookupEjb.getUserManager().update(user);

		if(passwordsUser != null && passwordsUser.get(0) != null){
			HandlerLookupEjb.getPasswordManager().markAsDisabled(passwordsUser.get(0));
		}
		
		init();
		return new ResultMessage(
				KeyMessages.INFO_USER_SUCCESS_GENERATE_CONT,
				user.getUsername());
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
	public UserList getUserList() {
		return userList;
	}

	/**
	 * @param userList
	 */
	public void setUserList(UserList userList) {
		this.userList = userList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();
	}

	/**
	 * @return
	 */
	public User getUser() {
		return user;
	}

	/**
	 * @param user
	 */
	public void setUser(User user) {
		this.user = user;
	}

	/**
	 * @return
	 */
	public UserRole getUserRole() {
		return userRole;
	}

	/**
	 * @param userRole
	 */
	public void setUserRole(UserRole userRole) {
		this.userRole = userRole;
	}

	/**
	 * @return
	 */
	public DualListModel<Role> getRoleDualList() {
		return roleDualList;
	}

	/**
	 * @param roleDualList
	 */
	public void setRoleDualList(DualListModel<Role> roleDualList) {
		this.roleDualList = roleDualList;
	}

	/**
	 * @return
	 */
	public DualListModel<String> getPermissionDualList() {
		return permissionDualList;
	}

	/**
	 * @param permissionDualList
	 */
	public void setPermissionDualList(DualListModel<String> permissionDualList) {
		this.permissionDualList = permissionDualList;
	}

	/**
	 * @return
	 */
	public String getTextPassword() {
		return textCont;
	}

	/**
	 * @param textPassword
	 */
	public void setTextPassword(String textPassword) {
		this.textCont = textPassword;
	}
}
