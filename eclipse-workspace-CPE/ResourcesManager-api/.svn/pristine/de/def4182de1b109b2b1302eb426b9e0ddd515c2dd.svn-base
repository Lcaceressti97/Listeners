package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumAsyncReportStatus;
import com.millicom.rm.api.enums.EnumAsyncReportType;

/**
 * AsynchronousReportDTO.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-jun-2016 15:26:55 2016
 */
public class AsynchronousReportDTO implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	private Long id;

	/** Attribute that determine reportStatus. */
	private EnumAsyncReportStatus reportStatus;

	/** Attribute that determine type. */
	private EnumAsyncReportType type;
	
	/** Attribute that determine report. */
	private List<? extends EntityBase> report;
	
	/** Attribute that determine asyncQueryParams. */
	private Map<String, Object> asyncQueryParams;
	
	
	/** Attribute that determine entity. */
	private Class<?> entity;

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Gets the report status.
	 *
	 * @return the report status
	 */
	public EnumAsyncReportStatus getReportStatus() {
		return reportStatus;
	}

	/**
	 * Sets the report status.
	 *
	 * @param reportStatus the new report status
	 */
	public void setReportStatus(EnumAsyncReportStatus reportStatus) {
		this.reportStatus = reportStatus;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public EnumAsyncReportType getType() {
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type the new type
	 */
	public void setType(EnumAsyncReportType type) {
		this.type = type;
	}

	/**
	 * Gets the report.
	 *
	 * @return the report
	 */
	public List<? extends EntityBase> getReport() {
		return report;
	}

	/**
	 * Sets the report.
	 *
	 * @param report the new report
	 */
	public void setReport(List<? extends EntityBase> report) {
		this.report = report;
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
	 * @param entity the new entity
	 */
	public void setEntity(Class<?> entity) {
		this.entity = entity;
	}
	
	

	/**
	 * Gets the async query params.
	 *
	 * @return the async query params
	 */
	public Map<String, Object> getAsyncQueryParams() {
		return asyncQueryParams;
	}

	/**
	 * Sets the async query params.
	 *
	 * @param asyncQueryParams the async query params
	 */
	public void setAsyncQueryParams(Map<String, Object> asyncQueryParams) {
		this.asyncQueryParams = asyncQueryParams;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "AsynchronousReportDTO [id=" + id + ", reportStatus=" + reportStatus + ", type=" + type
				+ ", report=" + report + ", entity=" + entity + "]";
	}
}
