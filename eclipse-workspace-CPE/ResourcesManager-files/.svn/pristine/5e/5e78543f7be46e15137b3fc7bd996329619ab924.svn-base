package com.millicom.rm.files.loader;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.millicom.rm.api.exceptions.TechnicalException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.DataStreamUtil;
import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.files.ErrorFileGenerator;
import com.millicom.rm.files.FieldValidatorUtil;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.RowData;
import com.millicom.rm.files.exceptions.FileProcessingException;

/**
 * Loader delimited file
 * 
 * @author gquinones
 * 
 */
public class LoaderDelimitedFile extends LoaderFile {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(LoaderDelimitedFile.class);

	/**
	 * @param errorFileGenerator
	 */
	LoaderDelimitedFile(ErrorFileGenerator errorFileGenerator) {
		super(errorFileGenerator);
	}

	/**
	 * Metodo que carga las filas de un archivo en una lista de strings
	 * 
	 * @param file
	 */
	private List<String> loadFile(File file) {
		List<String> rows = new ArrayList<String>();

		FileReader fr = null;
		BufferedReader br = null;

		try {
			// creates a FileReader to load the file into the memory
			fr = new FileReader(file);

			// creates BufferedReader, to iterate the rows of the file
			br = new BufferedReader(fr);

			// iterates the file line by line, adding each line into de String list
			String line = br.readLine();
			while (line != null) {
				line = line.trim();
				if (!line.equals("")) {
					rows.add(line);
				}
				line = br.readLine();
			}
			return rows;
		} catch (Exception e) {
			logger.error("Errors reading the file", e);
			return Collections.emptyList();
		} finally {
			// closes the streams
			DataStreamUtil.closeBufferedReader(br);
			DataStreamUtil.closeBufferedReader(br);
		}
	}

	/**
	 * Funci�n que retorna un objeto tipo DatosFila con el n�mero de fila dado y la cadena datos convertida en una lista
	 * de String
	 * 
	 * @param rowNumber
	 * @param data
	 * @param delim
	 * @return
	 */
	private RowData getRowData(String data, String delim, Integer rowNumber) {

		List<String> dataList = new ArrayList<String>();
		if (!data.equals(Constants.EMPTY_STRING)) {
			// fills the fields list for the return object
			String newData = fillEmptyFieldOnRows(data, delim);
			for (String d : newData.split("\\" + delim)) {
				dataList.add(d);
			}
			// adds a new empty field if the las character is a delim
			if (data.charAt(data.length() - 1) == delim.charAt(0)) {
				dataList.add("");
			}
		}
		return new RowData(rowNumber, dataList);
	}

	/**
	 * Funci�n que retorna una lista de objetos con los campos identificados seg�n el delimitador (delim)
	 * 
	 * @param dataList
	 * @param delim
	 * @param rowNumber
	 * @return
	 */
	private List<RowData> getRowDataList(List<String> dataList, String delim, Integer rowNumber) {

		List<RowData> rowDataList = new ArrayList<RowData>();

		// iterate the list with the fields of the row
		for (String row : dataList) {
			// gets the object for the row and adds it to the return list
			rowDataList.add(getRowData(row, delim, rowNumber++));
		}
		return rowDataList;
	}

	/**
	 * Funci�n que retorna un mapa con clave: RowConfiguration y valor: List<DatosFila> Se obtienen todas las filas del
	 * archivo cargadas en el mapa seg�n su configuraci�n
	 * 
	 * @param rowConList
	 * @param rowsWithOutSplit
	 * @return
	 */
	private HashMap<RowConfiguration, List<RowData>> getMapRows(List<RowConfiguration> rowConList,
			List<String> rowsWithOutSplit) {

		HashMap<RowConfiguration, List<RowData>> mapRows = new HashMap<RowConfiguration, List<RowData>>();

		// iterate the configurations list
		for (RowConfiguration rowConfig : rowConList) {
			// checks if the file has the necessary number of rows
			if (rowConfig.getStartRowNumber() > rowsWithOutSplit.size()) {
				errorFileGenerator.addError("message.error.fileUpload.rowsDifferentConfigurationAmount",
						new Object[] { rowsWithOutSplit.size(), rowConfig.getName(), rowConfig.getStartRowNumber() });
			} else
				if (rowConfig.getFinalRowNumber() != null && rowConfig.getFinalRowNumber() > rowsWithOutSplit.size()) {
					errorFileGenerator
							.addError("message.error.fileUpload.rowsDifferentConfigurationAmount", new Object[] {
									rowsWithOutSplit.size(), rowConfig.getName(), rowConfig.getFinalRowNumber() });
				} else {
					// gets the specific rows list with the configuration
					List<String> rowConfigurations = new ArrayList<String>(rowsWithOutSplit.subList(
							rowConfig.getStartRowNumber() - 1,
							rowConfig.getFinalRowNumber() != null ? rowConfig.getFinalRowNumber() : rowsWithOutSplit
									.size()));
					// converts the String rows into RowData
					List<RowData> rowDataList = getRowDataList(rowConfigurations, rowConfig.getCharacterSeparator()
							.toString(), rowConfig.getStartRowNumber());
					// Fills the map of rows with key: RowConfiguration and value: rowDataList
					mapRows.put(rowConfig, rowDataList);
				}
		}
		return mapRows;
	}

