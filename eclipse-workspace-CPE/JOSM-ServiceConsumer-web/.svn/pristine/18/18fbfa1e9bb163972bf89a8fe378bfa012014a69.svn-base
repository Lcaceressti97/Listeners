package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.primefaces.context.RequestContext;

import hn.com.tigo.component.parampagedresponse.v1.ParamDetail;
import hn.com.tigo.component.parampagedresponse.v1.ParamPagedResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ParamEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Class that manages the Param.xhtml page. ParamBean.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 19/04/2016 16:42:29
 *
 */
@ManagedBean(name = "paramBean")
@ViewScoped
public class ParamBean extends AbstractManagedBean implements Serializable {

	/**
	 * The default serial version.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "param";

	/**
	 * Defines the name of the Tab associated.
	 */
	private static final String ACTION_TAB = "product_param";

	/**
	 * Defines the id of the value field in the html to change its color.
	 */
	private static final String VALUE_ID = ":valueParamVal";

	/**
	 * The EJB that consumes the web services for the params.
	 */
	private ParamEjb paramEjb;

	/**
	 * The Nexus service ejb.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * The id of the param.
	 */
	private Long idParam;

	/**
	 * The name of the param.
	 */
	private String nameParam;

	/**
	 * the value of the param.
	 */
	private String valueParam;

	/**
	 * the datasource of the param.
	 */
	private String datasource;

	/**
	 * Attribute that determines if the action is an edit.
	 */
	private boolean isEdit = false;

	/**
	 * Attribute that determines the id of the param to delete.
	 */
	private Long idParamDelete;

	/**
	 * The list of params to show.
	 */
	private List<ParamDetail> params;

	/**
	 * The list that stores the filtered values.
	 */
	private List<ParamDetail> paramsFiltered;

	/**
	 * Attribute that determines if this page comes from a parent page.
	 */
	private boolean isFromParent = false;

	/**
	 * Instantiates a new message bean.
	 */
	public ParamBean() {
	}

	/**
	 * Inject the Param Ejb used to consume the param services.
	 *
	 * @param paramEjb
	 *            the param Ejb
	 */
	@EJB
	public void setParamEjb(final ParamEjb paramEjb) {
		this.paramEjb = paramEjb;
	}

	/**
	 * Injects the Nexus Service Ejb used to consume the nexus services.
	 *
	 * @param nexusService
	 *            the nexus service Ejb
	 */
	@EJB
	public void setNexusServiceEjb(final NexusServiceEjb nexusService) {
		this.nexusServiceEjb = nexusService;
	}

