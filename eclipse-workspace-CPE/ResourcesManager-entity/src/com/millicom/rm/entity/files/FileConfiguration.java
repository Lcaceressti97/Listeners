package com.millicom.rm.entity.files;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumFileConfigType;
import com.millicom.rm.api.enums.EnumFileFormat;

/**
 * Contiene toda la informacion de la configuración de archivos los cuales son necesarios para la carga/generación de
 * archivos
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_FILE_CONFIGURATION", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class FileConfiguration extends EntityBase implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "FILE_CONFIGURATION_ID")
	@SequenceGenerator(name = "FILE_CONFIGURATION_ID", sequenceName = "SEQ_FILE_CONFIGURATION", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@Column(name = "NAME", length = 100, nullable = false)
	private String name;

	/**
	 * 
	 */
	@Column(name = "DESCRIPTION", length = 200, nullable = true)
	private String description;

	/**
	 * 
	 */
	@Column(name = "FILE_FORMAT", length = 50, nullable = false)
	@Enumerated(EnumType.STRING)
	private EnumFileFormat fileFormat;

	/**
	 * 
	 */
	@Column(name = "FILE_CONFIG_TYPE", length = 20, nullable = false)
	@Enumerated(EnumType.STRING)
	private EnumFileConfigType fileConfigType;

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
	public String getDescription() {
		return description;
	}

	/**
	 * @param description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return
	 */
	public EnumFileFormat getFileFormat() {
		return fileFormat;
	}

	/**
	 * @param fileFormat
	 */
	public void setFileFormat(EnumFileFormat fileFormat) {
		this.fileFormat = fileFormat;
	}

	/**
	 * @return
	 */
	public EnumFileConfigType getFileConfigType() {
		return fileConfigType;
	}

	/**
	 * @param fileConfigType
	 */
	public void setFileConfigType(EnumFileConfigType fileConfigType) {
		this.fileConfigType = fileConfigType;
	}
}