package com.millicom.rm.web.beans.business.tasktype;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;

import org.primefaces.model.DualListModel;

import com.millicom.rm.api.dto.TaskTypeMaterialSyncDTO;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileConfiguration;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.business.TaskTypeMaterial;
import com.millicom.rm.entity.business.TaskTypeSkill;
import com.millicom.rm.entity.dto.TaskTypeMaterialDTO;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.TaskTypeMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorForward;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.BehaviorSync;

/**
 * AdminTaskTypeImpl.
 *
 * @author stefanini
 */
public class AdminTaskTypeImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete,
		BehaviorEdit, BehaviorSave, BehaviorSync, BehaviorForward, BehaviorImport, Serializable {

	/** The serialVersionUID attribute. */
	private static final long serialVersionUID = 1L;

	/** The logger attribute. */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminTaskTypeImpl.class);

	/** The taskTypeList attribute. */
	private TaskTypeList taskTypeList;

	/** The listValidations attribute. */
	private List<DetailError> listValidations;

	/** The taskType attribute. */
	private TaskType taskType;

	/** The ID_FIELD_EMAIL attribute. */
	private static final String ID_FIELD_NAME = "formTaskTypeActions:name";

	/** Attribute that determine a Constant of ID_FIELD_QUANTITY. */
	private static final String ID_FIELD_QUANTITY = "formTaskTypeActions:quantity";

	/** The ID_FIELD_EMAIL attribute. */
	private static final String ID_FIELD_PRIORITY = "formTaskTypeActions:priority";

	/** The ID_FIELD_EMAIL attribute. */
	private static final String ID_FIELD_DURATION = "formTaskTypeActions:duration";

	/** The ID_INPUT_NAME attribute. */
	private static final String ID_FIELD_INPUT_CATEGORY_TYPE = "formTaskTypeActions:categoryType";

	/** The PAGE_TASK_TYPE_FORM attribute. */
	private static final String PAGE_TASK_TYPE_FORM = "taskTypeForm.xhtml";

	/** The PAGE_TASK_TYPE_FORM attribute. */
	private static final String PAGE_ADMIN_TASK_TYPE = "adminTaskType.xhtml";

	/** Attribute that determine skillDualList. */
	private DualListModel<Skill> skillDualList;

	/** The listRequiredFields attribute. */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME, "name"), new DetailValidationRequiredField(
					ID_FIELD_PRIORITY, "priority"), new DetailValidationRequiredField(ID_FIELD_DURATION,
					"duration"), new DetailValidationRequiredField(ID_FIELD_INPUT_CATEGORY_TYPE,
					"taskTypeCategory"));

	/** The skillOriginalList. */
	private List<Skill> skillOriginalList;

	/** Attribute that determine materialSelected. */
	private Material materialSelected;

	/** Attribute that determine materialList. */
	private List<TaskTypeMaterialDTO> materialList;

	/** Attribute that determine materialList. */
	private List<Long> previusMaterialList;

	/** Attribute that determine materialDTOSelected. */
	private TaskTypeMaterialDTO materialDTOSelected;

	/** Attribute that determine quantity. */
	private Integer quantity;

	
	private Boolean isEdit;
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		taskType = new TaskType();
		materialDTOSelected = new TaskTypeMaterialDTO();
		materialSelected = new Material();
		materialList = new ArrayList<TaskTypeMaterialDTO>();
		previusMaterialList = new ArrayList<Long>();
		quantity = null;
		taskType.setStatus(EnumStatus.ACTIVE);
		taskTypeList = new TaskTypeList();
		taskTypeList.populateQueryParams(taskType);
		listValidations = new ArrayList<DetailError>();
		skillOriginalList = new ArrayList<Skill>();
		skillDualList = new DualListModel<Skill>(new ArrayList<Skill>(), new ArrayList<Skill>());
		List<Skill> skillSourceList = HandlerLookupEjb.getSkillManager().getActiveCompleteList();
		skillDualList = new DualListModel<Skill>(skillSourceList, new ArrayList<Skill>());

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		taskTypeList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		taskType = (TaskType) taskTypeList.getObjNewRow().clone();
		taskType.setStatus(EnumStatus.ACTIVE);
		taskTypeList = new TaskTypeList();
		taskTypeList.populateQueryParams(taskType);
		return !taskTypeList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<TaskType> selectedTaskTypeList = taskTypeList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (selectedTaskTypeList == null || selectedTaskTypeList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (TaskType selected : selectedTaskTypeList) {

			String taskTypeName = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_TASK_TYPE_INACTIVE, taskTypeName);
			}

			try {

				getSynchronizer().delete(selected, EnumDataSync.SYNC_TASK_TYPE);

				List<TaskTypeSkill> taskTypeSkills = HandlerLookupEjb.getTaskTypeSkillManager()
						.getByTaskType(selected);

				if (taskTypeSkills != null && !taskTypeSkills.isEmpty()) {

					for (TaskTypeSkill taskTypeSkill : taskTypeSkills) {
						HandlerLookupEjb.getTaskTypeSkillManager().delete(taskTypeSkill);
					}

				}

				HandlerLookupEjb.getTaskTypeMaterialManager().inactivateTaskTypeMaterials(selected.getId());

			} catch (EntityWithRelationshipException e) {
				logger.debug("The task type can not be deleted, it has related information ", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_TASK_TYPE_INFO_ASSOCIATED, taskTypeName);
			}

			resultMessage.addResultMessage(KeyMessages.INFO_TASK_TYPE_SUCCESS_DELETE, taskTypeName);
		}

		init();

		return resultMessage;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {

		if (listValidations.isEmpty() && taskType.getId() != null) {
			taskType.setSkills(skillDualList.getTarget());
			getSynchronizer().edit(taskType, EnumDataSync.SYNC_TASK_TYPE);

			List<TaskTypeSkill> taskTypeSkills = HandlerLookupEjb.getTaskTypeSkillManager().getByTaskType(
					taskType);

			if (taskTypeSkills != null && !taskTypeSkills.isEmpty()) {

				for (TaskTypeSkill taskTypeSkill : taskTypeSkills) {
					HandlerLookupEjb.getTaskTypeSkillManager().delete(taskTypeSkill);
				}

			}

			if (skillDualList.getTarget() != null) {

				for (Skill sk : skillDualList.getTarget()) {
					TaskTypeSkill taskTypeSkill = new TaskTypeSkill();
					Skill newSkill = new Skill();
					newSkill.setId(sk.getId());

					taskTypeSkill.setSkill(newSkill);

					TaskType newTaskType = new TaskType();
					newTaskType.setId(taskType.getId());

					taskTypeSkill.setTaskType(newTaskType);

					HandlerLookupEjb.getTaskTypeSkillManager().persist(taskTypeSkill);

				}
			}

			HandlerLookupEjb.getTaskTypeMaterialManager().deleteTaskTypeMaterials(previusMaterialList);
			persistTaskTypeMaterial(Boolean.FALSE);

			String taskTypeName = taskType.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_TASK_TYPE_SUCCESS_UPDATE, new Object[] { taskTypeName });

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

		if (taskType != null && taskType.getId() != null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(taskType,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			Boolean existName = Boolean.FALSE;

			try {
				existName = HandlerLookupEjb.getTaskTypeManager().existName(taskType);
			} catch (BasePersistenceException e) {
				logger.error("Error validating action edit", e);
				throw new ValidationException("Error validating action edit");
			}

			if (existName) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_TASK_TYPE_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(taskType, ID_FIELD_NAME));
				listValidations.add(de);
			}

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

		if (taskType.getId() == null && listValidations.isEmpty()) {
			taskType.setSkills(skillDualList.getTarget());
			taskType = getSynchronizer().create(taskType, EnumDataSync.SYNC_TASK_TYPE);

			if (skillDualList.getTarget() != null) {

				for (Skill sk : skillDualList.getTarget()) {
					TaskTypeSkill taskTypeSkill = new TaskTypeSkill();
					Skill newSkill = new Skill();
					newSkill.setId(sk.getId());

					taskTypeSkill.setSkill(newSkill);

					TaskType newTaskType = new TaskType();
					newTaskType.setId(taskType.getId());

					taskTypeSkill.setTaskType(newTaskType);

					HandlerLookupEjb.getTaskTypeSkillManager().persist(taskTypeSkill);

				}
			}

			persistTaskTypeMaterial(Boolean.TRUE);

			String name = taskType.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_TASK_TYPE_SUCCESS_PERSIST, name);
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

		if (taskType != null && taskType.getId() == null) {
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(taskType,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			Boolean existName = Boolean.FALSE;

			try {
				existName = HandlerLookupEjb.getTaskTypeManager().existName(taskType);
			} catch (BasePersistenceException e) {
				logger.error("Error validating action save", e);
				throw new ValidationException("Error validating action save");
			}

			if (existName) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_TASK_TYPE_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(taskType, ID_FIELD_NAME));
				listValidations.add(de);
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

		StringBuilder messageConfirmation = new StringBuilder();

		if (taskType != null && taskType.getId() == null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_TASK_TYPE,
					taskType.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see co m.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (taskType != null && taskType.getId() != null) {

			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_TASK_TYPE,
					taskType.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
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

		List<TaskType> listSelectedTaskType = taskTypeList.getSelectedRows();

		if (listSelectedTaskType != null && !listSelectedTaskType.isEmpty()) {

			for (TaskType taskType : listSelectedTaskType) {
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_TASK_TYPE,
						taskType.getName());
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
	 * @see com.millicom.rm.web.common.BehaviorSync#sync()
	 */
	@Override
	public void synchronize() throws SynchronizationException {
		getSynchronizer().getData(EnumDataSync.SYNC_TASK_TYPE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSync#getSynchronizer()
	 */
	@Override
	@SuppressWarnings("unchecked")
	public ISynchronizer<TaskType> getSynchronizer() {
		return (ISynchronizer<TaskType>) SynchronizerFactory.getInstance().getSynchronizer(
				EnumDataSync.SYNC_TASK_TYPE);
	}

	/**
	 * Gets the task type material synchronizer.
	 *
	 * @return the task type material synchronizer
	 */
	@SuppressWarnings("unchecked")
	public ISynchronizer<TaskTypeMaterial> getTaskTypeMaterialSynchronizer() {
		return (ISynchronizer<TaskTypeMaterial>) SynchronizerFactory.getInstance().getSynchronizer(
				EnumDataSync.SYNC_TASK_TYPE_MATERIAL);
	}

	/**
	 * Gets the task type list.
	 *
	 * @return the taskTypeList
	 */
	public TaskTypeList getTaskTypeList() {
		return taskTypeList;
	}

	/**
	 * Sets the task type list.
	 *
	 * @param taskTypeList
	 *            the taskTypeList to set
	 */
	public void setTaskTypeList(TaskTypeList taskTypeList) {
		this.taskTypeList = taskTypeList;
	}

	/**
	 * Gets the list validations.
	 *
	 * @return the listValidations
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * Sets the list validations.
	 *
	 * @param listValidations
	 *            the listValidations to set
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}

	/**
	 * Gets the task type.
	 *
	 * @return the taskType
	 */
	public TaskType getTaskType() {
		return taskType;
	}

	/**
	 * Sets the task type.
	 *
	 * @param taskType
	 *            the taskType to set
	 */
	public void setTaskType(TaskType taskType) {
		this.taskType = taskType;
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
	 * Inits the assign skill.
	 *
	 * @param taskType
	 *            the task type
	 * @throws BaseException
	 *             the base exception
	 */
	@SuppressWarnings("unchecked")
	public void initAssignSkill(TaskType taskType) throws BaseException {

		this.taskType = taskType;

		List<Skill> skillSourceList = HandlerLookupEjb.getSkillManager().getActiveCompleteList();
		skillOriginalList = HandlerLookupEjb.getSkillManager().getSkillsByTaskType(taskType);
		skillSourceList.removeAll(skillOriginalList);
		skillDualList = new DualListModel<Skill>(skillSourceList, (List<Skill>) RMUtil.getInstance()
				.cloneList(skillOriginalList));
	}

	/**
	 * Gets the skill original list.
	 *
	 * @return the skillOriginalList
	 */
	public List<Skill> getSkillOriginalList() {
		return skillOriginalList;
	}

	/**
	 * Sets the skill original list.
	 *
	 * @param skillOriginalList
	 *            the skillOriginalList to set
	 */
	public void setSkillOriginalList(List<Skill> skillOriginalList) {
		this.skillOriginalList = skillOriginalList;
	}

	/**
	 * Gets the skill dual list.
	 *
	 * @return the skillDualList
	 */
	public DualListModel<Skill> getSkillDualList() {
		return skillDualList;
	}

	/**
	 * Sets the skill dual list.
	 *
	 * @param skillDualList
	 *            the skillDualList to set
	 */
	public void setSkillDualList(DualListModel<Skill> skillDualList) {
		this.skillDualList = skillDualList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardCreate()
	 */
	@Override
	public String forwardCreate() throws BaseException {
		taskType = new TaskType();
		taskType.setStatus(EnumStatus.ACTIVE);
		List<Skill> skillSourceList = HandlerLookupEjb.getSkillManager().getActiveCompleteList();
		skillDualList = new DualListModel<Skill>(skillSourceList, new ArrayList<Skill>());
		materialDTOSelected = new TaskTypeMaterialDTO();
		materialSelected = new Material();
		materialList = new ArrayList<TaskTypeMaterialDTO>();
		quantity = null;
		isEdit = Boolean.FALSE;
		return PAGE_TASK_TYPE_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardEdit()
	 */
	@Override
	public String forwardEdit() throws BaseException {
		taskType = new TaskType();
		quantity = null;
		materialDTOSelected = new TaskTypeMaterialDTO();
		materialSelected = new Material();
		isEdit = Boolean.TRUE;
		taskType = taskTypeList.getSelectedRows().get(0);
		List<Skill> skills = HandlerLookupEjb.getSkillManager().getSkillsByTaskType(taskType);
		List<Skill> allSkills = HandlerLookupEjb.getSkillManager().getActiveCompleteList();
		List<Skill> skillTarget = new ArrayList<Skill>();
		List<Skill> skillSource = new ArrayList<Skill>();

		for (Skill sk : allSkills) {
			if (skills.contains(sk)) {
				skillTarget.add(sk);
			} else {
				skillSource.add(sk);
			}
		}

		skillDualList = new DualListModel<Skill>(skillSource, skillTarget);

		List<TaskTypeMaterial> taskTypeMaterialList = HandlerLookupEjb.getTaskTypeMaterialManager()
				.getTaskTypeMaterialByTaskTypeId(taskType);

		materialList = new ArrayList<TaskTypeMaterialDTO>();

		for (TaskTypeMaterial taskTypeMaterial : taskTypeMaterialList) {
			TaskTypeMaterialDTO materialDTO = new TaskTypeMaterialDTO();
			materialDTO.setMaterial(taskTypeMaterial.getMaterial());
			materialDTO.setRowIndex(materialList.size());
			materialDTO.setQuantity(taskTypeMaterial.getQuantity());
			materialList.add(materialDTO);
			previusMaterialList.add(taskTypeMaterial.getId());
		}

		return PAGE_TASK_TYPE_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardBack()
	 */
	@Override
	public String forwardBack() throws BaseException {
		taskType = new TaskType();
		quantity = null;
		taskTypeList.getSelectedRows().addAll(new ArrayList<TaskType>());
		return PAGE_ADMIN_TASK_TYPE;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {

		List<TaskTypeMappedClass> loadedDataTaskType = (List<TaskTypeMappedClass>) loadedData;

		for (TaskTypeMappedClass taskTypeMapped : loadedDataTaskType) {
			TaskType taskType = new TaskType();
			taskType.setDuration(taskTypeMapped.getDuration());
			taskType.setPriority(taskTypeMapped.getPriority());
			taskType.setName(taskTypeMapped.getName());

			TaskTypeCategory taskTypeCategory = HandlerLookupEjb.getTaskTypeCategoryManager()
					.getTaskTypeCategoryByName(taskTypeMapped.getTaskTypeCategory());

			taskType.setTaskTypeCategory(taskTypeCategory);

			List<Skill> skillList = getTaskTypeSkills(taskTypeMapped.getSkills());

			taskType.setSkills(skillList);

			taskType = getSynchronizer().create(taskType, EnumDataSync.SYNC_TASK_TYPE);

			for (Skill sk : skillList) {
				TaskTypeSkill taskTypeSkill = new TaskTypeSkill();
				Skill newSkill = new Skill();
				newSkill.setId(sk.getId());

				taskTypeSkill.setSkill(newSkill);

				TaskType newTaskType = new TaskType();
				newTaskType.setId(taskType.getId());

				taskTypeSkill.setTaskType(newTaskType);

				HandlerLookupEjb.getTaskTypeSkillManager().persist(taskTypeSkill);

			}

		}

		init();
	}

	/**
	 * Gets the task type skills.
	 *
	 * @param skills
	 *            the skills
	 * @return the task type skills
	 */
	private List<Skill> getTaskTypeSkills(String skills) {
		List<Skill> taskTypeSkilss = new ArrayList<Skill>();

		String[] mappedSkills = skills.split(",");

		for (int i = 0; i < mappedSkills.length; i++) {
			String s = mappedSkills[i];
			try {
				Skill skill = HandlerLookupEjb.getSkillManager().getSkillsByName(s);
				if (skill != null) {
					taskTypeSkilss.add(skill);
				}
			} catch (BasePersistenceException e) {
				logger.error("Error getting the skill with name " + s, e);
			}
		}

		return taskTypeSkilss;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {

		listValidations = new ArrayList<DetailError>();

		List<TaskTypeMappedClass> loadedDataTaskType = (List<TaskTypeMappedClass>) loadedData;

		for (TaskTypeMappedClass taskTypeMapped : loadedDataTaskType) {
			TaskTypeCategory taskTypeCategory = new TaskTypeCategory(taskTypeMapped.getTaskTypeCategory());

			Boolean existTaskType = Boolean.FALSE;

			try {
				TaskType taskType = new TaskType(taskTypeMapped.getName());
				existTaskType = HandlerLookupEjb.getTaskTypeManager().existName(taskType);

				if (existTaskType) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_TASK_TYPE_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(taskTypeMapped.getRowNumber(), taskTypeMapped.getRowNumber());
					listValidations.add(de);
				}

			} catch (BasePersistenceException e) {
				logger.error("Error query task type", e);
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_QUERY_TASK_TYPE);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(taskTypeMapped.getRowNumber(), taskTypeMapped.getName());
				listValidations.add(de);
			}

			Boolean existTaskTypeCategory = Boolean.TRUE;

			try {
				existTaskTypeCategory = HandlerLookupEjb.getTaskTypeCategoryManager().existTaskTypeCategory(
						taskTypeCategory);

				if (!existTaskTypeCategory) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_TASK_TYPE_CATG_NO_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(taskTypeMapped.getRowNumber(), taskTypeMapped.getTaskTypeCategory());
					listValidations.add(de);
				}

			} catch (BasePersistenceException e) {
				logger.error("Error query task type category", e);
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_QUERY_TASK_TYPE_CATG);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(taskTypeMapped.getRowNumber(), taskTypeMapped.getTaskTypeCategory());
				listValidations.add(de);

			}
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/**
	 * Adds the material.
	 *
	 * @throws ValidationException the validation exception
	 */
	public void addMaterial() throws ValidationException {
		listValidations = new ArrayList<DetailError>();

		if(materialSelected != null && materialSelected.getId() != null){			
			TaskTypeMaterialDTO materialDTO = new TaskTypeMaterialDTO();
			
			if (quantity == null) {
				DetailError errorDetail = new DetailError();
				errorDetail.setErrorType(EnumErrorType.REQUIRED_FIELD);
				errorDetail.setHiddenGlobalMessage(Boolean.FALSE);
				errorDetail.setIdFieldError(ID_FIELD_QUANTITY);
				listValidations.add(errorDetail);
				throw new ValidationException(listValidations);
			}
			materialDTO.setMaterial(materialSelected);
			materialDTO.setRowIndex(materialList.size());
			materialDTO.setQuantity(quantity);
			materialList.add(materialDTO);
			materialSelected = new Material();
			quantity = null;
		}
	}

	/**
	 * Delete material.
	 */
	public void deleteMaterial() {
		if (materialDTOSelected != null && materialDTOSelected.getMaterial() != null) {
			materialList.remove(materialDTOSelected);
		}
	}

	/**
	 * Persist task type material.
	 *
	 * @param isCreate
	 *            the is create
	 * @throws BaseException
	 *             the base exception
	 */
	private void persistTaskTypeMaterial(Boolean isCreate) throws BaseException {

		if (materialList != null && !materialList.isEmpty()) {

			for (TaskTypeMaterialDTO taskTypematerialDTO : materialList) {

				StringBuilder uuid = new StringBuilder(taskType.getId().toString()).append("-")
						.append(Calendar.getInstance().getTimeInMillis())
						.append(UUID.randomUUID().toString());
				TaskTypeMaterial taskTypeMaterial = new TaskTypeMaterial();
				taskTypeMaterial.setMaterial(taskTypematerialDTO.getMaterial());
				taskTypeMaterial.setTaskType(taskType);
				taskTypeMaterial.setQuantity(taskTypematerialDTO.getQuantity());
				taskTypeMaterial.setExternalRefId(uuid.toString());

				// Object to synchronization
				TaskTypeMaterialSyncDTO taskTypeMaterialSyncDTO = new TaskTypeMaterialSyncDTO(
						taskType.getId(), taskTypematerialDTO.getMaterial().getCode(), taskTypematerialDTO
								.getMaterial().getDescription(), taskTypematerialDTO.getMaterial()
								.getMeasure().name(), taskTypematerialDTO.getQuantity().longValue(),
						taskTypeMaterial.getMaterial().getType().getValue(),uuid.toString());

				taskTypeMaterial.setTaskTypeMaterilaSyncDTO(taskTypeMaterialSyncDTO);

				getTaskTypeMaterialSynchronizer().create(taskTypeMaterial,
						EnumDataSync.SYNC_TASK_TYPE_MATERIAL);

			}
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorImport#getFileConfiguration()
	 */
	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.TASK_TYPE_FILE_CONFIG.getNameFileConfig();
	}

	/**
	 * Gets the material selected.
	 *
	 * @return the material selected
	 */
	public Material getMaterialSelected() {
		return materialSelected;
	}

	/**
	 * Sets the material selected.
	 *
	 * @param materialSelected
	 *            the new material selected
	 */
	public void setMaterialSelected(Material materialSelected) {
		this.materialSelected = materialSelected;
	}

	/**
	 * Gets the material list.
	 *
	 * @return the material list
	 */
	public List<TaskTypeMaterialDTO> getMaterialList() {
		return materialList;
	}

	/**
	 * Sets the material list.
	 *
	 * @param materialList
	 *            the new material list
	 */
	public void setMaterialList(List<TaskTypeMaterialDTO> materialList) {
		this.materialList = materialList;
	}

	/**
	 * Gets the material dto selected.
	 *
	 * @return the material dto selected
	 */
	public TaskTypeMaterialDTO getMaterialDTOSelected() {
		return materialDTOSelected;
	}

	/**
	 * Sets the material dto selected.
	 *
	 * @param materialDTOSelected
	 *            the new material dto selected
	 */
	public void setMaterialDTOSelected(TaskTypeMaterialDTO materialDTOSelected) {
		this.materialDTOSelected = materialDTOSelected;
	}

	/**
	 * Gets the quantity.
	 *
	 * @return the quantity
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * Sets the quantity.
	 *
	 * @param quantity
	 *            the new quantity
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * Gets the checks if is edit.
	 *
	 * @return the checks if is edit
	 */
	public Boolean getIsEdit() {
		return isEdit;
	}

	/**
	 * Sets the checks if is edit.
	 *
	 * @param isEdit the new checks if is edit
	 */
	public void setIsEdit(Boolean isEdit) {
		this.isEdit = isEdit;
	}
}
