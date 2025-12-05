package com.millicom.rm.entity.async;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumExecutionStatus;
import com.millicom.rm.api.enums.EnumExecutionType;
import com.millicom.rm.api.enums.EnumMeasureTime;

/**
 * @author gquinones
 *
 */
@Entity
@Table(name = "RM_JOB_GROUP", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
@NamedQueries(value =  {
		@NamedQuery(name = JobGroup.JOB_GROUP_FIND_ALL_FOR_SCHEDULE, query = "SELECT j FROM JobGroup j WHERE j.status = :STATUS AND j.executionStatus = :EXECUTION_STATUS")
})
public class JobGroup extends EntityBase implements Serializable {

	public static final String JOB_GROUP_FIND_ALL_FOR_SCHEDULE = "JOB_GROUP_FIND_ALL_FOR_SCHEDULE";

	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "JOB_GROUP_ID")
	@SequenceGenerator(name = "JOB_GROUP_ID", sequenceName = "SEQ_JOB_GROUP", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@Column(name = "NAME", length = 50, nullable = false)
	private String name;

	/**
	 * 
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "EXECUTION_TYPE", length = 20, nullable = false)
	private EnumExecutionType executionType;

	/**
	 * 
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "MEASURE_TIME", length = 20)
	private EnumMeasureTime measureTime;

	/**
	 * 
	 */
	@Column(name = "TIME_VALUE", columnDefinition = "NUMERIC(4,0)")
	private Integer timeValue;

	/**
	 * 
	 */
	@Column(name = "CRON", length = 100)
	private String cron;

	/**
	 * 
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "EXECUTION_STATUS", length = 20)
	private EnumExecutionStatus executionStatus;

	/**
	 * 
	 */
	@Column(name = "PLANNED_START_DATE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date plannedStartDate;

	/**
	 * 
	 */
	@Column(name = "PLANNED_END_DATE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date plannedEndDate;

	/**
	 * 
	 */
	public JobGroup() {

	}

	/* (non-Javadoc)
	 * @see com.stefanini.core.api.entity.EntityBase#getId()
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @param id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return
	 */
	public EnumExecutionType getExecutionType() {
		return executionType;
	}

	/**
	 * @param executionType
	 */
	public void setExecutionType(EnumExecutionType executionType) {
		this.executionType = executionType;
	}

	/**
	 * @return
	 */
	public EnumMeasureTime getMeasureTime() {
		return measureTime;
	}

	public void setMeasureTime(EnumMeasureTime measureTime) {
		this.measureTime = measureTime;
	}

	/**
	 * @return
	 */
	public Integer getTimeValue() {
		return timeValue;
	}

	/**
	 * @param timeValue
	 */
	public void setTimeValue(Integer timeValue) {
		this.timeValue = timeValue;
	}

	/**
	 * @return
	 */
	public String getCron() {
		return cron;
	}

	/**
	 * @param cronConfiguration
	 */
	public void setCron(String cron) {
		this.cron = cron;
	}

	/**
	 * @return
	 */
	public EnumExecutionStatus getExecutionStatus() {
		return executionStatus;
	}

	/**
	 * @param executionState
	 */
	public void setExecutionStatus(EnumExecutionStatus executionStatus) {
		this.executionStatus = executionStatus;
	}

	/**
	 * @return
	 */
	public Date getPlannedStartDate() {
		return plannedStartDate;
	}

	/**
	 * @param plannedStartDate
	 */
	public void setPlannedStartDate(Date plannedStartDate) {
		this.plannedStartDate = plannedStartDate;
	}

	/**
	 * @return
	 */
	public Date getPlannedEndDate() {
		return plannedEndDate;
	}

	/**
	 * @param plannedEndDate
	 */
	public void setPlannedEndDate(Date plannedEndDate) {
		this.plannedEndDate = plannedEndDate;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "JobGroup [id=" + id + ", name=" + name + "]";
	}
}