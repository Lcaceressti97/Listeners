/**
 * 
 */
package com.millicom.rm.web.version;

import java.io.Serializable;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.millicom.rm.entity.business.Version;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * @author aportiz@stefanini.com
 *
 */
@ManagedBean
@SessionScoped
public class VersionView implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private String version;
    private List<Version> versions;
    private Version selectedVersion;

    public VersionView() {

    }

    /**
     * @return the version
     */
    public String getVersion() {
	version = HandlerLookupEjb.getVersionManagerBean().getVersionNumber();
	return version;
    }

    /**
     * @param version
     *            the version to set
     */
    public void setVersion(String version) {
	this.version = version;
    }

    public void setVersions(List<Version> versions) {
	this.versions = versions;
    }

    public List<Version> getVersions() {
	versions = HandlerLookupEjb.getVersionManagerBean().getVersionData();
	return versions;
    }

    /**
     * @return the selectedVersion
     */
    public Version getSelectedVersion() {
	return selectedVersion;
    }

    /**
     * @param selectedVersion
     *            the selectedVersion to set
     */
    public void setSelectedVersion(Version selectedVersion) {
	this.selectedVersion = selectedVersion;
    }

}
