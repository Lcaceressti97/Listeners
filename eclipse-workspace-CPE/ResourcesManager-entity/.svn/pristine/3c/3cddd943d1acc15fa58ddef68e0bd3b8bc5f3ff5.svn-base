package com.millicom.rm.entity.annotation;

import java.lang.reflect.Field;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

/**
 * AnnotationHelper.
 *
 * @author gquinones
 */
public class AnnotationHelper {
	
	/** Attribute that determine logger. */
	private static Logger logger = Logger.getLogger(AnnotationHelper.class);

	/**
	 * Instantiates a new annotation helper.
	 */
	private AnnotationHelper() {}
	

	/**
	 * Gets the bundle label.
	 *
	 * @param className the class name
	 * @param fieldName the field name
	 * @return the bundle label
	 */
	public static String getBundleLabel(Class<?> className, String fieldName){
		
		Field field;
		
		try {
			field = className.getDeclaredField(fieldName);
		} catch (Exception e) {
			logger.error("Error getting field "+fieldName +" of the class "+className.getName(), e);
			return null;
		} 
		
		Bundle bundle = field.getAnnotation(Bundle.class);
		
		if(bundle != null){
			return bundle.label();
		}		
		
		return null;
	}
	
	/**
	 * Gets the bundle label.
	 *
	 * @param className the class name
	 * @param fieldName the field name
	 * @return the bundle label
	 */
	public static String getFieldToExportLabel(Class<?> className, String fieldName){
		
		Field field;
		
		try {
			field = className.getDeclaredField(fieldName);
		} catch (Exception e) {
			logger.error("Error getting field "+fieldName +" of the class "+className.getName(), e);
			return null;
		} 
		
		FieldToExport fieldToExport = field.getAnnotation(FieldToExport.class);
		
		if(fieldToExport != null){
			return fieldToExport.label();
		}		
		
		return null;
	}
	
	/**
	 * Gets the field foreigner.
	 *
	 * @param className the class name
	 * @param fieldName the field name
	 * @param defaultValue the default value
	 * @return the field foreigner
	 */
	public static String getFieldForeigner(Class<?> className, String fieldName, String defaultValue){
		
		Field field;
		try {
			field = className.getDeclaredField(fieldName);
		} catch (Exception e) {
			logger.error("Error getting field "+fieldName +" of the class "+className.getName(), e);
			return defaultValue;
		} 
		
		Bundle bundle = field.getAnnotation(Bundle.class);
		
		if(bundle != null && bundle.field() != null 
				&& !StringUtils.EMPTY.equals(bundle.field())){
			
				return bundle.field();		
		}		
		
		return defaultValue;
	}
	
	/**
	 * Checks if is complex relation.
	 *
	 * @param className the class name
	 * @param fieldName the field name
	 * @return true, if is complex relation
	 */
	public static boolean isComplexRelation(Class<?> className, String fieldName) {

		Field field;
		try {
			field = className.getDeclaredField(fieldName);
		} catch (Exception e) {
			logger.error("Error getting field " + fieldName + " of the class " + className.getName(), e);
			return false;
		}

		Bundle bundle = field.getAnnotation(Bundle.class);

		if (bundle != null) {

			return bundle.complexRelation();
		}

		return false;
	}
	
	/**
	 * Gets the column order.
	 *
	 * @param className the class name
	 * @param fieldName the field name
	 * @return the column order
	 */
	public static String getColumnOrder(Class<?> className, String fieldName) {

		Field field;
		try {
			field = className.getDeclaredField(fieldName);
		} catch (Exception e) {
			logger.error("Error getting field " + fieldName + " of the class " + className.getName(), e);
			return "";
		}

		Bundle bundle = field.getAnnotation(Bundle.class);

		if (bundle != null) {

			return bundle.columnOrder();
		}

		return "";
	}
	
	/**
	 * Gets the column order field to export.
	 *
	 * @param className the class name
	 * @param fieldName the field name
	 * @return the column order field to export
	 */
	public static String getColumnOrderFieldToExport(Class<?> className, String fieldName) {

		Field field;
		try {
			field = className.getDeclaredField(fieldName);
		} catch (Exception e) {
			logger.error("Error getting field " + fieldName + " of the class " + className.getName(), e);
			return "";
		}

		FieldToExport fieldToExport = field.getAnnotation(FieldToExport.class);

		if (fieldToExport != null) {

			return fieldToExport.columnOrder();
		}

		return "";
	}
	
	
	/**
	 * Checks if is complex relation field to export.
	 *
	 * @param className the class name
	 * @param fieldName the field name
	 * @return true, if is complex relation field to export
	 */
	public static boolean isComplexRelationFieldToExport(Class<?> className, String fieldName) {

		Field field;
		try {
			field = className.getDeclaredField(fieldName);
		} catch (Exception e) {
			logger.error("Error getting field " + fieldName + " of the class " + className.getName(), e);
			return false;
		}

		FieldToExport fieldToExport = field.getAnnotation(FieldToExport.class);

		if (fieldToExport != null) {

			return fieldToExport.complexRelation();
		}

		return false;
	}
	
	
	/**
	 * Gets the field foreigner field to export.
	 *
	 * @param className the class name
	 * @param fieldName the field name
	 * @param defaultValue the default value
	 * @return the field foreigner field to export
	 */
	public static String getFieldForeignerFieldToExport(Class<?> className, String fieldName,
			String defaultValue) {

		Field field;
		try {
			field = className.getDeclaredField(fieldName);
		} catch (Exception e) {
			logger.error("Error getting field " + fieldName + " of the class " + className.getName(), e);
			return defaultValue;
		}

		FieldToExport fieldToExport = field.getAnnotation(FieldToExport.class);

		if (fieldToExport != null && fieldToExport.fields() != null && !StringUtils.EMPTY.equals(fieldToExport.fields())) {

			return fieldToExport.fields();
		}

		return defaultValue;
	}
}