	/**
	 * Procedimiento que realiza las validaciones de negocio para una lista de filas (datosFila) obteniendo la lista de
	 * configuraciones de campo para la configuraci�n de fila (cf)
	 * 
	 * @param rowConfig
	 * @param separatedRowData
	 * @return
	 * @throws FileProcessingException
	 * @throws ParseException
	 */
	private void validateAndLoadRowData(RowConfiguration rowConfig, List<RowData> separatedRowData,
			List<MappedFileClassBase> objects, List<FieldConfiguration> fieldsConfigurations)
			throws FileProcessingException {

		Class<?> objectClass = null;
		try {
			objectClass = Class.forName(rowConfig.getMappedFileClass().getImplClass());
		} catch (ClassNotFoundException e) {
			logger.error("Error instantiating objective class", e);
			throw new TechnicalException("Error instantiating objective class: " + rowConfig.getMappedFileClass());
		}
		// Iterate the rows
		for (int i = 0; i < separatedRowData.size(); i++) {
			// gets the data from the row to evaluate
			List<String> separatedFieldList = separatedRowData.get(i).getData();
			// checks the amount of fields configurations equals to the amount of fields to evaluate
			if (separatedFieldList.size() >= fieldsConfigurations.size()) {
				HashMap<String, Object> fieldInformation = new HashMap<String, Object>();
				// iterate the fields on the row
				for (int j = 0; j < fieldsConfigurations.size(); j++) {
					// validate the fields
					int column = ((FieldConfiguration) fieldsConfigurations.get(j).clone()).getProcessingOrder();
					super.validateAndLoadField(fieldsConfigurations.get(j), separatedFieldList.get(column - 1).trim(),
							separatedRowData.get(i).getRowNumber(), fieldInformation);
				}
				MappedFileClassBase object = (MappedFileClassBase) ReflectionUtil.getInstance().getNewObjectWithData(
						objectClass, fieldInformation);
				// sets the row number
				object.setRowNumber(separatedRowData.get(i).getRowNumber());
				// adds a new object to the row with validated fields
				objects.add(object);
			} else {
				// if the value of the last column in on the row it is empty, sets '-' to save on the data base
				if (separatedFieldList.size() == fieldsConfigurations.size() - 1) {
					HashMap<String, Object> fieldInformation = new HashMap<String, Object>();
					// iterate the fields of the row
					for (int j = 0; j < fieldsConfigurations.size(); j++) {
						// if the element not equals to the las column validate the column data
						if (j != fieldsConfigurations.size() - 1) {
							// validate the field
							int column = ((FieldConfiguration) fieldsConfigurations.get(j).clone())
									.getProcessingOrder();
							super.validateAndLoadField(fieldsConfigurations.get(j), separatedFieldList.get(column - 1)
									.trim(), separatedRowData.get(i).getRowNumber(), fieldInformation);
						} else {
							// if the value of the last column in on the row it is empty, sets '-' to save on the data
							// base
							// validate the field
							super.validateAndLoadField(fieldsConfigurations.get(j), "-", separatedRowData.get(i)
									.getRowNumber(), fieldInformation);
						}
					}
					MappedFileClassBase objeto = (MappedFileClassBase) ReflectionUtil.getInstance()
							.getNewObjectWithData(objectClass, fieldInformation);
					// sets the row number
					objeto.setRowNumber(separatedRowData.get(i).getRowNumber());
					// add a new object to the list y validated fields
					objects.add(objeto);
				} else {
					errorFileGenerator.addError("message.error.fileUpload.fieldsDifferentConfigurationAmount",
							new Object[] { separatedRowData.get(i).getRowNumber(), separatedFieldList.size(),
									fieldsConfigurations.size() });
				}
			}
		}
	}

	/**
	 * Metodo que busca los espacios vacios de una fila y los reemplaza por guiones
	 * 
	 * @param fila
	 * @param delim
	 * @return
	 */
	private String fillEmptyFieldOnRows(String fila, String delim) {

		Pattern p = Pattern.compile("(\\" + delim + ")(\\" + delim + ")");

		Matcher m = p.matcher(fila);
		StringBuffer sb = new StringBuffer();
		boolean result = m.find();

		if (result) {
			while (result) {
				m.appendReplacement(sb, m.group(1) + "-" + m.group(2));
				result = m.find();
			}
			m.appendTail(sb);
			logger.debug(sb.toString());

			Matcher m2 = p.matcher(sb.toString());

			if (m2.find()) {
				return fillEmptyFieldOnRows(sb.toString(), delim);
			}
			return sb.toString();
		}
		return fila;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.files.FileLoadProcessor#validateAndLoadData(java.io.File, java.util.Map, java.util.List)
	 */
	@Override
	public List<MappedFileClassBase> validateAndLoadData(File file,
			Map<RowConfiguration, List<FieldConfiguration>> rowFieldConfiguration,
			List<RowConfiguration> rowConfiguration) throws FileProcessingException {

		fieldValidatorUtil = new FieldValidatorUtil(errorFileGenerator);
		// Convert the file into an array of strings with the lines of the file
		List<String> filasSinSeparar = loadFile(file);

		// gets the map of RowData by configuration
		HashMap<RowConfiguration, List<RowData>> mapaDatosSeparados = getMapRows(rowConfiguration, filasSinSeparar);

		// creates the return list
		List<MappedFileClassBase> objetos = new ArrayList<MappedFileClassBase>();

		// validates rows by configuration
		for (Entry<RowConfiguration, List<RowData>> datos : mapaDatosSeparados.entrySet()) {
			validateAndLoadRowData(datos.getKey(), datos.getValue(), objetos, rowFieldConfiguration.get(datos.getKey()));
		}

		// if the file has errors throws the exception
		if (errorFileGenerator.errors()) {
			throw new FileProcessingException("Errors loading the file", errorFileGenerator);
		}
		return objetos;
	}
}