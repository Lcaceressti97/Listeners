package com.millicom.rm.web.beans.export;

import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.primefaces.model.DualListModel;

import com.millicom.rm.api.dto.Export;
import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumAttachmentType;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumReturnType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.MethodData;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.DataStreamUtil;
import com.millicom.rm.api.util.ExportColumnOrder;
import com.millicom.rm.api.util.FileUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.entity.annotation.AnnotationHelper;
import com.millicom.rm.entity.enums.EnumAsyncReportClasses;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ListDataModelEditable;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesUtil;

/**
 * @author gquinones
 *
 */
public class ExportDataModelImpl implements BehaviorGlobal, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static final RMLogger logger = RMLoggerFactory.getLogger(ExportDataModelImpl.class);

	/**
	 * 
	 */
	private ListDataModelEditable<? extends EntityBase> dataModel;

	/**
	 * 
	 */
	private DualListModel<Export> fieldsExportList;

	/**
     * 
     */
	private Integer rowStart;

	/**
     * 
     */
	private Integer rowEnd;

	/**
     * 
     */
	private final static Integer FIRST_RESULT_DEFAULT = 0;

	/**
     * 
     */
	private final static Integer MAX_RESULT_DEFAULT = 15;
	
	/** Attribute that determine a Constant of BUNDLE_PREFIX. */
	private static final String BUNDLE_PREFIX = "bundle";
	
	
	private Map<String,List<Class<?>>> fieldValuePathCopy;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		rowStart = FIRST_RESULT_DEFAULT;
		rowEnd = MAX_RESULT_DEFAULT;
		fieldsExportList = new DualListModel<Export>(new ArrayList<Export>(), new ArrayList<Export>());
		fieldValuePathCopy=new HashMap<String, List<Class<?>>>();
	}

	/**
	 * @param beanName
	 * @param currentSection
	 * @throws BaseException
	 */
	public void init(String beanName, String currentSection) throws BaseException {

		init();

		ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);
		DataSection ds = managedBean.getDefinedFormSections().get(currentSection);

		dataModel = ds.getDataModel();

		getFieldsExport(dataModel.getEntity());
	}

	/**
	 * @throws BaseException
	 */
	public void export() throws ValidationException, BaseException {

		if (rowStart != null && rowEnd != null) {
			dataModel.setFirstResult(rowStart);
			dataModel.setPageSize(rowStart ==  NumberUtils.INTEGER_ZERO.intValue() ? rowEnd-rowStart:rowEnd-rowStart+1);
			dataModel.markDataAsDirty();
		}
		
		if(fieldsExportList.getTarget() == null	|| fieldsExportList.getTarget().isEmpty()){
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_EXPORT_EMPTY_FIELDS);
			de.setErrorType(EnumErrorType.CUSTOM);
			throw new ValidationException(de);
		}

		List<? extends EntityBase> dataModelList = dataModel.getResultList();
		buildExcel(dataModelList, dataModel.getEntity(),null);
	}

	/**
	 * @param entity
	 */
	private void getFieldsExport(Class<?> entity) {

		List<MethodData> methodGetters = ReflectionUtil.getInstance().getMethodsToExport(entity);

		List<Export> fieldsExport = new ArrayList<Export>();
		
		for (MethodData methodData : methodGetters) {

			Field fieldEntity = ReflectionUtil.getInstance().getField(entity, methodData.getFieldName());
			String value = AnnotationHelper.getFieldToExportLabel(entity, fieldEntity.getName());

			if (fieldEntity.getAnnotation(ManyToOne.class) != null
					|| fieldEntity.getAnnotation(OneToOne.class) != null) {

				if (!AnnotationHelper.isComplexRelationFieldToExport(entity, fieldEntity.getName())) {
					Export fieldExport = new Export();
					fieldExport.setClassName(fieldEntity.getType().getName());
					fieldExport.setFieldNameBase(fieldEntity.getName());

					String fieldNameForeigner = AnnotationHelper.getFieldForeigner(entity,
							fieldEntity.getName(), StringUtils.EMPTY);
					fieldExport.setFieldNameForeigner(fieldNameForeigner);

					fieldExport.setLabel(value);
					

					// Get column order from attribute fieldToExport annotation
					String columnOrder = AnnotationHelper.getColumnOrderFieldToExport(entity, fieldEntity.getName());

					// Adding field (column) to export
					fieldsExport.add(fieldExport);
					
					//Validate column order
					if (!StringUtils.EMPTY.equals(columnOrder)) {
						fieldExport.setColumnOrder(new Integer(columnOrder));
					}
					
				} else {
					// If the report has data from a entity different to
					// entityBase
					// Get foreigner fields from attribute bundle annotation
					String fieldNameForeigner = AnnotationHelper.getFieldForeignerFieldToExport(entity,
							fieldEntity.getName(), StringUtils.EMPTY);
					// Get column order from attribute bundle annotation
					String columnOrder = AnnotationHelper.getColumnOrderFieldToExport(entity, fieldEntity.getName());
					// Adding all foreigner fields to fieldsExportList
					getFieldsComplexExport(entity, fieldNameForeigner, fieldsExport, columnOrder);
				}

			} else {

				//Object to export
				Export fieldExport = new Export();
				//Export field attributes
				fieldExport.setClassName(entity.getName());
				fieldExport.setFieldNameBase(fieldEntity.getName());
				fieldExport.setLabel(value);
				
				//Get column order
				String columnOrder = AnnotationHelper.getColumnOrderFieldToExport(entity, fieldEntity.getName());
				
				//Validate column order
				if (!StringUtils.EMPTY.equals(columnOrder)) {
					fieldExport.setColumnOrder(new Integer(columnOrder));
				}

				//Adding field to export
				fieldsExport.add(fieldExport);
			}
		}

		fieldsExportList = new DualListModel<Export>(fieldsExport, new ArrayList<Export>());

	}

	/**
	 * @param dataModelList
	 * @param entity
	 */
	private void buildExcel(List<? extends EntityBase> dataModelList, Class<?> entity,Long reportId) throws BaseException {

		Workbook workbook = new XSSFWorkbook();

		Sheet sheet = workbook.createSheet(entity.getSimpleName());

		Font font = workbook.createFont();

		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

		CellStyle style = workbook.createCellStyle();
		style.setFont(font);

		Row rowHeader = sheet.createRow(0);
		
		//Order fields to export by column order
		Collections.sort(fieldsExportList.getTarget(), new ExportColumnOrder());

		// Recorre el listado de campos para insertarlos en la cabecera de la
		// hoja de Excel
		for (int j = 0; j < fieldsExportList.getTarget().size(); j++) {

			// Se crea un objeto de tipo Exportacion para poder obtener el
			// nombre que se asigna a la cabecera
			Export export = fieldsExportList.getTarget().get(j);

			// Crea celdas en la fila
			Cell cell = rowHeader.createCell(j);
			cell.setCellValue(MessagesProperties.getProperty(export.getLabel()));
			cell.setCellStyle(style);
			sheet.setColumnWidth(j, 7500);
		}

		// Recorre la tabla y inserta la informacion obtenida de la segunda fila
		// en adelante
		for (int k = 0; k < dataModelList.size(); k++) {

			EntityBase entityBase = dataModelList.get(k);

			if (!entityBase.getIsLastTable()) {

				// Constante encargada de incrementar las filas del archivo
				// Excel
				int t = k + 1;

				// Crea una fila nueva debajo de la cabecera y inserta los
				// campos de
				// esta fila y asi consecutivamente
				Row row = sheet.createRow(t);

				// Recorre lista de campos enviados por pantalla y los agrega a
				// la
				// nueva fila
				for (int i = 0; i < fieldsExportList.getTarget().size(); i++) {

					// Se crea un objeto de tipo Exportacion el cual contendra
					// los
					// atributos enviados
					Export export = fieldsExportList.getTarget().get(i);

					// Se obtienen los metodos de la clase primaria
					MethodData dataMethod = ReflectionUtil.getInstance().getMethodGetter(entity,
							export.getFieldNameBase());

					if (!EnumReturnType.PRIMARY_KEY_EMBEDDED.equals(dataMethod.getReturnType())) {

						Object obj = null;

						try {
							// Se obtienen los campos de la clase primaria y se
							// agregan al objeto que va a llenar la fila
							obj = dataMethod.getMethod().invoke(entityBase);

							Class<?> classBase = null;

							if (!entity.getName().equals(export.getClassName())) {
								// Evaluate if the report has complex relations
								if (!fieldValuePathCopy.containsKey(export.getFieldNameForeigner())) {
									try {
										// Se obtiene el nombre de la entidad principal para ser
										// recorrida mas adelante
										classBase = Class.forName(export.getClassName());

									} catch (ClassNotFoundException e2) {
										logger.error("Class not found " + export.getClassName());
										throw new BaseException("Class not found " + export.getClassName(),
												e2);
									}

									// Se obtienen los metodos de la clase foranea
									MethodData dataMethodForeigner = ReflectionUtil.getInstance()
											.getMethodGetter(classBase, export.getFieldNameForeigner());
									//Se obtienen los campos de la clase foranea
									// y se agregan a al objeto que va a llenar
									// la fila
									if (obj != null) {
										obj = dataMethodForeigner.getMethod().invoke(obj);
									}
								} else {
									// If the report has complex relations
									// Getting the field class path to obtain
									// his value
									List<Class<?>> fieldPath = fieldValuePathCopy.get(
											export.getFieldNameForeigner());

									int count = 1;

									// Browsing into the field class path
									for (Class<?> foreingClass : fieldPath) {
										String[] fields = export.getFieldNameForeigner().split("\\.");
										// Getting the field name from each
										// level
										String fieldName = fields[count];
										// Getting the field value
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

						if (obj != null) {
							row.createCell(i).setCellValue(obj.toString());
						} else {
							row.createCell(i).setCellValue(StringUtils.EMPTY);
						}
					}
				}
			}
		}
		
		// Crea el archivo de salida para ser enviado al lugar de descarga
		File objFile;
		if(reportId != null){
			objFile = new File("report"+reportId+"."+EnumAttachmentType.XLSX.getExtension());
		}else{
			objFile= new File(Constants.FILE_TEMP);
		}
		writeWorkbook(workbook, objFile);

		if(reportId == null){			
			// Se envia todo el archivo para ser exportado
			FileUtil.getInstance().downloadFile(objFile, entity.getSimpleName() + "_" + new Date().getTime(),
					EnumAttachmentType.XLSX, FacesUtil.getResponse());
		}
	}

	/**
	 * @param file
	 * @return
	 * @throws BaseException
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
			List<Export> fieldsExportList, String columnOrder) {
		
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
			fieldValuePathCopy.put(foreingField,  Arrays.asList(entityClasses));
			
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

	@Override
	public void cancel() throws BaseException {
		init();
	}

	/**
	 * @return
	 */
	public DualListModel<Export> getFieldsExportList() {
		return fieldsExportList;
	}

	/**
	 * @param fieldsExportList
	 */
	public void setFieldsExportList(DualListModel<Export> fieldsExportList) {
		this.fieldsExportList = fieldsExportList;
	}

	/**
	 * @return
	 */
	public Integer getRowStart() {
		return rowStart;
	}

	/**
	 * @param rowStart
	 */
	public void setRowStart(Integer rowStart) {
		this.rowStart = rowStart;
	}

	/**
	 * @return
	 */
	public Integer getRowEnd() {
		return rowEnd;
	}

	/**
	 * @param rowEnd
	 */
	public void setRowEnd(Integer rowEnd) {
		this.rowEnd = rowEnd;
	}
}
