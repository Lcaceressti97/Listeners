package hn.com.tigo.cpe.siebel.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ListOfAsset.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:20:50 AM 2019
 */
public class ListOfAsset implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine assetMgmtAssetHeader. */
	private AssetMgmtAssetHeader assetMgmtAssetHeader;

	/**
	 * Instantiates a new list of asset.
	 */
	public ListOfAsset() {
	}

	/**
	 * Gets the asset mgmt asset header.
	 *
	 * @return the asset mgmt asset header
	 */
	public AssetMgmtAssetHeader getAssetMgmtAssetHeader() {
		return assetMgmtAssetHeader;
	}

	/**
	 * Sets the asset mgmt asset header.
	 *
	 * @param assetMgmtAssetHeader the new asset mgmt asset header
	 */
	public void setAssetMgmtAssetHeader(AssetMgmtAssetHeader assetMgmtAssetHeader) {
		this.assetMgmtAssetHeader = assetMgmtAssetHeader;
	}

}
