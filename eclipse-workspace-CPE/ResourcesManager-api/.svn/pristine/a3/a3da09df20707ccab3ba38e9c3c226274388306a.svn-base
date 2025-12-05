package com.millicom.rm.api.enums;

/**
 * Listado de formatos de archivos permitido para enviar como adjuntos en los correos
 * 
 * @author gquinones
 *
 */
public enum EnumAttachmentType{
	
	PDF("enum.attachmentType.pdf","application/pdf","pdf"),
	ZIP("enum.attachmentType.zip","application/zip","zip"),
	DOC("enum.attachmentType.doc","application/msword","doc"),
	DOCX("enum.attachmentType.docx","application/vnd.openxmlformats-officedocument.wordprocessingml.document","docx"),
	PPT("enum.attachmentType.ppt","application/vnd.ms-powerpoint","ppt"),
	PPTX("enum.attachmentType.pptx","application/vnd.openxmlformats-officedocument.presentationml.presentation","pptx"),
	XLS("enum.attachmentType.xls","application/vnd.ms-excel","xls"),
	XLSX("enum.attachmentType.xlsx","application/vnd.openxmlformats-officedocument.spreadsheetml.sheet","xlsx"),
	TXT("enum.attachmentType.txt","txt/plain","txt"),
	CSV("enum.attachmentType.csv","txt/csv","csv"),
	PNG("enum.attachmentType.png","image/png","png"),
	JPG("enum.attachmentType.jpg","image/pjpeg","jpg"),
	JPEG("enum.attachmentType.jpeg","image/pjpeg","jpg"),
	BMP("enum.attachmentType.bmp","image/bmp","bmp"),
	TIF("enum.attachmentType.tif","image/tiff","tif"),
	TIFF("enum.attachmentType.tiff","image/tiff","tiff");
	
	/**
	 * 
	 */
	private String label;
	
	/**
	 * 
	 */
	private String mimeType;
	
	/**
	 * 
	 */
	private String extension;
	
	/**
	 * @param label
	 * @param mimeType
	 * @param extension
	 */
	EnumAttachmentType(String label, String mimeType, String extension) {
		this.label = label;
		this.mimeType = mimeType;
		this.extension = extension;
	}
	
	/**
	 * @return
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * @return
	 */
	public String getMimeType() {
		return mimeType;
	}

	/**
	 * @return
	 */
	public String getExtension() {
		return extension;
	}
}
