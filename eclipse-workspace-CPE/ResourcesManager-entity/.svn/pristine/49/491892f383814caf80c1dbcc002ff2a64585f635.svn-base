package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.ISyncEntity;

/**
 * The persistent class for the RM_CALENDAR database table.
 * 
 */
@Entity
@Table(name = "RM_CALENDAR", uniqueConstraints = @UniqueConstraint(columnNames = {
		"LOGIN_NAME", "NAME" }))
public class Calendar extends EntityBase implements ISyncEntity,Serializable {

	/**
	 * Serialization number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "CALENDAR_ID", sequenceName = "SEQ_CALENDAR", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CALENDAR_ID")
	private Long id;

	/**
	 * Key from Click
	 */
	@Column(name = "KEY", nullable = true)
	private Long key;

	/**
	 * baseCalendar
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "BASE_CALENDAR")
	private Calendar baseCalendar;

	/**
	 * calendar
	 */
	@OneToMany(cascade = CascadeType.REFRESH, fetch = FetchType.LAZY, mappedBy = "baseCalendar")
	private Set<Calendar> calendar;

	/**
	 * Login name
	 */
	@Column(name = "LOGIN_NAME", length = 64, nullable = false)
	private String loginName;

	/**
	 * Name
	 */
	@Column(name = "NAME", length = 64, nullable = false)
	private String name;

	/**
	 * Revision
	 */
	@Column(name = "REVISION")
	private Integer revision;

	/**
	 * base
	 */
	@Column(name = "BASE", nullable = false)
	private Boolean base;
	
	/**
	 * timeZone
	 */
	@Column(name = "TIME_ZONE", length=100)
	private String timeZone;
	
	/**
	 * intervals
	 */
	@OneToMany(mappedBy="calendar",fetch=FetchType.LAZY,cascade=CascadeType.REFRESH)
	private List<CalendarInterval> intervals;
	
	/**
	 * 
	 */
	@Transient
	private List<CalendarInterval> intervalsAux;
	
	/**
	 * useCalendarTimeZone
	 */
	@Column(name = "USE_CALENDAR_TIME_ZONE")
	private boolean useCalendarTimeZone;

	/**
	 * Default constructor
	 */
	public Calendar() {
	}
	
	/**
	 * 
	 * @param id
	 */
	public Calendar(Long id) {
		this.id = id;
	}

	/**
	 * @return the id
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the key
	 */
	@Override
	public Long getKey() {
		return key;
	}

	/**
	 * @param key
	 *            the key to set
	 */
	public void setKey(Long key) {
		this.key = key;
	}

	/**
	 * @return the loginName
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @param loginName
	 *            the loginName to set
	 */
	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name
	 *            the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the revision
	 */
	public Integer getRevision() {
		return revision;
	}

	/**
	 * @param revision
	 *            the revision to set
	 */
	public void setRevision(Integer revision) {
		this.revision = revision;
	}
	
	/**
	 * @return the base
	 */
	public Boolean getBase() {
		return base;
	}

	/**
	 * @param base the base to set
	 */
	public void setBase(Boolean base) {
		this.base = base;
	}

	/**
	 * @return the baseCalendar
	 */
	public Calendar getBaseCalendar() {
		return baseCalendar;
	}

	/**
	 * @param baseCalendar
	 *            the baseCalendar to set
	 */
	public void setBaseCalendar(Calendar baseCalendar) {
		this.baseCalendar = baseCalendar;
	}

	/**
	 * @return the calendar
	 */
	public Set<Calendar> getCalendar() {
		return calendar;
	}

	/**
	 * @param calendar
	 *            the calendar to set
	 */
	public void setCalendar(Set<Calendar> calendar) {
		this.calendar = calendar;
	}	
	

	/**
	 * @return the timeZone
	 */
	public String getTimeZone() {
		return timeZone;
	}

	/**
	 * @param timeZone the timeZone to set
	 */
	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
	}

	/**
	 * @return the useCalendarTimeZone
	 */
	public boolean isUseCalendarTimeZone() {
		return useCalendarTimeZone;
	}

	/**
	 * @param useCalendarTimeZone the useCalendarTimeZone to set
	 */
	public void setUseCalendarTimeZone(boolean useCalendarTimeZone) {
		this.useCalendarTimeZone = useCalendarTimeZone;
	}	

	/**
	 * @return the intervals
	 */
	public List<CalendarInterval> getIntervals() {
		return intervals;
	}

	/**
	 * @param intervals the intervals to set
	 */
	public void setIntervals(List<CalendarInterval> intervals) {
		this.intervals = intervals;
	}
	

	/**
	 * @return the intervalsAux
	 */
	public List<CalendarInterval> getIntervalsAux() {
		return intervalsAux;
	}

	/**
	 * @param intervalsAux the intervalsAux to set
	 */
	public void setIntervalsAux(List<CalendarInterval> intervalsAux) {
		this.intervalsAux = intervalsAux;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "Calendar [id=" + id + ", loginName=" + loginName + ", name="
				+ name + ", revision=" + revision + ", status=" + status + "]";
	}
}