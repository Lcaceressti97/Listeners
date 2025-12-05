package com.millicom.rm.entity.files;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumProtocol;

/**
 * Almacena la informacion de las diferentes configuraciones para localizar archivos en la aplicacion.
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_FILE_LOCATION", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))
public class FileLocation extends EntityBase implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "FILE_LOCATION_ID")
	@SequenceGenerator(name = "FILE_LOCATION_ID", sequenceName = "SEQ_FILE_LOCATION", initialValue = 1, allocationSize = 1)
	private Long id;
	
	/**
	 * 
	 */
	@Column(name = "NAME", length = 100, nullable = false)
	private String name;

	/**
	 * 
	 */
	@Column(name = "USER_LOCATION", length = 50, nullable = true)
	private String userLocation;

	/**
	 * 
	 */
	@Column(name = "PASSWORD", length = 50, nullable = true)
	private String password;

	/**
	 * 
	 */
	@Column(name = "DESCRIPTION", length = 250, nullable = true)
	private String description;

	/**
	 * 
	 */
	@Column(name = "PORT", nullable = true)
	private Integer port;

	/**
	 * 
	 */
	@Column(name = "PATH", length = 250, nullable = false)
	private String path;

	/**
	 * 
	 */
	@Column(name = "SERVER", length = 50, nullable = false)
	private String server;

	/**
	 * 
	 */
	@Column(name = "PROTOCOL_TYPE", length = 50, nullable = false)
	@Enumerated(EnumType.STRING)
	private EnumProtocol protocolType;

	/**
	 * 
	 */
	@Column(name = "HAS_PROXY", columnDefinition = "NUMBER(1,0) DEFAULT 0", nullable = false)
	private Boolean hasProxy;

	/**
	 * 
	 */
	@Column(name = "SERVER_PROXY", length = 100, nullable = true)
	private String serverProxy;

	/**
	 * 
	 */
	@Column(name = "PORT_PROXY", nullable = true)
	private Integer portProxy;

	/**
	 * 
	 */
	@Column(name = "USER_PROXY", length = 50, nullable = true)
	private String userProxy;

	/**
	 * 
	 */
	@Column(name = "PASS_PROXY", length = 50, nullable = true)
	private String passProxy;

	/* (non-Javadoc)
	 * @see com.stefanini.core.api.entity.EntityBase#getId()
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @param id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return
	 */
	public Integer getPort() {
		return port;
	}

	/**
	 * @param port
	 */
	public void setPort(Integer port) {
		this.port = port;
	}

	/**
	 * @return
	 */
	public String getPath() {
		return path;
	}

	/**
	 * @param path
	 */
	public void setPath(String path) {
		this.path = path;
	}

	/**
	 * @return
	 */
	public String getServer() {
		return server;
	}

	/**
	 * @param server
	 */
	public void setServer(String server) {
		this.server = server;
	}

	/**
	 * @param protocolType
	 */
	public void setProtocolType(EnumProtocol protocolType) {
		this.protocolType = protocolType;
	}

	/**
	 * @return
	 */
	public EnumProtocol getProtocolType() {
		return protocolType;
	}

	/**
	 * @return
	 */
	public String getUserLocation() {
		return userLocation;
	}

	/**
	 * @param userLocation
	 */
	public void setUserLocation(String userLocation) {
		this.userLocation = userLocation;
	}

	/**
	 * @return
	 */
	public Boolean getHasProxy() {
		return hasProxy;
	}

	/**
	 * @param hasProxy
	 */
	public void setHasProxy(Boolean hasProxy) {
		this.hasProxy = hasProxy;
	}

	/**
	 * @return
	 */
	public String getServerProxy() {
		return serverProxy;
	}

	/**
	 * @param serverProxy
	 */
	public void setServerProxy(String serverProxy) {
		this.serverProxy = serverProxy;
	}

	/**
	 * @return
	 */
	public Integer getPortProxy() {
		return portProxy;
	}

	/**
	 * @param portProxy
	 */
	public void setPortProxy(Integer portProxy) {
		this.portProxy = portProxy;
	}

	/**
	 * @return
	 */
	public String getUserProxy() {
		return userProxy;
	}

	/**
	 * @param userProxy
	 */
	public void setUserProxy(String userProxy) {
		this.userProxy = userProxy;
	}

	/**
	 * @return
	 */
	public String getPassProxy() {
		return passProxy;
	}

	/**
	 * @param passProxy
	 */
	public void setPassProxy(String passProxy) {
		this.passProxy = passProxy;
	}
}
