package com.millicom.rm.api.enums;

/**
 * @author gquinones
 *
 */
public enum EnumProtocol{
	
	FTP("enum.protocol.ftp"),
	FTPS("enum.protocol.ftps"),
	FILE_SYSTEM("enum.protocol.fileSystem"),
	SHARED_FOLDER("enum.protocol.sharedFolder"),
	HTTP("enum.protocol.http");
	
	/**
	 * 
	 */
	private String label;
	
	/**
	 * @param message
	 */
	EnumProtocol(String label) {
		this.label = label;
	}
	
	/* (non-Javadoc)
	 * @see com.stefanini.core.api.enums.EnumBase#getMessage()
	 */
	public String getLabel() {
		return label;
	}
}
