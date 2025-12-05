/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.primefaces.context.RequestContext;

import com.tigo.josm.component.productbpmversioncomponent.v1.EnumAction;

import hn.com.tigo.component.bpmversionresponse.v1.BpmVersionDetail;
import hn.com.tigo.component.bpmversionresponse.v1.BpmVersionResponse;
import hn.com.tigo.component.productbpmversionpagedresponse.v1.ProductBpmVersionDetail;
import hn.com.tigo.component.productbpmversionpagedresponse.v1.ProductBpmVersionPagedResponse;
import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyDetail;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.BpmEjb;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductBpmVersionEJB;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Managed bean responsible of managing the bpm xhtml page.
 *
 * @author Gary González Zepeda
 * @version 1.0
 * @since 09/05/2016 11:14:26
 *
 */
@ManagedBean(name = "bpmBean")
@ViewScoped
public class BpmBean extends AbstractManagedBean implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The Constant TRUE_VALUE.
	 */
	private static final String TRUE_VALUE = "1";

	/**
	 * The Constant FALSE_VALUE.
	 */
	private static final String FALSE_VALUE = "0";

	/**
	 * Attribute that defines the URL token.
	 */
	private static final String URL = "bpm.url.token";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "bpmn";

	/**
	 * The start of the window.open command.
	 */
	private static final String JS_WINDOW_START = "window.open('http://";

	/**
	 * The token param.
	 */
	private static final String JS_TOKEN_PARAM = "?token=";

	/**
	 * The user param.
	 */
	private static final String JS_USER_PARAM = "&user=";

	/**
	 * The IT param.
	 */
	private static final String JS_IT_PARAM = "&it=";

	/**
	 * The bvd list.
	 */
	private List<ProductBpmVersionDetail> bvdList;

	/**
	 * The bvd list filtered.
	 */
	private List<ProductBpmVersionDetail> bvdListFiltered;

	/**
	 * BpmVersionDetail object.
	 */
	private ProductBpmVersionDetail bpmVersionDetail;

	/**
	 * The id of the product family.
	 */
	private Long idProductFamily;

	/**
	 * The xml bpm version.
	 */
	private String xmlBpmVersion;

	/**
	 * The order type.
	 */
	private Map<String, String> orderTypeMap;

	/**
	 * The order type.
	 */
	private EnumAction orderType;

	/**
	 * The all or nothing.
	 */
	private String state;

	/**
	 * Attribute that switch true or false the state of the record.
	 */
	private boolean switchState;

	/**
	 * The all or nothing map.
	 */
	private Map<String, String> stateMap;

	/**
	 * The BPM version id selected.
	 */
	private Long bpmnVersionIdSelected;

	/**
	 * The is editable.
	 */
	private Boolean isEditable;

	/**
	 * The static product family.
	 */
	private Boolean staticProductFamily = false;

	/**
	 * The id of the static product in case is called from the product.xhtml.
	 */
	private boolean showPMPanel = true;

	/**
	 * The Nexus service EJB.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * The data transfer BPM EJB.
	 */
	private BpmEjb bpmEjb;

	/**
	 * The product bpm version ejb.
	 */
	private ProductBpmVersionEJB productBpmVersionEjb;

	/**
	 * Creates a new instance of BpmBean.
	 */
	public BpmBean() {
	}

	/**
	 * Clean all the fields except the table.
	 */
	private void cleanFields() {
		setBpmnVersionIdSelected(null);
		setOrderType(null);
		setIsEditable(false);
		setSwitchState(false);
		buildMap();
	}

	/**
	 * Initialize BPMN bean and validates its session.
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
			this.setAuthorizations(
					UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), BpmBean.TAB_COMP_ID, null, nexusServiceEjb));
		}
		
		this.evaluateRol();

		cleanFields();
		loadOrderTypes();
	}

	/**
	 * Builds the map of the state of the bpm.
	 */
	private void buildMap() {

		stateMap = new HashMap<>();
		stateMap.put(TRUE_VALUE, TRUE_VALUE);
		stateMap.put(FALSE_VALUE, FALSE_VALUE);
	}

	/**
	 * Load order types to the map used in to show the valid values in the xhtml
	 * page.
	 */
	private void loadOrderTypes() {
		final Map<String, String> orderTypeMapVar = new HashMap<>();
		for (EnumOrderType enumItem : EnumOrderType.values()) {
			orderTypeMapVar.put(enumItem.value(), enumItem.value());
		}
		setOrderTypeMap(orderTypeMapVar);
	}

	/**
	 * Method that calls all current BPM versions from service.
	 *
	 * @param idProductFamily
	 *            the id product family
	 */
	public void loadData(final String idProductFamily) {
		ProductBpmVersionPagedResponse bpmVersionResponse = null;
		try {
			bpmVersionResponse = (ProductBpmVersionPagedResponse) productBpmVersionEjb.getProductBpmVersion(null, idProductFamily,
					rollManager.getOriginPartition());
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
		final List<ProductBpmVersionDetail> proVersionDetails = bpmVersionResponse.getProductBpmVersions().getProductBpmVersionDetails();
		setBvdList(proVersionDetails);
	}

	/**
	 * Method that open the editor in blank with a token value.
	 */
	public void openEditorInBlank() {
		String editorURL = null;
		try {
			editorURL = FactoryCache.getInstance().getCacheManager().retrieve().get(URL).toString();
			if (this.getCurrentTransactionId() == null) {
				UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.BPM_TOKEN_ERROR, "", "", null, TAB_COMP_ID);
			} else {
				RequestContext.getCurrentInstance()
						.execute(JS_WINDOW_START + editorURL + JS_TOKEN_PARAM + this.getCurrentTransactionId() + JS_USER_PARAM + this.getCurrentUser()
								+ JS_IT_PARAM + this.getCurrentIt() + "&idBpmVersion=-1&idProductFamily=-1&orderType=-1&bpmName=-1&pfName=-1&pPartition="
								+ rollManager.getOriginPartition() + "')");
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Method that open the editor with a token value.
	 *
	 * @param bpmVersionDetail
	 *            defines the ProductBpmVersionDetail object.
	 */
	public void openEditor(final ProductBpmVersionDetail bpmVersionDetail) {
		String editorURL = null;
		try {
			editorURL = FactoryCache.getInstance().getCacheManager().retrieve().get(URL).toString();
			final String idProductFamilyParameter = String.valueOf(bpmVersionDetail.getIdProductFamily());
			if (this.getCurrentTransactionId() == null) {
				UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.BPM_TOKEN_ERROR, "", "", null, TAB_COMP_ID);
			} else {
				RequestContext.getCurrentInstance()
						.execute(JS_WINDOW_START + editorURL + JS_TOKEN_PARAM + this.getCurrentTransactionId() + JS_USER_PARAM + this.getCurrentUser()
								+ JS_IT_PARAM + this.getCurrentIt() + "&idBpmVersion=" + bpmVersionDetail.getIdBpmVersion() + "&idProductFamily="
								+ idProductFamilyParameter + "&orderType=" + bpmVersionDetail.getOrderType() + "&bpmName="
								+ bpmVersionDetail.getNameBpmVersion() + "&pfName=" + bpmVersionDetail.getNameProductFamily() + "&pPartition="
								+ rollManager.getOriginPartition() + "')");
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Sets the static product family object. Tells the bean that it is included
	 * in a product family page and loads all the values according to a single
	 * product family.
	 *
	 * @param value
	 *            the value
	 * @param staticProductFamily
	 *            the static product family
	 */
	public void setStaticProductFamilyObject(final boolean value, final ProductFamilyDetail staticProductFamily) {
		this.setShowPMPanel(!value);
		if (value) {
			setStaticProductFamily(true);
			if (staticProductFamily != null) {
				cleanFields();
				setIdProductFamily(staticProductFamily.getIdProductFamily());

				this.loadData(String.valueOf(staticProductFamily.getIdProductFamily()));
			} else {
				this.setBvdList(null);
				this.setBvdListFiltered(null);
				cleanFields();
			}
		} else {
			this.loadData(null);
		}

	}

	/**
	 * Refresh the table and panel and saves NEXUS log.
	 */
	public void refreshBpmBean() {
		try {
			nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(),
					"Limpieza y carga de informaci\u00F3n en BPMN", String.valueOf((random).nextInt()), null);
			cleanFields();
			loadOrderTypes();
			if (this.getStaticProductFamily()) {
				this.loadData(String.valueOf(this.getIdProductFamily()));
			} else {
				this.loadData(null);
			}

			init();
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Gets the xml of the bpm to be shown on screen.
	 *
	 * @param proBpmVersionDetail
	 *            the pro BPMN version detail
	 * @return the xml
	 */
	public void getXml(final ProductBpmVersionDetail proBpmVersionDetail) {
		final String idBpmVersion = String.valueOf(proBpmVersionDetail.getIdBpmVersion());
		BpmVersionResponse bpmVersionResponse = null;
		try {
			bpmVersionResponse = (BpmVersionResponse) bpmEjb.getBpmVersionXML(idBpmVersion, rollManager.getOriginPartition());
			final List<BpmVersionDetail> bpmVersiondetailList = bpmVersionResponse.getBpmVersionList().getBpmVersionDetails();
			if (!bpmVersiondetailList.isEmpty()) {
				final String xmlResponse = bpmVersiondetailList.get(0).getBpmXml();
				setXmlBpmVersion(xmlResponse);
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Update product BPMN version data from the table to the data panel.
	 *
	 * @param proBpmVersionDetail
	 *            the pro BPMN version detail.
	 */
	public void updateProductBpmnVersion(final ProductBpmVersionDetail proBpmVersionDetail) {
		setBpmnVersionIdSelected(proBpmVersionDetail.getIdProductBpmVersion());
		setIdProductFamily(proBpmVersionDetail.getIdProductFamily());
		setOrderType(EnumAction.valueOf(proBpmVersionDetail.getOrderType()));
		setState(proBpmVersionDetail.getBpmState());
		if (TRUE_VALUE.equals(getState())) {
			setSwitchState(true);
		} else {
			setSwitchState(false);
		}
		setIsEditable(true);
		this.setShowPMPanel(true);
	}

	/**
	 * Update product BPMN version with the values of the bean setted by the
	 * xhtml page.
	 */
	public void insertProductBpmnVersion() {

		if (isSwitchState()) {
			this.state = TRUE_VALUE;
		} else {
			this.state = FALSE_VALUE;
		}

		String bpmVersionIdSelected = null;
		try {
			bpmVersionIdSelected = this.validateExists();
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

		if (bpmVersionIdSelected != null) {
			JOSMResponse response = null;
			try {
				response = productBpmVersionEjb.editProductBpmVersion(bpmVersionIdSelected, orderType, state, rollManager.getOriginPartition());
				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
					response.setResponseCode(WebConsumerConstants.BPM_EDIT);
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EDIT.getCode(),
							"Edici\u00F3n en la tabla BPMN.", String.valueOf((random).nextInt()), null);
					if (getIdProductFamily() != null) {
						this.loadData(String.valueOf(getIdProductFamily()));
					} else {
						this.loadData(null);
					}

				}
				this.refreshBpmBean();
				UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
						response.getResponseDescription(), null, TAB_COMP_ID);
			} catch (CacheException e) {
				LOGGER.error(e.getMessage(), e);
				UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);			}

		}

	}

	/**
	 * Validate exists.
	 *
	 * @return the string
	 * @throws CacheException
	 *             the cache exception
	 */
	private String validateExists() throws CacheException {
		String id = null;
		final ProductBpmVersionPagedResponse response = (ProductBpmVersionPagedResponse) productBpmVersionEjb.getProductBpmVersion(orderType,
				String.valueOf(idProductFamily), rollManager.getOriginPartition());
		if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
			id = String.valueOf(response.getProductBpmVersions().getProductBpmVersionDetails().get(0).getIdProductBpmVersion());
		}
		return id;
	}

	/**
	 * Toggles the showPanel attribute used to show or hide the data panel.
	 */
	public void showPanel() {
		final Boolean showPanel = !this.getShowPMPanel();
		this.setShowPMPanel(showPanel);
	}

	/**
	 * This method compiles the BPMN current register.
	 *
	 * @param bpmVersionDetail
	 *            gets the ProductBpmVersionDetail current object.
	 */
	public void compile(final ProductBpmVersionDetail bpmVersionDetail) {
		JOSMResponse response;
		try {
			response = bpmEjb.editBpmVersionCompilation(String.valueOf(bpmVersionDetail.getIdProductFamily()), bpmVersionDetail.getOrderType(),
					rollManager.getOriginPartition());
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				response.setResponseCode(WebConsumerConstants.BPMN_COMPILE);
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EXECUTE.getCode(),
						"Ejecuci\u00F3n de compilador.", String.valueOf((random).nextInt()), null);

			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(), response.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Gets the id product family from the bean.
	 *
	 * @return the id product family
	 */
	public Long getIdProductFamily() {
		return idProductFamily;
	}

	/**
	 * Sets the id product family from the xhtml page to the bean.
	 *
	 * @param idProductFamily
	 *            the new id product family
	 */
	public void setIdProductFamily(final Long idProductFamily) {
		this.idProductFamily = idProductFamily;
	}

	/**
	 * Gets the xml bpm version from the bean.
	 *
	 * @return the xml bpm version
	 */
	public String getXmlBpmVersion() {
		return xmlBpmVersion;
	}

	/**
	 * Sets the xml bpm version from the service.
	 *
	 * @param xmlBpmVersion
	 *            the new xml bpm version
	 */
	public void setXmlBpmVersion(final String xmlBpmVersion) {
		this.xmlBpmVersion = xmlBpmVersion;
	}

	/**
	 * Gets the product bpm version list to be shown in the data table of the
	 * xhtml page.
	 *
	 * @return the BPM version detail
	 */
	public List<ProductBpmVersionDetail> getBvdList() {
		return bvdList;
	}

	/**
	 * Sets the product bpm version list obtained by the service.
	 *
	 * @param bvdList
	 *            the new bvd list
	 */
	public void setBvdList(final List<ProductBpmVersionDetail> bvdList) {
		this.bvdList = bvdList;
	}

	/**
	 * Gets the bpm version detail.
	 *
	 * @return the current BPM version detail record
	 */
	public ProductBpmVersionDetail getBpmVersionDetail() {
		return bpmVersionDetail;
	}

	/**
	 * Sets the current BPM version detail record.
	 *
	 * @param bpmVersionDetail
	 *            the new bpm version detail
	 */
	public void setBpmVersionDetail(final ProductBpmVersionDetail bpmVersionDetail) {
		this.bpmVersionDetail = bpmVersionDetail;
	}

	/**
	 * Gets the order type map to be shown in the xhtml page.
	 *
	 * @return the order type map
	 */
	public Map<String, String> getOrderTypeMap() {
		return orderTypeMap;
	}

	/**
	 * Sets the order type map created by the loadOrder method.
	 *
	 * @param orderTypeMap
	 *            the order type map
	 */
	public void setOrderTypeMap(final Map<String, String> orderTypeMap) {
		this.orderTypeMap = orderTypeMap;
	}

	/**
	 * Gets the order type selected from the list of the page.
	 *
	 * @return the order type
	 */
	public EnumAction getOrderType() {
		return orderType;
	}

	/**
	 * Sets the order type selected from the list of the page.
	 *
	 * @param orderType
	 *            the new order type
	 */
	public void setOrderType(final EnumAction orderType) {
		this.orderType = orderType;
	}

	/**
	 * Gets the state of the bpm from the bean.
	 *
	 * @return the state
	 */
	public String getState() {
		return state;
	}

	/**
	 * Sets the state of the bpm from the xhtml page to the bean.
	 *
	 * @param state
	 *            the new state
	 */
	public void setState(final String state) {
		this.state = state;
	}

	/**
	 * Gets the state map to be shown on the xhtml page switch.
	 *
	 * @return the state map
	 */
	public Map<String, String> getStateMap() {
		return stateMap;
	}

	/**
	 * Sets the state map created by the buildMap method.
	 *
	 * @param stateMap
	 *            the state map
	 */
	public void setStateMap(final Map<String, String> stateMap) {
		this.stateMap = stateMap;
	}

	/**
	 * Gets the bpmn version id selected.
	 *
	 * @return the bpmn version id selected
	 */
	public Long getBpmnVersionIdSelected() {
		return bpmnVersionIdSelected;
	}

	/**
	 * Sets the bpmn version id selected.
	 *
	 * @param bpmnVersionIdSelected
	 *            the new bpmn version id selected
	 */
	public void setBpmnVersionIdSelected(final Long bpmnVersionIdSelected) {
		this.bpmnVersionIdSelected = bpmnVersionIdSelected;
	}

	/**
	 * Gets the checks if is editable attribute that indicates if the user is
	 * going to edit a record (true) or create a new one.
	 *
	 * @return the checks if is editable
	 */
	public Boolean getIsEditable() {
		return isEditable;
	}

	/**
	 * Sets the checks if is editable. This is modified by the xhtml page.
	 *
	 * @param isEditable
	 *            the new checks if is editable
	 */
	public void setIsEditable(final Boolean isEditable) {
		this.isEditable = isEditable;
	}

	/**
	 * Gets the showPMpanel attribute that determine if the data panel must be
	 * shown.
	 *
	 * @return true, if is show pm panel
	 */
	public boolean getShowPMPanel() {
		return showPMPanel;
	}

	/**
	 * Sets the show pm panel attribute that determines if the data panel must
	 * be shown.
	 *
	 * @param showPMPanel
	 *            the new show pm panel
	 */
	public void setShowPMPanel(final boolean showPMPanel) {
		this.showPMPanel = showPMPanel;
	}

	/**
	 * Gets the static product family that indicates if the load must be done by
	 * a single product family or not.
	 *
	 * @return the static product family
	 */
	public Boolean getStaticProductFamily() {
		return staticProductFamily;
	}

	/**
	 * Sets the static product family sent to the bean from the product family
	 * bean when this xhtml page is included.
	 *
	 * @param staticProductFamily
	 *            the new static product family
	 */
	public void setStaticProductFamily(final Boolean staticProductFamily) {
		this.staticProductFamily = staticProductFamily;
	}

	/**
	 * Gets the product bpm version list that represents the filtered values of
	 * the data table in the xhtml page.
	 *
	 * @return the bvd list filtered
	 */
	public List<ProductBpmVersionDetail> getBvdListFiltered() {
		return bvdListFiltered;
	}

	/**
	 * Sets the product bpm version list that represents the filtered values of
	 * the data table in the xhtml page.
	 *
	 * @param bvdListFiltered
	 *            the new bvd list filtered
	 */
	public void setBvdListFiltered(final List<ProductBpmVersionDetail> bvdListFiltered) {
		this.bvdListFiltered = bvdListFiltered;
	}

	/**
	 * Gets the current switch state stored in the bean.
	 *
	 * @return the switch State
	 */
	public boolean isSwitchState() {
		return switchState;
	}

	/**
	 * Sets current switch state from the xhtml page to the bean.
	 *
	 * @param switchState
	 *            defines
	 */
	public void setSwitchState(final boolean switchState) {
		this.switchState = switchState;
	}

	/**
	 * sets the Nexus EJB used to.
	 *
	 * @param nexusServiceEjb
	 *            the nexus service to set.
	 */
	@EJB
	public void setNexusServiceEjb(final NexusServiceEjb nexusServiceEjb) {
		this.nexusServiceEjb = nexusServiceEjb;
	}

	/**
	 * Gets the bpmEjb used by the bean to consume the services.
	 *
	 * @return the BpmEjb.
	 */
	public BpmEjb getBpmEjb() {
		return bpmEjb;
	}

	/**
	 * Injects the bpm EJB used to consume the bpm services.
	 *
	 * @param bpmEjb
	 *            sets the BpmEjb.
	 */
	@EJB
	public void setBpmEjb(final BpmEjb bpmEjb) {
		this.bpmEjb = bpmEjb;
	}

	/**
	 * Gets the product bpm version EJB used to consume its services.
	 *
	 * @return the ProductBpmVersionEJB.
	 */
	public ProductBpmVersionEJB getProductBpmVersionEjb() {
		return productBpmVersionEjb;
	}

	/**
	 * Injects the productBpmVersion EJB used in the bean to consume its
	 * services.
	 *
	 * @param productBpmVersionEjb
	 *            sets the ProductBpmVersionEJB.
	 */
	@EJB
	public void setProductBpmVersionEjb(final ProductBpmVersionEJB productBpmVersionEjb) {
		this.productBpmVersionEjb = productBpmVersionEjb;
	}

}
