package com.millicom.rm.entity.audit;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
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

import com.millicom.rm.api.audit.IAudit;
import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumActionPersistence;

/**
 * Entidad que sera utilizada para registrar cada uno de los logs que generen los eventos
 * de persistencia en el sistema.
 * 
 * @author gquinones
 */
@Entity
@Table(name="RM_LOG_AUDIT")
public class LogAudit extends EntityBase implements Serializable, IAudit{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "LOG_AUDIT_ID")
	@SequenceGenerator(name="LOG_AUDIT_ID", sequenceName="SEQ_LOG_AUDIT", initialValue=1, allocationSize=1)
	private Long id;
	
	/**
	 * 
	 */
	@Column(name="USER_EXECUTOR", nullable=false, length=50)
	private String userExecutor;
	
	/**
	 * 
	 */
	@Column(name="SOURCE_HOST", nullable=false, length=50)
	private String sourceHost;
	
	/**
	 * 
	 */
	@Enumerated(EnumType.STRING)
	@Column(name="TYPE_ACTION", nullable=false, length=15)
	private EnumActionPersistence typeAction;
	
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="DATE_EVENT", nullable=false)
	private Date dateEvent;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER,cascade=CascadeType.REFRESH)
	@JoinColumn(name = "ENTITY")
	private ClassConfigAudit entity;
	
	/**
	 * 
	 */
	@Column(name="FIELD_NAME", length=4000)
	private String fieldName;
	
	/**
	 * 
	 */
	@Column(name="BEFORE_DATA", length=4000)
	private String beforeData;
	
	/**
	 * 
	 */
	@Column(name="NEW_DATA", length=4000)
	private String newData;

	/**
	 * 
	 */
	@Column(name="PK_1", length=100, nullable=false)
	private String pk1;
    
	/**
	 * 
	 */
	@Column(name="VALUE_PK_1", length=4000)
	private String valuePk1;
   
	/**
	 * 
	 */
	@Column(name="PK_2", length=100)
	private String pk2;
    
	/**
	 * 
	 */
	@Column(name="VALUE_PK_2", length=4000)
	private String valuePk2;
	
	/**
	 * 
	 */
	@Column(name="PK_3", length=100)
	private String pk3;
    
	/**
	 * 
	 */
	@Column(name="VALUE_PK_3", length=4000)
	private String valuePk3;
	
	/**
	 * 
	 */
	@Column(name="PK_4", length=100)
	private String pk4;
    
	/**
	 * 
	 */
	@Column(name="VALUE_PK_4", length=4000)
	private String valuePk4;
	
	/**
	 * 
	 */
	@Column(name="PK_5", length=100)
	private String pk5;
    
	/**
	 * 
	 */
	@Column(name="VALUE_PK_5", length=4000)
	private String valuePk5;

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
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
	public String getUserExecutor() {
		return userExecutor;
	}

	/**
	 * @param userExecutor
	 */
	public void setUserExecutor(String userExecutor) {
		this.userExecutor = userExecutor;
	}

	/**
	 * @return
	 */
	public String getSourceHost() {
		return sourceHost;
	}

	/**
	 * @param sourceHost
	 */
	public void setSourceHost(String sourceHost) {
		this.sourceHost = sourceHost;
	}

	/**
	 * @return
	 */
	public EnumActionPersistence getTypeAction() {
		return typeAction;
	}

	/**
	 * @param typeAction
	 */
	public void setTypeAction(EnumActionPersistence typeAction) {
		this.typeAction = typeAction;
	}

	/**
	 * @return
	 */
	public Date getDateEvent() {
		return dateEvent;
	}

	/**
	 * @param dateEvent
	 */
	public void setDateEvent(Date dateEvent) {
		this.dateEvent = dateEvent;
	}

	/**
	 * @return
	 */
	public ClassConfigAudit getEntity() {
		return entity;
	}

	/**
	 * @param entity
	 */
	public void setEntity(ClassConfigAudit entity) {
		this.entity = entity;
	}

	/**
	 * @return
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * @param fieldName
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	/**
	 * @return
	 */
	public String getBeforeData() {
		return beforeData;
	}

	/**
	 * @param beforeData
	 */
	public void setBeforeData(String beforeData) {
		this.beforeData = beforeData;
	}

	/**
	 * @return
	 */
	public String getNewData() {
		return newData;
	}

	/**
	 * @param newData
	 */
	public void setNewData(String newData) {
		this.newData = newData;
	}

	/**
	 * @return
	 */
	public String getPk1() {
		return pk1;
	}

	/**
	 * @param pk1
	 */
	public void setPk1(String pk1) {
		this.pk1 = pk1;
	}

	/**
	 * @return
	 */
	public String getValuePk1() {
		return valuePk1;
	}

	/**
	 * @param valuePk1
	 */
	public void setValuePk1(String valuePk1) {
		this.valuePk1 = valuePk1;
	}

	/**
	 * @return
	 */
	public String getPk2() {
		return pk2;
	}

	/**
	 * @param pk2
	 */
	public void setPk2(String pk2) {
		this.pk2 = pk2;
	}

	/**
	 * @return
	 */
	public String getValuePk2() {
		return valuePk2;
	}

	/**
	 * @param valuePk2
	 */
	public void setValuePk2(String valuePk2) {
		this.valuePk2 = valuePk2;
	}

	/**
	 * @return
	 */
	public String getPk3() {
		return pk3;
	}

	/**
	 * @param pk3
	 */
	public void setPk3(String pk3) {
		this.pk3 = pk3;
	}

	/**
	 * @return
	 */
	public String getValuePk3() {
		return valuePk3;
	}

	/**
	 * @param valuePk3
	 */
	public void setValuePk3(String valuePk3) {
		this.valuePk3 = valuePk3;
	}

	/**
	 * @return
	 */
	public String getPk4() {
		return pk4;
	}

	/**
	 * @param pk4
	 */
	public void setPk4(String pk4) {
		this.pk4 = pk4;
	}

	/**
	 * @return
	 */
	public String getValuePk4() {
		return valuePk4;
	}

	/**
	 * @param valuePk4
	 */
	public void setValuePk4(String valuePk4) {
		this.valuePk4 = valuePk4;
	}

	/**
	 * @return
	 */
	public String getPk5() {
		return pk5;
	}

	/**
	 * @param pk5
	 */
	public void setPk5(String pk5) {
		this.pk5 = pk5;
	}

	/**
	 * @return
	 */
	public String getValuePk5() {
		return valuePk5;
	}

	/**
	 * @param valuePk5
	 */
	public void setValuePk5(String valuePk5) {
		this.valuePk5 = valuePk5;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "LogAudit [id=" + id + "]";
	}
	
}