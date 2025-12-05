package com.millicom.rm.files;

import java.math.BigDecimal;
import java.text.ParseException;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.enums.EnumDataType;
import com.millicom.rm.api.enums.EnumHourFormat;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * Class containing methods needed to validate strings of different data types
 * 
 * @author gquinones
 * 
 */
public class FieldValidatorUtil {

	/**
	 * Objeto que guardar� los errores y generar� el archivo de errores
	 */
	private ErrorFileGenerator errorFileGenerator;

	/**
	 * Clase que implementa varias utilidades para realizar validaciones
	 */
	private RMUtil coreUtil = RMUtil.getInstance();

	private FieldConverterUtil fieldConverter = FieldConverterUtil.getInstance();
	
	
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(FieldValidatorUtil.class);

	public FieldValidatorUtil(ErrorFileGenerator errorFileGenerator) {
		this.errorFileGenerator = errorFileGenerator;
	}

	/**
	 * Procedimiento que valida si un field es requerido y agrega el mensaje correspondiente al archivo de excepciones
	 * 
	 * @param esRequerido
	 * @param atributoObjetivo
	 * @param field
	 * @param rowNumber
	 * @return
	 */
	public Boolean validateRequiredField(FieldConfiguration fieldConfiguration, String field, Integer rowNumber) {
		if(fieldConfiguration.getIsRequiredEmpty() == null){
			fieldConfiguration.setIsRequiredEmpty(Boolean.FALSE);
		}
		if (fieldConfiguration.getIsRequired()
				&& (field == null || field.equals(Constants.EMPTY_STRING) && !fieldConfiguration.getIsRequiredEmpty())) {
			// adds international error message to error file
			errorFileGenerator.addError("message.error.fileUpload.requiredField", new Object[] {
					fieldConfiguration.getMappedAttribute(), rowNumber });
			return Boolean.FALSE;
		}
		return Boolean.TRUE;
	}

