package com.millicom.rm.files.loader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.millicom.rm.api.exceptions.TechnicalException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.util.DataStreamUtil;
import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.files.ErrorFileGenerator;
import com.millicom.rm.files.FieldValidatorUtil;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.RowData;
import com.millicom.rm.files.exceptions.FileProcessingException;

/**
 * 
 * @author gquinones
 * 
 */
public class LoaderExcelFile extends LoaderFile {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(LoaderExcelFile.class);

	/**
	 * @param errorFileGenerator
	 */
	LoaderExcelFile(ErrorFileGenerator errorFileGenerator) {
		super(errorFileGenerator);
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.files.loader.LoaderFile#validateAndLoadData(java.io.File, java.util.Map, java.util.List)
	 */
	@Override
	public List<MappedFileClassBase> validateAndLoadData(File file,
			Map<RowConfiguration, List<FieldConfiguration>> rowFieldConfiguration,
			List<RowConfiguration> rowConfiguration) throws FileProcessingException {

		fieldValidatorUtil = new FieldValidatorUtil(errorFileGenerator);
		
		// gets the excel book
		XSSFWorkbook book = loadFile(file);

		// gets the map with row data by configuration
		HashMap<RowConfiguration, List<RowData>> mapSeparatedData = getMapRows(rowConfiguration, book);

		// creates the return list
		List<MappedFileClassBase> objects = new ArrayList<MappedFileClassBase>();

		// validates the rows by configuration
		for (Entry<RowConfiguration, List<RowData>> data : mapSeparatedData.entrySet()) {
			validateAndLoadDataRow(data.getKey(), data.getValue(), objects, rowFieldConfiguration.get(data.getKey()));
		}

		// if errors throws the exception
		if (errorFileGenerator.errors()) {
			// closes the book
			
			throw new FileProcessingException("Errors loading the file", errorFileGenerator);
		}
		return objects;
	}

	/**
	 * 
	 * @param file
	 */
	private XSSFWorkbook loadFile(File file) {
		FileInputStream fis = null;
		try {
			fis = new FileInputStream(file);
			return new XSSFWorkbook (fis);
		} catch (IOException e) {
			logger.error("Error loading the file", e);
			return null;
		}finally{
			DataStreamUtil.closeFileInputStreamm(fis);
		}
	}

	/**
	 * 
	 * @param rowConfigurationList
	 * @param hoja
	 * @return
	 */
	private HashMap<RowConfiguration, List<RowData>> getMapRows(List<RowConfiguration> rowConfigurationList,
			Workbook book) {

		HashMap<RowConfiguration, List<RowData>> mapRows = new HashMap<RowConfiguration, List<RowData>>();

		// Iterate the list
		for (RowConfiguration rowConfig : rowConfigurationList) {

			// gets the sheet number
			int sheetNumber = ((RowConfiguration) rowConfig.clone()).getSheetNumber();
			Sheet sheet = book.getSheetAt(sheetNumber - 1);

			// checks the file has the minimum rows number to evaluate
			if (rowConfig.getStartRowNumber() > sheet.getLastRowNum()) {
				errorFileGenerator.addError("message.error.fileUpload.rowsDifferentConfigurationAmount",
						new Object[] { sheet.getLastRowNum(), rowConfig.getName(), rowConfig.getStartRowNumber() });
			} else
				if (rowConfig.getFinalRowNumber() != null && rowConfig.getFinalRowNumber() > sheet.getLastRowNum()) {
					errorFileGenerator.addError("message.error.fileUpload.rowsDifferentConfigurationAmount",
							new Object[] { sheet.getLastRowNum(), rowConfig.getName(), rowConfig.getFinalRowNumber() });
				} else {
					// gets the row list for the configurations
					List<Row> rowConfigList = getRowList(sheet, rowConfig.getStartRowNumber() - 1,
							rowConfig.getFinalRowNumber() != null ? rowConfig.getFinalRowNumber() : sheet.getLastRowNum());
					// turns the rows into rowdata list
					List<RowData> rowDataList = getRowDataList(rowConfigList, rowConfig.getStartRowNumber());
					// fills the map with key row configuration and value: row data list
					mapRows.put(rowConfig, rowDataList);
				}
		}
		return mapRows;
	}

	/**
	 * 
	 * @param sheet
	 * @param begin
	 * @param end
	 * @return
	 */
	private List<Row> getRowList(Sheet sheet, Integer begin, Integer end) {
		List<Row> subRows = new ArrayList<Row>();
		
		for (int i = begin; i <= end; i++) {
			subRows.add(sheet.getRow(i));
		}
		return subRows;
	}

	/**
	 * 
	 * @param cellList
	 * @param rowNumber
	 * @return
	 */
	private List<RowData> getRowDataList(List<Row> cellList, Integer rowNumber) {
		List<RowData> rowDataList = new ArrayList<RowData>();
		
		// iterate the fields list
		for (Row fila : cellList) {
			// gets the object for the row and adds to the return list
			
			if(fila != null){
				rowDataList.add(getRowData(fila, rowNumber++));				
			}
		}
		return rowDataList;
	}

	/**
	 * 
	 * @param numeroFila
	 * @param row
	 * @return
	 */
	private RowData getRowData(Row row, Integer numeroFila) {
		List<String> data = new ArrayList<String>();
		DataFormatter formatter = new DataFormatter();
			
        for (int i= row.getFirstCellNum() ; i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);                
			if(cell != null && StringUtils.isNotEmpty(formatter.formatCellValue(cell))){
				data.add(formatter.formatCellValue(cell));
			}
            
		}
		return new RowData(numeroFila, data);
	}

