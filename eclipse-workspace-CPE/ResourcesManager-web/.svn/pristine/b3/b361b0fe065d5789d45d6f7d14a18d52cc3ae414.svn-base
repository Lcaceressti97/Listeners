package com.millicom.rm.web.common;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumPageActions;
import com.millicom.rm.api.enums.EnumSectionType;

/**
 * Class to permit store the data of the a section of the screen
 * 
 * @author gquinones
 *
 */
public class DataSection implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private EnumSectionType typeSection;
	
	/**
	 * 
	 */
	private Boolean isModeActiveInsert;
	
	/**
	 * 
	 */
	private String idForm;
	
	/**
	 * 
	 */
	private Integer orderSection;
	
	/**
	 * 
	 */
	private Boolean saveGlobalChange = Boolean.FALSE;
	
	/**
	 * 
	 */
	private Boolean editGlobalChange = Boolean.FALSE;
	
	/**
	 * 
	 */
	private Boolean clearGlobalChange = Boolean.FALSE;
	
	/**
	 * 
	 */
	private Boolean deleteGlobalChange = Boolean.FALSE;
	
	/**
	 * 
	 */
	private List<EnumPageActions> pageActions;

	/**
	 * 
	 */
	private ListDataModelEditable<? extends EntityBase> dataModel;

	/**
	 * @param typeSection
	 * @param orderSection
	 */
	public DataSection(EnumSectionType typeSection, Integer orderSection) {
		this.typeSection = typeSection;
		this.orderSection = orderSection;

		if (EnumSectionType.FORM.equals(typeSection)) {
			this.isModeActiveInsert = Boolean.TRUE;
		} else {
			this.isModeActiveInsert = Boolean.FALSE;
		}
		// Se asignan todas las opciones posibles
		this.pageActions = Arrays.asList(EnumPageActions.values());
	}

	/**
	 * @param typeSection
	 * @param orderSection
	 * @param dataModel
	 */
	public DataSection(EnumSectionType typeSection, Integer orderSection,
			ListDataModelEditable<? extends EntityBase> dataModel) {
		this.typeSection = typeSection;
		this.orderSection = orderSection;
		this.dataModel = dataModel;

		if (EnumSectionType.FORM.equals(typeSection)) {
			this.isModeActiveInsert = Boolean.TRUE;
		} else {
			this.isModeActiveInsert = Boolean.FALSE;
		}
		// Se asignan todas las opciones posibles
		this.pageActions = Arrays.asList(EnumPageActions.values());
	}

	/**
	 * @param typeSection
	 * @param orderSection
	 * @param pageActions
	 */
	public DataSection(EnumSectionType typeSection, Integer orderSection,
			List<EnumPageActions> pageActions) {
		this.typeSection = typeSection;
		this.orderSection = orderSection;

		if (EnumSectionType.FORM.equals(typeSection)) {
			this.isModeActiveInsert = Boolean.TRUE;
		} else {
			this.isModeActiveInsert = Boolean.FALSE;
		}

		this.pageActions = pageActions;
	}

	/**
	 * @param typeSection
	 * @param orderSection
	 * @param pageActions
	 * @param dataModel
	 */
	public DataSection(EnumSectionType typeSection, Integer orderSection,
			List<EnumPageActions> pageActions, ListDataModelEditable<EntityBase> dataModel) {
		this.typeSection = typeSection;
		this.orderSection = orderSection;
		this.dataModel = dataModel;

		if (EnumSectionType.FORM.equals(typeSection)) {
			this.isModeActiveInsert = Boolean.TRUE;
		} else {
			this.isModeActiveInsert = Boolean.FALSE;
		}

		this.pageActions = pageActions;
	}

	/**
	 * 
	 * @param typeSection
	 * @param orderSection
	 * @param saveGlobalChange
	 * @param editGlobalChange
	 * @param clearGlobalChange
	 * @param deleteGlobalChange
	 * @param pageActions
	 */
	public DataSection(EnumSectionType typeSection, Integer orderSection,
			Boolean saveGlobalChange, Boolean editGlobalChange,
			Boolean clearGlobalChange, Boolean deleteGlobalChange,
			List<EnumPageActions> pageActions) {
		this.typeSection = typeSection;
		this.orderSection = orderSection;
		if (EnumSectionType.FORM.equals(typeSection)) {
			this.isModeActiveInsert = Boolean.TRUE;
		} else {
			this.isModeActiveInsert = Boolean.FALSE;
		}
		this.saveGlobalChange = saveGlobalChange;
		this.editGlobalChange = editGlobalChange;
		this.clearGlobalChange = clearGlobalChange;
		this.deleteGlobalChange = deleteGlobalChange;
		this.pageActions = pageActions;
	}

	/**
	 * 
	 * @param typeSection
	 * @param orderSection
	 * @param saveGlobalChange
	 * @param editGlobalChange
	 * @param clearGlobalChange
	 * @param deleteGlobalChange
	 * @param pageActions
	 * @param dataModel
	 */
	public DataSection(EnumSectionType typeSection, Integer orderSection,
			Boolean saveGlobalChange, Boolean editGlobalChange,
			Boolean clearGlobalChange, Boolean deleteGlobalChange,
			List<EnumPageActions> pageActions, ListDataModelEditable<EntityBase> dataModel) {
		this.typeSection = typeSection;
		this.orderSection = orderSection;
		this.dataModel = dataModel;

		if (EnumSectionType.FORM.equals(typeSection)) {
			this.isModeActiveInsert = Boolean.TRUE;
		} else {
			this.isModeActiveInsert = Boolean.FALSE;
		}
		this.saveGlobalChange = saveGlobalChange;
		this.editGlobalChange = editGlobalChange;
		this.clearGlobalChange = clearGlobalChange;
		this.deleteGlobalChange = deleteGlobalChange;
		this.pageActions = pageActions;
	}

	/**
	 * 
	 * @param typeSection
	 * @param estaModoInsercionActivo
	 */
	public DataSection(EnumSectionType typeSection,
			Boolean estaModoInsercionActivo) {
		this.typeSection = typeSection;
		this.isModeActiveInsert = estaModoInsercionActivo;
	}

	/**
	 * 
	 * @param typeSection
	 * @param estaModoInsercionActivo
	 * @param dataModel
	 */
	public DataSection(EnumSectionType typeSection,
			Boolean estaModoInsercionActivo, ListDataModelEditable<EntityBase> dataModel) {
		this.typeSection = typeSection;
		this.isModeActiveInsert = estaModoInsercionActivo;
		this.dataModel = dataModel;
	}

	/**
	 * 
	 * @return
	 */
	public EnumSectionType getTypeSection() {
		return typeSection;
	}

	/**
	 * 
	 * @param typeSection
	 */
	public void setTypeSection(EnumSectionType typeSection) {
		this.typeSection = typeSection;
	}

	/**
	 * 
	 * @return
	 */
	public Boolean getIsModeActiveInsert() {
		return isModeActiveInsert;
	}

	/**
	 * 
	 * @param isModeActiveInsert
	 */
	public void setIsModeActiveInsert(Boolean isModeActiveInsert) {
		this.isModeActiveInsert = isModeActiveInsert;
	}

	/**
	 * 
	 * @return
	 */
	public String getIdForm() {
		return idForm;
	}

	/**
	 * 
	 * @param idForm
	 */
	public void setIdForm(String idForm) {
		this.idForm = idForm;
	}

	/**
	 * 
	 * @return
	 */
	public Integer getOrderSection() {
		return orderSection;
	}

	/**
	 * 
	 * @param orderSection
	 */
	public void setOrderSection(Integer orderSection) {
		this.orderSection = orderSection;
	}

	/**
	 * 
	 * @return
	 */
	public Boolean getSaveGlobalChange() {
		return saveGlobalChange;
	}

	/**
	 * 
	 * @param saveGlobalChange
	 */
	public void setSaveGlobalChange(Boolean saveGlobalChange) {
		this.saveGlobalChange = saveGlobalChange;
	}

	/**
	 * 
	 * @return
	 */
	public Boolean getEditGlobalChange() {
		return editGlobalChange;
	}

	/**
	 * 
	 * @param editGlobalChange
	 */
	public void setEditGlobalChange(Boolean editGlobalChange) {
		this.editGlobalChange = editGlobalChange;
	}

	/**
	 * 
	 * @return
	 */
	public Boolean getClearGlobalChange() {
		return clearGlobalChange;
	}

	/**
	 * 
	 * @param clearGlobalChange
	 */
	public void setClearGlobalChange(Boolean clearGlobalChange) {
		this.clearGlobalChange = clearGlobalChange;
	}

	/**
	 * 
	 * @return
	 */
	public Boolean getDeleteGlobalChange() {
		return deleteGlobalChange;
	}

	/**
	 * 
	 * @param deleteGlobalChange
	 */
	public void setDeleteGlobalChange(Boolean deleteGlobalChange) {
		this.deleteGlobalChange = deleteGlobalChange;
	}

	/**
	 * 
	 * @return
	 */
	public List<EnumPageActions> getPageActions() {
		return pageActions;
	}

	/**
	 * 
	 * @param pageActions
	 */
	public void setPageActions(List<EnumPageActions> pageActions) {
		this.pageActions = pageActions;
	}
	
	/**
	 * @return
	 */
	public ListDataModelEditable<? extends EntityBase> getDataModel() {
		return dataModel;
	}

	/**
	 * @param dataModel
	 */
	public void setDataModel(ListDataModelEditable<EntityBase> dataModel) {
		this.dataModel = dataModel;
	}
}