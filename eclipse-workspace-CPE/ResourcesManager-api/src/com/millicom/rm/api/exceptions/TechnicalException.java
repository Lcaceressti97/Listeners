package  com.millicom.rm.api.exceptions;

import java.util.Date;

import javax.ejb.ApplicationException;


/**
 * Represents a controlled technical exception
 * 
 * @author gquinones
 *
 */
@ApplicationException(rollback = true)
public class TechnicalException extends RuntimeException {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the unique code to trace the exception
	 */
	private String code;

	/**
	 * the user for which is throw the exception
	 */
	private String user;

	/**
	 * the datetime in which occurs the exception
	 */
	private Date dateTime;

	/**
	 * the host name
	 */
	private String hostName;

	/**
	 * the Java Virtual Machine
	 */
	private String jvmID;

	/**
	 * module in which the exception is throwed, can be a "layer", "unid code",
	 * ...., depends of what the architect want to register
	 */
	private String moduleID;

	/**
	 * True if the exception is throwing since a stateful
	 */
	private Boolean isPage = false;

	/**
     * 
     */
	public TechnicalException() {
		super();
	}

	/**
	 * @param message
	 * @param cause
	 */
	public TechnicalException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * @param message
	 */
	public TechnicalException(String message) {
		super(message);
	}

	/**
	 * @param cause
	 */
	public TechnicalException(Throwable cause) {
		super(cause);
	}

	/**
	 * @return
	 */
	public String getCode() {
		return code;
	}

	/**
	 * @param code
	 */
	public void setCode(String code) {
		this.code = code;
	}

	/**
	 * @return
	 */
	public String getUser() {
		return user;
	}

	/**
	 * @param user
	 */
	public void setUser(String user) {
		this.user = user;
	}

	/**
	 * @return
	 */
	public Date getDateTime() {
		return dateTime;
	}

	/**
	 * @param dateTime
	 */
	public void setDateTime(Date dateTime) {
		this.dateTime = dateTime;
	}

	/**
	 * @return
	 */
	public String getHostName() {
		return hostName;
	}

	/**
	 * @param hostName
	 */
	public void setHostName(String hostName) {
		this.hostName = hostName;
	}

	/**
	 * @return
	 */
	public String getJvmID() {
		return jvmID;
	}

	/**
	 * @param jvmID
	 */
	public void setJvmID(String jvmID) {
		this.jvmID = jvmID;
	}

	/**
	 * @return
	 */
	public String getModuleID() {
		return moduleID;
	}

	/**
	 * @param moduleID
	 */
	public void setModuleID(String moduleID) {
		this.moduleID = moduleID;
	}

	/**
	 * @return the isPage
	 */
	public Boolean getIsPage() {
		return isPage;
	}

	/**
	 * @param isPage the isPage to set
	 */
	public void setIsPage(Boolean isPage) {
		this.isPage = isPage;
	}	
}
