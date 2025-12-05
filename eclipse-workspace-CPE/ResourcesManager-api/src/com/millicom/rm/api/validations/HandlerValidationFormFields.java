package com.millicom.rm.api.validations;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.util.RMUtil;

/**
 * Utility class that contains operations to perform the validation of entities
 * 
 * @author gquinones
 *
 */
public final class HandlerValidationFormFields {

	/**
	 * 
	 */
	private static Logger logger = Logger
			.getLogger(HandlerValidationFormFields.class);

	/**
	 * 
	 */
	private static HandlerValidationFormFields instance;

	/**
	 * 
	 */
	private HandlerValidationFormFields() {
	}

	/**
	 * @return
	 */
	public static HandlerValidationFormFields getInstance() {
		if (instance == null) {
			instance = new HandlerValidationFormFields();
		}
		return instance;
	}

	/**
	 * Validates the required fields according to entityRequiredFieldsList
	 * 
	 * @param entityRequiredFieldsList
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public List<DetailError> validateRequiredFields(
			List<RequiredFieldEntity> entityRequiredFieldsList) {

		List<DetailError> errorsDetailList = new ArrayList<DetailError>();

		for (RequiredFieldEntity fields : entityRequiredFieldsList) {
			if (fields.getValidateObject() == null) {
				errorsDetailList.addAll(validateRequiredFields(fields
						.getEntity(),
						(List<DetailValidationRequiredField>) fields
								.getRequiredFieldsNameList()));
			} else {
				errorsDetailList.addAll(validateRequiredFields(fields
						.getEntity(), fields.getValidateObject(),
						(List<DetailValidationRequiredField>) fields
								.getRequiredFieldsNameList(),
						Boolean.TRUE, Boolean.FALSE));
			}
		}

		return errorsDetailList;
	}

	/**
	 * 
	 * @param entityRequiredFieldsList
	 * @param hideGlobalMessage
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public List<DetailError> validateRequiredFields(
			List<RequiredFieldEntity> entityRequiredFieldsList,
			Boolean hideGlobalMessage) {

		List<DetailError> errorsDetailList = new ArrayList<DetailError>();

		for (RequiredFieldEntity fields : entityRequiredFieldsList) {
			if (fields.getValidateObject() == null) {
				errorsDetailList.addAll(validateRequiredFields(fields
						.getEntity(),
						(List<DetailValidationRequiredField>) fields
								.getRequiredFieldsNameList(),
						Boolean.FALSE, hideGlobalMessage));
			} else {
				errorsDetailList.addAll(validateRequiredFields(fields
						.getEntity(), fields.getValidateObject(),
						(List<DetailValidationRequiredField>) fields
								.getRequiredFieldsNameList(),
						Boolean.TRUE, hideGlobalMessage));
			}
		}

		return errorsDetailList;
	}

	/**
	 * Validates the required fields given in the list requiredFieldsName
	 * 
	 * @param entity
	 * @param requiredFieldsName
	 * @return
	 */
	public List<DetailError> validateRequiredFields(Object entity,
			List<DetailValidationRequiredField> requiredFieldsName) {
		return validateRequiredFields(entity, entity,
				requiredFieldsName, Boolean.TRUE, Boolean.FALSE);
	}

	/**
	 * Validates the required field of an entity, also indicating whether to clear 
	 * the mark errors
	 * 
	 * @param entity
	 * @param requiredField
	 * @return
	 */
	public List<DetailError> validateRequiredFields(Object entity,
			DetailValidationRequiredField requiredField,
			Boolean initializeFieldsHasErrors) {
		return validateRequiredFields(entity, entity,
				Arrays.asList(requiredField), initializeFieldsHasErrors,
				Boolean.FALSE);
	}

	/**
	 * Validates the required field of an entity, also indicating whether to clear 
	 * the mark errors
	 * 
	 * @param entity
	 * @param requiredField
	 * @return
	 */
	public List<DetailError> validateRequiredsFields(Object entity,
			DetailValidationRequiredField requiredField,
			Boolean initializeFieldHasErrors, Boolean hideGlobalMessage) {
		return validateRequiredFields(entity, entity,
				Arrays.asList(requiredField), initializeFieldHasErrors,
				hideGlobalMessage);
	}

