/**
 * 
 */
package com.millicom.rm.web.beans.business.workorder;

import java.io.Serializable;
import java.util.HashMap;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.millicom.rm.web.beans.business.workorder.AdminWorkOrderImpl;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * @author jdsoto@stefanini.com
 *
 */
@ManagedBean(name = "adminWorkOrderView")
@SessionScoped
public class AdminWorkOrderView extends ManagedBeanBase implements Serializable {
	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The SECTION_MANAGER_WORKORDER constant
	 */
	private static final String SECTION_WORKORDER = "formOrderWork";

	/**
	 * The adminWorkOrderImpl attribute
	 */
	private AdminWorkOrderImpl adminWorkOrderImpl;
	
	
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminWorkOrderImpl();
	}

	@Override
	public String getFirstActiveSection() {
		return SECTION_WORKORDER;
	}

	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @return the adminWorkOrderImpl
	 */
	public AdminWorkOrderImpl getAdminWorkOrderImpl() {
		if (adminWorkOrderImpl == null) {
			adminWorkOrderImpl = new AdminWorkOrderImpl();
		}
		return adminWorkOrderImpl;
	}

	/**
	 * @param adminWorkOrderImpl
	 *            the adminWorkOrderImpl to set
	 */
	public void setAdminWorkOrderImpl(AdminWorkOrderImpl adminWorkOrderImpl) {
		this.adminWorkOrderImpl = adminWorkOrderImpl;
	}

}
