package com.millicom.rm.web.beans.security.user;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import com.millicom.rm.api.enums.EnumAuthMode;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EncryptionUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.security.Password;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * 
 * @author stefanini
 *
 */
public class ChangePasswordImpl implements BehaviorGlobal, BehaviorSave, Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The provider attribute
	 */
	private DetailChangePassword detailChangePassword;

	/**
	 * The listValidations attribute
	 */
	private List<DetailError> listValidations;

	/**
	 * The ID_FIELD_CURRENT_PASSWORD constant
	 */
	private static final String ID_FIELD_CURRENT_CONT = "formChangePassword:inputCurrentPassword";

	/**
	 * The ID_FIELD_NEW_PASSWORD constant
	 */
	private static final String ID_FIELD_NEW_CONT = "formChangePassword:inputNewPassword";

	/**
	 * The ID_FIELD_CONFIRM_PASSWORD constant
	 */
	private static final String ID_FIELD_CONFIRM_CONT = "formChangePassword:inputConfirmPassword";

	/**
	 * 
	 */
	private User user;

	/**
	 * 
	 */
	private List<Password> passwordsUser = new ArrayList<Password>();

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ChangePasswordImpl.class);

	/**
	 * The listRequiredFields attribute
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(new DetailValidationRequiredField(
			ID_FIELD_CURRENT_CONT, "currentPassword"), new DetailValidationRequiredField(ID_FIELD_NEW_CONT,
			"newPassword"), new DetailValidationRequiredField(ID_FIELD_CONFIRM_CONT, "confirmPassword"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {

		String username = (String) FacesUtil.getSessionVariable(SessionVariable.USERNAME_LOGGED);
		user = HandlerLookupEjb.getUserManager().getUser(username);
		passwordsUser = HandlerLookupEjb.getPasswordManager().getPasswordsByUser(user);

		detailChangePassword = new DetailChangePassword();
		setFocus(ID_FIELD_CURRENT_CONT);

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		
		HandlerLookupEjb.getPasswordManager().markAsDisabled(passwordsUser.get(0));

		Password newPassword = new Password();

		newPassword.setPassword(EncryptionUtil.getInstance().getProcesedPasword(detailChangePassword.getNewPassword()));
		newPassword.setDateCreation(new Date());

		user.setLastPasswordChange(new Date());

		newPassword.setUser(user);

		HandlerLookupEjb.getPasswordManager().persist(newPassword);
			
		HandlerLookupEjb.getUserManager().update(user);
		init();

		return new ResultMessage(KeyMessages.INFO_CHANGE_CONT_SUCCESS, new Object[] {});

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {

		listValidations = new ArrayList<DetailError>();

		if (detailChangePassword != null) {
			
			if (passwordsUser == null || passwordsUser.get(0) == null) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.WARN_USER_CONT_NOT_ASSIGNED);
				de.setErrorType(EnumErrorType.CUSTOM);
				listValidations.add(de);
			}
			
			if (EnumAuthMode.LDAP.equals(user.getAuthMode())) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.WARN_GENERATE_CONT_LDAP);
				de.setErrorType(EnumErrorType.CUSTOM);
				listValidations.add(de);
			}

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(
					detailChangePassword, listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}		
			

			if (detailChangePassword.getCurrentPassword().length() < 5) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MINIMUM_SIZE_CONT);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(ID_FIELD_CURRENT_CONT);
				listValidations.add(de);
			}

			if (detailChangePassword.getNewPassword().length() < 5) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MINIMUM_SIZE_CONT);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(ID_FIELD_NEW_CONT);
				listValidations.add(de);
			}

			if (detailChangePassword.getConfirmPassword().length() < 5) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_MINIMUM_SIZE_CONT);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(ID_FIELD_CONFIRM_CONT);
				listValidations.add(de);

			} else {
				
				String currentPassword = EncryptionUtil.getInstance().getProcesedPasword(detailChangePassword.getCurrentPassword());
				Boolean isCurrentPassword;
				
				if (currentPassword == null || passwordsUser == null) {
					isCurrentPassword = false;
				} else {
					isCurrentPassword = passwordsUser.get(0).getPassword().equals(currentPassword);
				}

				if (!isCurrentPassword) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_CURRENT_PASS_NOT_MATH);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(ID_FIELD_CURRENT_CONT);
					listValidations.add(de);
				}

				if (!detailChangePassword.getNewPassword().equals(detailChangePassword.getConfirmPassword())) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_NEW_PASS_NOT_MATH);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(ID_FIELD_CONFIRM_CONT);
					listValidations.add(de);
				}
				
				if (detailChangePassword.getCurrentPassword().equals(detailChangePassword.getNewPassword())) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_NEW_PASS_EQUAL_CURRENT_PASS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(ID_FIELD_NEW_CONT);
					listValidations.add(de);
				}
			}

		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/**
	 * @param idCampo
	 */
	public void setFocus(String idCampo) {
		FacesUtil.setVariableSesion(SessionVariable.FIELD_FOCUS, idCampo);
	}

	/**
	 * @return the listValidations
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * @param listValidations
	 *            the listValidations to set
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (detailChangePassword != null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CHANGE_CONT);
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}
		setFocus(ID_FIELD_CURRENT_CONT);
		return messageConfirmation.toString();

	}

	/**
	 * @return
	 */
	public DetailChangePassword getDetailChangePassword() {
		return detailChangePassword;
	}

	/**
	 * @param detailChangePassword
	 */
	public void setDetailChangePassword(DetailChangePassword detailChangePassword) {
		this.detailChangePassword = detailChangePassword;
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
	public List<Password> getPasswordsUser() {
		return passwordsUser;
	}

	/**
	 * @param passwordsUser
	 */
	public void setPasswordsUser(List<Password> passwordsUser) {
		this.passwordsUser = passwordsUser;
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

}
