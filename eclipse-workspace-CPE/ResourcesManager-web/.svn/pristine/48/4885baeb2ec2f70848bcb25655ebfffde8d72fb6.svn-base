/*
 * Classname: ListDataModelFilterable.java
 * @version 24/02/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.common;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.faces.context.FacesContext;

import org.apache.commons.lang.NotImplementedException;
import org.apache.commons.lang3.math.NumberUtils;
import org.primefaces.component.datatable.DataTable;
import org.primefaces.context.RequestContext;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.ToggleSelectEvent;
import org.primefaces.event.UnselectEvent;
import org.primefaces.event.data.SortEvent;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.exceptions.TechnicalException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.MethodData;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.util.RMUtil;

/**
 * The Class ListDataModelFilterable.
 *
 * @param <T>
 *            the generic type
 */
public abstract class ListDataModelFilterable<T extends EntityBase> extends
		ListDataModelEditable<T> {

	/**
	 * The Constant SELECTED_STATUS_PREFIX.
	 */
	protected static final String SELECTED_STATUS_PREFIX = "selectedStatus";

	/**
	 * The Constant DD_MM_YYYY.
	 */
	private static final String DD_MM_YYYY = "dd/MM/yyyy";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory
			.getLogger(ListDataModelFilterable.class);

	/**
	 * The entity.
	 */
	protected Class<?> entity;

	/**
	 * The selected items.
	 */
	protected String[] selectedItems;

	/**
	 * The show data.
	 */
	private Boolean showData;

	/**
	 * The as dirty.
	 */
	private Boolean asDirty;
	
	/**
	 * The result list param.
	 */
	private List<T> resultListParam;
	

	/**
	 * Instantiates a new list data model filterable.
	 */
	public ListDataModelFilterable() {
		setFirstResult(NumberUtils.INTEGER_ZERO);
		entity = ReflectionUtil.getTypeClass(this);
		showData = Boolean.TRUE;
		asDirty = Boolean.TRUE;
	}
	
	/**
	 * Instantiates a new list data model filterable.
	 *
	 * @param resultListParam
	 *            the result list param
	 */
	public ListDataModelFilterable(List<T> resultListParam) {
		this();
		this.resultListParam = resultListParam;
	}

	/**
	 * Instantiates a new list data model filterable.
	 *
	 * @param showData
	 *            the show data
	 */
	public ListDataModelFilterable(Boolean showData) {
		this();
		this.showData = showData;
	}
	
	/**
	 * Refresh ivalid data.
	 */
	public void refreshIvalidData(){
		
    	List<T> listToRefresh = resultListParam == null 
    			? resultList : resultListParam;
    	
		for (T t : listToRefresh) {
    		t.setSelected(Boolean.FALSE);
		}
    	
    	for (T t : getListSelected()) {
			t.setSelected(Boolean.TRUE);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.web.common.DataModel#populateQueryParams(com.millicom
	 * .rm.api.entity.EntityBase)
	 */
	@Override
	public void populateQueryParams(T obj) {
		populateQueryParams(obj, null, null);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#getResultList()
	 */
	@Override
	public List<T> getResultList() {
		
		if(resultListParam != null){
			return resultListParam;
		}
		
		if (showData) {
			if (asDirty) {
				loadFullData();
				asDirty = Boolean.FALSE;
			}
			return resultList;
		}

		return Collections.emptyList();
	}
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ListDataModelEditable#getResultCount()
	 */
	@Override
	public Long getResultCount() {
		if (showData) {
			return super.getResultCount();
		}

		return NumberUtils.LONG_ZERO;
	}

    /**
	 * Filter by date.
	 *
	 * @param value
	 *            the value
	 * @param filter
	 *            the filter
	 * @param locale
	 *            the locale
	 * @return true, if successful
	 */
    public boolean filterByDate(Object value, Object filter, Locale locale) {

    	String filterText = (filter == null) ? null : filter.toString().trim();
        if (filterText == null || filterText.isEmpty()) {
            return true;
        }
        if (value == null) {
            return false;
        }

        DateFormat df = new SimpleDateFormat(DD_MM_YYYY);

        Date filterDate = (Date) value;
        Date dateFrom;
        Date dateTo;
        try {
            String fromPart = filterText.substring(0, filterText.indexOf("-"));
            String toPart = filterText.substring(filterText.indexOf("-") + 1);
            dateFrom = fromPart.isEmpty() ? null : df.parse(fromPart);
            dateTo = toPart.isEmpty() ? null : df.parse(toPart);
        } catch (ParseException pe) {
            LOGGER.error("unable to parse date: " + filterText, pe);
            return false;
        }

        return (dateFrom == null || filterDate.after(dateFrom)) && (dateTo == null || filterDate.before(dateTo));
    }
    
    /**
	 * On row select.
	 *
	 * @param event
	 *            the event
	 */
    @SuppressWarnings("unchecked")
	public void onRowSelect(SelectEvent event) {
    	T rowSelected = (T)event.getObject();
    	rowSelected.setSelected(Boolean.TRUE);
    }
 
    /**
	 * On row unselect.
	 *
	 * @param event
	 *            the event
	 */
    @SuppressWarnings("unchecked")
	public void onRowUnselect(UnselectEvent event) {
    	T rowSelected = (T)event.getObject();
    	rowSelected.setSelected(Boolean.FALSE);
    }
    
    /**
	 * On toggle select.
	 *
	 * @param event
	 *            the event
	 */
    public void onToggleSelect(ToggleSelectEvent event) {
    	refreshIvalidData();
    }
    
    /**
	 * On sort.
	 *
	 * @param sortEvent
	 *            the sort event
	 */
    public void onSort(final SortEvent sortEvent){
		if (sortEvent.getSortColumn().getColumnKey().contains(SELECTED_STATUS_PREFIX)) {
			refreshIvalidData();
		}
    }
    
    
	/**
	 * Clear all filters and update table.
	 *
	 * @param datatableId
	 *            the datatable id
	 */
	public static void clearAllFiltersAndUpdateTable(String datatableId) {

	    DataTable dataTable = (DataTable) FacesContext.getCurrentInstance().getViewRoot().findComponent(datatableId);
	    if (!dataTable.getFilters().isEmpty()) {
	        dataTable.reset();

	        RequestContext requestContext = RequestContext.getCurrentInstance();
	        requestContext.update(datatableId);
	    }
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.web.common.ListDataModelEditable#populateQueryParams(
	 * com.millicom.rm.api.entity.EntityBase, java.util.List, java.util.Map)
	 */
	public void populateQueryParams(T obj, List<String> restrictions,
			Map<String, Object> params) {

		if (ReflectionUtil.getInstance().objectHasData(obj, Boolean.FALSE)) {

			String alias = getAlias();

			setRestrictions(new ArrayList<String>());

			setQueryParams(new HashMap<String, Object>());

			List<MethodData> metodosGetters = ReflectionUtil.getInstance()
					.getGettersMethods(getEntity());

			for (MethodData dataMethod : metodosGetters) {
				Object value = null;
				try {
					value = dataMethod.getMethod().invoke(obj);

					String fieldName = RMUtil.getInstance().getUpperCase(
							dataMethod.getFieldName());

					if (value != null) {

						switch (dataMethod.getReturnType()) {

						case STANDARD:

							if (!"".equals(value.toString())) {

								if (value instanceof String) {
									// clases java para encontrar el caracter *
									Pattern pattern = Pattern.compile("[*]");
									Matcher matcher = pattern.matcher(value
											.toString());

									if (matcher.find()) {
										value = (String) value.toString()
												.replace("*", "%");

										getRestrictions().add(
												"LOWER("
														+ alias
														+ "."
														+ dataMethod
																.getFieldName()
														+ ") LIKE LOWER(:"
														+ fieldName + ")");
									} else {

										getRestrictions().add(
												"LOWER("
														+ alias
														+ "."
														+ dataMethod
																.getFieldName()
														+ ") = LOWER(:"
														+ fieldName + ")");

									}

								} else if (value instanceof Date) {

									getRestrictions().add(
											"TRUNC(" + alias + "."
													+ dataMethod.getFieldName()
													+ ") = TRUNC(:" + fieldName
													+ ")");
								} else {

									getRestrictions().add(
											alias + "."
													+ dataMethod.getFieldName()
													+ " = :" + fieldName);
								}

								getQueryParams().put(fieldName, value);
							}

							break;

						case COLLECTION:
							if (!((Collection<?>) value).isEmpty()) {
								getRestrictions().add(
										alias + "." + dataMethod.getFieldName()
												+ " IN (:" + fieldName + ")");
								getQueryParams().put(fieldName, value);
							}
							break;

						case PRIMARY_KEY_EMBEDDED:

							List<MethodData> metodosGettersEmbebed = ReflectionUtil
									.getInstance().getGettersMethods(
											value.getClass());

							for (MethodData methodDataEmb : metodosGettersEmbebed) {
								Object returnObj = methodDataEmb.getMethod()
										.invoke(value);

								if (returnObj != null
										&& !returnObj.toString().equals("")) {
									String paramName = alias.toUpperCase()
											+ "_"
											+ methodDataEmb.getFieldName()
													.toUpperCase();
									getRestrictions().add(
											alias
													+ "."
													+ dataMethod.getFieldName()
													+ "."
													+ methodDataEmb
															.getFieldName()
													+ " = :" + paramName);
									getQueryParams().put(paramName, returnObj);
								}
							}

							break;

						default:
							break;
						}
					}
				} catch (Exception e) {
					LOGGER.warn("Error getting method "
							+ dataMethod.getFieldName() + "of the class "
							+ getEntity());
					throw new TechnicalException("Error getting method "
							+ dataMethod.getFieldName() + "of the class "
							+ getEntity(), e);
				}
			}

			if (restrictions != null) {
				getRestrictions().addAll(restrictions);
			}

			if (params != null) {
				getQueryParams().putAll(params);
			}

		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getSelectedRows()
	 */
	@Override
	@Deprecated
	public List<T> getSelectedRows() {
		throw new NotImplementedException("You must use getListSelect and setListSelect");
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ListDataModelEditable#isEmptyResultList()
	 */
	public Boolean isEmptyResultList() {
		if (!showData) {
			return true;
		}

		return NumberUtils.LONG_ZERO.compareTo(getResultCount()) == 0;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ListDataModelEditable#getEntity()
	 */
	public Class<?> getEntity() {
		return entity;
	}

	/**
	 * Mark as dirty.
	 */
	public void markAsDirty() {
		this.asDirty = Boolean.TRUE;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ListDataModelEditable#getAlias()
	 */
	public String getAlias() {
		return entity.getSimpleName().toLowerCase();
	}

	/**
	 * Gets the selected items.
	 *
	 * @return the selected items
	 */
	public String[] getSelectedItems() {
		return selectedItems;
	}

	/**
	 * Sets the selected items.
	 *
	 * @param selectedItems
	 *            the new selected items
	 */
	public void setSelectedItems(String[] selectedItems) {
		this.selectedItems = selectedItems;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ListDataModelEditable#getListSelected()
	 */
	@Override
	public List<T> getListSelected() {
		List<T> listSelected = super.getListSelected();
		
		if(listSelected != null){
			for (T t : listSelected) {
				t.setSelected(Boolean.TRUE);
			}			
		}
		
		
		return listSelected;
	}

}
