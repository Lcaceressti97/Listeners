package com.millicom.rm.ejb.manager.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import org.apache.commons.lang.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.millicom.rm.api.dto.Export;
import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumAttachmentType;
import com.millicom.rm.api.enums.EnumReturnType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.MethodData;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.DataStreamUtil;
import com.millicom.rm.api.util.ExportColumnOrder;
import com.millicom.rm.entity.annotation.AnnotationHelper;
import com.millicom.rm.entity.enums.EnumAsyncReportClasses;

/**
 * ExportDataModelUtil.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 13-jun-2016 18:05:45 2016
 */
public class ExportDataModelUtil implements Serializable {

	private static final String DATE_CELL_FORMAT = "dd/MM/yyyy HH:mm";

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine a Constant of logger. */
	private static final RMLogger logger = RMLoggerFactory.getLogger(ExportDataModelUtil.class);

	/** Attribute that determine a Constant of BUNDLE_PREFIX. */
	private static final String BUNDLE_PREFIX = "bundle";

	/** Attribute that determine fieldsExportList. */
	private ArrayList<Export> fieldsExportList;

	/**
	 * Gets the fields export.
	 *
	 * @param entity
	 *            the entity
	 * @return the fields export
	 */
	private ArrayList<Export> getFieldsExport(Class<?> entity) {

		fieldsExportList = new ArrayList<Export>();

		// Getting entity base get method
		List<MethodData> methodGetters = ReflectionUtil.getInstance().getMethodsFields(entity);

		List<Export> fieldsExport = new ArrayList<Export>();

		for (MethodData methodData : methodGetters) {

			// Getting field of get method
			Field fieldEntity = ReflectionUtil.getInstance().getField(entity, methodData.getFieldName());

			// If the field has foreign relations
			if (fieldEntity.getAnnotation(ManyToOne.class) != null
					|| fieldEntity.getAnnotation(OneToOne.class) != null) {

				// Evaluate if the report has columns with data from a foreign
				// key
				// related from another entity
				if (!AnnotationHelper.isComplexRelation(entity, fieldEntity.getName())) {
					// Create field to export
					Export fieldExport = new Export();
					fieldExport.setClassName(fieldEntity.getType().getName());
					fieldExport.setFieldNameBase(fieldEntity.getName());

					String fieldNameForeigner = AnnotationHelper.getFieldForeigner(entity,
							fieldEntity.getName(), StringUtils.EMPTY);
					fieldExport.setFieldNameForeigner(fieldNameForeigner);

					// Get column label from attribute bundle annotation
					String value = AnnotationHelper.getBundleLabel(entity, fieldEntity.getName());
					fieldExport.setLabel(value);

					// Get column order from attribute bundle annotation
					String columnOrder = AnnotationHelper.getColumnOrder(entity, fieldEntity.getName());

					if (!StringUtils.EMPTY.equals(columnOrder)) {
						fieldExport.setColumnOrder(new Integer(columnOrder));
					}

					// Adding field (column) to export
					// if the attribute has'nt label (annotation bundle no
					// present)
					if (fieldExport.getLabel() != null) {
						fieldsExport.add(fieldExport);
					}
				} else {
					// If the report has data from a entity different to
					// entityBase
					// Get foreigner fields from attribute bundle annotation
					String fieldNameForeigner = AnnotationHelper.getFieldForeigner(entity,
							fieldEntity.getName(), StringUtils.EMPTY);
					// Get column order from attribute bundle annotation
					String columnOrder = AnnotationHelper.getColumnOrder(entity, fieldEntity.getName());
					// Adding all foreigner fields to fieldsExportList
					getFieldsComplexExport(entity, fieldNameForeigner, fieldsExportList, columnOrder);
				}

			} else {

				// Create field to export
				Export fieldExport = new Export();
				fieldExport.setClassName(entity.getName());
				fieldExport.setFieldNameBase(fieldEntity.getName());

				String value = AnnotationHelper.getBundleLabel(entity, fieldEntity.getName());
				fieldExport.setLabel(value);
				String columnOrder = AnnotationHelper.getColumnOrder(entity, fieldEntity.getName());

				if (!StringUtils.EMPTY.equals(columnOrder)) {
					fieldExport.setColumnOrder(new Integer(columnOrder));
				}

				// Adding field (column) to export
				// if the attribute has'nt label (annotation bundle no present)
				if (fieldExport.getLabel() != null) {
					fieldsExport.add(fieldExport);
				}
			}
		}

		fieldsExportList.addAll(fieldsExport);
		return fieldsExportList;

	}

