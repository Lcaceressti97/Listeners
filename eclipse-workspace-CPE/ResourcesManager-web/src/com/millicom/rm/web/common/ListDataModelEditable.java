/*
 * Classname: ListDataModelEditable.java
 * @version 15/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.common;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.faces.application.FacesMessage;

import org.primefaces.component.datatable.DataTable;
import org.primefaces.event.CellEditEvent;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.exceptions.TechnicalException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.MethodData;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.web.util.FacesMessages;

/**
 * The Class ListDataModelEditable.
 *
 * @param <T>
 *            the generic type
 */
public abstract class ListDataModelEditable<T extends EntityBase> extends
		DataModel<T> implements Serializable {
	
	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ListDataModelEditable.class);

	/**
	 * The obj new row.
	 */
	protected T objNewRow;

	/**
	 * The original data.
	 */
	private Map<Long, T> originalData;

	/**
	 * The old data.
	 */
	private Map<Long, T> oldData;

	/**
	 * The new data.
	 */
	private Map<Long, T> newData;

	/**
	 * The exclusive insertion activaded.
	 */
	private Boolean exclusiveInsertionActivaded;

	/**
	 * The first invoke result list.
	 */
	private Boolean firstInvokeResultList;

	/**
	 * The record new added.
	 */
	private Boolean recordNewAdded;	

	/**
	 * The show new row.
	 */
	private Boolean showNewRow = Boolean.TRUE;

	/**
	 * The show data.
	 */
	private Boolean showData = Boolean.TRUE;

	/**
	 * The selected.
	 */
	private T selected;
	
	/**
	 * The list selected.
	 */
	private List<T> listSelected;
	
	/**
	 * The entity.
	 */
	private Class<?> entity;

	
	/**
	 * Instantiates a new list data model editable.
	 */
	public ListDataModelEditable() {
		super();
		init();
	}
	
	/**
	 * Instantiates a new list data model editable.
	 *
	 * @param pageSize
	 *            the page size
	 */
	public ListDataModelEditable(Integer pageSize) {
		super(pageSize);
		init();
		
	}
	
	/**
	 * Instantiates a new list data model editable.
	 *
	 * @param parameters
	 *            the parameters
	 */
	public ListDataModelEditable(HashMap<String, Object> parameters) {
		super(parameters);
		init();
	}
	
	/**
	 * Instantiates a new list data model editable.
	 *
	 * @param showNewRow
	 *            the show new row
	 * @param pageSize
	 *            the page size
	 */
	public ListDataModelEditable(Boolean showNewRow, Integer pageSize) {
		super(pageSize);
		this.showNewRow = showNewRow;
		init();
	}
	
	/**
	 * Instantiates a new list data model editable.
	 *
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 */
	public ListDataModelEditable(Boolean showData, Boolean showNewRow) {
		super();
		this.showData = showData;
		this.showNewRow = showNewRow;
		init();
	}	
	
	/**
	 * Instantiates a new list data model editable.
	 *
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 * @param pageSize
	 *            the page size
	 */
	public ListDataModelEditable(Boolean showData, Boolean showNewRow, Integer pageSize) {
		super(pageSize);
		this.showData = showData;
		this.showNewRow = showNewRow;
		init();
	}
	
	/**
	 * Instantiates a new list data model editable.
	 *
	 * @param parameters
	 *            the parameters
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 */
	public ListDataModelEditable(HashMap<String, Object> parameters, Boolean showData, Boolean showNewRow) {
		super(parameters);
		this.showData = showData;
		this.showNewRow = showNewRow;
		init();
	}

	/**
	 * Instantiates a new list data model editable.
	 *
	 * @param parameters
	 *            the parameters
	 * @param showData
	 *            the show data
	 * @param showNewRow
	 *            the show new row
	 * @param pageSize
	 *            the page size
	 */
	public ListDataModelEditable(HashMap<String, Object> parameters, Boolean showData, Boolean showNewRow, Integer pageSize) {
		super(parameters, pageSize);
		this.showData = showData;
		this.showNewRow = showNewRow;
		init();
	}

	/**
	 * Inits the.
	 */
	public void init() {
		exclusiveInsertionActivaded = false;
		firstInvokeResultList = false;
		recordNewAdded = false;
		originalData = new HashMap<Long, T>();
		this.entity = ReflectionUtil.getTypeClass(this);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BasePageBean#getResultList()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<T> getResultList() {

		// Lista para almacenar la informacion mostrada en la tabla
		List<T> result = new ArrayList<T>();

		// Si la tabla esta mostrando los datos normal, hace la consulta
		if (showData && !exclusiveInsertionActivaded) {
			result = super.getResultList();
		}

		if (result != null && !result.isEmpty() && result.get(0).getRow() == null) {
			for (int i = 0; i < result.size(); i++) {
				result.get(i).setRow((short) i);
			}
		}

		if (showNewRow) {

			if (!recordNewAdded) {
				// Se crea una nueva instancia del objeto de insercion
				createInstanceNewObject();
				objNewRow.setRow((short) result.size());
			}
		}

		// Si la consulta debe refrescarse
		if (!firstInvokeResultList) {

			originalData = new HashMap<Long, T>();

			for (T dato : result) {
				originalData.put(dato.getId(), (T) dato.clone());
			}

			if (showNewRow) {
				result.add(objNewRow);
			}
		}

		boolean hasResultNewRecord = false;

		for (int i = result.size() - 1; i >= 0; i--) {
			if (result.get(i) == objNewRow) {
				hasResultNewRecord = true;
				break;
			}
		}

		if (!hasResultNewRecord && showNewRow) {
			result.add(objNewRow);
		}

		if (!recordNewAdded) {
			recordNewAdded = true;
		}

		if (!firstInvokeResultList) {
			firstInvokeResultList = true;
		}

		return result;
	}
	
	/**
	 * Gets the result count jpql.
	 *
	 * @return the result count jpql
	 */
	public Long getResultCountJpql(){
		return getManagerPersistence().getResultCountForQuery(getAlias(), getQueryParams(), getRestrictions());
	}
	
	/**
	 * Result count for query exceeds limit.
	 *
	 * @param queryParams
	 *            the query params
	 * @param restrictions
	 *            the restrictions
	 * @param limitCount
	 *            the limit count
	 * @return the boolean
	 */
	public Boolean resultCountForQueryExceedsLimit(Map<String, Object> queryParams, List<String> restrictions, int limitCount){
		return getManagerPersistence().resultCountForQueryExceedsLimit(getAlias(), queryParams, restrictions, limitCount);
	}
	

	/**
	 * Creates the instance new object.
	 */
	@SuppressWarnings("unchecked")
	protected void createInstanceNewObject() {
		try {
			objNewRow = (T) getEntity().newInstance();
			objNewRow.setIsLastTable(Boolean.TRUE);
		} catch (Exception ex) {
			logger.debug("Error...", ex);
			objNewRow = null;
		}
	}

	/**
	 * Creates the instance new object.
	 *
	 * @param instance
	 *            the instance
	 */
	public void createInstanceNewObject(T instance) {
		try {
			objNewRow = instance;
			objNewRow.setIsLastTable(Boolean.TRUE);
		} catch (Exception ex) {
			logger.debug("Error...", ex);
			objNewRow = null;
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BasePageBean#getResultCount()
	 */
	@Override
	public Long getResultCount() {
		if (showData) {
			return super.getResultCount();
		}

		return 0L;
	}
	
	/**
	 * Gets the complete result count.
	 *
	 * @return the complete result count
	 */
	public Long getCompleteResultCount() {
		if (showData) {
			return super.getFullResultCount();
		}

		return 0L;
	}

	/**
	 * Inits the exclusive insertion.
	 */
	public void initExclusiveInsertion() {
		exclusiveInsertionActivaded = true;
		recordNewAdded = false;
		createInstanceNewObject();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BasePageBean#markDataAsDirty()
	 */
	@Override
	public void markDataAsDirty() {
		super.markDataAsDirty();
	}
	
	/**
	 * Mark data as dirty full.
	 */
	public void markDataAsDirtyFull() {
		markDataAsDirty();
		init();
	}

	/**
	 * Gets the new record.
	 *
	 * @return the new record
	 */
	public T getNewRecord() {
		if (objNewRow != null && ReflectionUtil.getInstance().objectHasData(objNewRow, Boolean.FALSE)) {
			return objNewRow;
		}

		return null;
	}

	/**
	 * Checks if is empty result list.
	 *
	 * @return the boolean
	 */
	public Boolean isEmptyResultList() {
		// Si no se deben mostrar datos, lanza el mensaje
		if (!showData) {
			return true;
		}

		// Si no debe mostrar la fila, se mira que el resultList sea mayor a
		// cero
		if (!showNewRow && getResultList().size() == 0) {
			return true;
		}

		// Si debe mostrar la fila, se mira que el resultList sea mayor a uno
		if (showNewRow && getResultList().size() <= 1) {
			return true;
		}

		return false;
	}

	/**
	 * Show message empty query.
	 */
	public void showMessageEmptyQuery() {
		FacesMessages.printMessageBundle(null,
				KeyMessages.WARN_EMPTY_QUERY,
				FacesMessage.SEVERITY_WARN);
	}

	/**
	 * Gets the first record with errors.
	 *
	 * @return the first record with errors
	 */
	public T getFirstRecordWithErrors() {
		if (!getResultList().isEmpty()) {

			for (T entidad : getResultList()) {
				if (Boolean.TRUE.equals(entidad.getHasErrors())) {
					return entidad;
				}
			}
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.jboss.seam.framework.Query#isPreviousExists()
	 */
	@Override
	public boolean isPreviousExists() {
		// Se es una insercion exclusiva, no se habilita la navegacion
		if (exclusiveInsertionActivaded || Boolean.FALSE.equals(showData)) {
			return false;
		}

		return super.isPreviousExists();

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.jboss.seam.framework.EntityQuery#isNextExists()
	 */
	@Override
	public boolean isNextExists() {
		// Se es una insercion exclusiva, no se habilita la navegacion
		if (exclusiveInsertionActivaded || Boolean.FALSE.equals(showData)) {
			return false;
		} else {
			if (getCurrentPage() == getPageCount()) {
				return false;
			}

			return super.isNextExists();

		}
	}

	/**
	 * On cell edit.
	 *
	 * @param event
	 *            the event
	 */
	@SuppressWarnings("unchecked")
	public void onCellEdit(CellEditEvent event) {
		DataTable dataTable = (DataTable) event.getSource();
		T objEdit = (T)dataTable.getRowData();
		T originalObj = originalData.get(objEdit.getId());
		T newObj = getNewData().get(objEdit.getId());

		if (!exclusiveInsertionActivaded && showData && !objEdit.getIsLastTable()) {

			if (!ReflectionUtil.getInstance().hasSameData(originalObj,
					objEdit)
					&& newObj == null) {
				getNewData().put(objEdit.getId(), objEdit);
				getOldData().put(objEdit.getId(), originalObj);
			} else if (newObj != null
					&& !ReflectionUtil.getInstance().hasSameData(
							objEdit, newObj)
					&& !ReflectionUtil.getInstance().hasSameData(
							originalObj, objEdit)) {
				getNewData().put(objEdit.getId(), objEdit);
			} else {
				getNewData().remove(objEdit.getId());
				getOldData().remove(objEdit.getId());
			}
		}
	}
	
	/**
	 * Gets the modified records.
	 *
	 * @return the modified records
	 */
	@SuppressWarnings("unchecked")
	public Collection<T> getModifiedRecords() {
		setNewData(new HashMap<Long, T>());

		if (!exclusiveInsertionActivaded && showData) {

			for (T obj : getResultList()) {
				
				if (!obj.getIsLastTable() && !ReflectionUtil.getInstance().hasSameData(originalData.get(obj.getId()), obj)) {
					newData.put(obj.getId(), obj);
					originalData.put(obj.getId(), (T) obj.clone());
				}
			}
		}

		return newData.values();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BasePageBean#first()
	 */
	@Override
	public void first() {
		super.first();
		init();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BasePageBean#previous()
	 */
	@Override
	public void previous() {
		super.previous();
		init();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BasePageBean#next()
	 */
	@Override
	public void next() {
		super.next();
		init();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BasePageBean#last()
	 */
	@Override
	public void last() {
		super.last();
		init();
	}

	/**
	 * First.
	 *
	 * @param classImpl
	 *            the class impl
	 * @param nameMethodNav
	 *            the name method nav
	 */
	public void first(String classImpl, String nameMethodNav) {
		super.first();
		init();
		invokeMethod(classImpl, nameMethodNav);
	}

	/**
	 * Previous.
	 *
	 * @param classImpl
	 *            the class impl
	 * @param nameMethodNav
	 *            the name method nav
	 */
	public void previous(String classImpl, String nameMethodNav) {
		super.previous();
		init();
		invokeMethod(classImpl, nameMethodNav);
	}

	/**
	 * Next.
	 *
	 * @param classImpl
	 *            the class impl
	 * @param nameMethodNav
	 *            the name method nav
	 */
	public void next(String classImpl, String nameMethodNav) {
		super.next();
		init();
		invokeMethod(classImpl, nameMethodNav);
	}

	/**
	 * Last.
	 *
	 * @param classImpl
	 *            the class impl
	 * @param nameMethodNav
	 *            the name method nav
	 */
	public void last(String classImpl, String nameMethodNav) {
		super.last();
		init();
		invokeMethod(classImpl, nameMethodNav);
	}

	/**
	 * Gets the obj new row.
	 *
	 * @return the obj new row
	 */
	public T getObjNewRow() {
		return objNewRow;
	}

	/**
	 * Sets the obj new row.
	 *
	 * @param objNewRow
	 *            the new obj new row
	 */
	public void setObjNewRow(T objNewRow) {
		this.objNewRow = objNewRow;
	}

	/**
	 * Gets the indicates when to paint only the insert row.
	 *
	 * @return the indicates when to paint only the insert row
	 */
	public Boolean getExclusiveInsertionActivaded() {
		return exclusiveInsertionActivaded;
	}

	/**
	 * Sets the indicates when to paint only the insert row.
	 *
	 * @param exclusiveInsertionActivaded
	 *            the new indicates when to paint only the insert row
	 */
	public void setExclusiveInsertionActivaded(
			Boolean exclusiveInsertionActivaded) {
		this.exclusiveInsertionActivaded = exclusiveInsertionActivaded;
	}

	/**
	 * Gets the first invoke result list.
	 *
	 * @return the first invoke result list
	 */
	public Boolean getFirstInvokeResultList() {
		return firstInvokeResultList;
	}

	/**
	 * Sets the first invoke result list.
	 *
	 * @param firstInvokeResultList
	 *            the new first invoke result list
	 */
	public void setFirstInvokeResultList(Boolean firstInvokeResultList) {
		this.firstInvokeResultList = firstInvokeResultList;
	}

	/**
	 * Gets the record new added.
	 *
	 * @return the record new added
	 */
	public Boolean getRecordNewAdded() {
		return recordNewAdded;
	}

	/**
	 * Sets the record new added.
	 *
	 * @param recordNewAdded
	 *            the new record new added
	 */
	public void setRecordNewAdded(Boolean recordNewAdded) {
		this.recordNewAdded = recordNewAdded;
	}

	/**
	 * Gets the indicates whether to display the last row that is used for
	 * consult or create.
	 *
	 * @return the indicates whether to display the last row that is used for
	 *         consult or create
	 */
	public Boolean getShowNewRow() {
		return showNewRow;
	}

	/**
	 * Sets the indicates whether to display the last row that is used for
	 * consult or create.
	 *
	 * @param showNewRow
	 *            the new indicates whether to display the last row that is used
	 *            for consult or create
	 */
	public void setShowNewRow(Boolean showNewRow) {
		this.showNewRow = showNewRow;
	}

	/**
	 * Gets the show data.
	 *
	 * @return the show data
	 */
	public Boolean getShowData() {
		return showData;
	}

	/**
	 * Sets the show data.
	 *
	 * @param showData
	 *            the new show data
	 */
	public void setShowData(Boolean showData) {
		this.showData = showData;
	}

	/**
	 * Gets the stores the original data list.
	 *
	 * @return the stores the original data list
	 */
	public Map<Long, T> getOriginalData() {
		if(originalData == null){
			originalData = new HashMap<Long, T>();
		}
		return originalData;
	}

	/**
	 * Sets the stores the original data list.
	 *
	 * @param originalData
	 *            the new stores the original data list
	 */
	public void setOriginalData(Map<Long, T> originalData) {
		this.originalData = originalData;
	}

	/**
	 * Gets the old data.
	 *
	 * @return the old data
	 */
	public Map<Long, T> getOldData() {
		if(oldData == null){
			oldData = new HashMap<Long, T>();
		}
		return oldData;
	}

	/**
	 * Sets the old data.
	 *
	 * @param oldData
	 *            the old data
	 */
	public void setOldData(Map<Long, T> oldData) {
		this.oldData = oldData;
	}

	/**
	 * Gets the new data.
	 *
	 * @return the new data
	 */
	public Map<Long, T> getNewData() {
		if(newData == null){
			newData = new HashMap<Long, T>();
		}
		return newData;
	}

	/**
	 * Sets the new data.
	 *
	 * @param newData
	 *            the new data
	 */
	public void setNewData(Map<Long, T> newData) {
		this.newData = newData;
	}

	/**
	 * Gets the selected.
	 *
	 * @return the selected
	 */
	public T getSelected() {
		return selected;
	}

	/**
	 * Sets the selected.
	 *
	 * @param selected
	 *            the new selected
	 */
	public void setSelected(T selected) {
		this.selected = selected;
	}

	/**
	 * Gets the entity.
	 *
	 * @return the entity
	 */
	public Class<?> getEntity() {
		return entity;
	}

	/**
	 * Sets the entity.
	 *
	 * @param entity
	 *            the new entity
	 */
	public void setEntity(Class<?> entity) {
		this.entity = entity;
	}

	/**
	 * Gets the list selected.
	 *
	 * @return the list selected
	 */
	public List<T> getListSelected() {
		return listSelected;
	}

	/**
	 * Sets the list selected.
	 *
	 * @param listSelected
	 *            the new list selected
	 */
	public void setListSelected(List<T> listSelected) {
		this.listSelected = listSelected;
	}
	
	/**
	 * Gets the single selection.
	 *
	 * @return the single selection
	 */
	public Boolean getSingleSelection(){
		
		List<T> selectedRows = getSelectedRows();
		
		if(selectedRows != null && selectedRows.size() == 1){
			return false;
		}
		return true;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#populateQueryParams(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public void populateQueryParams(T obj) {
		populateQueryParams(obj, null, null);
	}

	/**
	 * Populate query params.
	 *
	 * @param obj
	 *            the obj
	 * @param restrictions
	 *            the restrictions
	 * @param params
	 *            the params
	 */
	public void populateQueryParams(T obj, List<String> restrictions, Map<String, Object> params) {
		
		if(ReflectionUtil.getInstance().objectHasData(obj, Boolean.FALSE)){
			
			String alias = getAlias();
			
			setRestrictions(new ArrayList<String>());
			
			setQueryParams(new HashMap<String, Object>());
			
			List<MethodData> metodosGetters = ReflectionUtil.getInstance()
					.getGettersMethods(getEntity());
			
			for (MethodData dataMethod : metodosGetters) {
				Object value = null;
				try {
					value = dataMethod.getMethod().invoke(obj);
					
					String fieldName = RMUtil.getInstance().getUpperCase(dataMethod.getFieldName());
					
					if(value != null){
					
						switch (dataMethod.getReturnType()) {
						
						case STANDARD:
							
							if (!"".equals(value.toString())) {
								
								if (value instanceof String) {
									//clases java para encontrar el caracter * 
									Pattern pattern= Pattern.compile("[*]");
								    Matcher matcher= pattern.matcher(value.toString());
								     
							       if(matcher.find()){
							    	   value= (String)value.toString().replace("*", "%"); 
										
										getRestrictions().add("LOWER("+ alias + "." + dataMethod.getFieldName() + ") LIKE LOWER(:"
												+ fieldName + ")"); 
							       }else{

							    	   getRestrictions().add("LOWER("+ alias + "." + dataMethod.getFieldName() + ") = LOWER(:"
							    			   + fieldName + ")");  
				
							       }
								       
								}else if(value instanceof Date){
									
									getRestrictions().add("TRUNC("+alias + "." + dataMethod.getFieldName() + ") = TRUNC(:"
												+ fieldName +")");
								}else{
									
									getRestrictions().add(alias + "." + dataMethod.getFieldName() + " = :"
										+ fieldName);									
								}
								
								getQueryParams().put(fieldName, value);
							}			 		
					 		
							break;
	
						case COLLECTION:
							if (!((Collection<?>) value).isEmpty()) {
								getRestrictions().add(alias + "." + dataMethod.getFieldName() + " IN (:"
										+ fieldName + ")");
								getQueryParams().put(fieldName, value);
							}
							break;
	
						case PRIMARY_KEY_EMBEDDED:
							
							List<MethodData> metodosGettersEmbebed = ReflectionUtil.getInstance()
								.getGettersMethods(value.getClass());

							for (MethodData methodDataEmb : metodosGettersEmbebed) {
								Object returnObj = methodDataEmb.getMethod().invoke(value);
								
								if (returnObj != null && !returnObj.toString().equals("")) {
									String paramName = alias.toUpperCase()	+ "_" + methodDataEmb.getFieldName().toUpperCase();
									getRestrictions().add(alias + "." + dataMethod.getFieldName() + "." + methodDataEmb.getFieldName() + " = :" + paramName);
									getQueryParams().put(paramName, returnObj);
								}
							}
	
							break;

						default:
							break;
						}
					}
				} catch (Exception e) {
					logger.debug("Error getting method "
							+ dataMethod.getFieldName() + "of the class "
							+ getEntity());
					throw new TechnicalException("Error getting method "
							+ dataMethod.getFieldName() + "of the class "
							+ getEntity(), e);
				}
			}
			
			
			if(restrictions != null){
				getRestrictions().addAll(restrictions);
			}
			
			if(params != null){
				getQueryParams().putAll(params);
			}

		}
	}

	/**
	 * Gets the alias.
	 *
	 * @return the alias
	 */
	public String getAlias() {
		return entity.getSimpleName().toLowerCase();
	}

	/**
	 * Invoke method.
	 *
	 * @param classImpl
	 *            the class impl
	 * @param nameMethodNav
	 *            the name method nav
	 */
	private void invokeMethod(String classImpl, String nameMethodNav) {
		if (classImpl != null && nameMethodNav != null && !classImpl.equals("")
				&& !nameMethodNav.equals("")) {
			Object backBean = null;

			try {
				backBean = Class.forName(classImpl).newInstance();
			} catch (Exception e1) {
				logger.error("Error instantiating the class " + classImpl, e1);
			}

			if (backBean != null) {
				try {
					String nameMethod = nameMethodNav.substring(0,
							nameMethodNav.indexOf('.'));
					nameMethod = RMUtil.getInstance().getFieldName(nameMethod);

					Object bean = backBean.getClass().getMethod(nameMethod)
							.invoke(backBean);

					// Se invoca al metodo indicado
					bean.getClass()
							.getMethod(
									nameMethodNav.substring(nameMethodNav
											.indexOf('.') + 1)).invoke(bean);
				} catch (Exception e) {
					logger.debug("Error...", e);
				}
			} else {
				logger.error("The class implementatio with name '" + classImpl + "' not exists");
			}
		}
	}
}