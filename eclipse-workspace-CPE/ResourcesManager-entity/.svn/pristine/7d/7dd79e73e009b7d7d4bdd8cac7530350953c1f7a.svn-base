package com.millicom.rm.entity.files;

import java.io.Serializable;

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

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumDataType;

/**
 * Contiene toda la informacion de la configuración de campo para la configuracion de fila previamente diligenciada
 * correspondiente a la configuracion de archivo
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_FIELD_CONFIGURATION")
public class FieldConfiguration extends EntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "FIELD_CONFIGURATION_ID")
	@SequenceGenerator(name = "FIELD_CONFIGURATION_ID", sequenceName = "SEQ_FIELD_CONFIGURATION", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH, optional = false)
	@JoinColumn(name = "ROW_CONFIGURATION_ID")
	private RowConfiguration rowConfiguration;

	/**
	 * 
	 */
	@Column(name = "NAME", length = 50, nullable = false)
	private String name;

	/**
	 * 
	 */
	@Column(name = "DATA_TYPE", length = 50, nullable = false)
	@Enumerated(EnumType.STRING)
	private EnumDataType dataType;

	/**
	 * 
	 */
	@Column(name = "MINIMUM_SIZE", nullable = true)
	private Integer minimumSize;

	/**
	 * 
	 */
	@Column(name = "MAXIMUM_SIZE", nullable = true)
	private Integer maximumSize;

	/**
	 * 
	 */
	@Column(name = "IS_REQUIRED", columnDefinition = "NUMBER(1,0) DEFAULT 0", nullable = false)
	private Boolean isRequired;

	/**
	 * 
	 */
	@Column(name = "IS_REQUIRED_EMPTY", columnDefinition = "NUMBER(1,0) DEFAULT 0", nullable = true)
	private Boolean isRequiredEmpty;

	/**
	 * 
	 */
	@Column(name = "MAXIMUM_INTEGERS", nullable = true)
	private Short maximumIntegers;

	/**
	 * 
	 */
	@Column(name = "MAXIMUM_DECIMALS", nullable = true)
	private Short maximumDecimals;

	/**
	 * 
	 */
	@Column(name = "MAPPED_ATTRIBUTE", length = 50, nullable = false)
	private String mappedAttribute;

	/**
	 * 
	 */
	@Column(name = "PROCESSING_ORDER", nullable = false)
	private Integer processingOrder;

	/**
	 * 
	 */
	@Column(name = "START_POSITION", nullable = true)
	private Integer startPosition;

	/**
	 * 
	 */
	@Column(name = "END_POSITION", nullable = true)
	private Integer endPosition;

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
	public RowConfiguration getRowConfiguration() {
		return rowConfiguration;
	}

	/**
	 * @param rowConfiguration
	 */
	public void setRowConfiguration(RowConfiguration rowConfiguration) {
		this.rowConfiguration = rowConfiguration;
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
	public EnumDataType getDataType() {
		return dataType;
	}

	/**
	 * @param dataType
	 */
	public void setDataType(EnumDataType dataType) {
		this.dataType = dataType;
	}

	/**
	 * @return
	 */
	public Integer getMinimumSize() {
		return minimumSize;
	}

	/**
	 * @param minimumSize
	 */
	public void setMinimumSize(Integer minimumSize) {
		this.minimumSize = minimumSize;
	}

	/**
	 * @return
	 */
	public Integer getMaximumSize() {
		return maximumSize;
	}

	/**
	 * @param maximumSize
	 */
	public void setMaximumSize(Integer maximumSize) {
		this.maximumSize = maximumSize;
	}

	/**
	 * @return
	 */
	public Boolean getIsRequired() {
		return isRequired;
	}

	/**
	 * @param isRequired
	 */
	public void setIsRequired(Boolean isRequired) {
		this.isRequired = isRequired;
	}

	/**
	 * @return
	 */
	public Boolean getIsRequiredEmpty() {
		return isRequiredEmpty;
	}

	/**
	 * @param isRequiredEmpty
	 */
	public void setIsRequiredEmpty(Boolean isRequiredEmpty) {
		this.isRequiredEmpty = isRequiredEmpty;
	}

	/**
	 * @return
	 */
	public Short getMaximumIntegers() {
		return maximumIntegers;
	}

	/**
	 * @param maximumIntegers
	 */
	public void setMaximumIntegers(Short maximumIntegers) {
		this.maximumIntegers = maximumIntegers;
	}

	/**
	 * @return
	 */
	public Short getMaximumDecimals() {
		return maximumDecimals;
	}

	/**
	 * @param maximumDecimals
	 */
	public void setMaximumDecimals(Short maximumDecimals) {
		this.maximumDecimals = maximumDecimals;
	}

	/**
	 * @return
	 */
	public String getMappedAttribute() {
		return mappedAttribute;
	}

	/**
	 * @param mappedAttribute
	 */
	public void setMappedAttribute(String mappedAttribute) {
		this.mappedAttribute = mappedAttribute;
	}

	/**
	 * @return
	 */
	public Integer getProcessingOrder() {
		return processingOrder;
	}

	/**
	 * @param processingOrder
	 */
	public void setProcessingOrder(Integer processingOrder) {
		this.processingOrder = processingOrder;
	}

	/**
	 * @return
	 */
	public Integer getStartPosition() {
		return startPosition;
	}

	/**
	 * @param startPosition
	 */
	public void setStartPosition(Integer startPosition) {
		this.startPosition = startPosition;
	}

	/**
	 * @return
	 */
	public Integer getEndPosition() {
		return endPosition;
	}

	/**
	 * @param endPosition
	 */
	public void setEndPosition(Integer endPosition) {
		this.endPosition = endPosition;
	}
}