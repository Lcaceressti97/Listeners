/*
 * Classname: AdminMaterialImpl.java
 * @version 9/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.material;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import javax.faces.application.FacesMessage;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileConfiguration;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.enums.MaterialTypeCategory;
import com.millicom.rm.api.exceptions.BaseException;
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
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.MaterialMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.util.FacesMessages;;


/**
 * The Class AdminMaterialImpl.
 */
public class AdminMaterialImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit,
		BehaviorSave, BehaviorImport, Serializable {
	
	/**
	 * The Constant MAX_LENGTH_MATERIAL_DESCRIPTION.
	 */
	private static final int MAX_LENGTH_MATERIAL_DESCRIPTION = 100;

	/**
	 * The Constant MAX_LENGTH_MATERIAL_NAME.
	 */
	private static final int MAX_LENGTH_MATERIAL_NAME = 64;

	/**
	 * The Constant MAX_LENGTH_MATERIAL_CODE.
	 */
	private static final int MAX_LENGTH_MATERIAL_CODE = 20;

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The material list.
	 */
	private MaterialList materialList;

	/**
	 * The material.
	 */
	private Material material;
	
	/**
	 * The material list edit.
	 */
	private List<Material> materialListEdit;
	
	/**
	 * The id field description.
	 */
	private String ID_FIELD_DESCRIPTION = "formAdminMaterial:tableAdminMaterial:%:outputDescription";
	
	/**
	 * The id field name.
	 */
	private String ID_FIELD_NAME = "formAdminMaterial:tableAdminMaterial:%:outputName";
	
	/**
	 * The id field type.
	 */
	private String ID_FIELD_TYPE = "formAdminMaterial:tableAdminMaterial:%:outputType";
	
	/**
	 * The id field code.
	 */
	private String ID_FIELD_CODE = "formAdminMaterial:tableAdminMaterial:%:outputCode";
	
	/**
	 * The id field measure.
	 */
	private String ID_FIELD_MEASURE = "formAdminMaterial:tableAdminMaterial:%:outputMeasure";
	
	/**
	 * The id field type category.
	 */
	private String ID_FIELD_TYPE_CATEGORY = "formAdminMaterial:tableAdminMaterial:%:outputTypeCategory";

	
	/**
	 * The list required fields.
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_CODE, "code"),
			new DetailValidationRequiredField(ID_FIELD_DESCRIPTION, "description"), 
			new DetailValidationRequiredField(ID_FIELD_NAME, "name"),
			new DetailValidationRequiredField(ID_FIELD_TYPE, "type"),
			new DetailValidationRequiredField(ID_FIELD_MEASURE, "measure"),
			new DetailValidationRequiredField(ID_FIELD_TYPE_CATEGORY, "materialTypeCategory"));
	
	/**
	 * The list validations.
	 */
	private List<DetailError> listValidations;
	
	
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminMaterialImpl.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		
		try {
			HandlerLookupEjb.getMaterialManager().updateOldMaterialType();
		} catch (Exception e) {
			LOGGER.error("Error updating", e);
			FacesMessages.printMessageBundle(null, "message_error_sync_material_type", FacesMessage.SEVERITY_ERROR, e.getMessage());
		}
		
		
		material = new Material();
		material.setStatus(EnumStatus.ACTIVE);
		materialList = new MaterialList();
		materialList.populateQueryParams(material);
		listValidations = new ArrayList<DetailError>();
		
		
		
	}


	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {

		List<MaterialMappedClass> loadedDataMaterial = (List<MaterialMappedClass>) loadedData;
		
		
		for(MaterialMappedClass materialMapped : loadedDataMaterial){
			
			Material material = new Material();
			material.setCode(materialMapped.getCode());
			material.setDescription(materialMapped.getDescription());
			material.setName(materialMapped.getName());
			material.setType(EnumMaterialType.valueOf(materialMapped.getType()));
			material.setMeasure(EnumMeasure.valueOf(materialMapped.getMeasure()));
			material.setMaterialTypeCategory(MaterialTypeCategory.valueOf(materialMapped.getTypeCategory()));
			
			HandlerLookupEjb.getMaterialManager().persist(material);
			
		}		
		
		init();
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {
		
		List<MaterialMappedClass> loadedDataMaterial = (List<MaterialMappedClass>) loadedData;		
		
		listValidations = new ArrayList<DetailError>();
		
		for(MaterialMappedClass materialMapped : loadedDataMaterial){
			
			Material material = new Material();
			material.setName(materialMapped.getName());
					
			if (materialMapped.getCode().length() <= MAX_LENGTH_MATERIAL_CODE) {
				material.setCode(materialMapped.getCode());
			}else{
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.material.codeLength");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(materialMapped.getRowNumber(), materialMapped.getCode());
				listValidations.add(de);
			}
			
			if (materialMapped.getName().length() <= MAX_LENGTH_MATERIAL_NAME) {
				material.setName(materialMapped.getName());
			}else{
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.material.nameLength");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(materialMapped.getRowNumber(), materialMapped.getCode());
				listValidations.add(de);
			}
			
			if (materialMapped.getDescription().length() <= MAX_LENGTH_MATERIAL_DESCRIPTION) {
				material.setDescription(materialMapped.getDescription());
			}else{
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.material.descLength");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(materialMapped.getRowNumber(), materialMapped.getCode());
				listValidations.add(de);
			}
			
			
			if (HandlerLookupEjb.getMaterialManager().existName(material)) {
				
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.material.nameExists");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(materialMapped.getRowNumber(), materialMapped.getName());
				listValidations.add(de);
			}
			
			if (HandlerLookupEjb.getMaterialManager().existCode(material)) {
				
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.material.codeExists");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(materialMapped.getRowNumber(), materialMapped.getCode());
				listValidations.add(de);
			}
			
			try {
				EnumMaterialType.valueOf(materialMapped.getType());
			} catch (Exception e) {
				LOGGER.error("Error...", e);
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.material.typeError");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(materialMapped.getRowNumber(), materialMapped.getType());
				listValidations.add(de);
			}
			
			try {
				EnumMeasure.valueOf(materialMapped.getMeasure());
			} catch (Exception e) {
				LOGGER.error("Error...", e);
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.material.measure");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(materialMapped.getRowNumber(), materialMapped.getMeasure());
				listValidations.add(de);
			}
			
			try {
				MaterialTypeCategory.valueOf(materialMapped.getTypeCategory());
			} catch (Exception e) {
				LOGGER.error("Error...", e);
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.material.typeCategory");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(materialMapped.getRowNumber(), materialMapped.getTypeCategory());
				listValidations.add(de);
			}
			
		}
		
		if (!listValidations.isEmpty()) {
			throw new ValidationException("Error on validate rows of file", listValidations);
		}

	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#getFileConfiguration()
	 */
	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.MATERIAL_FILE_CONFIG.getNameFileConfig();
	}


	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		
		material = materialList.getNewRecord();

		if (material != null && listValidations.isEmpty()) {
			material.setStatus(EnumStatus.ACTIVE);
			material = HandlerLookupEjb.getMaterialManager().persist(material);
			
			String name = material.getName();
			init();
			return new ResultMessage("message.info.row.successPersist", name);
		}
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {
		// se obtiene el registro nuevo
		listValidations = new ArrayList<DetailError>();
		material = materialList.getNewRecord();

		if (material != null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(material,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			validateMaterial(material);
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}


	/**
	 * Validate material.
	 *
	 * @param material
	 *            the material
	 */
	private void validateMaterial(Material material) {
		if (!RMUtil.getInstance().isValidAlphanumeric(material.getName())) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(material, ID_FIELD_NAME));
			listValidations.add(de);
			
		} else if (!RMUtil.getInstance().isValidAlphanumeric(material.getCode())) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(material, ID_FIELD_CODE));
			listValidations.add(de);
		} else {

			if (HandlerLookupEjb.getMaterialManager().existName(material)) {
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.row.nameExists");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(material, ID_FIELD_NAME));
				listValidations.add(de);
			}
			
			if (HandlerLookupEjb.getMaterialManager().existCode(material)) {
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.row.codeExists");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(material, ID_FIELD_CODE));
				listValidations.add(de);
			}
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {
		
		material = materialList.getNewRecord();
		
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(material != null){		
			String message = MessagesProperties.getProperty("message.info.confirmation.material", material.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}
		
		return messageConfirmation.toString();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		
		if (listValidations.isEmpty()) {

			if (!materialListEdit.isEmpty()) {
				HandlerLookupEjb.getMaterialManager().sincronizeUpdate(materialListEdit);
				HandlerLookupEjb.getMaterialManager().update(materialListEdit);
				
				init();
				return new ResultMessage("message.info.row.successUpdate", materialListEdit.size());
			}
		}
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
	 */
	@Override
	public void validateEdit() throws ValidationException {
		
		listValidations = new ArrayList<DetailError>();
		
		Collection<Material> modifiedRecords = materialList.getModifiedRecords();

		if (modifiedRecords != null && !modifiedRecords.isEmpty()) {

			materialListEdit = new ArrayList<Material>(modifiedRecords);

			List<RequiredFieldEntity> requiredFields = new ArrayList<RequiredFieldEntity>();

			for (Material closingReason : materialListEdit) {
				RequiredFieldEntity cre = new RequiredFieldEntity();
				cre.setEntity(closingReason);
				cre.setRequiredFieldsNameList(listRequiredFields);
				requiredFields.add(cre);
			}

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(requiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			for (Material closingReasonValidation : materialListEdit) {
				
				validateMaterial(closingReasonValidation);

			}

		} else {
			materialListEdit = new ArrayList<Material>();
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		StringBuilder messageConfirmation = new StringBuilder();
		
		if(materialListEdit != null && !materialListEdit.isEmpty()){
			
			for(Material closingReason : materialListEdit){				
				String message = MessagesProperties.getProperty("message.info.confirmation.row", closingReason.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();
		
		List<Material> selectedMaterialList = materialList.getSelectedRows();
		
		ResultMessage resultMessage = new ResultMessage();

		if (selectedMaterialList == null || selectedMaterialList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (Material selected : selectedMaterialList) {

			String materialName = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage("message.error.row.inactive", materialName);
			}

			resultMessage.addResultMessage("message.info.row.successDelete", materialName);
			
			selected.setStatus(EnumStatus.INACTIVE);
			
		}
		
		HandlerLookupEjb.getMaterialManager().delete(selectedMaterialList);

		init();
		
		return resultMessage;
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {
		StringBuilder messageConfirmation = new StringBuilder();
		
		List<Material> listSelectedReason = materialList.getSelectedRows();
		
		if(listSelectedReason != null && !listSelectedReason.isEmpty()){
			
			for(Material closingReason : listSelectedReason){				
				String message = MessagesProperties.getProperty("message.info.confirmation.deleteRow", closingReason.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		
		return messageConfirmation.toString();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		
		material = (Material)materialList.getObjNewRow().clone();
		material.setStatus(EnumStatus.ACTIVE);
		materialList = new MaterialList();
		materialList.populateQueryParams(material);
		
		return !materialList.isEmptyResultList();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		materialList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}



	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();
	}


	
	/**
	 * Gets the material list.
	 *
	 * @return the material list
	 */
	public MaterialList getMaterialList() {
		return materialList;
	}


	
	/**
	 * Sets the material list.
	 *
	 * @param materialList
	 *            the new material list
	 */
	public void setMaterialList(MaterialList materialList) {
		this.materialList = materialList;
	}


	
	/**
	 * Gets the material.
	 *
	 * @return the material
	 */
	public Material getMaterial() {
		return material;
	}


	
	/**
	 * Sets the material.
	 *
	 * @param material
	 *            the new material
	 */
	public void setMaterial(Material material) {
		this.material = material;
	}


	
	/**
	 * Gets the material list edit.
	 *
	 * @return the material list edit
	 */
	public List<Material> getMaterialListEdit() {
		return materialListEdit;
	}


	
	/**
	 * Sets the material list edit.
	 *
	 * @param materialListEdit
	 *            the new material list edit
	 */
	public void setMaterialListEdit(List<Material> materialListEdit) {
		this.materialListEdit = materialListEdit;
	}


	
	/**
	 * Gets the listRequiredFields attribute.
	 *
	 * @return the listRequiredFields attribute
	 */
	public List<DetailValidationRequiredField> getListRequiredFields() {
		return listRequiredFields;
	}


	
	/**
	 * Sets the listRequiredFields attribute.
	 *
	 * @param listRequiredFields
	 *            the new listRequiredFields attribute
	 */
	public void setListRequiredFields(List<DetailValidationRequiredField> listRequiredFields) {
		this.listRequiredFields = listRequiredFields;
	}


	
	/**
	 * Gets the listValidations attribute.
	 *
	 * @return the listValidations attribute
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}


	
	/**
	 * Sets the listValidations attribute.
	 *
	 * @param listValidations
	 *            the new listValidations attribute
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}
	

}
