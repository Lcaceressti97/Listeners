/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.Version;

/**
 * @author Administrador
 *
 */
@Remote
public interface IVersionManagerRemote {

	public String getVersionNumber();
	public List<Version> getVersionData();

}
