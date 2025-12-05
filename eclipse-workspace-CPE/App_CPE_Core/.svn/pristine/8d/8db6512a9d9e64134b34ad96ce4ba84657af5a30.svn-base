/**
 * PersistanceSqlMessageBuilder.java
 * Persistence
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.persistence.util;

import hn.com.tigo.josm.persistence.configuration.dto.ConstraintDetailsErrors;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.persistence.partitioning.DatabaseErrorCodesCache;

import java.sql.SQLException;
import java.util.Map;


/**
 * PersistanceSqlMessageBuilder.
 *
 * @author Kenneth Vittetoe
 * @version 1.0
 * @since Mar 29, 2016 
 */
public final class PersistenceSqlMessageBuilder {
	
	/** Attribute that defines an empty string.*/
	private static final String EMPTY_STRING = "";
	
	/** Attribute that defines a single space string.*/
	private static final String SPACE = " ";
	
	/** Attribute that determine _databaseErrorCache. */
	private static DatabaseErrorCodesCache _databaseErrorCache = DatabaseErrorCodesCache.getInstance();
	
	/**
	 *  A private constructor to prevent instantiation.
	 */
	private PersistenceSqlMessageBuilder() {
		
	}

	
	/**
	 * create a message loaded from map if found.
	 * 
	 * @param throwable error that sent us here.
	 * @param query sequel that generated the error.
	 * @return a human readable message or the original message if a human readable one fails.
	 * @param vendor the vendor of database
	 */
	public static PersistenceException createPersistenceException(final SQLException throwable, final String query, final String vendor) {
		
		final Map<String, Map<String,ConstraintDetailsErrors>> errorCodes = _databaseErrorCache.getDatabaseErrorMap();
		String code = null;
		String message = null;
		
		final String[] messageArray = throwable.getMessage().split(PersistenceConstants.COLON);
		code = messageArray[PersistenceConstants.ZERO];
		message = messageArray[PersistenceConstants.ONE];
		if(errorCodes!= null && errorCodes.containsKey(code)) {
			
			final String errorCode = code.replaceAll(PersistenceConstants.DIGIT_PATTERN, PersistenceConstants.EMPTY);
			String finalErrorCode = PersistenceError.SQL.getErrorCode() + errorCode;
			
			final Map<String, ConstraintDetailsErrors> constraints = errorCodes.get(code);
			
			String constraintFromMessage = getConstraint(message);
			
			if(constraints.containsKey(constraintFromMessage)){
				message = constraints.get(constraintFromMessage).getConstraintErrorMessage();
				finalErrorCode = finalErrorCode.concat(constraints.get(constraintFromMessage).getConstraintErrorCode());
			}else
			{
				if(constraints.containsKey(PersistenceConstants.DEFAULT_CONSTRAINT)){
					message = constraints.get(PersistenceConstants.DEFAULT_CONSTRAINT).getConstraintErrorMessage();
					finalErrorCode = finalErrorCode.concat(constraints.get(PersistenceConstants.DEFAULT_CONSTRAINT).getConstraintErrorCode());
				}
					
			}	
			
			return new PersistenceException(Integer.valueOf(finalErrorCode), message, throwable);
		}
		
		
		return new PersistenceException(PersistenceError.SQL.getErrorCode(), throwable.getMessage(), throwable);
		
	}
	
	/**
	 * gets the schema and constraint if available from ORA error messages.
	 * @param message the ORA error message.
	 * @return the schema and constraint or empty string.
	 */
	private static String appendSchemaAndConstraint(final String message) {
		final int indexStart = message.indexOf('(');
		final int indexEnd = message.indexOf(')') + 1;
		String result = EMPTY_STRING;
		if(indexStart > -1 && indexStart < indexEnd) {
			result = SPACE.concat(message.substring(indexStart , indexEnd));
		}
		return result;
	}
	
	private static String getConstraint(final String message){
		final int indexStart = message.indexOf('(');
		final int indexEnd = message.indexOf(')') + 1;
		String messageWithSchema = EMPTY_STRING;
		String messageWithoutSchema = EMPTY_STRING;
		if(indexStart > -1 && indexStart < indexEnd) {
			messageWithSchema = SPACE.concat(message.substring(indexStart , indexEnd));
		}
		
		if(messageWithSchema.compareTo(EMPTY_STRING) != 0){
		
			final int dotIndex = messageWithSchema.indexOf('.');
			
			if(dotIndex > -1) {
				messageWithoutSchema = SPACE.concat(messageWithSchema.substring(dotIndex+1));
				messageWithoutSchema = SPACE.concat(messageWithoutSchema.substring(1,messageWithoutSchema.length()-1));
			}
			
		}
		return messageWithoutSchema.trim();
	}

	/**
	 * get table name from a sequel query.
	 * @param query the sequel statement to parse.
	 * @return tries to fetch the table name from valid sequel.
	 */
	private static String getTableName(final String query) {
		String result = EMPTY_STRING;
		if(query != null && !EMPTY_STRING.equals(query)){
			boolean skip = false;
			//SELECT, DELETE
			int index = query.indexOf(PersistenceConstants.FROM);
			if( index != -1 ) {
				String returnString = digestQuery(query,PersistenceConstants.FROM, index);
				if(returnString.startsWith("(SELECT") || returnString.startsWith("(") ) {
					returnString = "sub query";
				}
				skip = true;
				result = returnString;
			}
			//INSERT
			index = query.indexOf(PersistenceConstants.INTO);
			if( !skip && index != -1 ) {
				skip = true;
				result = digestQuery(query,PersistenceConstants.INTO, index);
			}
			//UPDATE
			index = query.indexOf(PersistenceConstants.UPDATE);
			if( !skip && index != -1 ) { 
				result = digestQuery(query,PersistenceConstants.UPDATE, index);
			}
		}
		return result;
	}

	/**
	 * takes the query apart to get the table name.
	 * @param query the sequel statement.
	 * @param keyword the key word to digest the query with.
	 * @param index the start index.
	 * @return returns the word imediately after keyword.
	 */
	private static String digestQuery(final String query,final String keyword, final int index) {
		String returnString = query.substring(index);
		returnString = returnString.replace(keyword, EMPTY_STRING)
				.trim().split(SPACE)[PersistenceConstants.ZERO];
		return returnString;
	}
	
	
}
