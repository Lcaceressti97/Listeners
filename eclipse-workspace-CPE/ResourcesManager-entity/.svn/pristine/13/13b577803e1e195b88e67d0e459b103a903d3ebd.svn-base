package com.millicom.rm.entity.async;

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
 * @author gquinones
 *
 */
@Entity
@Table(name = "RM_JOB_CLASS", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class JobClass extends EntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "JOB_CLASS_ID")
	@SequenceGenerator(name = "JOB_CLASS_ID", sequenceName = "SEQ_JOB_CLASS", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@Column(name = "NAME", length = 100)
	private String name;

	/**
	 * 
	 */
	@Column(name = "CLASS", length = 500)
	private String cls;

	/**
	 * 
	 */
	public JobClass() {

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
	public String getCls() {
		return cls;
	}

	/**
	 * @param cls
	 */
	public void setCls(String cls) {
		this.cls = cls;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "JobClass [id=" + id + ", name=" + name + "]";
	}

}