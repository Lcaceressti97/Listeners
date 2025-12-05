package hn.com.tigo.decommissioning.dto;

import java.util.Date;

/**
 * This class is responsible for mapping the parameters obtained from the
 * database.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 08/02/2024
 */
public class ConfigParametersDTO extends DTO {

	/** Attribute that determine id. */
	private long id;

	/** Attribute that determine idApplication. */
	private long idApplication;

	/** Attribute that determine parameterType. */
	private String parameterType;

	/** Attribute that determine parametername. */
	private String parameterName;

	/** Attribute that determine parameterdescription. */
	private String parameterDescription;

	/** Attribute that determine parametervalue. */
	private String parameterValue;

	/** Attribute that determine stateCode. */
	private long stateCode;

	/** Attribute that determine created. */
	private Date created;

	/**
	 * Instantiates a new parameters model.
	 */
	public ConfigParametersDTO() {
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getIdApplication() {
		return idApplication;
	}

	public void setIdApplication(long idApplication) {
		this.idApplication = idApplication;
	}

	public String getParameterType() {
		return parameterType;
	}

	public void setParameterType(String parameterType) {
		this.parameterType = parameterType;
	}

	public String getParameterName() {
		return parameterName;
	}

	public void setParameterName(String parameterName) {
		this.parameterName = parameterName;
	}

	public String getParameterDescription() {
		return parameterDescription;
	}

	public void setParameterDescription(String parameterDescription) {
		this.parameterDescription = parameterDescription;
	}

	public String getParameterValue() {
		return parameterValue;
	}

	public void setParameterValue(String parameterValue) {
		this.parameterValue = parameterValue;
	}

	public long getStateCode() {
		return stateCode;
	}

	public void setStateCode(long stateCode) {
		this.stateCode = stateCode;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

}
