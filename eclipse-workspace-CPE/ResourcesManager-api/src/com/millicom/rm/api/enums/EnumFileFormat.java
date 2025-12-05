package com.millicom.rm.api.enums;



/**
 * 
 * @author gquinones
 */
public enum EnumFileFormat {

	SEPARATOR_DELIMITED("enum.fileFormat.separatorDelimited","txt"),
	EXCEL("enum.fileFormat.excel","xlsx"),
//	XML("enum.fileFormat.xml","xml"),
//	FIXED_POSITION("enum.fileFormat.fixedPosition","txt"),
	CSV("enum.fileFormat.csv","csv");
		
	/**
	 * 
	 */
	private String label;
	
	/**
	 * @param label
	 * @param extension
	 */
	private EnumFileFormat(String label, String extension) {
		this.label = label;
		this.extension = extension;
	}

	/**
	 * 
	 */
	private String extension;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.enums.EnumBase#getLabel()
	 */
	public String getLabel() {
		return label;
	}
	
	/**
	 * @return
	 */
	public String getExtension() {
		return extension;
	}
}
