package com.millicom.rm.web.beans.business.shippingTechnical;

import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * AdminShippingTechnicalView.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 02-ago-2016 15:35:56 2016
 */
@ViewScoped
@ManagedBean(name = "adminShippingTechnicalView")
public class AdminShippingTechnicalView extends ManagedBeanBase {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1995884479649120576L;

	/** Attribute that determine a Constant of SECTION_MANAGER_SHIPPING_TECHNICAL. */
	private static final String SECTION_MANAGER_SHIPPING_TECHNICAL = "sectionAdminShippingTechnical";

	/** Attribute that determine adminShippingTechnicalImpl. */
	private AdminShippingTechnicalImpl adminShippingTechnicalImpl;
	
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminShippingTechnicalView.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init() {
		super.init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminShippingTechnicalImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_SHIPPING_TECHNICAL;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_SHIPPING_TECHNICAL, new DataSection(EnumSectionType.TABLE, 1));
		return sections;
	}
	
	/**
	 * Send shipping.
	 */
	public void sendShipping(){
		try {
			adminShippingTechnicalImpl.sendShipping();
		} catch (ValidationException e) {
			LOGGER.error("Error sending...", e);
			showMessageError(e);
		} catch (BaseException e) {
			LOGGER.error("Error sending...", e);
			showMessageError(new ValidationException(e.getMessage()));
		}
	}

	/**
	 * Gets the admin shipping technical impl.
	 *
	 * @return the admin shipping technical impl
	 */
	public AdminShippingTechnicalImpl getAdminShippingTechnicalImpl() {

		if (adminShippingTechnicalImpl == null) {
			adminShippingTechnicalImpl = new AdminShippingTechnicalImpl();
		}

		return adminShippingTechnicalImpl;
	}

	/**
	 * Sets the admin shipping technical impl.
	 *
	 * @param adminShippingTechnicalImpl the new admin shipping technical impl
	 */
	public void setAdminShippingTechnicalImpl(AdminShippingTechnicalImpl adminShippingTechnicalImpl) {
		this.adminShippingTechnicalImpl = adminShippingTechnicalImpl;
	}
	
}
