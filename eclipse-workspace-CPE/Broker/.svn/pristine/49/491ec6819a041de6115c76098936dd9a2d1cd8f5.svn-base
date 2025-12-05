/**
 * BaseRegex.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.compiler.validator;

/**
 * BaseRegex. 
 * 
 * Class with the used constants regex for validation.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 1.0
 * @see 
 * @since 27/03/2015 03:43:07 PM 2015
 */
public final class BaseRegex {
	
	/** Attribute that determine a Constant of VARIABLE. */
	public static final String VARIABLE = "[_\\$a-zA-Z][_\\$\\w\\d]*";
	
	/** Attribute that determine a Constant of STATEMENT. */
	public static final String STATEMENT = "^("+VARIABLE+"[\\s]+)?"+VARIABLE+"[\\s]*=[^=][\\s]*";
	
	/** Attribute that determine a Constant of LITERAL_STRING. */
	public static final String LITERAL_STRING = "'(.)*?'";
	
	/** Attribute that determine a Constant of LITERAL_INT. */
	public static final String LITERAL_INT = "(\\d*)|([\\d]+\\.[\\d]+)";
	
	/** Attribute that determine a Constant of LITERAL_FLOAT. */
	public static final String LITERAL_FLOAT = "[\\d]+\\.[\\d]+";
	
	/** Attribute that determine a Constant of LITERAL_BOOLEAN. */
	public static final String LITERAL_BOOLEAN = "(true)|(false)";
	
	/** Attribute that determine a Constant of ARITHMETIC_OPERATOR. */
	public static final String ARITHMETIC_OPERATOR = "[\\*/%]";
	
	/** Attribute that determine a Constant of DOT_OPERATOR. */
	public static final String DOT_OPERATOR = "[\\.]";
	
	/** Attribute that determine a Constant of ADD_OPERATOR. */
	public static final String ADD_OPERATOR = "[\\+]";
	
	/** Attribute that determine a Constant of MINUS_OPERATOR. */
	public static final String MINUS_OPERATOR = "[\\-]";
	
	/** Attribute that determine a Constant of RELATIONAL_OPERATOR. */
	public static final String RELATIONAL_OPERATOR = "[><]";
	
	/** Attribute that determine a Constant of COMPOSITE_RELATIONAL_OPERATOR. */
	public static final String COMPOSITE_RELATIONAL_OPERATOR = "(<=)|(<=)|(>=)|(==)|(!=)";
	
	/** Attribute that determine a Constant of NEGATE_UNARY_OPERATOR. */
	public static final String NEGATE_UNARY_OPERATOR = "!";
	
	/** Attribute that determine a Constant of ARITHMETIC_UNARY_OPERATOR. */
	public static final String ARITHMETIC_UNARY_OPERATOR = "(++)|(--)";
	
	/** Attribute that determine a Constant of CONDITIONAL_OPERATOR. */
	public static final String CONDITIONAL_OPERATOR = "(\\|\\|)|(&&)";
	
	/** Attribute that determine a Constant of END_EXPRESSION. */
	public static final String END_EXPRESSION = "[;]";
	
	/** Attribute that determine a Constant of OPERATE_FUNCTION. */
	public static final String OPERATE_FUNCTION = "x(\\([isbx]\\)|\\(\\))";
	
	/** Attribute that determine a Constant of OPERATE_FUNCTION. */
	public static final String OPERATE_FUNCTION_RIGHT = "(x\\.f)";
	
	/** Attribute that determine a Constant of OPERATE_FUNCTION. */
	public static final String OPERATE_FUNCTION_LEFT = "(f\\.x)";
	
	/** Attribute that determine a Constant of OPERATE_DOT_VARIABLE. */
	public static final String OPERATE_DOT_VARIABLE = "((x\\.)+[x](\\.x)*)|((x\\.)*[x](\\.x)+)";
	
