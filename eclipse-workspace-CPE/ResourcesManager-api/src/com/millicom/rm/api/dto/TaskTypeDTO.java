package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.List;

/**
 * 
 * @author stefanini
 *
 */
public class TaskTypeDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The skills
	 */
	private List<SkillDTO> skills;

	/**
	 * @return the skills
	 */
	public List<SkillDTO> getSkills() {
		return skills;
	}

	/**
	 * @param skills the skills to set
	 */
	public void setSkills(List<SkillDTO> skills) {
		this.skills = skills;
	}
	
	

}
