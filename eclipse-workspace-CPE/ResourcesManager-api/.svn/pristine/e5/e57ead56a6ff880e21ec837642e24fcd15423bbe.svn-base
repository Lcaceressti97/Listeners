package com.millicom.rm.api.util;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.xml.namespace.QName;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPFactory;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumHourFormat;
import com.millicom.rm.api.enums.EnumOperatingSystem;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.sun.xml.ws.api.message.Header;
import com.sun.xml.ws.api.message.Headers;

/**
 * Class with the utility methods
 * 
 * @author gquinones
 */
public final class RMUtil {

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(MessagesProperties.class);

	/**
	 * 
	 */
	private static RMUtil instance;

	/**
	 * 
	 */
	private static final String USER_SYSTEM = "system";

	/**
	 * The Constant WILDCARD_LIKE_SQL.
	 */
	private static final String WILDCARD_LIKE_SQL = "%";

	/**
	 * The Constant WILDCARD_SEARCH_STRING.
	 */
	private static final String WILDCARD_SEARCH_STRING = "*";

	/**
	 * 
	 */
	private RMUtil() {
	}

	/**
	 * Gets the unique instance of the class
	 * 
	 * @return
	 */
	public static RMUtil getInstance() {
		if (instance == null) {
			instance = new RMUtil();
		}
		return instance;
	}

	/**
	 * Gets the operating system of the application server
	 * 
	 * @return
	 */
	public EnumOperatingSystem getOperatingSystem() {

		if (System.getProperty("os.name").toLowerCase().indexOf("windows") > -1) {
			return EnumOperatingSystem.WINDOWS;

		} else if (System.getProperty("os.name").toLowerCase().indexOf("linux") > -1) {
			return EnumOperatingSystem.LINUX;
		}
		return null;
	}

	/**
	 * Returns the value of a date and time in a text string.
	 * 
	 * @param date
	 * @return cadena de texto
	 */
	public String dateHourFormat(Date date) {
		return dateFormatter(date, Constants.AM_PM_DATE_HOUR_FORMAT);
	}

	/**
	 * Returns the value of a date in a text string, using the supplied format. If
	 * the date is null returns an empty string if an exception occurs during
	 * conversion, it returns null
	 * 
	 * @param date
	 * @param format
	 * @return
	 */
	public String dateFormatter(Date date, String format) {
		String s = new String();
		if (date != null) {
			SimpleDateFormat sdf = new SimpleDateFormat(format);
			sdf.setLenient(false);
			s = sdf.format(date);
		}
		return s;
	}

	/**
	 * 
	 * @param date
	 * @return
	 */
	public Boolean validateDateFormat(String date) {
		if (!date.matches(Constants.REGEXP_DATE_FORMAT)) {
			return false;
		}
		return true;
	}

	/**
	 * Given a string, returns an Date object if this date is valid.
	 * 
	 * @param date
	 * @return
	 * @throws ParseException
	 */
	public Date dateFormat(String date) throws ParseException {

		if (date.equals(Constants.EMPTY_STRING)) {
			return null;
		}

		SimpleDateFormat sdf = new SimpleDateFormat();
		CharSequence dash = Constants.DASH;
		CharSequence slash = Constants.SLASH;

		if (date.contains(dash)) {
			sdf = new SimpleDateFormat(Constants.DASH_DATE_FORMAT);
		}

		if (date.contains(slash)) {
			sdf = new SimpleDateFormat(Constants.DEFAULT_DATE_FORMAT);
		}

		sdf.setLenient(false);

		return sdf.parse(date);
	}

	/**
	 * Method to validate if a number is a valid year
	 * 
	 * @param year
	 * @return
	 */
	public Boolean isValidYearNumber(Number year) {
		return year.longValue() >= Constants.MIN_YEAR && year.longValue() <= Constants.MAX_YEAR;
	}

	/**
	 * Method to validate if a number is a valid month
	 * 
	 * @param month
	 * @return
	 */
	public Boolean isValidMonthNumber(Number month) {
		return month.longValue() >= 1 && month.longValue() <= 12;
	}

	/**
	 * Method to validate if a number is a valid day
	 * 
	 * @param day
	 * @return
	 */
	public Boolean isValidDayNumber(Number day) {
		return day.intValue() >= 1 && day.intValue() <= 31;
	}

