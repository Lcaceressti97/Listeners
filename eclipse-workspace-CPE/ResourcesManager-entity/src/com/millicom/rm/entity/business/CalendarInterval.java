package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumDay;
import com.millicom.rm.api.enums.EnumIntervalType;

/**
 * The persistent class for the RM_CALENDAR_INTERVAL database table.
 *  @author stefanini
 */
@Entity
@Table(name = "RM_CALENDAR_INTERVAL")
public class CalendarInterval  extends EntityBase implements Serializable{
	
	/**
	 * Serialization number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "CALENDAR_INTERVAL_ID", sequenceName = "SEQ_CALENDAR_INTERVAL", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CALENDAR_INTERVAL_ID")
	private Long id;
	
	/**
	 * timeIntervalStart
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "TIME_INTERVAL_START")
	private Date timeIntervalStart;	
	
	/**
	 * timeIntervalFinish
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "TIME_INTERVAL_FINISH")
	private Date timeIntervalFinish;	
	
	/**
	 * overWriteExisting
	 */
	@Column(name="OVER_WRITE_EXISTING", nullable = false)
	private boolean overWriteExisting;
	
	/**
	 * shiftKey
	 */
	@Column(name="SHIFT_KEY")
	private Long shiftKey;
	
	/**
	 * startDay
	 */
	@Column(name="START_DAY")
	@Enumerated(EnumType.STRING)
	private EnumDay startDay;
	
	/**
	 * endtDay
	 */
	@Column(name="END_DAY")
	private String endtDay;
	
	/**
	 * endtDay
	 */
	@Column(name="TYPE")
	@Enumerated(EnumType.STRING)
	private EnumIntervalType type;
	
	/**
	 * timeStart
	 */
	@Temporal(TemporalType.TIME)
	@Column(name = "TIME_START")
	private Date timeStart;
	
	/**
	 * timeFinish
	 */
	@Temporal(TemporalType.TIME)
	@Column(name = "TIME_FINISH")
	private Date timeFinish;
	
	
	/**
	 * calendar
	 */
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="CALENDAR_ID", nullable = false)
	private Calendar calendar;
	
	@Transient
	private Integer index;

	/**
	 * @return the id
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the timeIntervalStart
	 */
	public Date getTimeIntervalStart() {
		return timeIntervalStart;
	}

	/**
	 * @param timeIntervalStart the timeIntervalStart to set
	 */
	public void setTimeIntervalStart(Date timeIntervalStart) {
		this.timeIntervalStart = timeIntervalStart;
	}

	/**
	 * @return the timeIntervalFinish
	 */
	public Date getTimeIntervalFinish() {
		return timeIntervalFinish;
	}

	/**
	 * @param timeIntervalFinish the timeIntervalFinish to set
	 */
	public void setTimeIntervalFinish(Date timeIntervalFinish) {
		this.timeIntervalFinish = timeIntervalFinish;
	}

	/**
	 * @return the overWriteExisting
	 */
	public boolean isOverWriteExisting() {
		return overWriteExisting;
	}

	/**
	 * @param overWriteExisting the overWriteExisting to set
	 */
	public void setOverWriteExisting(boolean overWriteExisting) {
		this.overWriteExisting = overWriteExisting;
	}

	/**
	 * @return the shiftKey
	 */
	public Long getShiftKey() {
		return shiftKey;
	}

	/**
	 * @param shiftKey the shiftKey to set
	 */
	public void setShiftKey(Long shiftKey) {
		this.shiftKey = shiftKey;
	}


	/**
	 * @return the startDay
	 */
	public EnumDay getStartDay() {
		return startDay;
	}

	/**
	 * @param startDay the startDay to set
	 */
	public void setStartDay(EnumDay startDay) {
		this.startDay = startDay;
	}

	/**
	 * @return the endtDay
	 */
	public String getEndtDay() {
		return endtDay;
	}

	/**
	 * @param endtDay the endtDay to set
	 */
	public void setEndtDay(String endtDay) {
		this.endtDay = endtDay;
	}

	/**
	 * @return the timeStart
	 */
	public Date getTimeStart() {
		return timeStart;
	}

	/**
	 * @param timeStart the timeStart to set
	 */
	public void setTimeStart(Date timeStart) {
		this.timeStart = timeStart;
	}

	/**
	 * @return the timeFinish
	 */
	public Date getTimeFinish() {
		return timeFinish;
	}

	/**
	 * @param timeFinish the timeFinish to set
	 */
	public void setTimeFinish(Date timeFinish) {
		this.timeFinish = timeFinish;
	}

	/**
	 * @return the calendar
	 */
	public Calendar getCalendar() {
		return calendar;
	}

	/**
	 * @param calendar the calendar to set
	 */
	public void setCalendar(Calendar calendar) {
		this.calendar = calendar;
	}	

	/**
	 * @return the index
	 */
	public Integer getIndex() {
		return index;
	}

	/**
	 * @param index the index to set
	 */
	public void setIndex(Integer index) {
		this.index = index;
	}

	/**
	 * @return the type
	 */
	public EnumIntervalType getType() {
		return type;
	}

	/**
	 * @param type the type to set
	 */
	public void setType(EnumIntervalType type) {
		this.type = type;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "CalendarInterval [id=" + id + ", timeIntervalStart="
				+ timeIntervalStart + ", timeIntervalFinish="
				+ timeIntervalFinish + ", overWriteExisting="
				+ overWriteExisting + ", shiftKey=" + shiftKey + ", startDay="
				+ startDay + ", endtDay=" + endtDay + ", timeStart="
				+ timeStart + ", timeFinish=" + timeFinish + "]";
	}	
	
}
