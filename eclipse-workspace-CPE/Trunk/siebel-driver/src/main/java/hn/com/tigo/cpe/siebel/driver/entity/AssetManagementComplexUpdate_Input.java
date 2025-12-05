package hn.com.tigo.cpe.siebel.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object AssetManagementComplexUpdate_Input.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:22:21 AM 2019
 */
public class AssetManagementComplexUpdate_Input implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine listOfAssetManagementUpdate. */
	private ListOfAssetManagementUpdate listOfAssetManagementUpdate;
	
	/** Attribute that determine lOVLanguageMode. */
	private String lOVLanguageMode;

	/**
	 * Instantiates a new asset management complex update input.
	 */
	public AssetManagementComplexUpdate_Input() {
	}

	/**
	 * Gets the list of asset management update.
	 *
	 * @return the list of asset management update
	 */
	public ListOfAssetManagementUpdate getListOfAssetManagementUpdate() {
		return listOfAssetManagementUpdate;
	}

	/**
	 * Sets the list of asset management update.
	 *
	 * @param listOfAssetManagementUpdate the new list of asset management update
	 */
	public void setListOfAssetManagementUpdate(ListOfAssetManagementUpdate listOfAssetManagementUpdate) {
		this.listOfAssetManagementUpdate = listOfAssetManagementUpdate;
	}

	/**
	 * Gets the l OV language mode.
	 *
	 * @return the l OV language mode
	 */
	public String getlOVLanguageMode() {
		return lOVLanguageMode;
	}

	/**
	 * Sets the l OV language mode.
	 *
	 * @param lOVLanguageMode the new l OV language mode
	 */
	public void setlOVLanguageMode(String lOVLanguageMode) {
		this.lOVLanguageMode = lOVLanguageMode;
	}

}
