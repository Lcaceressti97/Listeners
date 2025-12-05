package hn.com.tigo.josm.jdbc.entities;



import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



/**
 * The persistent class for the PRODUCT database table.
 * 
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 18/02/2016 03:22:17 PM 2016
 */
public class Product extends EntityBase<Product> {

	/** The Constant SELECT_STATEMENT. */
	public static final String SELECT_STATEMENT = "SELECT p.PRODUCT_ID,p.NAME,p.DESCRIPTION,p.PRODUCT_FAMILY_ID,'' "
			+ "as PRODUCT_FAMILY_NAME FROM Product p  WHERE p.PRODUCT_ID = ?";

	
	
	/** The product id. */
	private long productId;

	/** The description. */
	private String description;

	/** The name. */
	private String name;

	/** The product family id. */
	private Long productFamilyId;
	
	/** The product family name. */
	private String productFamilyName;
	
	/** The product state, memory only attribute */
	private boolean productState;

	/**
	 * Instantiates a new product.
	 */
	public Product() {
		super();
	}

	/**
	 * Instantiates a new product.
	 * 
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public Product(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<Product> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<Product> result = new ArrayList<Product>();

		try {
			while (resultSet.next()) {
				final Product product = new Product();
				product.setProductId(resultSet.getLong("PRODUCT_ID"));
				product.setName(resultSet.getString("NAME"));
				product.setDescription(resultSet.getString("DESCRIPTION"));
				product.setProductFamilyId(resultSet.getLong("PRODUCT_FAMILY_ID"));
				product.setProductFamilyName(resultSet.getString("PRODUCT_FAMILY_NAME"));
				product.setProductState(true);
				result.add(product);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	/**
	 * Gets the product id.
	 * 
	 * @return the product id
	 */
	public long getProductId() {
		return productId;
	}

	/**
	 * Sets the product id.
	 * 
	 * @param productId
	 *            the new product id
	 */
	public void setProductId(final long productId) {
		this.productId = productId;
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
		return name;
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
	 * Gets the product family id.
	 * 
	 * @return the product family id
	 */
	public Long getProductFamilyId() {
		return productFamilyId;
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
	 * Gets the product family name.
	 * 
	 * @return the product family name
	 */
	public String getProductFamilyName() {
		return productFamilyName;
	}

	/**
	 * Sets the product family name.
	 * 
	 * @param productFamilyName
	 *            the new product family name
	 */
	public void setProductFamilyName(final String productFamilyName) {
		this.productFamilyName = productFamilyName;
	}

	/**
	 * Method responsible of getting if the product is available.
	 * 
	 * @return the productState
	 */
	public boolean isProductState() {
	    return productState;
	}

	/**
	 * Method responsible of setting the state of the product.
	 * 
	 * @param productState the productSate to set
	 */
	public void setProductState(boolean productState) {
	    this.productState = productState;
	}
		

}
