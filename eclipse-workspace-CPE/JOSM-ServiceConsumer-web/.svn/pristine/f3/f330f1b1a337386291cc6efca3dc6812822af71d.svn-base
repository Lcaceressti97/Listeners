/*
 * @author
 */
package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.apache.log4j.Logger;
import org.primefaces.context.RequestContext;

import hn.com.tigo.component.policyinstancepageresponse.v1.PolicyInstanceDetail;
import hn.com.tigo.component.policyinstancepageresponse.v1.PolicyInstanceResponse;
import hn.com.tigo.component.policypageresponse.v1.PolicyDetail;
import hn.com.tigo.component.policypageresponse.v1.PolicyPageResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyInstanceEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Class that manages the policyInstance.xhtml page.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 15/04/2016 02:35:08 PM 2016
 */
@ManagedBean(name = "policyInstanceBean")
@ViewScoped
public class PolicyInstanceBean extends AbstractManagedBean implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The Constant LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(PolicyInstanceBean.class);

	/**
	 * The Constant EMPTY_VALUE.
	 */
	private static final String EMPTY_VALUE = "";

	/**
	 * Defines the name of the Tab associated.
	 */
	private static final String ACTION_TAB = "pp_instance";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "policy_instance";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID_POLICY = "policy";

	/**
	 * The policy instance detail.
	 */
	private List<PolicyInstanceDetail> policyInstanceDetail;

	/**
	 * Current PolicyInstanceDetail object.
	 */
	private PolicyDetail policyInstanceDetailObject;

	/**
	 * The policy instance detail filter.
	 */
	private List<PolicyInstanceDetail> policyInstanceDetailFilter;

	/**
	 * The policy detail.
	 */
	private List<PolicyDetail> policyDetail;

	/**
	 * The id policy instance.
	 */
	private Long idPolicyInstance;

	/**
	 * The Id policy.
	 */
	private Long idPolicy;

	/**
	 * The id policy delete.
	 */
	private long idPolicyInstanceDelete;

	/**
	 * The name.
	 */
	private String nameInstance;

	/**
	 * The is editable.
	 */
	private Boolean isEditable;

	/**
	 * The Nexus service EJB.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * The policy ejb.
	 */
	private PolicyInstanceEjb policyInstanceEjb;

	/**
	 * The policy ejb.
	 */
	private PolicyEjb policyEjb;

	/**
	 * The policy map.
	 */
	private Map<String, PolicyDetail> policyMap;

	/**
	 * Attribute that determines if this page comes from a parent page.
	 */
	private boolean isFromParent = false;

	/**
	 * Instantiates a new policy instance bean.
	 */
	public PolicyInstanceBean() {
	}

	/**
	 * Refreshes the page and stores the log.
	 */
	public void refreshPolicyInstanceBean() {
		init();

		try {
			nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(),
					"Limpieza y Carga en Policy Instance", String.valueOf((random).nextInt()), null);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Injects the policy instance EJB used to consume the policy instances
	 * services.
	 *
	 * @param policyInstanceEjb
	 *            the policyInstanceEjb to set
	 */
	@EJB
	public void setPolicyInstanceEjb(final PolicyInstanceEjb policyInstanceEjb) {
		this.policyInstanceEjb = policyInstanceEjb;
	}

	/**
	 * Injects the policy EJB used to consume the policy services.
	 *
	 * @param policyEjb
	 *            the policyEjb to set
	 */
	@EJB
	public void setPolicyEjb(final PolicyEjb policyEjb) {
		this.policyEjb = policyEjb;
	}

	/**
	 * Inits the policy instance bean. It clears all the data and gets the user,
	 * sid, it and authorizations.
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
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), PolicyInstanceBean.TAB_COMP_ID,
					PolicyInstanceBean.TAB_COMP_ID_POLICY, nexusServiceEjb));
		}
		this.evaluateRol();
		buildMap();
		loadPolicies();
		getParentParam();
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
	 * Builds the map of the policies to be shown on screen.
	 */
	public void buildMap() {
		try {
			final PolicyPageResponse policyResponse = (PolicyPageResponse) policyEjb.getPolicy(rollManager.getOriginPartition());
			final List<PolicyDetail> policyDetails = policyResponse.getPolicies().getPolicyDetails();

			final PolicyDetail nullValue = new PolicyDetail();
			nullValue.setIdPolicy(0L);
			nullValue.setNamePolicy(WebConsumerConstants.POLICY_LIST_NULL);

			policyDetails.add(0, nullValue);

			policyMap = new LinkedHashMap<>();
			for (PolicyDetail policyItem : policyDetails) {
				policyMap.put(String.valueOf(policyItem.getIdPolicy()), policyItem);
			}

		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Load the policy instances data using the service.
	 */
	public void loadPolicies() {

		setIsEditable(false);
		setIdPolicy(null);
		setName(EMPTY_VALUE);
		setIdPolicyInstance(null);
		try {
			final PolicyInstanceResponse policyResponse = (PolicyInstanceResponse) policyInstanceEjb.getPolicyInstance(rollManager.getOriginPartition());
			final List<PolicyInstanceDetail> policDetails = policyResponse.getPolicieInstances().getPolicyInstanceDetails();
			setPolicyInstanceDetail(policDetails);
			setPolicyInstanceDetailFilter(policDetails);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Delete policy instance using the idPolicyInstaceDelete attribute of the
	 * bean.
	 */
	public void deletePolicyInstance() {
		try {
			final JOSMResponse response = policyInstanceEjb.deletePolicyInstance(String.valueOf(idPolicyInstanceDelete), rollManager.getOriginPartition());

			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.DELETE.getCode(),
						"Eliminaci\u00F3n de un registro en PolicyInstance", String.valueOf((random).nextInt()), null);
				response.setResponseCode(WebConsumerConstants.PINSTANCE_DELETE);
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
	 * Update policy instance data panel with the data selected from the data
	 * table of the xhtml.
	 *
	 * @param policyDetailItem
	 *            the policy detail item
	 */
	public void updatePolicyInstance(final PolicyInstanceDetail policyDetailItem) {

		setIdPolicyInstance(policyDetailItem.getIdPolicyInstance());
		setName(policyDetailItem.getNamePolicyInstance());
		setIdPolicy(policyDetailItem.getIdPolicy());
		setPolicyInstanceDetailObject(this.getPolicyMap().get(String.valueOf(policyDetailItem.getIdPolicy())));
		setIsEditable(true);

	}

	/**
	 * Inserts or updates a policy instance record depending on the isEditable
	 * attribute. Uses the attributes from the bean.
	 *
	 */
	public void insertPolicyInstance() {
		JOSMResponse response = null;
		if (!this.validatePolicyInstanceLists()) {
			return;
		}

		if (this.getPolicyInstanceDetailObject() == null) {
			this.setPolicyInstanceDetailObject(new PolicyDetail());
		}
		try {
			if (isEditable) {
				response = policyInstanceEjb.updatePolicyInstance(String.valueOf(this.getIdPolicyInstance()), this.getName(),
						String.valueOf(this.getPolicyInstanceDetailObject().getIdPolicy()), rollManager.getOriginPartition());

				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EDIT.getCode(),
							"Edici\u00F3n de un registro en PolicyInstance", String.valueOf((random).nextInt()), null);
					response.setResponseCode(WebConsumerConstants.PINSTANCE_EDIT);
					init();
				}
			} else {
				response = policyInstanceEjb.insertPolicyInstance(this.getName(), String.valueOf(this.getPolicyInstanceDetailObject().getIdPolicy()),
						rollManager.getOriginPartition());
				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {

					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CREATE.getCode(),
							"Creaci\u00F3n de un nuevo registro en PolicyInstance", String.valueOf((random).nextInt()), null);
					response.setResponseCode(WebConsumerConstants.PINSTANCE_CREATE);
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
	 * Validates if the list on the page are null.
	 *
	 * @return true if the values are correct, false otherwise.
	 */
	private boolean validatePolicyInstanceLists() {
		boolean returnVal = true;
		JOSMResponse response = null;

		if (this.getPolicyInstanceDetailObject().getIdPolicy() == 0) {
			response = new JOSMResponse();
			response.setResponseCode(WebConsumerConstants.POLICY_NULL_ERROR);

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(), "", null, TAB_COMP_ID);
			final RequestContext requestContext = RequestContext.getCurrentInstance();
			UtilServices.cssValidatorProductPolicyInstance(":_idPolicyItem", requestContext, getParent());
			returnVal = false;
		}

		return returnVal;

	}

	/**
	 * Gets the policy detail list from the bean to be shown in the list of the
	 * xhtml page.
	 *
	 * @return the policy detail
	 */
	public List<PolicyDetail> getPolicyDetail() {
		return policyDetail;
	}

	/**
	 * Sets the policy detail loaded from the service.
	 *
	 * @param policyDetail
	 *            the new policy detail
	 */
	public void setPolicyDetail(final List<PolicyDetail> policyDetail) {
		this.policyDetail = policyDetail;
	}

	/**
	 * Gets the id of the selected policy stored in the bean.
	 *
	 * @return the id policy
	 */
	public Long getIdPolicy() {
		return idPolicy;
	}

	/**
	 * Sets the id of the selected policy from the xhtml to the bean.
	 *
	 * @param idPolicy
	 *            the new id policy
	 */
	public void setIdPolicy(final Long idPolicy) {
		this.idPolicy = idPolicy;
	}

	/**
	 * Gets the name of the policy instance from the bean.
	 *
	 * @return the name
	 */
	public String getName() {
		return nameInstance;
	}

	/**
	 * Sets the name of the policy instance from the xhtml to the bean.
	 *
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this.nameInstance = name;
	}

	/**
	 * Gets the policy instance detail list to be shown in the data table of the
	 * xhtml.
	 *
	 * @return the policy instance detail
	 */
	public List<PolicyInstanceDetail> getPolicyInstanceDetail() {
		return policyInstanceDetail;
	}

	/**
	 * Sets the policy instance detail list to fill the data table of the xhtml
	 * from the service.
	 *
	 * @param policyInstanceDetail
	 *            the new policy instance detail
	 */
	public void setPolicyInstanceDetail(final List<PolicyInstanceDetail> policyInstanceDetail) {
		this.policyInstanceDetail = policyInstanceDetail;
	}

	/**
	 * Gets the id of policy instance from the bean.
	 *
	 * @return the id policy instance
	 */
	public Long getIdPolicyInstance() {
		return idPolicyInstance;
	}

	/**
	 * Sets the id of the policy instance from the xhtml to the bean.
	 *
	 * @param idPolicyInstance
	 *            the new id policy instance
	 */
	public void setIdPolicyInstance(final Long idPolicyInstance) {
		this.idPolicyInstance = idPolicyInstance;
	}

	/**
	 * Gets the id of the policy instance to be deleted.
	 *
	 * @return the ID Policy Instance Delete.
	 */
	public long getIdPolicyInstanceDelete() {
		return idPolicyInstanceDelete;
	}

	/**
	 * Sets the id of the policy instance from the selected record of the data
	 * table of the xhtml to the bean.
	 *
	 * @param idPolicyInstanceDelete
	 *            sets ID Policy Instance Delete.
	 */
	public void setIdPolicyInstanceDelete(final long idPolicyInstanceDelete) {
		this.idPolicyInstanceDelete = idPolicyInstanceDelete;
	}

	/**
	 * Gets the is editable attribute that determines the operation to execute
	 * by the insertPolicy method.
	 *
	 * @return the checks if is editable
	 */
	public Boolean getIsEditable() {
		return isEditable;
	}

	/**
	 * Sets the is editable attribute that determines the operation to execute
	 * by the insertPolicy method.
	 *
	 * @param isEditable
	 *            the new checks if is editable
	 */
	public void setIsEditable(final Boolean isEditable) {
		this.isEditable = isEditable;
	}

	/**
	 * Gets the policy instance ejb injected in the bean.
	 *
	 * @return the policy ejb
	 */
	public PolicyInstanceEjb getPolicyEjb() {
		return policyInstanceEjb;
	}

	/**
	 * Injects the policy ejb used to consume the policy services.
	 *
	 * @param policyEjb
	 *            the new policy ejb
	 */
	public void setPolicyEjb(final PolicyInstanceEjb policyEjb) {
		this.policyInstanceEjb = policyEjb;
	}

	/**
	 * Gets the policy map to be shown in the list of policies of the xhtml.
	 *
	 * @return the policy map
	 */
	public Map<String, PolicyDetail> getPolicyMap() {
		return policyMap;
	}

	/**
	 * Sets the policy map from the service.
	 *
	 * @param policyMap
	 *            the policy map
	 */
	public void setPolicyMap(final Map<String, PolicyDetail> policyMap) {
		this.policyMap = policyMap;
	}

	/**
	 * Gets the policy instance detail list that represents the data filtered in
	 * the data table of the xhtml.
	 *
	 * @return the policy instance detail filter
	 */
	public List<PolicyInstanceDetail> getPolicyInstanceDetailFilter() {
		return policyInstanceDetailFilter;
	}

	/**
	 * Sets the policy instance detail filter that represents the data filtered
	 * in the data table of the xhtml.
	 *
	 * @param policyInstanceDetailFilter
	 *            the new policy instance detail filter
	 */
	public void setPolicyInstanceDetailFilter(final List<PolicyInstanceDetail> policyInstanceDetailFilter) {
		this.policyInstanceDetailFilter = policyInstanceDetailFilter;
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
	 *            the parent form to set on the bean.
	 */
	public void setIsFromParent(final boolean fromParent) {
		this.isFromParent = fromParent;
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

	/**
	 * Gets the policy selected in the policy list of the xhtml.
	 *
	 * @return the current PolicyInstanceDetail object.
	 */
	public PolicyDetail getPolicyInstanceDetailObject() {
		return policyInstanceDetailObject;
	}

	/**
	 * Sets the current Policy selected in the xhtml.
	 *
	 * @param policyInstanceDetailObject
	 *            the policy instance to set.
	 */
	public void setPolicyInstanceDetailObject(final PolicyDetail policyInstanceDetailObject) {
		this.policyInstanceDetailObject = policyInstanceDetailObject;
	}

}