	/** Attribute that determine a Constant of OPERATE_DOT_FUNCTION. */
	public static final String OPERATE_DOT_FUNCTION = "((f\\.)+[f](\\.f)*)|((f\\.)*[f](\\.f)+)";
	
	/** Attribute that determine a Constant of OPERATE_INT_ARITHMETIC. */
	public static final String OPERATE_INT_ARITHMETIC = "([xif][@\\+\\-])*i([@\\+\\-][xif])+|([xif][@\\+\\-])+i([@\\+\\-][xif])*";
	
	/** Attribute that determine a Constant of OPERATE_MINUS. */
	public static final String OPERATE_MINUS = "(\\-i)|(\\-x)|(\\-f)";
	
	/** Attribute that determine a Constant of OPERATE_VAR_ARITHMETIC. */
	public static final String OPERATE_VAR_ARITHMETIC = "x([@\\+\\-]x)+";
	
	/** Attribute that determine a Constant of OPERATE_STRING_ADD. */
	public static final String OPERATE_STRING_ADD = "([xsibf]\\+)*s(\\+[xsibf])+|([xsibf]\\+)+s(\\+[xsibf])*";
	
	/** Attribute that determine a Constant of OPERATE_RELATIONAL. */
	public static final String OPERATE_RELATIONAL = "i\\$[xisf]|s\\$[xisf]|x\\$[xisf]";
	
	/** Attribute that determine a Constant of OPERATE_CONDITIONAL. */
	public static final String OPERATE_CONDITIONAL = "b(\\|b)+";
	
	/** Attribute that determine a Constant of OPERATE_NEGATE_UNARY. */
	public static final String OPERATE_NEGATE_UNARY = "(#b)|(#x)|(#f)";

	/** Attribute that determine a Constant of STATEMENT_TOKEN. */
	public static final String STATEMENT_TOKEN = "y";
	
	/** Attribute that determine a Constant of VARIABLE_TOKEN. */
	public static final String VARIABLE_TOKEN = "x";
	
	/** Attribute that determine a Constant of FUNCTION_TOKEN. */
	public static final String FUNCTION_TOKEN = "f";
	
	/** Attribute that determine a Constant of LITERAL_INT_TOKEN. */
	public static final String LITERAL_INT_TOKEN = "i";
	
	/** Attribute that determine a Constant of LITERAL_STRING_TOKEN. */
	public static final String LITERAL_STRING_TOKEN = "s";
	
	/** Attribute that determine a Constant of LITERAL_BOOLEAN_TOKEN. */
	public static final String LITERAL_BOOLEAN_TOKEN = "b";
	
	/** Attribute that determine a Constant of NEGATE_UNARY_OPERATOR_TOKEN. */
	public static final String NEGATE_UNARY_OPERATOR_TOKEN = "#";
	
	/** Attribute that determine a Constant of ARITHMETIC_OPERATOR_TOKEN. */
	public static final String ARITHMETIC_OPERATOR_TOKEN = "@";
	
	/** Attribute that determine a Constant of DOT_OPERATOR_TOKEN. */
	public static final String DOT_OPERATOR_TOKEN = ".";
	
	/** Attribute that determine a Constant of ADD_OPERATOR_TOKEN. */
	public static final String ADD_OPERATOR_TOKEN = "+";
	
	/** Attribute that determine a Constant of MINUS_OPERATOR_TOKEN. */
	public static final String MINUS_OPERATOR_TOKEN = "-";
	
	/** Attribute that determine a Constant of RELATIONAL_OPERATOR_TOKEN. */
	public static final String RELATIONAL_OPERATOR_TOKEN = "$";
	
	/** Attribute that determine a Constant of CONDITIONAL_OPERATOR_TOKEN. */
	public static final String CONDITIONAL_OPERATOR_TOKEN = "|";
	
	/** Attribute that determine a Constant of END_EXPRESSION_TOKEN. */
	public static final String END_EXPRESSION_TOKEN = ";";
	
	/**
	 * Instantiates a new base regex.
	 */
	private BaseRegex(){
		
		
	}
	
	
}
