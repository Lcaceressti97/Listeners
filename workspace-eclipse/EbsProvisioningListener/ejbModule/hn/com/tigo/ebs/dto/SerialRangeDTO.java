package hn.com.tigo.ebs.dto;

/**
 * Class SerialRangeDTO.
 * 
 * @author Laurent G. Caceres
 * @since 30/01/2025
 */
public class SerialRangeDTO extends DTO{

	/** Attribute that determine fileId. */
	private long fileId; // Tipo DB: NUMBER

	/** Attribute that determine fileId. */
	private long lineId; // Tipo DB: NUMBER

	/** Attribute that determine status. */
	private String initialRange; // Tipo DB: CHAR

	/** Attribute that determine status. */
	private String endRange; // Tipo DB: CHAR

	public long getFileId() {
		return fileId;
	}

	public void setFileId(long fileId) {
		this.fileId = fileId;
	}

	public long getLineId() {
		return lineId;
	}

	public void setLineId(long lineId) {
		this.lineId = lineId;
	}

	public String getInitialRange() {
		return initialRange;
	}

	public void setInitialRange(String initialRange) {
		this.initialRange = initialRange;
	}

	public String getEndRange() {
		return endRange;
	}

	public void setEndRange(String endRange) {
		this.endRange = endRange;
	}

}
