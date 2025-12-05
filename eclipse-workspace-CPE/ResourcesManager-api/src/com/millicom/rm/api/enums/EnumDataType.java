package com.millicom.rm.api.enums;

import java.math.BigDecimal;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author gquinones
 *
 */
public enum EnumDataType{
	
	STRING("enum.dataType.string", String.class),
	CHARACTER("enum.dataType.character", Character.class),
	BOOLEAN("enum.dataType.boolean", Boolean.class),
	DATE("enum.dataType.date", Date.class),
	TIME("enum.dataType.time", Time.class),
	TIMESTAMP("enum.dataType.timeStamp", Timestamp.class),
	LONG("enum.dataType.long", Long.class),
	BIGDECIMAL("enum.dataType.bigdecimal", BigDecimal.class),
	SHORT("enum.dataType.short", Short.class),
	BYTE("enum.dataType.byte", Byte.class),
	INTEGER("enum.dataType.integer", Integer.class),
	DOUBLE("enum.dataType.double", Double.class);
	
	/**
	 * The label
	 */
	private String label;
	
	/**
	 * The clazz
	 */
	private Class<?> clazz;	
	
	/**
	 * @param label
	 */
	EnumDataType(String label) {
		this.label = label;
	}
	
	/**
	 * @param label
	 * @param clazz
	 */
	EnumDataType(String label, Class<?> clazz) {
		this.label = label;
		this.clazz = clazz;
	}	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.enums.EnumBase#getLabel()
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * @return
	 */
	public Class<?> getClazz() {
		return clazz;
	}
}
