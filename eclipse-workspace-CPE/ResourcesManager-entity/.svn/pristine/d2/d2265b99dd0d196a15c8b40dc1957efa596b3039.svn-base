package com.millicom.rm.entity.files;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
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
 * Contiene toda la informacion de la configuración de fila las cuales son necesarias para realizar la configuracion de
 * archivo
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_ROW_CONFIGURATION", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class RowConfiguration extends EntityBase implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ROW_CONFIGURATION_ID")
	@SequenceGenerator(name = "ROW_CONFIGURATION_ID", sequenceName = "SEQ_ROW_CONFIGURATION", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH, optional = false)
	@JoinColumn(name = "FILE_CONFIGURATION_ID")
	private FileConfiguration fileConfiguration;

	/**
	 * 
	 */
	@Column(name = "NAME", length = 100, nullable = false)
	private String name;

	/**
	 * 
	 */
	@Column(name = "THOUSAND_SEPARATOR", nullable = true)
	private Character thousandSeparator;

	/**
	 * 
	 */
	@Column(name = "DECIMAL_SEPARATOR", nullable = true)
	private Character decimalSeparator;

	/**
	 * 
	 */
	@Column(name = "CHARACTER_SEPARATOR", nullable = true)
	private Character characterSeparator;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "MAPPED_FILE_CLASS_ID")
	private MappedFileClass mappedFileClass;

	/**
	 * 
	 */
	@Column(name = "START_ROW_NUMBER", nullable = true)
	private Integer startRowNumber;

	/**
	 * 
	 */
	@Column(name = "FINAL_ROW_NUMBER", nullable = true)
	private Integer finalRowNumber;

	/**
	 * 
	 */
	@Column(name = "SHEET_NUMBER", nullable = true)
	private Integer sheetNumber;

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
	public FileConfiguration getFileConfiguration() {
		return fileConfiguration;
	}

	/**
	 * @param fileConfiguration
	 */
	public void setFileConfiguration(FileConfiguration fileConfiguration) {
		this.fileConfiguration = fileConfiguration;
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
	public Character getThousandSeparator() {
		return thousandSeparator;
	}

	/**
	 * @param thousandSeparator
	 */
	public void setThousandSeparator(Character thousandSeparator) {
		this.thousandSeparator = thousandSeparator;
	}

	/**
	 * @return
	 */
	public Character getDecimalSeparator() {
		return decimalSeparator;
	}

	/**
	 * @param decimalSeparator
	 */
	public void setDecimalSeparator(Character decimalSeparator) {
		this.decimalSeparator = decimalSeparator;
	}

	/**
	 * @return
	 */
	public Character getCharacterSeparator() {
		return characterSeparator;
	}

	/**
	 * @param characterSeparator
	 */
	public void setCharacterSeparator(Character characterSeparator) {
		this.characterSeparator = characterSeparator;
	}

	/**
	 * @return
	 */
	public MappedFileClass getMappedFileClass() {
		return mappedFileClass;
	}

	/**
	 * @param mappedFileClass
	 */
	public void setMappedFileClass(MappedFileClass mappedFileClass) {
		this.mappedFileClass = mappedFileClass;
	}

	/**
	 * @return
	 */
	public Integer getStartRowNumber() {
		return startRowNumber;
	}

	/**
	 * @param startRowNumber
	 */
	public void setStartRowNumber(Integer startRowNumber) {
		this.startRowNumber = startRowNumber;
	}

	/**
	 * @return
	 */
	public Integer getFinalRowNumber() {
		return finalRowNumber;
	}

	/**
	 * @param finalRowNumber
	 */
	public void setFinalRowNumber(Integer finalRowNumber) {
		this.finalRowNumber = finalRowNumber;
	}

	/**
	 * @return
	 */
	public Integer getSheetNumber() {
		return sheetNumber;
	}

	/**
	 * @param sheetNumber
	 */
	public void setSheetNumber(Integer sheetNumber) {
		this.sheetNumber = sheetNumber;
	}
}