	/**
	 * Gets the fields complex export.
	 *
	 * @param entityBase
	 *            the entity base
	 * @param foreingerFields
	 *            the foreinger fields
	 * @param fieldsExportList
	 *            the fields export list
	 * @param columnOrder
	 * @return the fields complex export
	 */
	private void getFieldsComplexExport(Class<?> entityBase, String foreingerFields,
			ArrayList<Export> fieldsExportList, String columnOrder) {
		
		//Getting foreign fields to export
		List<String> foreingerFieldsList = Arrays.asList(foreingerFields.split("-"));
		
		//Field to export temporal list
		List<Export> fieldsExport = new ArrayList<Export>();
		//Getting foreign fields column order
		String columnOrderList[] = columnOrder.split(",");
		
		int count = 0;
		
		for (String foreingField : foreingerFieldsList) {

			Export fieldExport = new Export();
			//Getting entity path classes for each foreign field 
			Class<?>[] entityClasses = EnumAsyncReportClasses.getClass(foreingField);

			//Getting foreign relation field base 
			String fieldBaseName = entityClasses[0].getSimpleName();
			fieldBaseName = Character.toLowerCase(fieldBaseName.charAt(0)) + fieldBaseName.substring(1);

			//entity path classes for each foreign field
			Map<String, List<Class<?>>> foreingdFielValuePath = new HashMap<String, List<Class<?>>>();
			foreingdFielValuePath.put(foreingField, Arrays.asList(entityClasses));
			
			// Create field to export
			//Class name is a empty string to be different than report class base
			fieldExport.setClassName("");
			//Setting foreign relation field base 
			fieldExport.setFieldNameBase(fieldBaseName);
			//Foreign field name
			fieldExport.setFieldNameForeigner(foreingField);
			//Foreign field value class path
			fieldExport.setFieldValuePath(foreingdFielValuePath);
			//Building foreign field column label
			String entityBaseName = Character.toLowerCase(entityBase.getSimpleName().charAt(0))
					+ entityBase.getSimpleName().substring(1);
			StringBuilder label = new StringBuilder(BUNDLE_PREFIX).append(".").append(entityBaseName)
					.append(".");
			label.append(foreingField);
			fieldExport.setLabel(label.toString());
			//Setting foreign field column order
			fieldExport.setColumnOrder(new Integer(columnOrderList[count]));
			fieldsExport.add(fieldExport);
			count++;
		}
		//Adding fields to export (reference modification)
		fieldsExportList.addAll(fieldsExport);
	}

	/**
	 * Builds the excel.
	 *
	 * @param dataModelList
	 *            the data model list
	 * @param entity
	 *            the entity
	 * @param reportId
	 *            the report id
	 * @throws BaseException
	 *             the base exception
	 */
	private void buildExcel(List<? extends EntityBase> dataModelList, Class<?> entity, Long reportId, int number)
			throws BaseException {

		Workbook workbook = new XSSFWorkbook();

		Sheet sheet = workbook.createSheet(entity.getSimpleName());

		CellStyle styleHeaderCell = getHeaderStyle(workbook);
		CellStyle dateStyleCell = getDateStyle(workbook);

		Row rowHeader = sheet.createRow(0);

		//Order fields to export by column order
		Collections.sort(fieldsExportList, new ExportColumnOrder());

		//Browse the list of fields to insert in the header of Excel
		for (int j = 0; j < fieldsExportList.size(); j++) {

			//An export object is created to obtain the name given to the head
			Export export = fieldsExportList.get(j);

			//Create row cells
			Cell cell = rowHeader.createCell(j);
			cell.setCellValue(MessagesProperties.getProperty(export.getLabel()));
			cell.setCellStyle(styleHeaderCell);
			sheet.setColumnWidth(j, 7500);
		}

		//Browse into the table and insert information obtained from the second row onwards
		for (int k = 0; k < dataModelList.size(); k++) {

			EntityBase entityBase = dataModelList.get(k);

			if (!entityBase.getIsLastTable()) {

				//variable to increment rows into excel file
				int t = k + 1;

				//Create a new row below the header and inserts the 
				//fields in this row and so on
				Row row = sheet.createRow(t);

				//Walks into the fields sent from the view and then add these
				//to the new row
				for (int i = 0; i < fieldsExportList.size(); i++) {
					
					//An export object is created whit the column attributes
					Export export = fieldsExportList.get(i);

					//Getting entity base get methods
					MethodData dataMethod = ReflectionUtil.getInstance().getMethodGetter(entity,
							export.getFieldNameBase());

					if (!EnumReturnType.PRIMARY_KEY_EMBEDDED.equals(dataMethod.getReturnType())) {

						Object obj = null;

						try {
							// Getting entity base field
							obj = dataMethod.getMethod().invoke(entityBase);

							Class<?> classBase = null;
							
							//If the entity father class is different to 
							//foreign field class
							if (!entity.getName().equals(export.getClassName())) {
								//Evaluate if the report has complex relations
								if (export.getFieldValuePath() == null) {
									try {
										//Get the foreign entity class
										classBase = Class.forName(export.getClassName());

									} catch (ClassNotFoundException e2) {
										logger.error("Class not found " + export.getClassName());
										throw new BaseException("Class not found " + export.getClassName(),
												e2);
									}

									// Getting the foreign class methods
									MethodData dataMethodForeigner = ReflectionUtil.getInstance()
											.getMethodGetter(classBase, export.getFieldNameForeigner());
									//Getting the foreign class field
									if (obj != null) {
										obj = dataMethodForeigner.getMethod().invoke(obj);
									}
								} else {
									//If the report has complex relations
									//Getting the field class path to obtain his value
									List<Class<?>> fieldPath = export.getFieldValuePath().get(
											export.getFieldNameForeigner());

									int count = 1;
									
									//Browsing into the field class path
									for (Class<?> foreingClass : fieldPath) {
										String[] fields = export.getFieldNameForeigner().split("\\.");
										//Getting the field name from each level 
										String fieldName = fields[count];
										//Getting the field value
										MethodData dataMethodForeigner = ReflectionUtil.getInstance()
												.getMethodGetter(foreingClass, fieldName);
										if (obj != null) {
											obj = dataMethodForeigner.getMethod().invoke(obj);
										}
										count++;
									}
								}
							}

						} catch (Exception e) {
							logger.error("Error invoking the method " + dataMethod.getMethod(), e);
							throw new BaseException("Error invoking the method " + dataMethod.getMethod(), e);
						}
						
						//Adding cell value
						final Cell createCell = row.createCell(i);
						
						if (obj != null) {
							
							if(obj instanceof Date){
								
								createCell.setCellValue((Date)obj);
								createCell.setCellStyle(dateStyleCell);
								
							} else if(obj instanceof Calendar) {
								
								createCell.setCellValue((Calendar)obj);
								createCell.setCellStyle(dateStyleCell);
								
							} else if(obj instanceof Double){
								
								createCell.setCellValue((Double)obj);
								
							} else {
								
								createCell.setCellValue(obj.toString());
								
							}
							
							
							
						} else {
							createCell.setCellValue(StringUtils.EMPTY);
						}
					}
				}
			}
		}

		if(number!=0) {
			//Create out file to be send to server path
			File objFile = new File(Constants.ASYNC_REPORT_SUFFIX + reportId + "_"+number+"."
					+ EnumAttachmentType.XLSX.getExtension());

			writeWorkbook(workbook, objFile);
		}else {
			//Create out file to be send to server path
			File objFile = new File(Constants.ASYNC_REPORT_SUFFIX + reportId + "."
					+ EnumAttachmentType.XLSX.getExtension());

			writeWorkbook(workbook, objFile);
		}
		
	}

