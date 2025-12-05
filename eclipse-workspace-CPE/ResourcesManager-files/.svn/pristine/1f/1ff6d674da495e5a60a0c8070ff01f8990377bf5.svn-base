package com.millicom.rm.files.loader;

import java.io.File;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.millicom.rm.api.enums.EnumDataType;
import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.files.ErrorFileGenerator;
import com.millicom.rm.files.FieldConverterUtil;
import com.millicom.rm.files.FieldValidatorUtil;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.exceptions.FileProcessingException;

/**
 * Global loader file
 * 
 * @author gquinones
 * 
 */
public abstract class LoaderFile implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	protected FieldConverterUtil fieldConverterUtil = FieldConverterUtil.getInstance();

	/**
	 * 
	 */
	protected FieldValidatorUtil fieldValidatorUtil;

	/**
	 *
	 */
	protected ErrorFileGenerator errorFileGenerator;

	/**
	 * 
	 * @param generadorArchivosError
	 */
	LoaderFile(ErrorFileGenerator errorFileGenerator) {
		this.errorFileGenerator = errorFileGenerator;
	}

	/**
	 * 
	 * @param configuracionFila
	 * @param file
	 * @return
	 * @throws FileProcessingException
	 */
	public abstract List<MappedFileClassBase> validateAndLoadData(File file,
			Map<RowConfiguration, List<FieldConfiguration>> rowFieldConfiguration,
			List<RowConfiguration> rowConfiguration) throws FileProcessingException;

	/**
	 * 
	 * @param fieldConfiguration
	 * @param field
	 * @param rowNumber
	 * @throws FileProcessingException
	 */
	protected void validateAndLoadField(FieldConfiguration fieldConfiguration, String field, Integer rowNumber,
			Map<String, Object> fieldList) throws FileProcessingException {

		// checks for the required fields
		if (fieldValidatorUtil.validateRequiredField(fieldConfiguration, field, rowNumber)) {

			if (fieldConfiguration.getDataType().equals(EnumDataType.STRING)) {			
				if (fieldValidatorUtil.validateFieldLength(fieldConfiguration, field.length(), rowNumber)) {
					fieldList.put(fieldConfiguration.getMappedAttribute(), field);
				}
			} else if (fieldConfiguration.getDataType().equals(EnumDataType.CHARACTER)) {
				if (fieldValidatorUtil.validateCharacter(fieldConfiguration, field.length(), rowNumber)) {
					fieldList.put(fieldConfiguration.getMappedAttribute(), field.equals("") ? field : field.charAt(0));
				}
			} else if (fieldConfiguration.getDataType().equals(EnumDataType.BOOLEAN)) {
				if (fieldValidatorUtil.validateLogicalField(fieldConfiguration, field, rowNumber)) {
					fieldList.put(fieldConfiguration.getMappedAttribute(), fieldConverterUtil.getBooleanValue(field));
				}
			} else if (fieldConfiguration.getDataType().equals(EnumDataType.DATE)) {

				SimpleDateFormat dateFormat = null;
				SimpleDateFormat generalFormat = new SimpleDateFormat("yyyy/MM/dd");

				if (field.matches("\\d{4}[- /.]\\d{2}[- /.]\\d{2}")) {
					dateFormat = new SimpleDateFormat("yyyy/MM/dd");

				} else if (field.matches("\\d{2}[- /.]\\d{2}[- /.]\\d{4}")) {
					dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				}

				else if (field.matches("\\d{2}[- /.]\\d{2}[- /.]\\d{2}")) {
					dateFormat = new SimpleDateFormat("dd/MM/yy");
				}

				else if (field.matches("\\d{4}[- /.]\\d{2}[- /.]\\d{2}\\s\\d{2}:\\d{2}")) {
					dateFormat = new SimpleDateFormat("yyyy/MM/dd hh:mm");
				}

				else if (field.matches("\\d{2}[- /.]\\d{2}[- /.]\\d{4}\\s\\d{2}:\\d{2}")) {
					dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm");
				}

				else if (field.matches("\\d{2}[- /.]\\d{2}[- /.]\\d{2}\\s\\d{2}:\\d{2}")) {
					dateFormat = new SimpleDateFormat("dd/MM/yy hh:mm");
				}

				else if (field.matches("\\d{4}[- /.]\\d{2}[- /.]\\d{2}\\s\\d{2}:\\d{2}:\\d{2}")) {
					dateFormat = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
				}

				else if (field.matches("\\d{2}[- /.]\\d{2}[- /.]\\d{4}\\s\\d{2}:\\d{2}:\\d{2}")) {
					dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
				}

				else if (field.matches("\\d{2}[- /.]\\d{2}[- /.]\\d{2}\\s\\d{2}:\\d{2}:\\d{2}")) {
					dateFormat = new SimpleDateFormat("dd/MM/yy hh:mm:ss");
				}

				try {
					
					if(dateFormat != null){
						
						Date date = dateFormat.parse(field);
						field = generalFormat.format(date);
						
						if (fieldValidatorUtil.validateDateField(fieldConfiguration, field, rowNumber)) {
							fieldList.put(fieldConfiguration.getMappedAttribute(), date);
						}
					}

				} catch (ParseException ex) {
					throw new FileProcessingException(ex.getMessage());
				}

			} else if (fieldConfiguration.getDataType().equals(EnumDataType.TIME)) {
				try {
					if (fieldValidatorUtil.validateHourField(fieldConfiguration, field, rowNumber)) {
						fieldList.put(fieldConfiguration.getMappedAttribute(), fieldConverterUtil.getHour(field));
					}
				} catch (ParseException pEx) {
					throw new FileProcessingException(pEx.getMessage());
				}

			} else if (fieldConfiguration.getDataType().equals(EnumDataType.TIMESTAMP)) {
				try {
					if (fieldValidatorUtil.validateDateAndHourField(fieldConfiguration, field, rowNumber)) {
						fieldList.put(fieldConfiguration.getMappedAttribute(),
								fieldConverterUtil.getsDateAndHour(field));
					}
				} catch (ParseException pEx) {
					throw new FileProcessingException(pEx.getMessage());
				}

			} else if (fieldConfiguration.getDataType().equals(EnumDataType.LONG) || fieldConfiguration.getDataType().equals(EnumDataType.INTEGER)) {

				if (fieldValidatorUtil.validateIntegerNumericField(fieldConfiguration, field, rowNumber)) {
					fieldList.put(fieldConfiguration.getMappedAttribute(), fieldConverterUtil.getIntegerNumber(field));
				}

			} else if (fieldConfiguration.getDataType().equals(EnumDataType.BIGDECIMAL)) {

				try {
					if (fieldValidatorUtil.validateRealNumericField(fieldConfiguration, field, rowNumber)) {
						fieldList.put(fieldConfiguration.getMappedAttribute(), fieldConverterUtil.getRealNumber(field,
								fieldConfiguration.getRowConfiguration().getThousandSeparator().charValue(),
								fieldConfiguration.getRowConfiguration().getDecimalSeparator().charValue()));
					}
				} catch (ParseException pEx) {
					throw new FileProcessingException(pEx.getMessage());
				}

			} else {
				// if the fields it is empty and is required, sets null
				fieldList.put(fieldConfiguration.getMappedAttribute(), null);
			}
		}
	}
}
