/*
 * Classname: ReflectionUtil.java
 * @version 4/05/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.reflection;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.StringTokenizer;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Transient;
import javax.persistence.Version;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumReturnType;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.entity.annotation.FieldToExport;

/**
 * Class containing utility methods to operate on objects with the Java Reflection API methods.
 * 
 * @author gquinones
 * 
 */
public final class ReflectionUtil implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ReflectionUtil.class);

	/**
	 * Unique class instance
	 */
	private static ReflectionUtil instance;

	/**
	 * Static map to store the information of the fields of the class
	 */
	private Map<Class<?>, List<FieldData>> classFields;

	/**
	 *  Static map to store the information of the getters methods of the class
	 */
	private Map<Class<?>, List<MethodData>> gettersMethods;

	/**
	 * Static map to store the information of the setters methods of the class
	 */
	private Map<Class<?>, List<MethodData>> settersMethods;

	/**
	 * Static map that contains the information of the methods that return the primary key of the system entities
	 */
	private Map<Class<?>, MethodData> primaryKeyMethods;

	/**
	 * Character defined as a field separator, when the string representation of an object is returned
	 */
	public static final String FIELD_SEPARATOR = "~";

	/**
	 * Character defined to separate the field name of its value
	 */
	public static final String FIIELD_VALUE_SEPARATOR = "=";

	/**
	 * Private constructor to restrict that the class cannot be instantiated since another class
	 */
	private ReflectionUtil() {
		gettersMethods = new HashMap<Class<?>, List<MethodData>>();
		settersMethods = new HashMap<Class<?>, List<MethodData>>();
		primaryKeyMethods = new HashMap<Class<?>, MethodData>();
		classFields = new HashMap<Class<?>, List<FieldData>>();
	}

	/**
	 * Return the unique instance class
	 * 
	 * @return
	 */
	public static ReflectionUtil getInstance() {
		if(instance == null){
			instance = new ReflectionUtil();
		}
		return instance;
	}

	/**
	 * 	Given a class, return all getters methods that have associate. <br/>
	 * A MethodData object contains the Method, the method return type and the field name according 
	 * to the java convention
	 * 
	 * @param cl
	 * @return
	 */
	public List<MethodData> getGettersMethods(Class<?> cl) {
		if (!gettersMethods.containsKey(cl)) {
			List<MethodData> methods = new ArrayList<MethodData>();
			methods.addAll(getGetters(cl));
			
			Class<?> superClass = cl.getSuperclass();
			
			if(superClass != null && !(superClass.equals(Object.class))){				
				methods.addAll(getGetters(superClass));				
			}

			gettersMethods.put(cl, methods);
		}

		return gettersMethods.get(cl);
	}
	
	
	/**
	 * @param cl
	 * @return
	 */
	private List<MethodData> getGetters(Class<?> cl){
		
		List<MethodData> methods = new ArrayList<MethodData>();

		for (Method method : cl.getDeclaredMethods()) {
			// If the method name start with 'get', is assumed to be a getter method
			if (method.getName().startsWith("get")) {
				String fieldName = getFieldName(method.getName());
				
				FieldData fieldData = getFieldData(cl,fieldName);
				
				if(fieldData != null){
					methods.add(new MethodData(method, getReturnType(method), fieldName, fieldData.getFieldIsUpdatable()));					
				}
			}
		}
		return methods;
		
	}

	/**
	 * Given a class and the attribute name, return the getter method.
	 * 
	 * @param cl
	 * @param attributeName
	 * @return
	 */
	public MethodData getMethodGetter(Class<?> cl, String attributeName) {
		for (MethodData methodData : getGettersMethods(cl)) {
			if (methodData.getFieldName().equals(attributeName)) {
				return methodData;
			}
		}
		return null;
	}

	/**
	 * Given a class, returns all the setters methods. <br/>
	 * A MethodData object contains the Method and the field name according to the java convention.
	 * 
	 * @param cl
	 * @return
	 */
	public List<MethodData> getMethodsSetters(Class<?> cl) {
		if (!settersMethods.containsKey(cl)) {
			List<MethodData> methods = new ArrayList<MethodData>();

			for (Method method : cl.getDeclaredMethods()) {
				// If the method name start with 'set', is assumed to be a setter method
				if (method.getName().startsWith("set")) {
					String fieldName = getFieldName(method.getName());
					methods.add(new MethodData(method, fieldName));
				}
			}

			settersMethods.put(cl, methods);
		}

		return settersMethods.get(cl);
	}

	/**
	 * Given a class and the attribute name in the class, return the setter method
	 * 
	 * @param cl
	 * @param attributeName
	 * @return
	 */
	public MethodData getSetterMethod(Class<?> cl, String attributeName) {
		List<MethodData> listaMethodData = getMethodsSetters(cl);
		for (MethodData methodData : listaMethodData) {
			if (methodData.getFieldName().equals(attributeName.trim())) {
				return methodData;
			}
		}
		return null;
	}

	/**
	 * Given a class, returns all associated attributes. <br/>
	 * A FieldData object contains the Filed and the data type.
	 * 
	 * @param cl
	 * @return
	 */
	public List<FieldData> getAttributes(Class<?> cl) {
		if (!classFields.containsKey(cl)) {
			List<FieldData> fields = new ArrayList<FieldData>();

			for (Field field : cl.getDeclaredFields()) {
				// Discard the field 'serialVersionUID' used in the Serializable classes
				if (!field.getName().equals("serialVersionUID")) {

					// If the field has any of the annotations defined by updatable
					if (field.getAnnotation(Column.class) != null || field.getAnnotation(JoinColumn.class) != null
							|| field.getAnnotation(JoinColumns.class) != null) {

						Column column = (Column) field.getAnnotation(Column.class);
						JoinColumn joinColumn = (JoinColumn) field.getAnnotation(JoinColumn.class);
						JoinColumns joinColumns = (JoinColumns) field.getAnnotation(JoinColumns.class);

						// If the annotation @Column is present.
						if (column != null) {
							fields.add(new FieldData(field, getFieldType(field), field.getType(), column
									.updatable()));
						}
						// If the annotation @JoinColumn is present.
						else
							if (joinColumn != null) {
								fields.add(new FieldData(field, getFieldType(field), field.getType(), joinColumn
										.updatable()));
							}
							// If the annotation @JoinColumns is present.
							else
								if (joinColumns != null) {
									boolean updatable = true;

									for (JoinColumn jc : joinColumns.value()) {
										// If at least one attribute has updatable false, that attribute is used
										if (!jc.updatable()) {
											updatable = false;
											break;
										}
									}

									fields.add(new FieldData(field, getFieldType(field), field.getType(), updatable));
								}
					}
					// If are not defined any of the annotations, is assumed to be updatable
					else {
						fields.add(new FieldData(field, getFieldType(field), field.getType(), true));
					}
				}
			}

			classFields.put(cl, fields);
		}

		return classFields.get(cl);
	}

	/**
	 * Gets the information of the attribute in a class
	 * 
	 * @param cl
	 * @param name
	 * @return
	 */
	public FieldData getAttribute(Class<?> cl, String name) {
		for (FieldData data : getAttributes(cl)) {
			if (data.getField().getName().equals(name)) {
				return data;
			}
		}
		return null;
	}

	/**
	 * Given the entity class, returns the information of the getter method of the primary key.
	 * 
	 * @param cl
	 * @return
	 */
	public MethodData getPrimaryKeyMethod(Class<?> cl) {
		if (!primaryKeyMethods.containsKey(cl)) {
			// First, all the class attributes are checked 
			for (FieldData fieldData : getAttributes(cl)) {
				// If there is an attribute with the annotation @javax.persistence.EmbeddedId
				if (fieldData.getField().getAnnotation(EmbeddedId.class) != null) {

					MethodData methodData = new MethodData();

					String normalizeFieldName = RMUtil.getInstance().normalizeFieldName(
							fieldData.getField().getName());
					try {
						Method getMethod = cl.getMethod("get" + normalizeFieldName);
						methodData.setMethod(getMethod);
						methodData.setFieldName(fieldData.getField().getName());
						methodData.setReturnType(EnumReturnType.PRIMARY_KEY_EMBEDDED);

					} catch (Exception ex) {
						logger.error("Error getting the primary key method.", ex);
					}

					return methodData;
				}
				// If there is a method with the annotation @javax.persistence.Id
				else
					if (fieldData.getField().getAnnotation(Id.class) != null) {

						MethodData methodData = new MethodData();

						String normalizeFieldName = RMUtil.getInstance().normalizeFieldName(
								fieldData.getField().getName());
						try {
							Method getMethod = cl.getMethod("get" + normalizeFieldName);
							methodData.setMethod(getMethod);
							methodData.setFieldName(fieldData.getField().getName());
							methodData.setReturnType(EnumReturnType.STANDARD);

						} catch (Exception ex) {
							logger.error("Error getting the primary key method.", ex);
						}

						return methodData;
					}
			}

			// Getters methods of the entities are reviewed
			for (MethodData methodData : getGettersMethods(cl)) {
				//  If there is a method with the annotation @javax.persistence.EmbeddedId
				if (methodData.getMethod().getAnnotation(EmbeddedId.class) != null) {
					return methodData;
				}
				//  If there is a method with the annotation @javax.persistence.Id
				else
					if (methodData.getMethod().getAnnotation(Id.class) != null) {
						return methodData;
					}
			}
		}
		return primaryKeyMethods.get(cl);
	}

	/**
	 * Validates if the entity has data assigned. <br/>
	 * The system discards the evaluation of the fields of type List.
	 * 
	 * @param object
	 * @return
	 */
	public Boolean objectHasData(Object object, Boolean includeTransient) {

		if (object != null) {

			List<MethodData> methodsList = getGettersMethods(object.getClass());

			try {
				for (MethodData methodData : methodsList) {
					if (methodData.getReturnType().compareTo(EnumReturnType.PRIMARY_KEY_EMBEDDED) == 0) {

						if (objectHasData(methodData.getMethod().invoke(object),Boolean.FALSE)) {
							return Boolean.TRUE;
						}

					} else
						if (methodData.getReturnType().compareTo(EnumReturnType.STANDARD) == 0
								|| (methodData.getReturnType().compareTo(EnumReturnType.STANDARD_TRANSIENT) == 0 && includeTransient)) {
							Object value = methodData.getMethod().invoke(object);

							if (value != null && !(value instanceof String && value.toString().equals(StringUtils.EMPTY))) {
								return Boolean.TRUE;
							}
						}
				}
			} catch (Exception ex) {
				logger.error("Error validating if the object has data", ex);
			}
		}
		return Boolean.FALSE;
	}

	/**
	 * Given two objects, reviews if is the same class and analyzes the fields for validate 
	 * if contains the same information.By every field, uses the equals() method to determine 
	 * if are equals
	 * By every field, uses the equals() method to determine if are equals
	 * 
	 * @param object1
	 * @param object2
	 * @return
	 */
	public Boolean hasSameData(Object object1, Object object2) {
		List<MethodData> methodsList = getGettersMethods(object1.getClass());

		try {
			for (MethodData methodData : methodsList) {
				if (methodData.getReturnType().compareTo(EnumReturnType.PRIMARY_KEY_EMBEDDED) == 0) {

					if (!hasSameData(methodData.getMethod().invoke(object1),
							methodData.getMethod().invoke(object2))) {
						logger.debug("The difference was found in the primary key");
						return Boolean.FALSE;
					}

				} else
					if (methodData.getReturnType().compareTo(EnumReturnType.STANDARD) == 0
							|| methodData.getReturnType().compareTo(EnumReturnType.STANDARD_TRANSIENT) == 0) {
						Object value1 = methodData.getMethod().invoke(object1);
						Object value2 = methodData.getMethod().invoke(object2);

						if (!((value1 == null && value2 == null)
								|| (value1 == null && value2 instanceof String && value2.equals(StringUtils.EMPTY))
								|| (value2 == null && value1 instanceof String && value1.equals(StringUtils.EMPTY))
								|| (value1 != null && value2 != null && value1.equals(value2))
								|| (value1 != null && value2 != null && value1.toString().equals(value2.toString()))
								|| (value1 instanceof Date && value2 instanceof Date && ((Date) value1).getTime() == ((Date) value2)
										.getTime()) || (value1 instanceof BigDecimal && value2 instanceof BigDecimal && ((BigDecimal) value1)
								.compareTo((BigDecimal) value2) == 0))) {
							logger.debug("The difference was found in the methods " + methodData.getMethod().getName());
							return Boolean.FALSE;
						}
					}
			}
		} catch (Exception ex) {
			logger.error("Error", ex);
		}

		return Boolean.TRUE;
	}

	/**
	 * Method that determines if the method return a object of Collection type
	 * 
	 * @param method
	 * @return
	 */
	public Boolean methodReturnCollection(Method method) {
		Type[] types = method.getReturnType().getGenericInterfaces();

		for (Type type : types) {
			if (type instanceof ParameterizedType && ((ParameterizedType) type).getRawType().equals(Collection.class)) {
				return Boolean.TRUE;
			}
		}

		return Boolean.FALSE;
	}

	/**
	 * Determines if a field is a Collection
	 * 
	 * @param field
	 * @return
	 */
	public Boolean attributeIsCollectionType(Field field) {
		Type type = field.getGenericType();

		if (type instanceof ParameterizedType && ((ParameterizedType) type).getRawType().equals(Collection.class)) {
			return Boolean.TRUE;
		}

		return Boolean.FALSE;
	}

	/**
	 * Given a field, identifies the data type- The possible values are:
	 * COLECCION, PRIMARY_KEY_EMBEDDED,
	 * STANDARD_TRANSIENT y STANDARD
	 * 
	 * @param field
	 * @return
	 */
	public EnumReturnType getFieldType(Field field) {
		if (attributeIsCollectionType(field)) {
			return EnumReturnType.COLLECTION;
		}
		// If the attribute is embedded primary key
		else
			if (field.getAnnotation(EmbeddedId.class) != null) {
				return EnumReturnType.PRIMARY_KEY_EMBEDDED;
			}
			// If the field is TRANSIENT
			else
				if (field.getAnnotation(Transient.class) != null) {
					return EnumReturnType.STANDARD_TRANSIENT;
				} else {
					return EnumReturnType.STANDARD;
				}
	}

	/**
	 * Given a method, identifies the return type. The possible values are
	 *COLECCION, COLECCION_ONE_TO_MANY,	PRIMARY_KEY_EMBEDDED, 
	 *STANDARD_TRANSIENT, STANDARD
	 * 
	 * @param method
	 * @return
	 */
	public EnumReturnType getReturnType(Method method) {
		Field field = getField(method.getDeclaringClass(), RMUtil.getInstance().getFieldName(method.getName()));

		if (methodReturnCollection(method)) {
			if (method.getAnnotation(OneToMany.class) != null) {
				return EnumReturnType.COLLECTION_ONE_TO_MANY;
			} else
				if (field != null && field.getAnnotation(OneToMany.class) != null) {
					return EnumReturnType.COLLECTION_ONE_TO_MANY;
				} else {
					return EnumReturnType.COLLECTION;
				}
		}
		// If this method is the same that returns the primary key
		else
			if (method.getAnnotation(EmbeddedId.class) != null) {
				return EnumReturnType.PRIMARY_KEY_EMBEDDED;
			} else {
				// Checks if the field has an embedded primary key
				try {
					if (getFieldType(field).compareTo(EnumReturnType.PRIMARY_KEY_EMBEDDED) == 0) {
						return EnumReturnType.PRIMARY_KEY_EMBEDDED;
					} else
						if (getFieldType(field).compareTo(EnumReturnType.STANDARD_TRANSIENT) == 0) {
							return EnumReturnType.STANDARD_TRANSIENT;
						}
				} catch (Exception ex) {
					logger.error("Error checking if the field has an embedded primary key ", ex);
				}

				if (method.getAnnotation(Transient.class) != null) {
					return EnumReturnType.STANDARD_TRANSIENT;
				}

				return EnumReturnType.STANDARD;
			}
	}

	/**
	 * Gets an object of type java.lang.Reflect given a field name and a class
	 * 
	 * @param cl
	 * @param fieldName
	 * @return
	 */
	public Field getField(Class<?> cl, String fieldName) {
		for (Field field : cl.getDeclaredFields()) {
			if (field.getName().equals(fieldName)) {
				return field;
			}
		}
		return null;
	}

	/**
	 * Given a name of the getter method, gets the field name. Is assumed that 
	 * the getter method follows the java convention naming 
	 * 
	 * @param methodGetterName
	 * @return
	 */
	public String getFieldName(String methodGetterName) {
		return Character.isUpperCase(methodGetterName.charAt(4)) ? methodGetterName.substring(3)
				: methodGetterName.substring(3, 4).toLowerCase() + methodGetterName.substring(4);
	}

	/**
	 * Given a field name, return the setter method name according to the java convention.
	 * 
	 * @param fieldName
	 * @return
	 */
	public String getSetterMethodName(String fieldName) {
		return "set" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
	}

	/**
	 * Given a field name, returns the getter method name according to the java convention.
	 * 
	 * @param fieldName
	 * @return
	 */
	public String getGetterMethodName(String fieldName) {
		return "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
	}

	/**
	 * Given a class and a field name, returns the information of the field
	 * 
	 * @param cl
	 * @param field
	 * @return
	 */
	private FieldData getFieldData(Class<?> cl, String field) {
		for (FieldData dc : getAttributes(cl)) {
			if (dc.getField().getName().equals(field)) {
				return dc;
			}
		}
		return null;
	}

	/**
	 * Returns a String with the complete representation of the object, the fields specified  in the 
	 * list and the values separated by <code>|-|</code> 
	 * 	  
	 * @param entity
	 * @return
	 */
	public String getStringRepresentation(EntityBase entity, List<String> fields) {
		return getStringRepresentation(entity, FIELD_SEPARATOR, fields);
	}

	/**
	 * Returns a String with the complete representation of an object, its fields and 
	 * values separated by <code>|-|</code>
	 * 	  
	 * @param entity
	 * @return
	 */
	public String getStringRepresentation(EntityBase entity) {
		return getStringRepresentation(entity, FIELD_SEPARATOR, null);
	}

	/**
	 * Returns a String with the complete representation of the object, its fields and values separated by the value 
	 * specified in the second argument
	 * 
	 * @param entity
	 * @return
	 */
	private String getStringRepresentation(EntityBase entity, String fieldSeparator, List<String> entityFields) {
		// Variable to store the content of the entity
		StringBuilder string = new StringBuilder();
		// Get all getters methods
		List<MethodData> gettersMethods = ReflectionUtil.getInstance().getGettersMethods(entity.getClass());
		// Field list to be stored in the auditory
		List<String> fields = new ArrayList<String>();

		for (MethodData methodData : gettersMethods) {

			// If a defined field list was sent, and this is contained in the list, 
			// the method is taken for the String			
			if (entityFields == null || entityFields.contains(methodData.getFieldName())) {
				try {
					Object object = methodData.getMethod().invoke(entity);

					switch (methodData.getReturnType()) {
						case STANDARD:
							if (object != null && !object.toString().equals(StringUtils.EMPTY)) {
								fields.add(methodData.getFieldName() + "=" + object);
							} else {
								fields.add(methodData.getFieldName() + "=");
							}
							break;

						case PRIMARY_KEY_EMBEDDED:
							if (object != null) {
								for (MethodData method : ReflectionUtil.getInstance().getGettersMethods(
										object.getClass())) {
									Object returnObject = method.getMethod().invoke(object);
									if (returnObject != null && !returnObject.toString().equals(StringUtils.EMPTY)) {
										fields.add(methodData.getFieldName() + "." + method.getFieldName() + "="
												+ object);
									} else {
										fields.add(methodData.getFieldName() + "." + method.getFieldName() + "=");
									}
								}
							}

							break;
						default:
							break;
					}
				} catch (Exception ex) {
					logger.error("Error getting the String representation of the object", ex);
				}
			}
		}

		// Gets the getters methods of the base entity
		gettersMethods = ReflectionUtil.getInstance().getGettersMethods(EntityBase.class);

		for (MethodData methodData : gettersMethods) {
			// Discards the oid method
			if (!methodData.getFieldName().equals("oid")) {

				try {
					Object object = methodData.getMethod().invoke(entity);

					switch (methodData.getReturnType()) {
						case STANDARD:
							if (object != null && !object.toString().equals(StringUtils.EMPTY)) {
								fields.add(methodData.getFieldName() + "=" + object);
							} else {
								fields.add(methodData.getFieldName() + "=");
							}
							break;
						default:
							break;
					}
				} catch (Exception ex) {
					logger.error("Error getting the String representation of the object", ex);
				}
			}
		}

		if (!fields.isEmpty()) {
			//If there is only one field, it is added without the separator
			if (fields.size() == 1) {
				string.append(fields.get(0));
			} else {
				for (int i = 0; i < fields.size(); i++) {
					string.append(fields.get(i));

					//If there is the last field, is added the separator
					if (i != (fields.size() - 1)) {
						string.append(fieldSeparator);
					}
				}
			}
		}
		return string.toString();
	}

	/**
	 * Takes the String representation of an entity and returns a map with the values that contains.
	 * The key of the map is the field name and the value is what is after the equal character.
	 * 
	 * @param string
	 * @return
	 */
	public Map<String, String> getDataDelimitedBySeparator(String string) {
		return getDataDelimitedBySeparator(string, FIELD_SEPARATOR);
	}

	/**
	 * Takes the String representation of an entity and returns a map with the values that contains.
	 * The key of the map is the field name and the value is what is after the equal character.
	 * 
	 * @param string
	 * @param fieldsSeparator
	 * @return
	 */
	public Map<String, String> getDataDelimitedBySeparator(String string, String fieldsSeparator) {
		Map<String, String> data = new HashMap<String, String>();

		StringTokenizer entityData = new StringTokenizer(string, fieldsSeparator);

		while (entityData.hasMoreElements()) {
			String value = entityData.nextToken();
			data.put(value.substring(0, value.indexOf(FIIELD_VALUE_SEPARATOR)),
					value.substring(value.indexOf(FIIELD_VALUE_SEPARATOR) + 1));
		}

		return data;
	}

	/**
	 * Method that creates an instance of the class indicated in the first argument 
	 * and fills the instance class with the specified data in the second parameter 
	 * 
	 * @param cl
	 * @param data
	 * @return
	 */
	public Object getNewObjectWithData(Class<?> cl, Map<String, Object> data) {
		try {
			// Creates a new instance of the object
			Object object = cl.newInstance();

			for (Entry<String, Object> methodData : data.entrySet()) {
				// Gets the setter method
				Method method = getSetterMethod(cl, methodData.getKey()).getMethod();

				Object argumentMethodSetter = methodData.getValue();

				// Validates if the value of the attribute is null
				if (methodData.getValue() != null) {

					if (methodData.getValue().getClass().equals(Long.class)
							|| methodData.getValue().getClass().equals(BigDecimal.class)) {
						// Gets the expected data type 
						Class<?> expectedClass = getAttribute(cl, methodData.getKey()).getDataType();

						// If the data is Long
						if (methodData.getValue().getClass().equals(Long.class)) {
							if (expectedClass.equals(Integer.class)) {
								argumentMethodSetter = ((Long) argumentMethodSetter).intValue();
							} else
								if (expectedClass.equals(Short.class)) {
									argumentMethodSetter = ((Long) argumentMethodSetter).shortValue();
								} else
									if (expectedClass.equals(Byte.class)) {
										argumentMethodSetter = ((Long) argumentMethodSetter).byteValue();
									}
						} else {
							if (expectedClass.equals(Double.class)) {
								argumentMethodSetter = ((BigDecimal) argumentMethodSetter).doubleValue();
							} else
								if (expectedClass.equals(Float.class)) {
									argumentMethodSetter = ((BigDecimal) argumentMethodSetter).floatValue();
								}
						}
					}
				}

				// Invokes the seter method
				method.invoke(object, argumentMethodSetter);
			}

			return object;
		} catch (Exception ex) {
			logger.error(
					"Error when filling the data of the object class " + cl.getSimpleName(),
					ex);
			return null;
		}
	}

	/**
	 * Given an object and an attribute name, executes the get method and returns the value
	 * 
	 * @param object
	 * @param attributeName
	 * @return
	 */
	public Object executeGetMethod(Object object, String attributeName) {
		MethodData methodData = getMethodGetter(object.getClass(), attributeName);
		try {
			return methodData.getMethod().invoke(object);
		} catch (Exception e) {
			logger.error("Error invoking the setter method for the attribute " + attributeName, e);
			return null;
		}
	}

	/**
	 * Given an object and an attribute name, executes the set method.
	 * 
	 * @param object
	 * @param attributeName
	 * @param parameters
	 * @return
	 */
	public void executeSetMethod(Object object, String attributeName, Object... parameters) {
		MethodData methodData = getSetterMethod(object.getClass(), attributeName);
		try {
			methodData.getMethod().invoke(object, parameters);
		} catch (Exception e) {
			logger.error("Error invoking the setter method for the attribute " + attributeName, e);
		}
	}

	/**
	 * Generic function to clone objects 
	 * 
	 * @param o
	 * @return
	 */
	public static Object clone(Object o) {
		Object clone = null;

		try {
			clone = o.getClass().newInstance();
		} catch (InstantiationException e) {
			logger.error("Error...", e);
		} catch (IllegalAccessException e) {
			logger.error("Error...", e);
		}
		// Walk up the superclass hierarchy
		for (Class<?> obj = o.getClass(); !obj.equals(Object.class); obj = obj.getSuperclass()) {
			Field[] fields = obj.getDeclaredFields();
			for (int i = 0; i < fields.length; i++) {
				fields[i].setAccessible(true);
				try {
					// for each class/suerclass, copy all fields
					// from this object to the clone
					fields[i].set(clone, fields[i].get(o));
				} catch (IllegalArgumentException e) {
					logger.error("Error cloning the object",e);
				} catch (IllegalAccessException e) {
					logger.error("Error cloning the object",e);
				}
			}
		}
		return clone;
	}

	/**
	 * Given the entity class, returns the name of the data base table 
	 * 
	 * @param cl
	 * @return
	 */
	public String getTableName(Class<?> cl) {
		for (Annotation annotation : cl.getDeclaredAnnotations()) {
			if (annotation instanceof javax.persistence.Table) {
				javax.persistence.Table table = (javax.persistence.Table) annotation;
				return table.name();
			}
		}
		return null;
	}

	/**
	 * Given the entity class, returns the name of the field in the data base table
	 * 
	 * @param cl
	 * @param fieldName
	 * @return
	 */
	public String getDBFieldName(Class<?> cl, String fieldName) {

		Field field = null;

		for (Field declaredField : cl.getDeclaredFields()) {
			if (declaredField.getName().equals(fieldName)) {
				field = declaredField;
				break;
			}
		}

		if(field != null && field.getDeclaredAnnotations() != null){
			for (Annotation annotation : field.getDeclaredAnnotations()) {
				if (annotation instanceof javax.persistence.Column) {
					javax.persistence.Column column = (javax.persistence.Column) annotation;
					return column.name();
				}
			}
		}
		

		return null;
	}

	/**
	 * Return the toString() using the own fields of an object
	 * 
	 * @param object
	 * @return
	 */
	public String getToString(Object object) {

		if (object != null) {
			StringBuffer toString = new StringBuffer();
			toString.append(object.getClass().getSimpleName() );
			toString.append(" [");
			
			for (int i = 0; i < object.getClass().getDeclaredFields().length; i++) {
				Field field = object.getClass().getDeclaredFields()[i];
				field.setAccessible(true);

				if (!field.isAnnotationPresent(ManyToOne.class) && !field.isAnnotationPresent(OneToMany.class)
						&& !field.isAnnotationPresent(Version.class) && !field.getName().equals("serialVersionUID")) {

					try {
						String methodName = RMUtil.getInstance().normalizeFieldName(field.getName());
						Method method = object.getClass().getMethod("get" + methodName, new Class[0]);
						toString.append(field.getName() + "=" + method.invoke(object, new Object[0]));

					} catch (Exception e) {
						logger.error("Error...", e);
						toString.append(field.getName() + "=" + null);
					}

					if (i != (object.getClass().getDeclaredFields().length - 1)) {
						toString.append(", ");
					}
				}
			}

			toString.append("]");

			return toString.toString();
		}

		return StringUtils.EMPTY;

	}

	/**
	 * @param cl
	 * @param field
	 * @return
	 */
	public boolean fieldHasTransientAnnotations(Class<?> cl, String field) {
		for (FieldData fieldData : getAttributes(cl)) {
			if (fieldData.getField().getName().equals(field)) {
				if (fieldData.getField().getAnnotation(Transient.class) != null) {
					return true;
				}
				return false;
			}
		}
		return false;
	}

	/**
	 * @param cl
	 * @return
	 */
	public List<MethodData> getMethodsNoTransientFields(Class<?> cl) {
		List<MethodData> methods = new ArrayList<MethodData>();
		List<FieldData> fields = new ArrayList<FieldData>();
		for (FieldData fieldData : getAttributes(cl)) {
			if (fieldData.getField().getAnnotation(Transient.class) == null) {
				fields.add(fieldData);
			}
		}
		for (FieldData fieldData : fields) {
			methods.add(getMethodGetter(cl, fieldData.getField().getName()));
		}

		return methods;
	}
	
	/**
	 * @param cl
	 * @return
	 */
	public List<MethodData> getMethodsToExport(Class<?> cl) {
		List<MethodData> methods = new ArrayList<MethodData>();
		List<FieldData> fields = new ArrayList<FieldData>();
		
		for (FieldData fieldData : getAttributes(cl)) {
			if (fieldData.getField().getAnnotation(FieldToExport.class) != null) {
				fields.add(fieldData);
			}
		}
		for (FieldData fieldData : fields) {
			methods.add(getMethodGetter(cl, fieldData.getField().getName()));
		}

		return methods;
	}
	
	
	
	
	/**
	 * Gets the methods fields.
	 *
	 * @param cl the cl
	 * @return the methods fields
	 */
	public List<MethodData> getMethodsFields(Class<?> cl) {
		List<MethodData> methods = new ArrayList<MethodData>();
		List<FieldData> fields = new ArrayList<FieldData>();
		
		CollectionUtil.addAllIfNotNull(fields, getAttributes(cl));
		
		for (FieldData fieldData : fields) {
			CollectionUtil.addIfNotNull(methods, getMethodGetter(cl, fieldData.getField().getName()));
		}

		return methods;
	}
	
	/**
	 * @return
	 */
	public static Class<?> getTypeClass(Object obj){
		try {
			Type superClass = obj.getClass().getGenericSuperclass();
			ParameterizedType paramType = (ParameterizedType)superClass;
			return (Class<?>) paramType.getActualTypeArguments()[0];
		} catch (Exception e) {
			logger.error("Error...", e);
			return null;
		}
	}
	
	/**
	 * @param obj
	 * @return
	 */
	public static Class<?> getTypeSuperClass(Object obj){
		try {
			Class<?> superClass = obj.getClass().getSuperclass();
			ParameterizedType paramType = (ParameterizedType)superClass.getGenericSuperclass();
			return (Class<?>) paramType.getActualTypeArguments()[0];
		} catch (Exception e) {
			logger.error("Error...", e);
			return null;
		}
	}
	
	/**
	 * To string object.
	 *
	 * @param obj
	 *            the obj
	 * @return the string
	 */
	public static String toStringObject(Map obj){
		
		if(logger.isDebugEnabled()){
			
			Iterator<Entry> it = obj.entrySet().iterator();
			
			StringBuilder sb = new StringBuilder();
			
			while (it.hasNext()) {
				Map.Entry entry = (Map.Entry) it.next();
				sb.append("key="+entry.getKey()+", ");
				sb.append("value="+toStringObject(entry.getValue()));
				sb.append("\n");
				
			}
			
			return sb.toString();
		}
		
		return null;
	}
	
	/**
	 * @param obj
	 * @return
	 */
	public static String toStringObject(Object obj){
		if(logger.isDebugEnabled()){			
			return ReflectionToStringBuilder.toString(obj, ToStringStyle.DEFAULT_STYLE);
		}
		
		return null;
	}
	
	/**
	 * @param list
	 * @return
	 */
	public static String toStringList(List list){
		if(logger.isDebugEnabled()){
			
			StringBuilder sb = new StringBuilder();
			
			for (Object object : list) {
				sb.append(toStringObject(object));
				sb.append("\n");
			}
			return sb.toString();
		}
		
		return null;
	}
	
	/**
	 * Gets the public constants.
	 *
	 * @param classObj
	 *            the class obj
	 * @return the public constants
	 */
	public static Map<String, Object> getPublicConstants(Class classObj) {

		final Field[] declaredFields = classObj.getDeclaredFields();
		
		Map<String, Object> map = new HashMap<String, Object>(declaredFields.length);

		for (Field field : declaredFields) {

			final int fieldModifiers = field.getModifiers();

			if (Modifier.isFinal(fieldModifiers)
					&& Modifier.isStatic(fieldModifiers)
					&& Modifier.isPublic(fieldModifiers)) {
				
				try {
					map.put(field.getName(), field.get(null));
				} catch (IllegalArgumentException e) {
					logger.warn("Error in get value for "+field.getName(), e);
				} catch (IllegalAccessException e) {
					logger.warn("Error in get value for "+field.getName(), e);
				}
				
			}
		}

		return map;
	}
}
