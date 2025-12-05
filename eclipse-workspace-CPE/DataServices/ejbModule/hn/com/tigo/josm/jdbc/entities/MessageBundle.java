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
 * The persistent class for the MESSAGE_BUNDLE database table.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 19/02/2016 09:17:32 AM 2016
 */
public class MessageBundle extends EntityBase<MessageBundle>{

	
	/** The Constant SELECT_STATEMENT. */
	public static final String SELECT_STATEMENT = "SELECT mb.MESSAGE_ID,mb.MESSAGE_TEXT,mb.MESSAGE_FROM "
			+ "FROM MESSAGE_BUNDLE mb "
			+ "INNER JOIN PRODUCT_MESSAGE pm ON mb.MESSAGE_ID = pm.MESSAGE_ID  "
			+ "WHERE pm.PRODUCT_ID = ? AND ? BETWEEN pm.START_ERROR_CODE "
			+ "		AND pm.END_ERROR_CODE"; 

	/** The message id. */
	private long messageId;

	/** The message text. */
	private String messageText;

	/** The from message. */
	private String fromMessage;
	
	/**
	 * Instantiates a new message bundle.
	 */
	public MessageBundle(){
		super();
	}
	
	/**
	 * Instantiates a new product param.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public MessageBundle(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}


	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<MessageBundle> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<MessageBundle> result = new ArrayList<MessageBundle>();

		try {
			while (resultSet.next()) {
				final MessageBundle productParam = new MessageBundle();
				productParam.setMessageId(resultSet.getLong("MESSAGE_ID"));
				productParam.setMessageText(resultSet.getString("MESSAGE_TEXT"));
				productParam.setFromMessage(resultSet.getString("MESSAGE_FROM"));
				result.add(productParam);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	/**
	 * Gets the message id.
	 *
	 * @return the message id
	 */
	public long getMessageId() {
		return messageId;
	}

	/**
	 * Sets the message id.
	 *
	 * @param messageId the new message id
	 */
	public void setMessageId(final long messageId) {
		this.messageId = messageId;
	}

	/**
	 * Gets the message text.
	 *
	 * @return the message text
	 */
	public String getMessageText() {
		return messageText;
	}

	/**
	 * Sets the message text.
	 *
	 * @param messageText the new message text
	 */
	public void setMessageText(final String messageText) {
		this.messageText = messageText;
	}

	/**
	 * Gets the from message.
	 *
	 * @return the from message
	 */
	public String getFromMessage() {
		return fromMessage;
	}

	/**
	 * Sets the from message.
	 *
	 * @param fromMessage the new from message
	 */
	public void setFromMessage(final String fromMessage) {
		this.fromMessage = fromMessage;
	}

}
