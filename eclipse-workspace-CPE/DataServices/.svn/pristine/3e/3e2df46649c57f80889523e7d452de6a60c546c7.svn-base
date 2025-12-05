/**
 * ProductBpmVersion.java
 * JOSM-jpa
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * The persistent class for the PRODUCT_BPM_VERSION database table.
 * 
 * @author Jhon Cortes <mailto:jcortesg@stefaninicolombia.com />
 * @version
 * @since 22-dic-2014 10:36:06 2014
 */
public class ProductBpmVersion extends EntityBase<ProductBpmVersion> implements Serializable {
	
	/** Attribute that determine a Constant of DEACTIVATE_PRODUCT. */
	public static final String DEACTIVATE_PRODUCT = "UPDATE PRODUCT_BPM_VERSION SET BPM_STATUS = ? WHERE PRODUCT_FAMILY_ID IN (SELECT P.PRODUCT_FAMILY_ID FROM PRODUCT P WHERE P.PRODUCT_ID = ?) AND ORDER_TYPE = ?";

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine productBpmVersionId. */
	private Long productBpmVersionId;

	/** Attribute that determine bpmActivo. */
	private String bpmStatus;

	/** The order type. */
	private String orderType;
	
	/** The product family id. */
	private long productFamilyId;
	
	/** The product family name. */
	private String productFamilyName;
	
	/** The bpm version id. */
	private long bpmVersionId;
	
	/** The bpm version name. */
	private String bpmName;
	
	/** The bpm version */
	private String bpmVersionNumber;

	

	/**
	 * Instantiates a new product bpm version.
	 */
	public ProductBpmVersion() {
	}

	/**
	 * Instantiates a new product bpm version.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public ProductBpmVersion(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}
	
	
	/**
	 * Gets the product family id.
	 * @return the productFamilyId
	 */
	public long getProductFamilyId() {
		return productFamilyId;
	}

	/**
	 * Sets the product family id.
	 * @param productFamilyId the productFamilyId to set
	 */
	public void setProductFamilyId(final long productFamilyId) {
		this.productFamilyId = productFamilyId;
	}

	/**
	 * Gets the bpm version id.
	 * @return the bpmVersionId
	 */
	public long getBpmVersionId() {
		return bpmVersionId;
	}

	/**
	 * Sets the bpm version id.
	 * @param bpmVersionId the bpmVersionId to set
	 */
	public void setBpmVersionId(final long bpmVersionId) {
		this.bpmVersionId = bpmVersionId;
	}

	/**
	 * Gets the product family name.
	 * @return the productFamilyName
	 */
	public String getProductFamilyName() {
		return productFamilyName;
	}

	/**
	 * Sets the product family name.
	 * @param productFamilyName the productFamilyName to set
	 */
	public void setProductFamilyName(final String  productFamilyName) {
		this.productFamilyName = productFamilyName;
	}

	/**
	 * Gets the bpm name.
	 * @return the bpmName
	 */
	public String getBpmName() {
		return bpmName;
	}

	/**
	 * Sets the bpm name.
	 * @param bpmName the bpmName to set
	 */
	public void setBpmName(final String bpmName) {
		this.bpmName = bpmName;
	}


	/**
	 * Gets the product bpm version id.
	 * 
	 * @return the product bpm version id
	 */
	public Long getProductBpmVersionId() {
		return this.productBpmVersionId;
	}

	/**
	 * Sets the product bpm version id.
	 * 
	 * @param productBpmVersionId
	 *            the new product bpm version id
	 */
	public void setProductBpmVersionId(final Long productBpmVersionId) {
		this.productBpmVersionId = productBpmVersionId;
	}

	/**
	 * Gets the bpm activo.
	 * 
	 * @return the bpm activo
	 */
	public String getBpmActivo() {
		return this.bpmStatus;
	}

	/**
	 * Sets the bpm activo.
	 * 
	 * @param bpmActivo
	 *            the new bpm activo
	 */
	public void setBpmActivo(final String bpmActivo) {
		this.bpmStatus = bpmActivo;
	}

	/**
	 * Gets the order type.
	 *
	 * @return the orderType
	 */
	public String getOrderType() {
		return orderType;
	}

	/**
	 * Sets the order type.
	 *
	 * @param orderType            the orderType to set
	 */
	public void setOrderType(final String orderType) {
		this.orderType = orderType;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<ProductBpmVersion> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<ProductBpmVersion> result = new ArrayList<ProductBpmVersion>();

		try {
			while (resultSet.next()) {
				final ProductBpmVersion productBpmVersion = new ProductBpmVersion();
				productBpmVersion.setProductBpmVersionId(resultSet.getLong("PRODUCT_BPM_VERSION_ID"));
				productBpmVersion.setProductFamilyId(resultSet.getLong("PRODUCT_FAMILY_ID"));
				productBpmVersion.setBpmVersionId(resultSet.getLong("BPM_VERSION_ID"));
				productBpmVersion.setProductFamilyName(resultSet.getString("PRODUCT_FAMILY_NAME"));
				productBpmVersion.setBpmName(resultSet.getString("BPM_NAME"));
				productBpmVersion.setBpmActivo(resultSet.getString("BPM_STATUS"));
				productBpmVersion.setOrderType(resultSet.getString("ORDER_TYPE"));
				productBpmVersion.setBpmVersionNumber(resultSet.getString("BPM_VERSION_NUMBER"));
				
				result.add(productBpmVersion);
				
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	/**
	 * Gets the current version of the bpm from the database.
	 * @return the bpmVersionNumber
	 */
	public String getBpmVersionNumber() {
		return bpmVersionNumber;
	}

	/**
	 * Sets a new Version of a bpm in the entity from the database.
	 * @param bpmVersionNumber the bpmVersionNumber to set
	 */
	public void setBpmVersionNumber(final String bpmVersionNumber) {
		this.bpmVersionNumber = bpmVersionNumber;
	}
	


}