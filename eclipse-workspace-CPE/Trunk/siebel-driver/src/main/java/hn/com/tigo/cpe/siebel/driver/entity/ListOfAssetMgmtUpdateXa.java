package hn.com.tigo.cpe.siebel.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ListOfAssetMgmtUpdateXa.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:19:02 AM 2019
 */
public class ListOfAssetMgmtUpdateXa implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	private String id;
	
	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new list of asset mgmt update xa.
	 */
	public ListOfAssetMgmtUpdateXa() {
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
