package hn.com.tigo.bsim.dto;

import java.util.Date;

public class SimcardControlDTO extends DTO {

	private long id;

	private String nameFile;

	private String simcardFile;

	private long status;

	private Date created;

	private long idSimcardPadre;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNameFile() {
		return nameFile;
	}

	public void setNameFile(String nameFile) {
		this.nameFile = nameFile;
	}

	public String getSimcardFile() {
		return simcardFile;
	}

	public void setSimcardFile(String simcardFile) {
		this.simcardFile = simcardFile;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public long getIdSimcardPadre() {
		return idSimcardPadre;
	}

	public void setIdSimcardPadre(long idSimcardPadre) {
		this.idSimcardPadre = idSimcardPadre;
	}

}
