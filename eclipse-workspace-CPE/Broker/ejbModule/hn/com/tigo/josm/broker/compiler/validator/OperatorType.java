/**
 * OperatorType.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.compiler.validator;

import java.util.regex.Pattern;

/**
 * OperatorType.
 * 
 * Enumeration with the operations applicables to expressions.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 27/03/2015 03:45:43 PM 2015
 */
public enum OperatorType {
	
	/** Attribute that determine FUNCTION. */
	FUNCTION(BaseRegex.FUNCTION_TOKEN, 
			BaseRegex.OPERATE_FUNCTION),
	
	/** Attribute that determine FUNCTION_RIGHT. */
	FUNCTION_RIGHT(BaseRegex.FUNCTION_TOKEN, 
					BaseRegex.OPERATE_FUNCTION_RIGHT),
					
	/** Attribute that determine FUNCTION_LEFT. */
	FUNCTION_LEFT(BaseRegex.VARIABLE_TOKEN, 
			BaseRegex.OPERATE_FUNCTION_LEFT),
			
	/** Attribute that determine INT_ARITHMETIC. */
	INT_ARITHMETIC(BaseRegex.LITERAL_INT_TOKEN,
			BaseRegex.OPERATE_INT_ARITHMETIC),
	
	/** Attribute that determine VAR_ARITHMETIC. */
	VAR_ARITHMETIC(BaseRegex.VARIABLE_TOKEN,
			BaseRegex.OPERATE_VAR_ARITHMETIC),
	
	/** Attribute that determine MINUS. */
	MINUS(BaseRegex.LITERAL_INT_TOKEN,
			BaseRegex.OPERATE_MINUS),
	
	/** Attribute that determine STRING_ADD. */
	STRING_ADD(BaseRegex.LITERAL_STRING_TOKEN,
			BaseRegex.OPERATE_STRING_ADD),
	
	/** Attribute that determine RELATIONAL. */
	RELATIONAL(BaseRegex.LITERAL_BOOLEAN_TOKEN,
			BaseRegex.OPERATE_RELATIONAL),
	
	/** Attribute that determine CONDITIONAL. */
	CONDITIONAL(BaseRegex.LITERAL_BOOLEAN_TOKEN,
			BaseRegex.OPERATE_CONDITIONAL),
	
	/** Attribute that determine NEGATE_UNARY. */
	NEGATE_UNARY(BaseRegex.LITERAL_BOOLEAN_TOKEN,
			BaseRegex.OPERATE_NEGATE_UNARY),
	
	/** Attribute that determine DOT_OPERATOR_VARIABLE. */
	DOT_OPERATOR_VARIABLE(BaseRegex.VARIABLE_TOKEN,
			BaseRegex.OPERATE_DOT_VARIABLE),
	
	/** Attribute that determine DOT_OPERATOR_FUNCTION. */
	DOT_OPERATOR_FUNCTION(BaseRegex.FUNCTION_TOKEN,
			BaseRegex.OPERATE_DOT_FUNCTION);
	
	/** Attribute that determine _replacement. */
	private String _replacement;
	
	/** Attribute that determine _pattern. */
	private Pattern _pattern;
	
	/**
	 * Instantiates a new operator type.
	 *
	 * @param replacement the replacement
	 * @param regex the regex
	 */
	private OperatorType(final String replacement, final String regex){
		this._replacement = replacement;
		this._pattern = Pattern.compile(regex);
		
	}

	/**
	 * Gets the replacement.
	 *
	 * @return the replacement
	 */
	public String getReplacement() {
		return _replacement;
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
