package com.millicom.rm.api.enums;

/**
 * EnumAsyncReportStatus.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 31-may-2016 12:06:02 2016
 */
public enum EnumAsyncReportStatus {

	/** Attribute that determine PENDING. */
	PENDING("enum.asyncReport.pending",Boolean.FALSE),

	/** Attribute that determine GENERATED. */
	GENERATED("enum.asyncReport.generated",Boolean.TRUE),

	/** Attribute that determine ERROR. */
	ERROR("enum.asyncReport.error",Boolean.FALSE);

	/** Attribute that determine value. */
	private String value;
	
	/** Attribute that determine allowDownload. */
	private Boolean allowDownload;

	/**
	 * Instantiates a new enum async report status.
	 *
	 * @param value            the value
	 * @param allowDownload the allow download
	 */
	EnumAsyncReportStatus(String value,Boolean allowDownload) {
		this.value = value;
		this.allowDownload = allowDownload;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * Gets the allow download.
	 *
	 * @return the allow download
	 */
	public Boolean getAllowDownload() {
		return allowDownload;
	}

}
