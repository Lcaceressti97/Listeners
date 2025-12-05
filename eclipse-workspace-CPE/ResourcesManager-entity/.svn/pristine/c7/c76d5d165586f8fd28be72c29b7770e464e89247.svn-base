/**
 * 
 */
package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.sql.Date;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;

/**
 * @author aportiz@stefanini.com
 *
 */
@Entity
@Cacheable(false)
@Table(name = "RM_VERSION")
public class Version extends EntityBase implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    private Long id;

    @Column(name = "APP_VERSION")
    private String appVersion;

    private Long version;

    @Column(name = "RELEASE_DATE")
    private Date releaseDate;

    private String type;

    @Column(name = "INSTALLATION_DATE")
    private Date installationDate;

    @Lob
    private String description;

    /**
     * @return the id
     */

    public Long getId() {
	return id;
    }

    /**
     * @param id
     *            the id to set
     */
    public void setId(long id) {
	this.id = id;
    }

    /**
     * @return the appVersion
     */

    public String getAppVersion() {
	return appVersion;
    }

    /**
     * @param appVersion
     *            the appVersion to set
     */
    public void setAppVersion(String appVersion) {
	this.appVersion = appVersion;
    }

    /**
     * @return the version
     */
    public Long getVersion() {
	return version;
    }

    /**
     * @param version
     *            the version to set
     */
    public void setVersion(long version) {
	this.version = version;
    }

    /**
     * @return the releaseDate
     */

    public Date getReleaseDate() {
	return releaseDate;
    }

    /**
     * @param releaseDate
     *            the releaseDate to set
     */
    public void setReleaseDate(Date releaseDate) {
	this.releaseDate = releaseDate;
    }

    /**
     * @return the type
     */
    public String getType() {
	return type;
    }

    /**
     * @param type
     *            the type to set
     */
    public void setType(String type) {
	this.type = type;
    }

    /**
     * @return the installationDate
     */

    public Date getInstallationDate() {
	return installationDate;
    }

    /**
     * @param installationDate
     *            the installationDate to set
     */
    public void setInstallationDate(Date installationDate) {
	this.installationDate = installationDate;
    }

    /**
     * @return the description
     */

    public String getDescription() {
	return description;
    }

    /**
     * @param description
     *            the description to set
     */
    public void setDescription(String description) {
	this.description = description;
    }

}
