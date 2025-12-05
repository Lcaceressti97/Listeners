/**
 * ScriptValidator.java
 * Broker
 * Copyright (C) Tigo Honduras
 */
package hn.com.tigo.josm.broker.compiler.validator;

import hn.com.tigo.josm.common.broker.compiler.data.ExpressionType;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;
import hn.com.tigo.josm.common.exceptions.enumerators.OrchestratorErrorCode;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ScriptValidator.
 * 
 * This class validate a expression as a Javascript expression.
 * 
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 1.0
 * @see 
 * @since 27/03/2015 04:16:59 PM 2015
 */
public class ScriptValidator {

	/** Attribute that determine _processor. */
	private final List<TokenType> _processor;

	/** Attribute that determine _operatorProcessor. */
	private final List<OperatorType> _operatorProcessor;

	/** Attribute that determine _tokenComparator. */
	private final Comparator<Token> _tokenComparator;

	/** Attribute that determine _complexExpressions. */
	private final List<ExpressionType> _complexExpressions;

	/**
	 * Instantiates a new script validator.
	 */
	public ScriptValidator() {

		_tokenComparator = new TokenComparator();

		_processor = new ArrayList<TokenType>();
		_processor.add(TokenType.LITERAL_STRING);
		_processor.add(TokenType.STATEMENT);
		_processor.add(TokenType.VARIABLE);
		_processor.add(TokenType.LITERAL_INT);
		_processor.add(TokenType.DOT_OPERATOR);
		_processor.add(TokenType.LITERAL_BOOLEAN);
		_processor.add(TokenType.COMPOSITE_RELATIONAL_OPERATOR);
		_processor.add(TokenType.RELATIONAL_OPERATOR);
		_processor.add(TokenType.NEGATE_UNARY_OPERATOR);
		_processor.add(TokenType.ADD_OPERATOR);
		_processor.add(TokenType.MINUS_OPERATOR);
		_processor.add(TokenType.ARITHMETIC_OPERATOR);
		_processor.add(TokenType.CONDITIONAL_OPERATOR);
		_processor.add(TokenType.END_EXPRESSION);

		_operatorProcessor = new ArrayList<OperatorType>();
		_operatorProcessor.add(OperatorType.FUNCTION);
		_operatorProcessor.add(OperatorType.DOT_OPERATOR_VARIABLE);
		_operatorProcessor.add(OperatorType.DOT_OPERATOR_FUNCTION);
		_operatorProcessor.add(OperatorType.FUNCTION_RIGHT);
		_operatorProcessor.add(OperatorType.FUNCTION_LEFT);
		_operatorProcessor.add(OperatorType.VAR_ARITHMETIC);
		_operatorProcessor.add(OperatorType.INT_ARITHMETIC);
		_operatorProcessor.add(OperatorType.STRING_ADD);
		_operatorProcessor.add(OperatorType.MINUS);
		_operatorProcessor.add(OperatorType.NEGATE_UNARY);
		_operatorProcessor.add(OperatorType.RELATIONAL);
		_operatorProcessor.add(OperatorType.CONDITIONAL);

		_complexExpressions = new ArrayList<ExpressionType>();
		_complexExpressions.add(ExpressionType.INLINE_EXPRESSION);
		_complexExpressions.add(ExpressionType.CONDITIONAL_EXPRESSION);
		_complexExpressions.add(ExpressionType.STRING_EXPRESSION);
		_complexExpressions.add(ExpressionType.STATEMENT);

	}

