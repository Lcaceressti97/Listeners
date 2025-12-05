package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.apache.log4j.Logger;

import hn.com.tigo.component.policypageresponse.v1.PolicyDetail;
import hn.com.tigo.component.policypageresponse.v1.PolicyPageResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Class that manages the policy.xhtml page.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 13/04/2016 11:37:36 AM 2016
 */
@ManagedBean(name = "policyBean")
@ViewScoped
public class PolicyBean extends AbstractManagedBean implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Defines the name of the Tab associated.
	 */
	private static final String ACTION_TAB = "policy_instance";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "policy";

	/**
	 * The Constant LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(PolicyBean.class);

	/**
	 * The policy detail.
	 */
	private List<PolicyDetail> policyDetail;

	/**
	 * The policy detail filter.
	 */
	private List<PolicyDetail> policyDetailFilter;

	/**
	 * The Id policy.
	 */
	private Long idPolicy;

	/**
	 * The id policy delete.
	 */
	private long idPolicyDelete;

	/**
	 * The name.
	 */
	private String name;

	/**
	 * The jndi.
	 */
	private String jndi;

	/**
	 * The is editable.
	 */
	private Boolean isEditable;

	/**
	 * The policy ejb.
	 */
	private PolicyEjb policyEjb;

	/**
	 * The allOrNothing boolean value.
	 */
	private boolean allOrNothingBool;

	/**
	 * Attribute that determines if this page comes from a parent page.
	 */
	private boolean isFromParent = false;

	/**
	 * The Nexus service EJB.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * Instantiates a new policy bean.
	 */
	public PolicyBean() {
	}

	/**
	 * Inits the policy bean and clear the fields. Also gets the used, sid, it
	 * and the authorizations.
	 */
	@PostConstruct
	public void init() {
		final ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
		if (this.getCurrentUser() == null) {

			final List<String> data = UtilServices.checkUser(context);
			this.setCurrentUser(data.get(WebConsumerConstants.CODE_CERO));
			this.setCurrentTransactionId(data.get(WebConsumerConstants.CODE_ONE));
			this.setCurrentIt(data.get(WebConsumerConstants.CODE_TWO));
		}

		if (this.getAuthorizations() == null) {
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), PolicyBean.TAB_COMP_ID, null,
					nexusServiceEjb));
		}
		this.evaluateRol();
		this.setAllOrNothingBool(false);
		loadPolicies();
	}

	/**
	 * Injects the policy ejb used to consume the policy services.
	 *
	 * @param policyEjb
	 *            the policyEjb to set
	 */
	@EJB
	public void setPolicyEjb(final PolicyEjb policyEjb) {
		this.policyEjb = policyEjb;
	}

	/**
	 * Sets the attribute that defines if this page is included within another.
	 * If it is the loading dialog must not render.
	 *
	 * @param fromParent
	 *            boolean that defines if it comes from another page.
	 */
	public void setFromParent(final boolean fromParent) {
		this.setIsFromParent(fromParent);
	}

	/**
	 * Load the policies to the data table of the xhtml.
	 */
	public void loadPolicies() {

		setIsEditable(false);
		setIdPolicy(null);
		setName("");
		setJndi("");
		setAllOrNothingBool(false);
		PolicyPageResponse policyResponse;
		try {
			policyResponse = (PolicyPageResponse) policyEjb.getPolicy(rollManager.getOriginPartition());
			setPolicyDetail(policyResponse.getPolicies().getPolicyDetails());
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Delete policy using the idPolicyDelete attribute.
	 */
	public void deletePolicy() {
		try {
			final JOSMResponse response = policyEjb.deletePolicy(String.valueOf(idPolicyDelete), rollManager.getOriginPartition());
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				response.setResponseCode(WebConsumerConstants.POLICY_DELETE);
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.DELETE.getCode(),
						"Eliminaci\u00F3n de un registro en Policy", String.valueOf((random).nextInt()), null);
				init();
			}
			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Update data of the policy to be edited from the data table to the bean.
	 *
	 * @param policyDetailItem
	 *            the policy detail item
	 */
	public void updatePolicy(final PolicyDetail policyDetailItem) {

		setIdPolicy(policyDetailItem.getIdPolicy());
		setName(policyDetailItem.getNamePolicy());
		setJndi(policyDetailItem.getJndiPolicy());
		setAllOrNothingBool(policyDetailItem.isAllOrNothingPolicy());
		setIsEditable(true);

	}

	/**
	 * Saves the policy. It creates new policies or edits an existing one
	 * depending on the isEditable attribute.
	 *
	 * @param idPolicy
	 *            id Policy parameter.
	 * @param name
	 *            name parameter.
	 * @param jndi
	 *            JNDI parameter.
	 * @param allOrNothingBool
	 *            all or nothing parameter.
	 */
	public void insertPolicy(final Long idPolicy, final String name, final String jndi, final boolean allOrNothingBool) {
		JOSMResponse response = null;
		try {
			if (isEditable) {
				response = policyEjb.updatePolicy(String.valueOf(idPolicy), name, jndi, allOrNothingBool, rollManager.getOriginPartition());
				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EDIT.getCode(),
							"Edici\u00F3n de un registro en Policy", String.valueOf((random).nextInt()), null);
					response.setResponseCode(WebConsumerConstants.POLICY_EDIT);
					init();

				}
			} else {
				response = policyEjb.insertPolicy(name, jndi, allOrNothingBool, rollManager.getOriginPartition());
				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CREATE.getCode(),
							"Creaci\u00F3n de un nuevo registro en Policy", String.valueOf((random).nextInt()), null);
					response.setResponseCode(WebConsumerConstants.POLICY_CREATE);
					init();
				}
			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);
			LOGGER.info("Successful");
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Display location.
	 */
	public void displayLocation() {
		final FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Invalid", "Values are not selected.");

		FacesContext.getCurrentInstance().addMessage(null, msg);
	}

	/**
	 * Refreshes the page and stores the log.
	 */
	public void refreshPolicyBean() {
		init();
		try {
			nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(), "Limpieza y Carga en Policy",
					String.valueOf((random).nextInt()), null);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Gets the list of policy details to be shown in the data table of the
	 * xhtml.
	 *
	 * @return the policy detail
	 */
	public List<PolicyDetail> getPolicyDetail() {
		return policyDetail;
	}

	/**
	 * Sets the policy detail list to fill the data table of the xhtml.
	 *
	 * @param policyDetail
	 *            the new policy detail
	 */
	public void setPolicyDetail(final List<PolicyDetail> policyDetail) {
		this.policyDetail = policyDetail;
	}

	/**
	 * Gets the id policy from the bean.
	 *
	 * @return the id policy
	 */
	public Long getIdPolicy() {
		return idPolicy;
	}

	/**
	 * Sets the id policy from the xhtml to the bean.
	 *
	 * @param idPolicy
	 *            the new id policy
	 */
	public void setIdPolicy(final Long idPolicy) {
		this.idPolicy = idPolicy;
	}

	/**
	 * Gets the name of the policy from the bean.
	 *
	 * @return the name of the policy.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name of the policy from the xhtml to the bean.
	 *
	 * @param name
	 *            the name of the policy
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the jndi from the bean.
	 *
	 * @return the jndi of the policy.
	 */
	public String getJndi() {
		return jndi;
	}

	/**
	 * Sets the jndi of the policy from the xhtml.
	 *
	 * @param jndi
	 *            the jdni of the policy.
	 */
	public void setJndi(final String jndi) {
		this.jndi = jndi;
	}

	/**
	 * Gets the id of the policy to delete by the delete method of the bean.
	 *
	 * @return the ID Policy Delete.
	 */
	public long getIdPolicyDelete() {
		return idPolicyDelete;
	}

	/**
	 * Sets the id of the policy to be deleted.
	 *
	 * @param idPolicyDelete
	 *            sets the ID Policy Delete.
	 */
	public void setIdPolicyDelete(final long idPolicyDelete) {
		this.idPolicyDelete = idPolicyDelete;
	}

	/**
	 * Gets the checks if is editable.
	 *
	 * @return the checks if is editable
	 */
	public Boolean getIsEditable() {
		return isEditable;
	}

	/**
	 * Sets the checks if is editable.
	 *
	 * @param isEditable
	 *            the new checks if is editable
	 */
	public void setIsEditable(final Boolean isEditable) {
		this.isEditable = isEditable;
	}

	/**
	 * Gets the policy detail list that represent the filtered data of the data
	 * table.
	 *
	 * @return the policy detail filter
	 */
	public List<PolicyDetail> getPolicyDetailFilter() {
		return policyDetailFilter;
	}

	/**
	 * Gets the booelan attribute that determines if this page is included in
	 * another one.
	 *
	 * @return the fromParent
	 */
	public boolean getIsFromParent() {
		return isFromParent;
	}

	/**
	 * Sets the boolean attribute that determines if this page is included in
	 * another one.
	 *
	 * @param fromParent
	 *            the parent form to set.
	 */
	public void setIsFromParent(final boolean fromParent) {
		this.isFromParent = fromParent;
	}

	/**
	 * Sets the policy detail filter.
	 *
	 * @param policyDetailFilter
	 *            the new policy detail filter
	 */
	public void setPolicyDetailFilter(final List<PolicyDetail> policyDetailFilter) {
		this.policyDetailFilter = policyDetailFilter;
	}

	/**
	 *
	 * Gets the all or nothing attribute of the policy from the bean.
	 *
	 * @return the allOrNothingBool
	 */
	public boolean getAllOrNothingBool() {
		return allOrNothingBool;
	}

	/**
	 *
	 * Sets the all or nothing attribute of the policy from the xhtml.
	 *
	 * @param allOrNothingBool
	 *            the allOrNothingBool to set
	 */
	public void setAllOrNothingBool(final boolean allOrNothingBool) {
		this.allOrNothingBool = allOrNothingBool;
	}

	/**
	 * Injects the Nexus EJB used to consume the nexus services.
	 *
	 * @param nexusServiceEjb
	 *            the nexus service to set on the bean.
	 */
	@EJB
	public void setNexusServiceEjb(final NexusServiceEjb nexusServiceEjb) {
		this.nexusServiceEjb = nexusServiceEjb;
	}

}
