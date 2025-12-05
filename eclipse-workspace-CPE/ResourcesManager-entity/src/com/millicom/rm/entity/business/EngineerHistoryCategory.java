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
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumStatus;

/**
 * The persistent class for the RM_ENGINEER_HISTORY_CATEGORY database table.
 *
 * @author jdsoto@stefanini.com
 * 
 */
@Entity
@Table(name = "RM_ENGINEER_HISTORY_CATEGORY")
public class EngineerHistoryCategory extends EntityBase implements Serializable {

	@Transient
	private static final long serialVersionUID = 1L;
	
	@Id
	@SequenceGenerator(name = "RM_ENGINEER_H_C_SEQ_GEN", sequenceName = "RM_ENGINEER_H_C_SEQ", allocationSize = 1)
	@GeneratedValue(generator = "RM_ENGINEER_H_C_SEQ_GEN", strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@Column(name="NAME")
	private String name;
	
	public EngineerHistoryCategory() {
		super.status = EnumStatus.ACTIVE;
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
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}


	@Override
	public Long getId() {
		
		return id;
	}




	
}