	/**
	 * Validates that a string that represents one hour has the format xx:xx[am|pm].
	 * Where x is a digit
	 * 
	 * @param hour
	 * @return
	 */
	public Boolean validateHour12Format(String hour) {
		hour = hour.toUpperCase();
		if (hour.matches(Constants.REGXP_12_HOUR)) {
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}

	/**
	 * Validates that a string that represents one hour has the format xx:xx Where x
	 * is a digit
	 * 
	 * @param hour
	 * @return
	 */
	public Boolean validateHour24Format(String hour) {
		if (hour.matches(Constants.REGXP_24_HOUR)) {
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}

	/**
	 * Function to validate that a hour is valid
	 * 
	 * @param hour
	 * @return
	 */
	public Boolean isValidMinuteNumber(Number hour) {
		return hour.intValue() >= 0 && hour.intValue() < 60;
	}

	/**
	 * Validates that a string that represents one hour has the format xxxx/xx/xx
	 * xx/xx[am|pm] Where x is a digit
	 * 
	 * @param fh
	 * @return
	 */
	public Boolean validateDateHour12Format(String fh) {
		fh = fh.toUpperCase();
		if (!fh.matches(Constants.REGXP_12_DATE_HOUR)) {
			return Boolean.FALSE;
		}
		return Boolean.TRUE;
	}

	/**
	 * Validates that a string that represents one hour has the format xxxx/xx/xx
	 * xx/xx Where x is a digit
	 * 
	 * @param fh
	 * @return
	 */
	public Boolean validateDateHour24Format(String fh) {
		if (!fh.matches(Constants.REGXP_24_DATE_HOUR)) {
			return Boolean.FALSE;
		}
		return Boolean.TRUE;
	}

	/**
	 * Given a string number, validates if is a integer
	 * 
	 * @param number
	 * @return
	 */
	public Boolean isValidIntegerNumber(String number) {
		return Pattern.matches(Constants.REGXP_NUMBER, number);
	}

	/**
	 * Function to validate that an hour is valid
	 * 
	 * @param hour
	 * @param format
	 * @return
	 */
	public Boolean isValidHourNumber(Number hour, EnumHourFormat format) {
		if (format.equals(EnumHourFormat.TWELVE_HOURS)) {
			return hour.intValue() >= 1 && hour.intValue() <= 12;
		}
		if (format.equals(EnumHourFormat.TWENTY_FOUR_HOURS)) {
			return hour.intValue() >= 0 && hour.intValue() < 24;
		}
		return null;
	}

	/**
	 * Constructs a Date object type with the year, month and date indicated
	 * 
	 * @param year
	 * @param month
	 * @param day
	 * @return
	 */
	public Date buildDate(Short year, Byte month, Byte day) {
		Calendar cl = Calendar.getInstance();
		cl.set(Calendar.YEAR, year);
		cl.set(Calendar.MONTH, month - 1);
		cl.set(Calendar.DAY_OF_MONTH, day);
		cl.set(Calendar.HOUR_OF_DAY, 0);
		cl.set(Calendar.MINUTE, 0);
		cl.set(Calendar.SECOND, 0);
		cl.set(Calendar.MILLISECOND, 0);
		return cl.getTime();
	}

	/**
	 * Gets a formatted BigDecimal number from a String, a thousand separator and a
	 * decimal separator
	 * 
	 * @param thousandsSeparator
	 * @param decimalSeparator
	 * @return
	 */
	public BigDecimal getFormatedNumber(String number, Character thousandsSeparator, Character decimalSeparator)
			throws ParseException {

		DecimalFormatSymbols symbol = new DecimalFormatSymbols();

		if (thousandsSeparator != null) {
			symbol.setGroupingSeparator(thousandsSeparator);
		}

		if (decimalSeparator != null) {
			symbol.setDecimalSeparator(decimalSeparator);
		}

		if (number.contains("$")) {
			number = number.replace("\"$\" ", "");
		}

		DecimalFormat formatter = new DecimalFormat();
		formatter.setDecimalFormatSymbols(symbol);
		formatter.setParseBigDecimal(true);

		BigDecimal numeroFormateado = BigDecimal.ZERO;
		numeroFormateado = (BigDecimal) formatter.parse(number);
		return numeroFormateado;
	}

	/**
	 * Validate a number format
	 * 
	 * @param number
	 * @return
	 */
	public Boolean isValidNumber(String number) {
		return Pattern.matches(Constants.NUMBER_VALIDATIONS_PATTERN, number);
	}

	/**
	 * Given the name of a field, it returns the same string but the first letter
	 * capitalized.
	 * 
	 * @param fieldName
	 * @return
	 */
	public String normalizeFieldName(String fieldName) {
		return fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
	}

	/**
	 * Given the name of a getter method returns the name of the attribute.
	 * 
	 * @param getterMethodName
	 * @return
	 */
	public String getFieldName(String getterMethodName) {
		if (getterMethodName.equals("getId")) {
			return "id";
		}
		return getterMethodName.substring(3, 4).toLowerCase() + getterMethodName.substring(4);

	}

	/**
	 * Method to get the IP of the application server
	 * 
	 * @return
	 */
	public String getIPAddress() {

		FacesContext ct = FacesContext.getCurrentInstance();

		if (ct != null) {
			HttpServletRequest hsr = (HttpServletRequest) ct.getExternalContext().getRequest();
			return hsr.getRemoteAddr();
		}

		String ipAddr;
		try {
			InetAddress addr = InetAddress.getLocalHost();
			ipAddr = addr.getHostAddress();
			return ipAddr;
		} catch (UnknownHostException e) {
			logger.error("Error getting the server ip", e);
			return new String();
		}
	}

	public String getUser() {

		FacesContext ct = FacesContext.getCurrentInstance();
		if (ct != null) {
			HttpServletRequest hsr = (HttpServletRequest) ct.getExternalContext().getRequest();
			return (String) hsr.getSession().getAttribute("USERNAME_LOGGED");
		}

		return USER_SYSTEM;
	}

	/**
	 * @param str
	 * @return
	 */
	public String getUpperCase(String str) {

		Integer pos = 0;

		Integer length = str.toCharArray().length;

		for (Character ch : str.toCharArray()) {
			if (Character.isUpperCase(ch)) {
				str = str.substring(0, pos) + "_" + str.substring(pos++, length);
				length++;
			}
			pos++;
		}

		return str.toUpperCase();
	}

	/**
	 * @param str
	 * @return
	 */
	public String getLowerCase(String str) {

		StringBuilder name = new StringBuilder(str.toLowerCase());

		Integer pos = 0;

		for (Character ch : name.toString().toCharArray()) {
			if (ch == '_') {
				char charPos = name.charAt(pos + 1);
				name.setCharAt(pos + 1, Character.toUpperCase(charPos));
			}
			pos++;
		}

		return name.toString().replace("_", "");

	}

	/**
	 * @param email
	 * @return
	 */
	public Boolean isValidEmail(String email) {
		return Pattern.matches(Constants.PATTERN_EMAIL, email);
	}

	/**
	 * Given an alphanumeric string, valid if it is well formed
	 * 
	 * @param alphanumeric
	 * @return
	 */
	public Boolean isValidAlphanumeric(String alphanumeric) {
		return Pattern.matches(Constants.PATTERN_ALPHANUMERIC, alphanumeric);
	}

	/**
	 * Clona una lista de entidades
	 * 
	 * @param listaDatos
	 * @return
	 */
	public List<? extends EntityBase> cloneList(List<? extends EntityBase> data) {
		List<EntityBase> dataClone = new ArrayList<EntityBase>();

		for (EntityBase entity : data) {
			dataClone.add((EntityBase) entity.clone());
		}

		return dataClone;
	}

	/**
	 * @param data
	 * @return
	 */
	public Map<Long, EntityBase> convertToMap(List<? extends EntityBase> data) {
		Map<Long, EntityBase> map = new HashMap<Long, EntityBase>();

		for (EntityBase entity : data) {
			map.put(entity.getId(), entity);
		}

		return map;
	}

	/**
	 * @param date
	 * @param fieldCalendar
	 * @param amount
	 * @return
	 */
	public Calendar addUnitsDate(Date date, int fieldCalendar, int amount) {
		Calendar cl = Calendar.getInstance();
		cl.setTime(date);
		cl.add(fieldCalendar, amount);
		return cl;
	}

	/**
	 * Normalize string for search.
	 *
	 * @param searchOtNumber
	 *            the search ot number
	 * @return the string
	 */
	public static String normalizeStringForSearch(String searchOtNumber) {
		return StringUtils.replace(searchOtNumber, WILDCARD_SEARCH_STRING, WILDCARD_LIKE_SQL);
	}

	public static Header getSOAPHeader(String userName, String password) throws Exception {
		String nsSecurity = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd";
		String passwordType = "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText";
		String authPrefix = "wss";

		// Setting WS security configurations
		SOAPFactory soapFactory = SOAPFactory.newInstance();
		SOAPElement security = soapFactory.createElement("Security", authPrefix, nsSecurity);
		SOAPElement uToken = soapFactory.createElement("UsernameToken", authPrefix, nsSecurity);
		SOAPElement username = soapFactory.createElement("Username", authPrefix, nsSecurity);
		username.addTextNode(userName);

		SOAPElement pass = soapFactory.createElement("Password", authPrefix, nsSecurity);
		pass.addAttribute(new QName("Type"), passwordType);
		pass.addTextNode(password);

		uToken.addChildElement(username);
		uToken.addChildElement(pass);
		security.addChildElement(uToken);

		return Headers.create(security);
	}
}