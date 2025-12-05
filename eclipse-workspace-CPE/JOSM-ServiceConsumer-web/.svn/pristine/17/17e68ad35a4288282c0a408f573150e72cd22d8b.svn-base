/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.ejb.EJB;
import javax.faces.bean.ManagedProperty;
import javax.faces.context.FacesContext;
import javax.faces.view.facelets.FaceletContext;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.service.consumer.ejb.RolEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.utils.RollManager;

/**
 * The class AbstractManagedBean contains the <Usage of this class> for
 * JOSM-ServiceConsumer-web project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 19, 2017
 */
public abstract class AbstractManagedBean {

	/**
	 * Attribute that determines the logger to use.
	 */
	protected static final Logger LOGGER = Logger.getLogger(AbstractManagedBean.class);

	/** The roll manager. */
	@ManagedProperty(name = "rollManager", value = "#{rollManager}")
	protected RollManager rollManager;

	/** The rol ejb. */
	private RolEjb rolEjb;

	/**
	 * Attribute that determine the current authorizations of the user.
	 */
	private List<String> authorizations;

	/**
	 * Attribute that determines the current logged user.
	 */
	private String currentUser = null;

	/**
	 * Attribute that determines the current transaction id.
	 */
	private String currentTransactionId = null;

	/**
	 * Attribute that determine the IT value for the log service.
	 */
	private String currentIt = null;

	/**
	 * Attribute that determine the parent form of the current screen.
	 */
	private String parent = null;

	/** Attribute that store in the nexus register. */

	protected Random random;

	/**
	 * Makes a new instance of AbstractManagedBean class.
	 */
	public AbstractManagedBean() {
		random = new Random();
	}

	/**
	 * Evaluate rol.
	 */
	protected void evaluateRol() {
		if (rollManager.validateReset()) {
			rollManager.init();
		}
		if (rollManager.getUser() == null) {
			rollManager.setUser(getCurrentUser());
		} else if (!rollManager.getUser().equals(getCurrentUser())) {
			rollManager.init();
		}
		if (!rollManager.isFlag()) {
			assignWorkSpace();
		}
	}

	/**
	 * Assign work space.
	 */
	private void assignWorkSpace() {
		try {
			List<String> rolls = getRolEjb().getRollUser(this.getCurrentUser());
			if (rolls == null) {
				rolls = new ArrayList<>();
				rolls.add("CSD Arquitecto");
			}
			final List<String> partitions = new ArrayList<>();
			for (String roll : rolls) {
				if (rollManager.getPartitions(roll) != null) {
					partitions.add(rollManager.getPartitions(roll));
				}
			}
			for (String partition : partitions) {
				rollManager.setRisksMap(partition);
			}
			rollManager.orderPartitionList();
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Gets the parent form parameter.
	 *
	 * @return the parent param
	 */
	public void getParentParam() {
		final FaceletContext faceletContext = (FaceletContext) FacesContext.getCurrentInstance().getAttributes().get(FaceletContext.FACELET_CONTEXT_KEY);
		this.parent = (String) faceletContext.getAttribute("parentForm");
	}

	/**
	 * Returns the authorizations to be used by the xhtml page to enable or
	 * disable each button.
	 *
	 * @return the authorization list.
	 */
	public List<String> getAuthorizations() {
		return authorizations;
	}

	/**
	 * Sets the authorization list obtained by the Nexus service.
	 *
	 * @param authorizations
	 *            the list of authorizations to set
	 */
	public void setAuthorizations(final List<String> authorizations) {
		this.authorizations = authorizations;
	}

	/**
	 * Return the current user logged in the xhtml page.
	 *
	 * @return the current user.
	 */
	public String getCurrentUser() {
		return currentUser;
	}

	/**
	 * Sets the current user obtained from the url of the page.
	 *
	 * @param currentUser
	 *            the new user to set
	 */
	public void setCurrentUser(final String currentUser) {
		this.currentUser = currentUser;
	}

	/**
	 * Gets the current transaction id (sid) obtained from the url.
	 *
	 * @return the current transaction.
	 */
	public String getCurrentTransactionId() {
		return currentTransactionId;
	}

	/**
	 * Sets the current transaction from the url.
	 *
	 * @param currentTransactionId
	 *            defines the current transaction.
	 */
	public void setCurrentTransactionId(final String currentTransactionId) {
		this.currentTransactionId = currentTransactionId;
	}

	/**
	 * Return the ID of the nexus tab that represents the current xhtml page.
	 *
	 * @return the current Tab ID.
	 */
	public String getCurrentIt() {
		return currentIt;
	}

	/**
	 * Sets the ID of the nexus tab that represents the current xhtml page.
	 * Obtained by the URL.
	 *
	 * @param currentIt
	 *            sets the current Tab ID.
	 */
	public void setCurrentIt(final String currentIt) {
		this.currentIt = currentIt;
	}

	/**
	 * Gets the parent id of all the elements of the page.
	 *
	 * @return the parent form value of the current screen.
	 */
	public String getParent() {
		return parent;
	}

	/**
	 * Sets the parent id of all the elements of the page from the facelet
	 * context of the current instance.
	 *
	 * @param parent
	 *            sets the parent form value of the current screen.
	 */
	public void setParent(final String parent) {
		this.parent = parent;
	}

	/**
	 * Gets the rol ejb.
	 *
	 * @return the rol ejb
	 */
	public RolEjb getRolEjb() {
		return rolEjb;
	}

	/**
	 * Sets the rol ejb.
	 *
	 * @param rolEjb
	 *            the new rol ejb
	 */
	@EJB
	public void setRolEjb(final RolEjb rolEjb) {
		this.rolEjb = rolEjb;
	}

	/**
	 * Gets the roll manager.
	 *
	 * @return the roll manager
	 */
	public RollManager getRollManager() {
		return rollManager;
	}

	/**
	 * Sets the roll manager.
	 *
	 * @param rollManager
	 *            the new roll manager
	 */
	public void setRollManager(RollManager rollManager) {
		this.rollManager = rollManager;
	}

}
