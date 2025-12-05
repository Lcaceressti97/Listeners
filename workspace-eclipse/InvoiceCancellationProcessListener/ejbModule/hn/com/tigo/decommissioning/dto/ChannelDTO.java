package hn.com.tigo.decommissioning.dto;

import java.util.Date;

/**
 * This class is responsible for mapping the MEA_CHANNELS obtained from
 * the database.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 17/12/2024
 */
public class ChannelDTO extends DTO {

	private Long id;

	private String name;

	private String description;

	private Long payUpFrontNumber;

	private Long nonFiscalNote;

	private Long reserveSerialNumber;

	private Long releaseSerialNumber;

	private Long inventoryDownload;

	private Long generateTrama;

	private Long status;

	private Date created;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getPayUpFrontNumber() {
		return payUpFrontNumber;
	}

	public void setPayUpFrontNumber(Long payUpFrontNumber) {
		this.payUpFrontNumber = payUpFrontNumber;
	}

	public Long getNonFiscalNote() {
		return nonFiscalNote;
	}

	public void setNonFiscalNote(Long nonFiscalNote) {
		this.nonFiscalNote = nonFiscalNote;
	}

	public Long getReserveSerialNumber() {
		return reserveSerialNumber;
	}

	public void setReserveSerialNumber(Long reserveSerialNumber) {
		this.reserveSerialNumber = reserveSerialNumber;
	}

	public Long getReleaseSerialNumber() {
		return releaseSerialNumber;
	}

	public void setReleaseSerialNumber(Long releaseSerialNumber) {
		this.releaseSerialNumber = releaseSerialNumber;
	}

	public Long getInventoryDownload() {
		return inventoryDownload;
	}

	public void setInventoryDownload(Long inventoryDownload) {
		this.inventoryDownload = inventoryDownload;
	}

	public Long getGenerateTrama() {
		return generateTrama;
	}

	public void setGenerateTrama(Long generateTrama) {
		this.generateTrama = generateTrama;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

}
