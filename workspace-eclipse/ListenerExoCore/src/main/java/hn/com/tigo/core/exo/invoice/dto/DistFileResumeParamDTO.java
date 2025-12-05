package hn.com.tigo.core.exo.invoice.dto;

public class DistFileResumeParamDTO extends DTO{
	 /** Attribute that determine idProceso. */
    private long idProcessFile; // DB: NUMBER

	public long getIdProcessFile() {
		return idProcessFile;
	}

	public void setIdProcessFile(long idProcessFile) {
		this.idProcessFile = idProcessFile;
	}
    
}
