package hn.com.tigo.cpe.siebel.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ListOfAssetManagementUpdate.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:20:37 AM 2019
 */
public class ListOfAssetManagementUpdate implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	private String id;
	
	/** Attribute that determine accountLocation. */
	private String accountLocation;
	
	/** Attribute that determine listOfAssetMgmtUpdate. */
	private ListOfAssetMgmtUpdate listOfAssetMgmtUpdate;

	/**
	 * Instantiates a new list of asset management update.
	 */
	public ListOfAssetManagementUpdate() {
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
	 * Gets the account location.
	 *
	 * @return the account location
	 */
	public String getAccountLocation() {
		return accountLocation;
	}

	/**
	 * Sets the account location.
	 *
	 * @param accountLocation the new account location
	 */
	public void setAccountLocation(String accountLocation) {
		this.accountLocation = accountLocation;
	}

	/**
	 * Gets the list of asset mgmt update.
	 *
	 * @return the list of asset mgmt update
	 */
	public ListOfAssetMgmtUpdate getListOfAssetMgmtUpdate() {
		return listOfAssetMgmtUpdate;
	}

	/**
	 * Sets the list of asset mgmt update.
	 *
	 * @param listOfAssetMgmtUpdate the new list of asset mgmt update
	 */
	public void setListOfAssetMgmtUpdate(ListOfAssetMgmtUpdate listOfAssetMgmtUpdate) {
		this.listOfAssetMgmtUpdate = listOfAssetMgmtUpdate;
	}

}
