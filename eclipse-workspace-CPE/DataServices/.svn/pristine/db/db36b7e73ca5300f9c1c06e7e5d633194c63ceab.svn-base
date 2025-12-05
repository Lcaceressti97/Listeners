/**
 * ProductFamily.java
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
 * The persistent class for the PRODUCT_FAMILY database table.
 * 
 * @author Alexis Berrio
 * @version 1.0
 * @since 9/01/2015 05:36:24 PM 2015
 */
public class ProductFamily extends EntityBase<ProductFamily> implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine productFamilyId. */
	private Long productFamilyId;

	/** Attribute that determine description. */
	private String description;

	/** Attribute that determine name. */
	private String name;

	/** Attribute that determine products. */
	private List<Product> products;

	/** Attribute that determine productBpmVersions. */
	private List<ProductBpmVersion> productBpmVersions;

	/**
	 * Instantiates a new product family.
	 */
	public ProductFamily() {
	}

	
	/**
	 * Instantiates a new product family.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public ProductFamily(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the product family id.
	 * 
	 * @return the product family id
	 */
	public Long getProductFamilyId() {
		return this.productFamilyId;
	}

	/**
	 * Sets the product family id.
	 * 
	 * @param productFamilyId
	 *            the new product family id
	 */
	public void setProductFamilyId(final Long productFamilyId) {
		this.productFamilyId = productFamilyId;
	}

	/**
	 * Gets the description.
	 * 
	 * @return the description
	 */
	public String getDescription() {
		return this.description;
	}

	/**
	 * Sets the description.
	 * 
	 * @param description
	 *            the new description
	 */
	public void setDescription(final String description) {
		this.description = description;
	}

	/**
	 * Gets the name.
	 * 
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Sets the name.
	 * 
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the products.
	 * 
	 * @return the products
	 */
	public List<Product> getProducts() {
		return this.products;
	}

	/**
	 * Sets the products.
	 * 
	 * @param products
	 *            the new products
	 */
	public void setProducts(final List<Product> products) {
		this.products = products;
	}

	/**
	 * Gets the product bpm versions.
	 * 
	 * @return the product bpm versions
	 */
	public List<ProductBpmVersion> getProductBpmVersions() {
		return this.productBpmVersions;
	}

	/**
	 * Sets the product bpm versions.
	 * 
	 * @param productBpmVersions
	 *            the new product bpm versions
	 */
	public void setProductBpmVersions(final List<ProductBpmVersion> productBpmVersions) {
		this.productBpmVersions = productBpmVersions;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((productFamilyId == null) ? 0 : productFamilyId.hashCode());
		return result;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		final ProductFamily other = (ProductFamily) obj;
		if (productFamilyId == null) {
			if (other.productFamilyId != null) {
				return false;
			}
		} else if (!productFamilyId.equals(other.productFamilyId)) {
			return false;
		}
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ProductFamily [productFamilyId=" + productFamilyId + ", description=" + description + ", name=" + name
				+ ", products=" + products + ", productBpmVersions=" + productBpmVersions + "]";
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<ProductFamily> fillList(final ResultSet resultSet) throws PersistenceException {
		
		final List<ProductFamily> result = new ArrayList<ProductFamily>();
		try {
			while (resultSet.next()) {
				final ProductFamily productFamily = new ProductFamily();
				productFamily.setProductFamilyId(resultSet.getLong("PRODUCT_FAMILY_ID"));
				productFamily.setName(resultSet.getString("NAME"));
				productFamily.setDescription(resultSet.getString("DESCRIPTION"));
				result.add(productFamily);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return result;
	}
	

}