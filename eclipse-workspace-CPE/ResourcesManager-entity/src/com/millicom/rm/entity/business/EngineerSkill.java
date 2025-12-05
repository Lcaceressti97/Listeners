package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

/**
 * The persistent class for the RM_ENGINEER_SKILL database table.
 * 
 * @author stefanini
 * 
 */
@Entity
@Table(name = "RM_ENGINEER_SKILL", uniqueConstraints = @UniqueConstraint(columnNames = {
		"ENGINEER_ID", "SKILL_ID" }))
public class EngineerSkill extends EntityBase implements Serializable {

	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "ENGINEER_SKILL_ID", sequenceName = "SEQ_ENGINEER_SKILL", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ENGINEER_SKILL_ID")
	private Long id;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ENGINEER_ID",nullable=false)
	private Engineer engineer;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "SKILL_ID",nullable=false)
	private Skill skill;

	/**
	 * 
	 */
	public EngineerSkill() {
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
	 * @return the engineer
	 */
	public Engineer getEngineer() {
		return engineer;
	}

	/**
	 * @param engineer
	 *            the engineer to set
	 */
	public void setEngineer(Engineer engineer) {
		this.engineer = engineer;
	}

	/**
	 * @return the skill
	 */
	public Skill getSkill() {
		return skill;
	}

	/**
	 * @param skill
	 *            the skill to set
	 */
	public void setSkill(Skill skill) {
		this.skill = skill;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "EngineerSkill [id=" + id + ", engineer=" + engineer
				+ ", skill=" + skill + "]";
	}

}