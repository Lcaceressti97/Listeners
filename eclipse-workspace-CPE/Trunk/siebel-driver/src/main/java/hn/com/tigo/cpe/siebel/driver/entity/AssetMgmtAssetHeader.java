package hn.com.tigo.cpe.siebel.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object AssetMgmtAssetHeader.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:21:58 AM 2019
 */
public class AssetMgmtAssetHeader implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine accountLocation. */
	private String accountLocation;
	
	/** Attribute that determine accountName. */
	private String accountName;
	
	/** Attribute that determine assetNumber. */
	private String assetNumber;
	
	/** Attribute that determine billingAccount. */
	private String billingAccount;
	
	/** Attribute that determine integrationId. */
	private String integrationId;
	
	/** Attribute that determine organization. */
	private String organization;
	
	/** Attribute that determine productName. */
	private String productName;
	
	/** Attribute that determine listOfAssetMgmtAsset. */
	private ListOfAssetMgmtAsset listOfAssetMgmtAsset;

	/**
	 * Instantiates a new asset mgmt asset header.
	 */
	public AssetMgmtAssetHeader() {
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
	 * Gets the account name.
	 *
	 * @return the account name
	 */
	public String getAccountName() {
		return accountName;
	}

	/**
	 * Sets the account name.
	 *
	 * @param accountName the new account name
	 */
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	/**
	 * Gets the asset number.
	 *
	 * @return the asset number
	 */
	public String getAssetNumber() {
		return assetNumber;
	}

	/**
	 * Sets the asset number.
	 *
	 * @param assetNumber the new asset number
	 */
	public void setAssetNumber(String assetNumber) {
		this.assetNumber = assetNumber;
	}

	/**
	 * Gets the billing account.
	 *
	 * @return the billing account
	 */
	public String getBillingAccount() {
		return billingAccount;
	}

	/**
	 * Sets the billing account.
	 *
	 * @param billingAccount the new billing account
	 */
	public void setBillingAccount(String billingAccount) {
		this.billingAccount = billingAccount;
	}

	/**
	 * Gets the integration id.
	 *
	 * @return the integration id
	 */
	public String getIntegrationId() {
		return integrationId;
	}

	/**
	 * Sets the integration id.
	 *
	 * @param integrationId the new integration id
	 */
	public void setIntegrationId(String integrationId) {
		this.integrationId = integrationId;
	}

	/**
	 * Gets the organization.
	 *
	 * @return the organization
	 */
	public String getOrganization() {
		return organization;
	}

	/**
	 * Sets the organization.
	 *
	 * @param organization the new organization
	 */
	public void setOrganization(String organization) {
		this.organization = organization;
	}

	/**
	 * Gets the product name.
	 *
	 * @return the product name
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * Sets the product name.
	 *
	 * @param productName the new product name
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * Gets the list of asset mgmt asset.
	 *
	 * @return the list of asset mgmt asset
	 */
	public ListOfAssetMgmtAsset getListOfAssetMgmtAsset() {
		return listOfAssetMgmtAsset;
	}

	/**
	 * Sets the list of asset mgmt asset.
	 *
	 * @param listOfAssetMgmtAsset the new list of asset mgmt asset
	 */
	public void setListOfAssetMgmtAsset(ListOfAssetMgmtAsset listOfAssetMgmtAsset) {
		this.listOfAssetMgmtAsset = listOfAssetMgmtAsset;
	}

}
