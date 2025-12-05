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
 * The persistent class for the PRODUCT_MESSAGE database table.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 22/02/2016 11:29:59 AM 2016
 */
public class ProductMessage extends EntityBase<ProductMessage> implements Serializable {
	
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The product message id. */
	private long productMessageId;

	/** The end error code. */
	private Integer endErrorCode;

	/** Attribute that determine product id. */
	private long  idProduct;
	
	/** Attribute that determine the name of the product. */
	private String nameProduct;

	/** The start error code. */
	private Integer startErrorCode;

	/** The message bundle id. */
	private long idMessageBundle;
	
	/** The message bundle name. */
	private String messageText;

	/**
	 * Instantiates a new product message.
	 */
	public ProductMessage() {
	}

	/**
	 * Instantiates a new product message.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public ProductMessage(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}
	
	/**
	 * Gets the id of the product.
	 * @return the idProduct
	 */
	public long getIdProduct() {
		return idProduct;
	}

	/**
	 * Sets the id of the product.
	 * @param idProduct the idProduct to set
	 */
	public void setIdProduct(final long idProduct) {
		this.idProduct = idProduct;
	}

	/**
	 * Gets the name of the product.
	 * @return the nameProduct
	 */
	public String getNameProduct() {
		return nameProduct;
	}

	/**
	 * Sets the name of the product.
	 * @param nameProduct the nameProduct to set
	 */
	public void setNameProduct(final String nameProduct) {
		this.nameProduct = nameProduct;
	}

	/**
	 * Gets the id of the message.
	 * @return the idMessageBundle
	 */
	public long getIdMessageBundle() {
		return idMessageBundle;
	}

	/**
	 * Sets the id of the message.
	 * @param idMessageBundle the idMessageBundle to set
	 */
	public void setIdMessageBundle(final long idMessageBundle) {
		this.idMessageBundle = idMessageBundle;
	}

	/**
	 * Gets the message text.
	 * @return the messageText
	 */
	public String getMessageText() {
		return messageText;
	}

	/**
	 * Sets the message text.
	 * @param messageText the messageText to set
	 */
	public void setMessageText(final String messageText) {
		this.messageText = messageText;
	}




	
	/**
	 * Gets the product message id.
	 *
	 * @return the product message id
	 */
	public long getProductMessageId() {
		return this.productMessageId;
	}

	/**
	 * Sets the product message id.
	 *
	 * @param productMessageId the new product message id
	 */
	public void setProductMessageId(final long productMessageId) {
		this.productMessageId = productMessageId;
	}

	/**
	 * Gets the end error code.
	 *
	 * @return the end error code
	 */
	public Integer getEndErrorCode() {
		return this.endErrorCode;
	}

	/**
	 * Sets the end error code.
	 *
	 * @param endErrorCode the new end error code
	 */
	public void setEndErrorCode(final Integer endErrorCode) {
		this.endErrorCode = endErrorCode;
	}	

	/**
	 * Gets the start error code.
	 *
	 * @return the start error code
	 */
	public Integer getStartErrorCode() {
		return this.startErrorCode;
	}

	/**
	 * Sets the start error code.
	 *
	 * @param startErrorCode the new start error code
	 */
	public void setStartErrorCode(final int startErrorCode) {
		this.startErrorCode = startErrorCode;
	}

	
	

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<ProductMessage> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<ProductMessage> result = new ArrayList<ProductMessage>();

		try {
			while (resultSet.next()) {
				final ProductMessage productMessage = new ProductMessage();
				productMessage.setProductMessageId(resultSet.getLong("PRODUCT_MESSAGE_ID"));
				productMessage.setIdProduct(resultSet.getLong("PRODUCT_ID"));
				productMessage.setNameProduct(resultSet.getString("PRODUCT_NAME"));
				productMessage.setIdMessageBundle(resultSet.getLong("MESSAGE_ID"));
				productMessage.setMessageText(resultSet.getString("MESSAGE_TEXT"));
				productMessage.setStartErrorCode(resultSet.getInt("START_ERROR_CODE"));
				productMessage.setEndErrorCode(resultSet.getInt("END_ERROR_CODE"));
				result.add(productMessage);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}
	

}
