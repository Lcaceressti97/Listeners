/**
 * TokenType.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.compiler.validator;

import java.util.regex.Pattern;

/**
 * TokenType.
 * 
 * Enumeration with the tokens to simplify a expression.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 27/03/2015 04:04:59 PM 2015
 */
public enum TokenType {
	
	/** Attribute that determine STATEMENT. */
	STATEMENT(BaseRegex.STATEMENT_TOKEN, 
			BaseRegex.STATEMENT), 
	
	/** Attribute that determine VARIABLE. */
	VARIABLE(BaseRegex.VARIABLE_TOKEN,
			BaseRegex.VARIABLE),
	
	/** Attribute that determine LITERAL_STRING. */
	LITERAL_STRING(BaseRegex.LITERAL_STRING_TOKEN, 
			BaseRegex.LITERAL_STRING), 
	
	/** Attribute that determine LITERAL_BOOLEAN. */
	LITERAL_BOOLEAN(BaseRegex.LITERAL_BOOLEAN_TOKEN, 
			BaseRegex.LITERAL_BOOLEAN),
	
	/** Attribute that determine LITERAL_INT. */
	LITERAL_INT(BaseRegex.LITERAL_INT_TOKEN,
			BaseRegex.LITERAL_INT),
	
	/** Attribute that determine NEGATE_UNARY_OPERATOR. */
	NEGATE_UNARY_OPERATOR(BaseRegex.NEGATE_UNARY_OPERATOR_TOKEN, 
			BaseRegex.NEGATE_UNARY_OPERATOR),
	
	/** Attribute that determine ARITHMETIC_OPERATOR. */
	ARITHMETIC_OPERATOR(BaseRegex.ARITHMETIC_OPERATOR_TOKEN, 
			BaseRegex.ARITHMETIC_OPERATOR), 
	
	/** Attribute that determine DOT_OPERATOR. */
	DOT_OPERATOR(BaseRegex.DOT_OPERATOR_TOKEN, 
			BaseRegex.DOT_OPERATOR),
	
	/** Attribute that determine ADD_OPERATOR. */
	ADD_OPERATOR(BaseRegex.ADD_OPERATOR_TOKEN,
			BaseRegex.ADD_OPERATOR),
	
	/** Attribute that determine MINUS_OPERATOR. */
	MINUS_OPERATOR(BaseRegex.MINUS_OPERATOR_TOKEN,
			BaseRegex.MINUS_OPERATOR),
	
	/** Attribute that determine RELATIONAL_OPERATOR. */
	RELATIONAL_OPERATOR(BaseRegex.RELATIONAL_OPERATOR_TOKEN, 
			BaseRegex.RELATIONAL_OPERATOR),
	
	/** Attribute that determine COMPOSITE_RELATIONAL_OPERATOR. */
	COMPOSITE_RELATIONAL_OPERATOR(BaseRegex.RELATIONAL_OPERATOR_TOKEN,
			BaseRegex.COMPOSITE_RELATIONAL_OPERATOR),
	
	/** Attribute that determine CONDITIONAL_OPERATOR. */
	CONDITIONAL_OPERATOR(BaseRegex.CONDITIONAL_OPERATOR_TOKEN,
			BaseRegex.CONDITIONAL_OPERATOR), 
	
	/** Attribute that determine END_EXPRESSION. */
	END_EXPRESSION(	BaseRegex.END_EXPRESSION_TOKEN,
			BaseRegex.END_EXPRESSION);
	
	
	/** Attribute that determine _simpleToken. */
	private String _simpleToken;
	
	/** Attribute that determine _pattern. */
	private Pattern _pattern;
	
	
	/**
	 * Instantiates a new token type.
	 *
	 * @param simpleToken the simple token
	 * @param regex the regex
	 */
	private TokenType(final String simpleToken, final String regex){
		this._simpleToken = simpleToken;
		this._pattern = Pattern.compile(regex);
		
	}


	/**
	 * Gets the simple token.
	 *
	 * @return the simple token
	 */
	public String getSimpleToken() {
		return _simpleToken;
	}


	/**
	 * Gets the pattern.
	 *
	 * @return the pattern
	 */
	public Pattern getPattern() {
		return _pattern;
	}


}
