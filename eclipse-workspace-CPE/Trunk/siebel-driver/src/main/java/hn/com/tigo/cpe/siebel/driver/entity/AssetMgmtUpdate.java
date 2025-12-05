package hn.com.tigo.cpe.siebel.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object AssetMgmtUpdate.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:21:17 AM 2019
 */
public class AssetMgmtUpdate implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	private String id;
	
	/** Attribute that determine listOfAssetMgmtUpdateXa. */
	private ListOfAssetMgmtUpdateXa listOfAssetMgmtUpdateXa;

	/**
	 * Instantiates a new asset mgmt update.
	 */
	public AssetMgmtUpdate() {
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
	 * Gets the list of asset mgmt update xa.
	 *
	 * @return the list of asset mgmt update xa
	 */
	public ListOfAssetMgmtUpdateXa getListOfAssetMgmtUpdateXa() {
		return listOfAssetMgmtUpdateXa;
	}

	/**
	 * Sets the list of asset mgmt update xa.
	 *
	 * @param listOfAssetMgmtUpdateXa the new list of asset mgmt update xa
	 */
	public void setListOfAssetMgmtUpdateXa(ListOfAssetMgmtUpdateXa listOfAssetMgmtUpdateXa) {
		this.listOfAssetMgmtUpdateXa = listOfAssetMgmtUpdateXa;
	}

}