	/**
	 * Starts the param Bean. Also used to refresh the attributes and gets the
	 * id, sid, it and authorizations.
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
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), ParamBean.TAB_COMP_ID, null,
					nexusServiceEjb));
		}
		this.evaluateRol();
		this.setIdParam(null);
		this.setNameParam(null);
		this.setValueParam(null);
		this.setDatasource(null);
		this.setIsEdit(false);
		this.loadParams();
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
	 * Loads the all params to be shown on the screen data table.
	 *
	 */
	public void loadParams() {

		ParamPagedResponse paramService;
		try {
			paramService = (ParamPagedResponse) paramEjb.getPaginatedParams(String.valueOf(WebConsumerConstants.CODE_CERO),
					String.valueOf(WebConsumerConstants.CODE_CERO), rollManager.getOriginPartition());
			final List<ParamDetail> paramDetails = paramService.getParams().getParamDetails();
			this.setParams(paramDetails);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Updates the param data for an edit.
	 *
	 * @param detail
	 *            the dto with de data.
	 */
	public void updateParamDetail(final ParamDetail detail) {
		setIdParam(detail.getIdParam());
		setNameParam(detail.getNameParam());
		setValueParam(detail.getValue());
		setDatasource(detail.getDataSource());
		setIsEdit(true);
	}

	/**
	 * Refreshes the page and stores the log.
	 */
	public void refreshParamBean() {
		init();
		try {
			nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(), "Limpieza y Carga en Param",
					String.valueOf((random).nextInt()), null);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Saves the param to the database. It uses the attributes id, nameParam,
	 * valueParam and datasource and executes the method from the EJB according
	 * to the isEdit attribute.
	 */
	public void saveParam() {
		JOSMResponse response = null;
		try {
			if (this.getValueParam() == null || this.getValueParam().compareTo("") == 0) {
				this.setValueParam(null);
			}
			if (!this.getIsEdit()) {
				response = paramEjb.createParam(nameParam, valueParam, datasource, rollManager.getOriginPartition());
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CREATE.getCode(),
						"Creaci\u00F3n de un nuevo registro en Param", String.valueOf((random).nextInt()), null);
			} else {
				response = paramEjb.editParam(String.valueOf(idParam), nameParam, valueParam, datasource, rollManager.getOriginPartition());
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EDIT.getCode(),
						"Edici\u00F3n de un registro en Param", String.valueOf((random).nextInt()), null);
			}

			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				if (!this.getIsEdit()) {
					response.setResponseCode(WebConsumerConstants.PARAM_CREATE);
				} else {
					response.setResponseCode(WebConsumerConstants.PARAM_EDIT);
				}
				this.init();
			} else {
				response = cssValidator(response);
			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);

		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Checks the cause of the error and modify the css of the erroneous
	 * element.
	 *
	 * @param originalResponse
	 *            the response of the service
	 * @return the new response to show.
	 */
	private JOSMResponse cssValidator(final JOSMResponse originalResponse) {
		final JOSMResponse response = originalResponse;
		final RequestContext requestContext = RequestContext.getCurrentInstance();
		if ("C".equals(getDatasource()) && ("".equals(getValueParam()) || getValueParam() == null)) {
			UtilServices.cssValidatorProductPolicyInstance(VALUE_ID, requestContext, getParent());
		} else if ("PC".equals(getDatasource()) && (!"".equals(getValueParam()) || getValueParam() != null)) {
			UtilServices.cssValidatorProductPolicyInstance(VALUE_ID, requestContext, getParent());

		} else if (getDatasource() == null) {
			response.setResponseCode(WebConsumerConstants.PARAM_DATASOURCE_NULL);
			UtilServices.cssValidatorProductPolicyInstance(":_dataSourceValue", requestContext, getParent());
		}
		return response;
	}

	/**
	 * Deletes the param using the idParamDelete attribute.
	 */
	public void deleteParam() {
		try {
			final JOSMResponse response = paramEjb.deleteParam(String.valueOf(idParamDelete), rollManager.getOriginPartition());
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.DELETE.getCode(),
						"Eliminaci\u00F3n de un registro en Param", String.valueOf((random).nextInt()), null);
				response.setResponseCode(WebConsumerConstants.PARAM_DELETE);
				this.init();
			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Gets the id of the current param stored on the bean.
	 *
	 * @return the idParam
	 */
	public Long getIdParam() {
		return idParam;
	}

	/**
	 * Sets the id of the param on screen to the bean.
	 *
	 * @param idParam
	 *            the idParam to set
	 */
	public void setIdParam(final Long idParam) {
		this.idParam = idParam;
	}

	/**
	 * Gets the name of the current param on the bean.
	 *
	 * @return the nameParam
	 */
	public String getNameParam() {
		return nameParam;
	}

	/**
	 * Sets the name of the param from the screen.
	 *
	 * @param nameParam
	 *            the nameParam to set
	 */
	public void setNameParam(final String nameParam) {
		this.nameParam = nameParam;
	}

	/**
	 * Gets the value of the current param stored on the bean.
	 *
	 * @return the valueParam
	 */
	public String getValueParam() {
		return valueParam;
	}

	/**
	 * Sets the value of the param from the screen.
	 *
	 * @param valueParam
	 *            the valueParam to set
	 */
	public void setValueParam(final String valueParam) {
		this.valueParam = valueParam;
	}

	/**
	 * Gets the datasource of the current param stored on the bean.
	 *
	 * @return the datasource
	 */
	public String getDatasource() {
		return datasource;
	}

	/**
	 * Sets the datasource of the param from the screen.
	 *
	 * @param datasource
	 *            the datasource to set
	 */
	public void setDatasource(final String datasource) {
		this.datasource = datasource;
	}

	/**
	 * Gets the isEdit attribute that determines if the operation is an edit or
	 * a create.
	 *
	 * @return the isEdit
	 */
	public boolean getIsEdit() {
		return isEdit;
	}

	/**
	 * Sets the isEdit attribute from the screenn.
	 *
	 * @param isEdit
	 *            the isEdit to set
	 */
	public void setIsEdit(final boolean isEdit) {
		this.isEdit = isEdit;
	}

	/**
	 * Gets the id of the param to delete currently stored on the bean.
	 *
	 * @return the idParamDelete
	 */
	public Long getIdParamDelete() {
		return idParamDelete;
	}

	/**
	 * Sets the id of the param to delete from the screen.
	 *
	 * @param idParamDelete
	 *            the idParamDelete to set
	 */
	public void setIdParamDelete(final Long idParamDelete) {
		this.idParamDelete = idParamDelete;
	}

	/**
	 * Gets all the params to show on screen from the bean.
	 *
	 * @return the params
	 */
	public List<ParamDetail> getParams() {
		return params;
	}

	/**
	 * Sets the list of params from the service.
	 *
	 * @param params
	 *            the params to set
	 */
	public void setParams(final List<ParamDetail> params) {
		this.params = params;
	}

	/**
	 * Gets the current filtered list of params from the bean to show on screen.
	 *
	 * @return the paramsFiltered
	 */
	public List<ParamDetail> getParamsFiltered() {
		return paramsFiltered;
	}

	/**
	 * Sets the list of filtered params from the screen.
	 *
	 * @param paramsFiltered
	 *            the paramsFiltered to set
	 */
	public void setParamsFiltered(final List<ParamDetail> paramsFiltered) {
		this.paramsFiltered = paramsFiltered;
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

}
