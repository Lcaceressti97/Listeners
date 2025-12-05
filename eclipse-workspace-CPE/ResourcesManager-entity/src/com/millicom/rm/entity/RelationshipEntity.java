package com.millicom.rm.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;

/**
 * @author gquinones
 *
 */
@Entity
@Table(name="RM_RELATIONSHIP_ENTITY")
public class RelationshipEntity extends EntityBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RELATIONSHIP_ENTITY_ID")
	@SequenceGenerator(name="RELATIONSHIP_ENTITY_ID", sequenceName="SEQ_RELATIONSHIP_ENTITY", initialValue=1, allocationSize=1)
	private Long id;
	
	/**
	 * 
	 */
	@Column(name = "IMPL_CLASS", length = 500)
	private String implClass;
	
	/**
	 * 
	 */
	@Column(name = "RELATIONSHIP", length = 500)
	private String relationship;
	
	/**
	 * 
	 */
	@Column(name = "FIELD", length = 500)
	private String field;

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
	public String getImplClass() {
		return implClass;
	}
	
	/**
	 * @param implClass
	 */
	public void setImplClass(String implClass) {
		this.implClass = implClass;
	}
	
	/**
	 * @return
	 */
	public String getRelationship() {
		return relationship;
	}
	
	/**
	 * @param relationship
	 */
	public void setRelationship(String relationship) {
		this.relationship = relationship;
	}
	
	/**
	 * @return
	 */
	public String getField() {
		return field;
	}
	
	/**
	 * @param field
	 */
	public void setField(String field) {
		this.field = field;
	}
}
