package com.millicom.rm.files;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.RMUtil;

/**
 * Class with methods to convert strings to different types of data
 * 
 * @author gquinones
 */
public final class FieldConverterUtil {

	/**
	 * Unique instance of the class
	 */
	private static FieldConverterUtil instance = new FieldConverterUtil();

	/**
	 * Private constructor, the class can not be instantiated
	 */
	private FieldConverterUtil() {
	}

	/**
	 * Returns the instance of the class
	 * 
	 * @return
	 */
	public static FieldConverterUtil getInstance() {
		return instance;
	}

	/**
	 * Method that takes a string and converts it to a Boolean
	 * 
	 * @param field
	 * @return
	 */
	public Boolean getBooleanValue(String field) {
		
		Pattern pattern = Pattern.compile(Constants.PATTERN_STRING_TRUE);
		Matcher matcher = pattern.matcher(field.toLowerCase());
		
		if (matcher.matches()) {
			return Boolean.TRUE;
		} 
		
		pattern = Pattern.compile(Constants.PATTERN_STRING_FALSE);
		matcher = pattern.matcher(field.toLowerCase());
		
		if (matcher.matches()) {
			return Boolean.FALSE;
		}
		
		return null;
	}

	/**
	 * Method that takes a string and returns a Date
	 * 
	 * @param field
	 * @return
	 * @throws ParseException
	 */
	public Date getHour(String field) throws ParseException {

		// Default hour formatt
		SimpleDateFormat sdf = new SimpleDateFormat(Constants.DEFAULT_HOUR_FORMAT);

		// If the string lenght is more than 5 uses am/pm
		if (field.length() > 5) {
			sdf = new SimpleDateFormat(Constants.AM_PM_HOUR_FORMAT);
		}
		return sdf.parse(field);
	}

	/**
	 * Method takes a string and returns a Date with the date in the appropriate format
	 * 
	 * @param field
	 * @return
	 * @throws ParseException
	 */
	public Date getsDateAndHour(String field) throws ParseException {

		// Gets the default format
		SimpleDateFormat sdf = new SimpleDateFormat(Constants.DEFAULT_DATE_HOUR_FORMAT);

		// gets the format AM/PM
		if (field.length() > 16) {
			sdf = new SimpleDateFormat(Constants.AM_PM_DATE_HOUR_FORMAT);
		}

		// cheks an empty field
		if (field.trim().equals(Constants.EMPTY_STRING)) {
			return null;
		}
		return sdf.parse(field);
	}

	/**
	 * Method that takes a string representing a number and returns a BigDecimal
	 * 
	 * @param field
	 * @param decimalSeparator
	 * @param integerSeparator
	 * @return
	 * @throws ParseException
	 */
	public BigDecimal getRealNumber(String field, Character integerSeparator, Character decimalSeparator)
			throws ParseException {
		
		if (decimalSeparator != null && field.startsWith(String.valueOf(decimalSeparator))) {
			field = field.replace(String.valueOf(decimalSeparator), "0" + decimalSeparator);
		}
		
		return RMUtil.getInstance().getFormatedNumber(field, integerSeparator, decimalSeparator);
	}

	/**
	 * Method that validates that thousand separators are well placed in the number
	 * 
	 * @param number
	 * @param separator
	 * @return
	 */
	public Long getIntegerNumber(String number) {		
		number = BigDecimal.valueOf(Double.valueOf(number)).toPlainString();		
		
		if (number.contains(".0")) {
			number = number.replace(".0", "");
		}
		
		return Long.parseLong(number);
	}
}