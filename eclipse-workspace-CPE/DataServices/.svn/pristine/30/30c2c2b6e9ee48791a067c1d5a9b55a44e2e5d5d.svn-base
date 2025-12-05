package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * The persistent class for the PRODUCT_PARAM database table.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 18/02/2016 03:46:27 PM 2016
 */
public class ProductParam extends EntityBase<ProductParam> {

	
	/** The Constant SELECT_STATEMENT. */
	public static final String SELECT_STATEMENT = "SELECT pp.PRODUCT_PARAM,pp.ORDER_TYPE,pp.PRODUCT_ID,pp.VALUE, "
			+ "p.NAME,pp.IS_ADDITIONAL,pp.PARAM_ID, '' AS PRODUCT_NAME "
			+ "FROM  PRODUCT_PARAM pp "
			+ "LEFT JOIN PARAM p ON pp.PARAM_ID=p.PARAM_ID "
			+ "WHERE pp.PRODUCT_ID = ? AND pp.ORDER_TYPE = ?"; 

	/** The product param. */
	private long productParam;

	/** The order type. */
	private String orderType;

	/** The product id. */
	private BigDecimal productId;

	/** The name. */
	private String name;

	/** The value. */
	private String value;
	
	/** The is additional. */
	private String isAdditional;
	
	/** The product Name. */
	private String productName;
	
	
	
	/** The param id. */
	private long idParam;
	
	/**
	 * Instantiates a new product param.
	 */
	public ProductParam(){
		super();
	}
	
	/**
	 * Instantiates a new product param.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public ProductParam(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}


	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<ProductParam> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<ProductParam> result = new ArrayList<ProductParam>();

		try {
			while (resultSet.next()) {
				final ProductParam productParamEntity = new ProductParam();
				productParamEntity.setProductParam(resultSet.getLong("PRODUCT_PARAM"));
				productParamEntity.setProductId(resultSet.getBigDecimal("PRODUCT_ID"));
				productParamEntity.setName(resultSet.getString("NAME"));
				productParamEntity.setOrderType(resultSet.getString("ORDER_TYPE"));
				productParamEntity.setIsAdditional(resultSet.getString("IS_ADDITIONAL"));
				productParamEntity.setValue(resultSet.getString("VALUE"));
				productParamEntity.setProductName(resultSet.getString("PRODUCT_NAME"));				
				productParamEntity.setIdParam(resultSet.getLong("PARAM_ID"));
				result.add(productParamEntity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	/**
	 * Gets the product param.
	 *
	 * @return the product param
	 */
	public long getProductParam() {
		return productParam;
	}

	/**
	 * Sets the product param.
	 *
	 * @param productParam the new product param
	 */
	public void setProductParam(final long productParam) {
		this.productParam = productParam;
	}

	/**
	 * Gets the order type.
	 *
	 * @return the order type
	 */
	public String getOrderType() {
		return orderType;
	}

	/**
	 * Sets the order type.
	 *
	 * @param orderType the new order type
	 */
	public void setOrderType(final String orderType) {
		this.orderType = orderType;
	}

	/**
	 * Gets the product id.
	 *
	 * @return the product id
	 */
	public BigDecimal getProductId() {
		return productId;
	}

	/**
	 * Sets the product id.
	 *
	 * @param productId the new product id
	 */
	public void setProductId(final BigDecimal productId) {
		this.productId = productId;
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
	public void setValue(final String value) {
		this.value = value;
	}

	/**
	 * Gets the checks if is additional.
	 *
	 * @return the checks if is additional
	 */
	public String getIsAdditional() {
		return isAdditional;
	}

	/**
	 * Sets the checks if is additional.
	 *
	 * @param isAdditional the new checks if is additional
	 */
	public void setIsAdditional(final String isAdditional) {
		this.isAdditional = isAdditional;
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
	 * @param name the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * gets the product name.
	 * @return the productName
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * sets the product name.
	 * @param productName the productName to set
	 */
	public void setProductName(final String productName) {
		this.productName = productName;
	}

	
	
	/**
	 * gets the id param.
	 * @return the idParam
	 */
	public long getIdParam() {
		return idParam;
	}

	/**
	 * set the id param .
	 * @param idParam the idParam to set
	 */
	public void setIdParam(final long idParam) {
		this.idParam = idParam;
	}

	
}