	private CellStyle getDateStyle(Workbook workbook) {
		CellStyle dateStyleCell = workbook.createCellStyle();
		CreationHelper createHelper = workbook.getCreationHelper();
		dateStyleCell.setDataFormat(createHelper.createDataFormat().getFormat(DATE_CELL_FORMAT));
		return dateStyleCell;
	}

	private CellStyle getHeaderStyle(Workbook workbook) {
		Font font = workbook.createFont();
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

		CellStyle style = workbook.createCellStyle();
		style.setFont(font);
		return style;
	}

	/**
	 * Write workbook.
	 *
	 * @param workbook
	 *            the workbook
	 * @param file
	 *            the file
	 * @throws BaseException
	 *             the base exception
	 */
	private void writeWorkbook(Workbook workbook, File file) throws BaseException {
		FileOutputStream fos = null;
		try {
			fos = new FileOutputStream(file);
			workbook.write(fos);
		} catch (Exception e) {
			logger.error("Error getting file " + file, e);
			throw new BaseException("Error getting file " + file, e);
		} finally {
			DataStreamUtil.closeFileOutputStream(fos);
		}

	}

	/**
	 * Asyncrhonous export.
	 *
	 * @param dataModelAsyncreport
	 *            the data model asyncreport
	 * @param entity
	 *            the entity
	 * @param reportId
	 *            the report id
	 * @throws BaseException
	 *             the base exception
	 */
	public void asyncrhonousExport(List<? extends EntityBase> dataModelAsyncreport, Class<?> entity,
			Long reportId , int number) throws BaseException {
		List<? extends EntityBase> dataModelList = dataModelAsyncreport;
		try {
			getFieldsExport(entity);
			buildExcel(dataModelList, entity, reportId, number);
		} catch (BaseException e) {
			logger.error("Error generating report", e);
			throw new BaseException("Error generating report", e);
		}
	}

	/**
	 * Gets the fields export list.
	 *
	 * @return the fields export list
	 */
	public ArrayList<Export> getFieldsExportList() {
		return fieldsExportList;
	}

	/**
	 * Sets the fields export list.
	 *
	 * @param fieldsExportList
	 *            the new fields export list
	 */
	public void setFieldsExportList(ArrayList<Export> fieldsExportList) {
		this.fieldsExportList = fieldsExportList;
	}
}