	/**
	 * Procedimiento que valida la longitud m�nima y m�xima de un field y agrega el mensaje correspondiente al archivo
	 * de excepciones
	 * 
	 * @param minimo
	 * @param fieldLength
	 * @param field
	 * @param rowNumber
	 * @return
	 */
	public Boolean validateFieldLength(FieldConfiguration fieldConfiguration, Integer fieldLength, Integer rowNumber) {	
		
		if (!fieldConfiguration.getIsRequired() && fieldLength == 0) {
			return true;
		} else
			if (fieldLength < fieldConfiguration.getMinimumSize()) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.minimumSize", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber, fieldConfiguration.getMinimumSize() });
				return false;
			} else
				if (fieldLength > fieldConfiguration.getMaximumSize()) {
					// adds international error message to error file
					errorFileGenerator
							.addError("message.error.fileUpload.maximumSize",
									new Object[] { fieldConfiguration.getMappedAttribute(), rowNumber,
											fieldConfiguration.getMaximumSize() });
					return false;
				}
		return true;
	}

	/**
	 * Procedimiento que valida si una cadena es un caracter valido
	 * 
	 * @param minimo
	 * @param fieldLength
	 * @param field
	 * @param rowNumber
	 * @return
	 */
	public Boolean validateCharacter(FieldConfiguration fieldConfiguration, Integer fieldLength, Integer rowNumber) {
		if (!fieldConfiguration.getIsRequired() && fieldLength == 0) {
			return true;
		} else
			if (fieldLength != 1) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.character", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
				return false;
			}
		return true;
	}

	/**
	 * Procedimiento que valida el valor de un field l�gico y agrega el mensaje correspondiente al archivo de
	 * excepciones
	 * 
	 * @param fieldConfiguration
	 * @param field
	 * @param rowNumber
	 * @return
	 */
	public Boolean validateLogicalField(FieldConfiguration fieldConfiguration, String field, Integer rowNumber) {

		if (!fieldConfiguration.getIsRequired() && field.equals("")) {
			return true;
		} else
			if (fieldConverter.getBooleanValue(field) == null) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.logicalField", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
				return false;
			}

		return true;
	}

	/**
	 * Se valida que el formato de la fecha sea aaaa/mm/dd y se agrega el mensaje correspondiente al archivo de
	 * excepciones
	 * 
	 * Si la fecha pasa la validaci�n de formato: - Se valida 1900 <= a�o <= 3000 - Se valida 1 <= mes <= 12 - Se valida
	 * 1 <= d�a <= 31 - Se valida que la fecha sea una fecha v�lida en el calendario
	 * 
	 * @param fieldConfiguration
	 * @param field
	 * @param rowNumber
	 * @return
	 * @throws ParseException
	 */
	public Boolean validateDateField(FieldConfiguration fieldConfiguration, String field, Integer rowNumber)
			throws ParseException {

		if (!coreUtil.validateDateFormat(field)) {
			// adds international error message to error file
			errorFileGenerator.addError("message.error.fileUpload.dateFormat",
					new Object[] { fieldConfiguration.getMappedAttribute(), rowNumber });
			return false;
		}
		boolean validation = true;
		if (!field.equals(Constants.EMPTY_STRING)) {
			// validate year
			if (!coreUtil.isValidYearNumber(Integer.parseInt(field.substring(0, 4)))) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.yearFormat", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
				validation = Boolean.FALSE;
			}
			// validate month
			if (!coreUtil.isValidMonthNumber(Integer.parseInt(field.substring(5, 7)))) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.monthFormat", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
				validation = Boolean.FALSE;
			}
			// validate day
			if (!coreUtil.isValidDayNumber(Integer.parseInt(field.substring(8, 10)))) {
				// Se agrega el mensaje internacionalizado al archivo de excepciones
				errorFileGenerator.addError("message.error.fileUpload.dayFormat", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
				validation = Boolean.FALSE;
			}
			// validate calendar date
			if (validation && coreUtil.dateFormat(field) == null) {
				// Se agrega el mensaje internacionalizado al archivo de excepciones
				errorFileGenerator.addError("message.error.fileUpload.calendarDate", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
				validation = Boolean.FALSE;
			}
		}
		return validation;
	}

	/**
	 * Se valida que el formato de la hora sea hh:mm y se agrega el mensaje correspondiente al archivo de errores
	 * 
	 * Si la fecha pasa la validaci�n de formato: - Se valida que 1 <= hora <= 12 (Formato 12 horas) - Se valida que 0
	 * <= hora < 24 (Formato 24 horas) - Se valida que 0 <= minuto <= 59
	 * 
	 * @param fieldConfiguration
	 * @param field
	 * @param rowNumber
	 * @return
	 */
	public Boolean validateHourField(FieldConfiguration fieldConfiguration, String field, Integer rowNumber) {

		// flags to check hour format
		Boolean validate12Hour = Boolean.TRUE;
		Boolean validate24Hour = Boolean.TRUE;

		if (!coreUtil.validateHour12Format(field)) {
			validate12Hour = Boolean.FALSE;
		}
		if (!coreUtil.validateHour24Format(field)) {
			validate24Hour = Boolean.FALSE;
		}

		if (!fieldConfiguration.getIsRequired() && field.equals("")) {
			validate12Hour = Boolean.TRUE;
			validate24Hour = Boolean.TRUE;
		}

		if (!validate12Hour && !validate24Hour) {
			// adds international error message to error file
			errorFileGenerator.addError("message.error.fileUpload.hourFormat",
					new Object[] { fieldConfiguration.getMappedAttribute(), rowNumber });
		}

		// checks for valid date
		if (!field.equals(Constants.EMPTY_STRING)) {
			if (validate12Hour) {
				if (!coreUtil.isValidHourNumber(Integer.parseInt(field.substring(0, 2)), EnumHourFormat.TWELVE_HOURS)) {
					// adds international error message to error file
					errorFileGenerator.addError("message.error.fileUpload.hourFormat12", new Object[] {
							fieldConfiguration.getMappedAttribute(), rowNumber });
					validate12Hour = Boolean.FALSE;
				}
			}
			if (validate24Hour) {
				if (!coreUtil.isValidHourNumber(Integer.parseInt(field.substring(0, 2)),
						EnumHourFormat.TWENTY_FOUR_HOURS)) {
					// adds international error message to error file
					errorFileGenerator.addError("message.error.fileUpload.hourFormat24", new Object[] {
							fieldConfiguration.getMappedAttribute(), rowNumber });
					validate24Hour = Boolean.FALSE;
				}
			}
			if (validate12Hour || validate24Hour) {
				if (!coreUtil.isValidMinuteNumber(Integer.parseInt(field.substring(3, 5)))) {
					// adds international error message to error file
					errorFileGenerator.addError("message.error.fileUpload.minuteFormat", new Object[] {
							fieldConfiguration.getMappedAttribute(), rowNumber });
					validate12Hour = Boolean.FALSE;
					validate24Hour = Boolean.FALSE;
				}
			}
		}
		return validate12Hour || validate24Hour;
	}

	/**
	 * Se valida que el formato de la fecha con hora sea aaaa/mm/dd hh:mm[am|pm] y se agrega el mensaje correspondiente
	 * al archivo de errores Se realizan las validaciones para la parte de fecha por separado Se realizan las
	 * validaciones para la parte de hora por separado
	 * 
	 * @param fieldConfiguration
	 * @param field
	 * @param rowNumber
	 * @return
	 * @throws ParseException
	 */
	public Boolean validateDateAndHourField(FieldConfiguration fieldConfiguration, String field, Integer rowNumber)
			throws ParseException {

		Boolean validation = Boolean.TRUE;

		if (!(coreUtil.validateDateHour12Format(field) || coreUtil.validateDateHour24Format(field))) {
			validation = Boolean.FALSE;
		}
		if (!fieldConfiguration.getIsRequired() && field.equals("")) {
			validation = Boolean.TRUE;
		}
		if (!validation) {
			// adds international error message to error file
			errorFileGenerator.addError("message.error.fileUpload.dateHourFormat", new Object[] {
					fieldConfiguration.getMappedAttribute(), rowNumber });
		}
		if (validation && !field.equals(Constants.EMPTY_STRING)) {
			// checks date
			validation = validateDateField(fieldConfiguration, field.substring(0, 10), rowNumber);
			// checks hour
			validation = validateHourField(fieldConfiguration, field.substring(11), rowNumber);
		}
		return validation;
	}

	/**
	 * Se valida que el field corresponda a un n�mero entero y se agrega el mensaje correspondiente al archivo de
	 * errores
	 * 
	 * @param fieldConfiguration
	 * @param field
	 * @param rowNumber
	 * @return
	 */
	public Boolean validateIntegerNumericField(FieldConfiguration fieldConfiguration, String field, Integer rowNumber) {

		Boolean validacion = Boolean.TRUE;
		
		try{
			field = BigDecimal.valueOf(Double.valueOf(field)).toPlainString();
		}catch(Exception e){
			LOGGER.error("Error validating field", e);
			validacion = Boolean.FALSE;
		}
			
		if (field.contains("$")) {
			field = field.replace("\"$\" ", "");
		}
		
		if (field.contains(".0")) {
			field = field.replace(".0", "");
		}	

		if (!coreUtil.isValidIntegerNumber(field)) {
			validacion = Boolean.FALSE;
		}
		if (!fieldConfiguration.getIsRequired() && field.equals("")) {
			validacion = Boolean.TRUE;
		}
		if (!validacion) {
			if (EnumDataType.LONG.equals(fieldConfiguration.getDataType())) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.integer", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
			}
		}
		if (validacion && !field.equals(Constants.EMPTY_STRING)) {
			if(fieldConfiguration.getMaximumIntegers() != null){
				if (fieldConfiguration.getMaximumIntegers() < (field.charAt(0) == '-' ? field
						.length() - 1 : field.length())) {
					// adds international error message to error file
					errorFileGenerator.addError("message.error.fileUpload.maxIntegers", new Object[] {
							fieldConfiguration.getMappedAttribute(), rowNumber, fieldConfiguration.getMaximumIntegers() });
					validacion = Boolean.FALSE;
				}
			}
			
			if (fieldConverter.getIntegerNumber(field) == null) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.thousandSeparator", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
				validacion = Boolean.FALSE;
			}
		}
		return validacion;
	}

	/**
	 * Se valida que el field corresponda a un n�mero real y se agrega el mensaje correspondiente al archivo de errores
	 * 
	 * @param fieldConfiguration
	 * @param field
	 * @param rowNumber
	 * @return
	 * @throws ParseException
	 */
	public Boolean validateRealNumericField(FieldConfiguration fieldConfiguration, String field, Integer rowNumber)
			throws ParseException {
		Boolean validation = Boolean.TRUE;
		Character thousandSeparator = fieldConfiguration.getRowConfiguration().getThousandSeparator();
		Character decimalSeparator = fieldConfiguration.getRowConfiguration().getDecimalSeparator();

		if (StringUtils.isEmpty(field)) {
			return Boolean.FALSE;
		}

		if (decimalSeparator != null && field.startsWith(decimalSeparator.toString())) {
			field = field.replace(decimalSeparator.toString(), "0" + decimalSeparator.toString());
		}

		BigDecimal number = RMUtil.getInstance().getFormatedNumber(field, thousandSeparator, decimalSeparator);

		if (number != null) {

			String decimalPart = "";
			// gets tokens list from field string
			String[] tokenList = field.split("\\"
					+ fieldConfiguration.getRowConfiguration().getDecimalSeparator().toString());

			if (tokenList.length > 2) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.oneDecimalSeparator", new Object[] {
						fieldConfiguration.getMappedAttribute(), rowNumber });
				validation = Boolean.FALSE;
			} else {
				// checks for negative number
				int tokenValidator = tokenList[0].equals("-") ? 1 : 0;

				// checks integer part
				if (!validateIntegerNumericField(
						fieldConfiguration,
						fieldConfiguration.getRowConfiguration().getThousandSeparator() == null ? tokenList[0]
								: tokenList[tokenValidator].replace(fieldConfiguration.getRowConfiguration()
										.getThousandSeparator().toString(), ""), rowNumber)) {
					validation = Boolean.FALSE;
				}
				// takes decimal part to evaluate later -- 1 + tokenValidator when the decimal numbres is negative
				if (tokenList.length > (1 + tokenValidator)) {
					decimalPart = tokenList[1];
					// checks for only n
					if (!coreUtil.isValidIntegerNumber(decimalPart)) {
						validation = Boolean.FALSE;
					}
				}
			}
			if (!fieldConfiguration.getIsRequired() && field.equals("")) {
				validation = Boolean.TRUE;
			}
			if (!validation) {
				// adds international error message to error file
				errorFileGenerator.addError("message.error.fileUpload.real",
						new Object[] { fieldConfiguration.getMappedAttribute(), rowNumber });
			}
			if (validation && !field.equals("")) {
				if (fieldConfiguration.getMaximumDecimals() < decimalPart.length()) {
					// adds international error message to error file
					errorFileGenerator.addError(
							"message.error.fileUpload.thousandSeparator.maxDecimals",
							new Object[] { fieldConfiguration.getMappedAttribute(), rowNumber,
									fieldConfiguration.getMaximumDecimals() });
					validation = Boolean.FALSE;
				}
			}

		} else {
			errorFileGenerator.addError("message.error.fileUpload.real",
					new Object[] { fieldConfiguration.getMappedAttribute(), rowNumber });
			validation = Boolean.FALSE;
		}
		return validation;
	}
}
