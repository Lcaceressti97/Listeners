package com.millicom.rm.entity.audit;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;


/**
 * ManualLogAudit.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 21-sep-2016 15:49:40 2016
 */
@Entity
@Table(name="RM_MANUAL_LOG_AUDIT")
public class ManualLogAudit extends EntityBase implements Serializable{

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MANUAL_LOG_AUDIT_ID")
	@SequenceGenerator(name="MANUAL_LOG_AUDIT_ID", sequenceName="SEQ_MANUAL_LOG_AUDIT", initialValue=1, allocationSize=1)
	private Long id;
	

	/** Attribute that determine userExecutor. */
	@Column(name="USER_EXECUTOR", length=255)
	private String userExecutor;

	/** Attribute that determine transactionDate. */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="TRANSACTION_DATE")
	private Date transactionDate;
	
	@Column(name = "REGISTER_MARK")
	private String registerMark;

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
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
	 * Gets the user executor.
	 *
	 * @return the user executor
	 */
	public String getUserExecutor() {
		return userExecutor;
	}

	/**
	 * Sets the user executor.
	 *
	 * @param userExecutor the new user executor
	 */
	public void setUserExecutor(String userExecutor) {
		this.userExecutor = userExecutor;
	}

	/**
	 * Gets the transaction date.
	 *
	 * @return the transaction date
	 */
	public Date getTransactionDate() {
		return transactionDate;
	}

	/**
	 * Sets the transaction date.
	 *
	 * @param transactionDate the new transaction date
	 */
	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}

	

	/**
	 * Gets the register mark.
	 *
	 * @return the register mark
	 */
	public String getRegisterMark() {
		return registerMark;
	}

	/**
	 * Sets the register mark.
	 *
	 * @param registerMark the new register mark
	 */
	public void setRegisterMark(String registerMark) {
		this.registerMark = registerMark;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (obj == null || getClass() != obj.getClass())
			return false;
		ManualLogAudit other = (ManualLogAudit) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ManualLogAudit [id=" + id + ", userExecutor=" + userExecutor + ", transactionDate="
				+ transactionDate + ", registerMark=" + registerMark + "]";
	}
}
