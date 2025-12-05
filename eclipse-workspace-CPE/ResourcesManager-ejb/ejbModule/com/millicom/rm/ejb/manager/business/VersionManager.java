/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Version;
import com.millicom.rm.interfaces.manager.business.IVersionManagerPersistenceRemote;
import com.millicom.rm.interfaces.manager.business.IVersionManagerRemote;

/**
 * @author aportiz@stefanini.com
 *
 */
@Stateless(mappedName = "versionManager")
public class VersionManager extends ManagerPersistence<Version>
	implements IVersionManagerRemote, IVersionManagerPersistenceRemote {

    @PersistenceContext(unitName = "RESOURCES_MANAGER")
    EntityManager em;

    @Override
    public String getVersionNumber() {
	List<Version> versions = em.createQuery("select v from Version v order by v.id desc").getResultList();
	if (versions != null && !versions.isEmpty()) {
	    return versions.get(0).getAppVersion();
	} else {
	    return "0.0.0";
	}
    }

    public List<Version> getVersionData() {
	List<Version> versions = em.createQuery("select v from Version v order by v.id desc").getResultList();
	if (versions != null && !versions.isEmpty()) {
	    return versions;
	} else {
	    return new ArrayList<Version>();
	}
    }

    @Override
    protected EntityManager getEntityManager() {
	// TODO Auto-generated method stub
	return em;
    }

}
