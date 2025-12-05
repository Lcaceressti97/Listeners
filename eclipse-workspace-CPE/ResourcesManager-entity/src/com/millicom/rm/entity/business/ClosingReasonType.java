/**
 * 
 */
package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

/**
 * The persistent class for the RM_CANCELLATION_REASON_TYPE database table.
 * @author stefanini
 */
@Entity
@Table(name="RM_CLOSING_REASON_TYPE",uniqueConstraints = @UniqueConstraint(columnNames = {
		"NAME" }))
public class ClosingReasonType extends EntityBase implements Serializable{

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name="CLOSING_REASON_TYPE_ID", sequenceName="SEQ_CLOSING_REASON_TYPE",initialValue=1, allocationSize=1 )
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="CLOSING_REASON_TYPE_ID")
	private Long id;
	
	/**
	 * Name
	 */
	@Column(name = "NAME", length = 64, nullable = false)
	private String name;
	
	/**
	 * Message
	 */
	@Column(name = "MESSAGE", length = 64)
	private String message;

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
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ClosingReasonType [id=" + id + ", name=" + name + "]";
	}
	
}