	/**
	 * 
	 * @param rowConfiguration
	 * @param separatedDataRow
	 * @return
	 * @throws FileProcessingException
	 */
	private void validateAndLoadDataRow(RowConfiguration rowConfiguration, List<RowData> separatedDataRow,
			List<MappedFileClassBase> objects, List<FieldConfiguration> fieldsConfirgurations)
			throws FileProcessingException {

		Class<?> objectiveClass = null;
		try {
			objectiveClass = Class.forName(rowConfiguration.getMappedFileClass().getImplClass());
		} catch (ClassNotFoundException e) {
			logger.error("Error instantiating objective class", e);
			throw new TechnicalException("Error instantiating objective class: " + rowConfiguration.getMappedFileClass(), e);
		}

		// iterate the rows
		for (int i = 0; i < separatedDataRow.size(); i++) {
			// gets the data of the row to evaluate
			List<String> separatedFieldsList = separatedDataRow.get(i).getData();
			// checks the amount of fields configurations equals to the amount of fields to evaluate
			if (separatedFieldsList.size() >= fieldsConfirgurations.size()) {
				HashMap<String, Object> fieldsInformation = new HashMap<String, Object>();

				// iterates the fields of the row
				for (int j = 0; j < fieldsConfirgurations.size(); j++) {
					// validate the field
					int column = ((FieldConfiguration) fieldsConfirgurations.get(j).clone()).getProcessingOrder();
					super.validateAndLoadField(fieldsConfirgurations.get(j),
							separatedFieldsList.get(column - 1).trim(), separatedDataRow.get(i).getRowNumber(),
							fieldsInformation);
				}

				MappedFileClassBase object = (MappedFileClassBase) ReflectionUtil.getInstance().getNewObjectWithData(
						objectiveClass, fieldsInformation);
				// sets row number
				object.setRowNumber(separatedDataRow.get(i).getRowNumber());
				// adds a new object to the list with the validated fields
				objects.add(object);
			} else {
				errorFileGenerator.addError("message.error.fileUpload.fieldsDifferentConfigurationAmount",
						new Object[] { separatedDataRow.get(i).getRowNumber(), separatedFieldsList.size(),
								fieldsConfirgurations.size() });
			}
		}
	}
}