	/**
	 * Validate script.
	 * 
	 * @param script
	 *            the script
	 * @return true, if successful
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public boolean validateScript(final String script) throws BPMNCompilerException {

		final List<String> expressions = new ArrayList<String>();
		final Pattern pattern = Pattern.compile("(.)+?;");
		final Matcher matcher = pattern.matcher(script);

		while (matcher.find()) {
			final String group = matcher.group();
			expressions.add(group);
		}

		for (String expression : expressions) {
			if (!validateExpression(expression, ExpressionType.STATEMENT)) {
				return false;
			}

		}

		return true;

	}

	/**
	 * Validate expression.
	 * 
	 * @param expression
	 *            the expression
	 * @param expressionType
	 *            the expression type
	 * @return true, if successful
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public boolean validateExpression(final String expression, final ExpressionType expressionType)
			throws BPMNCompilerException {

		if (expression == null || expression.trim().isEmpty()) {
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getError(),
					String.format(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getMessage(), expression));

		}

		final boolean processWithParenthesis = validateParenthesis(expression);

		final StringBuilder processStack = new StringBuilder();

		String simpleExpression = null;

		final Pattern pattern = expressionType.getPattern();
		if (processWithParenthesis) {
			processWithParenthesis(0, expression.toCharArray(), processStack);
			simpleExpression = operate(processStack.toString());
		} else {
			simpleExpression = simplify(expression);
			if (simpleExpression.length() > 1) {
				simpleExpression = operate(simpleExpression);
			} else {
				if (expressionType.equals(ExpressionType.VARIABLE_NAME)) {
					final Matcher matcher = pattern.matcher(simpleExpression);
					return matcher.matches();
				}
			}
		}

		final Matcher matcher = pattern.matcher(simpleExpression);
		return _complexExpressions.contains(expressionType) && matcher.matches();

	}

	/**
	 * Process with parenthesis.
	 * 
	 * @param index
	 *            the index
	 * @param expression
	 *            the expression
	 * @param buffer
	 *            the buffer
	 * @return the int
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private int processWithParenthesis(int index, final char[] expression, final StringBuilder buffer)
			throws BPMNCompilerException {

		String processString = "";
		int i = index;
		String simpleExpression;
		final String simpleTokenVariable = TokenType.VARIABLE.getSimpleToken();

		while (i < expression.length) {
			if (expression[i] == '(') {
				boolean isFunction = false;
				if (!processString.trim().isEmpty()) {
					simpleExpression = simplify(processString);
					if (simpleExpression.endsWith(simpleTokenVariable)) {
						isFunction = true;
						buffer.append(simpleExpression + "(");
					} else {
						buffer.append(operate(simpleExpression));
					}

				}
				processString = "";
				final int finalIndex = i+1;
				index = processWithParenthesis(finalIndex, expression, buffer);
				if (isFunction) {
					buffer.append(")");
				}
				i = index;
			} else if (expression[i] == ')') {
				if (!processString.trim().isEmpty()) {
					simpleExpression = simplify(processString);
					buffer.append(operate(simpleExpression));
				}
				return i + 1;
			} else {
				processString += expression[i];
				i++;
			}
		}

		if (!processString.trim().isEmpty()) {
			simpleExpression = simplify(processString);
			buffer.append(simpleExpression);
		}

		return i;
	}

	/**
	 * Simplify.
	 * 
	 * @param expression
	 *            the expression
	 * @return the string
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private String simplify(final String expression) throws BPMNCompilerException {

		final SortedSet<Token> tokens = new TreeSet<Token>(_tokenComparator);
		String processorExpression = expression.trim();
		final int endIndex = expression.length();
		Matcher matcher;

		for (final TokenType step : _processor) {
			matcher = step.getPattern().matcher(processorExpression);
			while (matcher.find()) {
				final String group = matcher.group();
				final int start = matcher.start();
				final int end = matcher.end();
				if (start < end) {
					tokens.add(new Token(step, group, start));
					final String replacement = replace(group);
					final String startSubstring = start > 0 ? processorExpression.substring(0, start) : "";
					final String endSubstring = end < endIndex ? processorExpression.substring(end) : "";
					processorExpression = startSubstring + replacement + endSubstring;
				}

			}
		}

		if (!processorExpression.trim().isEmpty()) {
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getError(),
					String.format(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getMessage(), expression));

		}

		return getSimpleExpression(tokens);


	}

	/**
	 * Operate.
	 * 
	 * @param simpleExpression
	 *            the simple expression
	 * @return the string
	 */
	private String operate(String simpleExpression) {

		if (simpleExpression.length() <= 1) {
			return simpleExpression;
		}

		Matcher matcher;

		for (final OperatorType step : _operatorProcessor) {
			matcher = step.getPattern().matcher(simpleExpression);
			simpleExpression = matcher.replaceAll(step.getReplacement());

		}

		return simpleExpression;

	}

	/**
	 * Validate parenthesis.
	 * 
	 * @param expression
	 *            the expression
	 * @return true, if successful
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private boolean validateParenthesis(final String expression) throws BPMNCompilerException {

		boolean parenthesis = false;

		int count = 0;
		final char[] sequence = expression.toCharArray();

		for (final char character : sequence) {
			if (character == '(') {
				count++;
				if (!parenthesis) {
					parenthesis = true;
				}
			} else if (character == ')') {
				if (count <= 0) {
					throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getError(),
							String.format(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getMessage(), expression));
				}
				count--;
			}

		}

		if (count != 0) {
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getError(),
					String.format(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getMessage(), expression));

		}

		return parenthesis;
	}

	/**
	 * Gets the simple expression.
	 * 
	 * @param tokens
	 *            the tokens
	 * @return the simple expression
	 */
	private String getSimpleExpression(final Set<Token> tokens) {

		final StringBuilder sb = new StringBuilder();

		for (Token token : tokens) {
			sb.append(token.getType().getSimpleToken());
		}

		return sb.toString();

	}

	/**
	 * Replace.
	 * 
	 * @param substring
	 *            the substring
	 * @return the string
	 */
	private String replace(final String substring) {
		final int index = substring.length();
		String replace = "";
		for (int i = 0; i < index; i++) {
			replace += " ";
		}
		return replace;
	}

}
