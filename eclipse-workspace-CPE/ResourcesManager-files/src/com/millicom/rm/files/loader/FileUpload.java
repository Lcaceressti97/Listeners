package com.millicom.rm.files.loader;

import java.io.InputStream;
import java.io.Serializable;

/**
 * @author gquinones
 *
 */
public class FileUpload implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private String fileName;

	/**
	 * 
	 */
	private InputStream inputStream;

	/**
	 * 
	 */
	private Long size;

	/**
	 * 
	 */
	private byte[] contents;

	/**
	 * 
	 */
	private String contentType;
	
	/**
	 * 
	 */
	private String extension;

	
	/**
	 * @return
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return
	 */
	public InputStream getInputStream() {
		return inputStream;
	}

	/**
	 * @param inputStream
	 */
	public void setInputStream(InputStream inputStream) {
		this.inputStream = inputStream;
	}

	/**
	 * @return
	 */
	public Long getSize() {
		return size;
	}

	/**
	 * @param size
	 */
	public void setSize(Long size) {
		this.size = size;
	}

	/**
	 * @return
	 */
	public byte[] getContents() {
		return contents;
	}

	/**
	 * @param contents
	 */
	public void setContents(byte[] contents) {
		this.contents = contents.clone();
	}

	/**
	 * @return
	 */
	public String getContentType() {
		return contentType;
	}

	/**
	 * @param contentType
	 */
	public void setContentType(String contentType) {
		this.contentType = contentType;
	}

	/**
	 * @return
	 */
	public String getExtension() {
		return extension;
	}

	/**
	 * @param extension
	 */
	public void setExtension(String extension) {
		this.extension = extension;
	}
}
