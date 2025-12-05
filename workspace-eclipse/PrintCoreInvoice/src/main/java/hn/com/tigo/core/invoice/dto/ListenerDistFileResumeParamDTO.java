
package hn.com.tigo.core.invoice.dto;

import java.util.Date;

/**
 * Class ListenerDistFileParamDTO.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerDistFileResumeParamDTO extends DTO{
    /** Attribute that determine id. */
    private long id; // DB: NUMBER 
    
    /** Attribute that determine idProceso. */
    private long idProcessFile; // DB: NUMBER
    
    /** Attribute that determine idDist. */
    private long idDist; // DB: NUMBER
    
    /** Attribute that determine dateInit. */
    private Date dateInit; // DB: VARCHAR2
    
    /** Attribute that determine dateEnd. */
    private Date dateEnd; // DB: VARCHAR2
    
    /** Attribute that determine fileName. */
    private String fileName; // DB: VARCHAR2
    
    /** Attribute that determine status. */
    private long status; // DB: VARCHAR2
    
    /** Attribute that determine error. */
    private String error; // DB: VARCHAR2
    
    /** Attribute that determine createDate. */
    private Date createDate; // DB: VARCHAR2
    
    /** Attribute that determine custCod. */
    private String custCod; // DB: VARCHAR2
    
    /** Attribute that determine suscriptor. */
    private String suscriptor; // DB: VARCHAR2
    
    /** Attribute that determine suscriptor. */
    private String acctCode; // DB: VARCHAR2
    
    /** Attribute that determine xml. */
    private String xml; // DB: VARCHAR2
    
    private String notifyJson;
    
    private String uuid;
    
    private String routeId;
    
    private String accountInfo1;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdProcessFile() {
        return idProcessFile;
    }

    public void setIdProcessFile(long idProceso) {
        this.idProcessFile = idProceso;
    }

    public long getIdDist() {
        return idDist;
    }

    public void setIdDist(long idDist) {
        this.idDist = idDist;
    }

    public Date getDateInit() {
        return dateInit;
    }

    public void setDateInit(Date dateInit) {
        this.dateInit = dateInit;
    }

    public Date getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(Date dateEnd) {
        this.dateEnd = dateEnd;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getCustCod() {
        return custCod;
    }

    public void setCustCod(String custCod) {
        this.custCod = custCod;
    }

    public String getSuscriptor() {
        return suscriptor;
    }

    public void setSuscriptor(String suscriptor) {
        this.suscriptor = suscriptor;
    }

    public String getAcctCode() {
        return acctCode;
    }

    public void setAcctCode(String acctCode) {
        this.acctCode = acctCode;
    }

    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }

	public String getNotifyJson() {
		return notifyJson;
	}

	public void setNotifyJson(String notifyJson) {
		this.notifyJson = notifyJson;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public final String getRouteId() {
		return routeId;
	}

	public final void setRouteId(String routeId) {
		this.routeId = routeId;
	}

	public final String getAccountInfo1() {
		return accountInfo1;
	}

	public final void setAccountInfo1(String accountInfo1) {
		this.accountInfo1 = accountInfo1;
	}
	
	
}
