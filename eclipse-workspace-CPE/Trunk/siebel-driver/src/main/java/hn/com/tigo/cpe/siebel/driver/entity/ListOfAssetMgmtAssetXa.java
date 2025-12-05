package hn.com.tigo.cpe.siebel.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ListOfAssetMgmtAssetXa.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:19:41 AM 2019
 */
public class ListOfAssetMgmtAssetXa implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	private String id;
	
	/** Attribute that determine dataType. */
	private String dataType;
	
	/** Attribute that determine description. */
	private String description;
	
	/** Attribute that determine displayName. */
	private String displayName;
	
	/** Attribute that determine hidden. */
	private String hidden;
	
	/** Attribute that determine name2. */
	private String name2;
	
	/** Attribute that determine readOnly. */
	private String readOnly;
	
	/** Attribute that determine required. */
	private String required;
	
	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new list of asset mgmt asset xa.
	 */
	public ListOfAssetMgmtAssetXa() {
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * Gets the data type.
	 *
	 * @return the data type
	 */
	public String getDataType() {
		return dataType;
	}

	/**
	 * Sets the data type.
	 *
	 * @param dataType the new data type
	 */
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	/**
	 * Gets the description.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets the description.
	 *
	 * @param description the new description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * Gets the display name.
	 *
	 * @return the display name
	 */
	public String getDisplayName() {
		return displayName;
	}

	/**
	 * Sets the display name.
	 *
	 * @param displayName the new display name
	 */
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	/**
	 * Gets the hidden.
	 *
	 * @return the hidden
	 */
	public String getHidden() {
		return hidden;
	}

	/**
	 * Sets the hidden.
	 *
	 * @param hidden the new hidden
	 */
	public void setHidden(String hidden) {
		this.hidden = hidden;
	}

	/**
	 * Gets the name 2.
	 *
	 * @return the name 2
	 */
	public String getName2() {
		return name2;
	}

	/**
	 * Sets the name 2.
	 *
	 * @param name2 the new name 2
	 */
	public void setName2(String name2) {
		this.name2 = name2;
	}

	/**
	 * Gets the read only.
	 *
	 * @return the read only
	 */
	public String getReadOnly() {
		return readOnly;
	}

	/**
	 * Sets the read only.
	 *
	 * @param readOnly the new read only
	 */
	public void setReadOnly(String readOnly) {
		this.readOnly = readOnly;
	}

	/**
	 * Gets the required.
	 *
	 * @return the required
	 */
	public String getRequired() {
		return required;
	}

	/**
	 * Sets the required.
	 *
	 * @param required the new required
	 */
	public void setRequired(String required) {
		this.required = required;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * Sets the value.
	 *
	 * @param value the new value
	 */
	public void setValue(String value) {
		this.value = value;
	}

}