	/**
	 * Validates the required field of an entity, also indicating 
	 *whether to clear the mark errors
	 * 
	 * @param entity
	 * @param requiredFieldsName
	 * @param initializeFieldHasErrors
	 * @param hideGlobalMessage
	 * @return
	 */
	public List<DetailError> validateRequiredFields(Object entity,
			List<DetailValidationRequiredField> requiredFieldsName,
			Boolean initializeFieldHasErrors, Boolean hideGlobalMessage) {
		return validateRequiredFields(entity, entity,
				requiredFieldsName, initializeFieldHasErrors,
				hideGlobalMessage);
	}

	/**
	 * Method to be used when it required validate a composite primary key 
	 * and needed mark the corresponding entity with errors.
	 * 
	 * @param entity
	 * @param validateObject
	 * @param requiredFieldsNames
	 * @return
	 */
	public List<DetailError> validateRequiredFields(Object entity,
			Object validateObject,
			List<DetailValidationRequiredField> requiredFieldsNames,
			Boolean initializeFieldHasErrors, Boolean hideGlobalMessage) {
		List<DetailError> errorsDetailsList = new ArrayList<DetailError>();

		//Fields are classified by alphabetical order
		Collections.sort(requiredFieldsNames);

		EntityBase eb = null;

		// Error marks are removed from the entity
		if (entity instanceof EntityBase) {
			eb = (EntityBase) entity;

			if (Boolean.TRUE.equals(initializeFieldHasErrors)) {
				eb.setHasErrors(Boolean.FALSE);
			}
		}

		for (DetailValidationRequiredField fieldValidationDetail : requiredFieldsNames) {
			String normalizeFieldName = RMUtil.getInstance()
					.normalizeFieldName(
							fieldValidationDetail.getEntityFieldName());
			try {
				Method getMethod = validateObject.getClass().getMethod(
						"get" + normalizeFieldName);
				Object object = getMethod.invoke(validateObject);

				if (object == null
						|| (object instanceof String && object.toString()
								.equals(StringUtils.EMPTY))) {
					DetailError errorDetail = new DetailError();
					errorDetail.setErrorType(EnumErrorType.REQUIRED_FIELD);
					errorDetail.setHiddenGlobalMessage(hideGlobalMessage);

					if (fieldValidationDetail.getIdFieldOnForm() != null
							&& !fieldValidationDetail.getIdFieldOnForm()
									.equals(StringUtils.EMPTY)) {

						if (eb != null && fieldValidationDetail.getIdFieldOnForm().contains("%")) {
							errorDetail.setIdFieldError(fieldValidationDetail.getIdFieldOnForm().replace("%",String.valueOf(eb.getRow())));
						} else {
							errorDetail.setIdFieldError(fieldValidationDetail.getIdFieldOnForm());
						}
					}
					errorsDetailsList.add(errorDetail);

					if (eb != null) {
						// The record is marked with errors
						eb.setHasErrors(Boolean.TRUE);
					}
				}

			} catch (Exception ex) {
				logger.error("Error", ex);
			}
		}

		return errorsDetailsList;
	}

	/**
	 * Given a field id, reviews whether to place the number of the row
	 * 
	 * @param eb
	 * @param idfieldForm
	 * @return
	 */
	public static String getIdField(EntityBase eb, String idfieldForm) {
		if (idfieldForm != null && !idfieldForm.equals(StringUtils.EMPTY)) {
			if (idfieldForm.contains("%")) {
				return idfieldForm.replace("%",
						String.valueOf(eb.getRow()));
			}
		}

		return idfieldForm;
	}

	/**
	 * Takes the field has Errors and is set to false
	 * 
	 * @param entities
	 */
	public void clearErrors(List<? extends EntityBase> entities) {
		for (EntityBase entity : entities) {
			entity.setHasErrors(Boolean.FALSE);
		}
	}
}
