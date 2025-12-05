package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.xml.datatype.XMLGregorianCalendar;

import org.apache.log4j.Logger;
import org.primefaces.context.RequestContext;

import com.tigo.josm.component.productpolicyinstancecomponent.v1.EnumAction;

import hn.com.tigo.component.policyinstancepageresponse.v1.PolicyInstanceDetail;
import hn.com.tigo.component.policyinstancepageresponse.v1.PolicyInstanceResponse;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductPageResponse;
import hn.com.tigo.component.productpolicyinstacepagedresponse.v1.ProductPolicyInstaceDetail;
import hn.com.tigo.component.productpolicyinstacepagedresponse.v1.ProductPolicyInstacePagedResponse;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyInstanceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductPolicyInstanceEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Class that manages the ProductPolicyInstance.xhtml page.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 19/04/2016 09:27:44 AM 2016
 */
@ManagedBean(name = "productPolicyInstanceBean")
@ViewScoped
public class ProductPolicyInstanceBean extends AbstractManagedBean implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The Constant LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProductPolicyInstanceBean.class);

	/**
	 * The Constant EMPTY_VALUE.
	 */
	private static final String EMPTY_VALUE = "";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "pp_instance";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID_PINSTANCE = "policy_instance";

	/**
	 * The message to send to the nexus service when the user refreshes the
	 * page.
	 */
	private static final String NEXUS_REFRESH_MESSAGE = "Limpieza y Carga en Product Policy Instance";

	/**
	 * The policy instance detail.
	 */
	private List<ProductPolicyInstaceDetail> productPolicyInstanceDetail;

	/**
	 * The id product policy instance.
	 */
	private Long idProductPolicyInstance;

	/**
	 * The id product policy instance delete.
	 */
	private Long idProductPolicyInstanceDelete;

	/**
	 * The id product.
	 */
	private Long idProduct;

	/**
	 * The name product.
	 */
	private String nameProduct;

	/**
	 * The id policy instance.
	 */
	private Long idPolicyInstance;

	/**
	 * The name policy instance.
	 */
	private String namePolicyInstance;

	/**
	 * The start date.
	 */
	private Date startDate;

	/**
	 * The end date.
	 */
	private Date endDate;

	/**
	 * The priority.
	 */
	private Long priority;

	/**
	 * The order type.
	 */
	private EnumAction orderType;

	/**
	 * The is editable.
	 */
	private Boolean isEditable;

	/**
	 * The product ejb.
	 */
	private ProductEjb productEjb;

	/**
	 * The product policy instance ejb.
	 */
	private ProductPolicyInstanceEjb productPolicyInstanceEjb;

	/**
	 * The policy instance ejb.
	 */
	private PolicyInstanceEjb policyInstanceEjb;

	/**
	 * The Nexus service ejb.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * The order type.
	 */
	private Map<String, String> orderTypeMap;

	/**
	 * The order type.
	 */
	private Map<Long, ProductDetail> productMap;

	/**
	 * The product.
	 */
	private ProductDetail product;

	/**
	 * The policy instance map.
	 */
	private Map<String, PolicyInstanceDetail> policyInstanceMap;

	/**
	 * The policy instance.
	 */
	private PolicyInstanceDetail policyInstance;

	/**
	 * The id of the static product in case is called from the product.xhtml.
	 */
	private boolean isStaticProduct = false;

	/**
	 * The attribute that determines if the data panel must render or not.
	 */
	private boolean showPPIPanel = true;

	/**
	 * The policy instance detail filtered values.
	 */
	private List<ProductPolicyInstaceDetail> productPolicyInstanceDetailFiltered;

	/**
	 * Attribute that determines if the clean fields should reset the product
	 * list.
	 */
	private boolean isSearchByProduct = false;

	/**
	 * Instantiates a new product policy instance bean.
	 */
	public ProductPolicyInstanceBean() {
	}

	/**
	 * Sets the attribute isStaticProduct to true according to the parameter
	 * sent from the parent page. It also establish the static product to load
	 * in the list of the xhtml. If this page is NOT included from another one
	 * it loads the default parameters. This method is associate with the hidden
	 * input in the page as a value to be executed each time it updates. This
	 * element updates on load or if updated manually by another element.
	 *
	 * @param value
	 *            the parameter sent from the parent page. True: it is included
	 *            in another xhtml, false: it is a stand alone page.
	 * @param staticProduct
	 *            the product (object) to put in the list. Cannot change unless
	 *            this method is called again.
	 */
	public void setStaticProductObject(final boolean value, final ProductDetail staticProduct) {
		this.setShowPPIPanel(!value);
		if (value) {
			this.setIsStaticProduct(true);
			this.setProduct(staticProduct);
			if (staticProduct != null) {
				setIdProductPolicyInstance(null);
				setPriority(null);
				setOrderType(null);
				setIsEditable(false);
				setStartDate(null);
				setEndDate(null);
				setIdPolicyInstance(null);
				setIdPolicyInstance(null);
				setIdProduct(null);
				setNamePolicyInstance(EMPTY_VALUE);
				setNameProduct(EMPTY_VALUE);
				this.loadProductPolicyInstance(String.valueOf(staticProduct.getIdProduct()));
				this.loadProductsStatic(staticProduct);
				this.setProductPolicyInstanceDetailFiltered(this.getProductPolicyInstanceDetail());
			} else {
				this.setProductPolicyInstanceDetail(null);
				this.setProductPolicyInstanceDetailFiltered(null);
				setIdProductPolicyInstance(null);
				setIsEditable(false);
				setIdPolicyInstance(null);
				setIdProduct(null);
				setNamePolicyInstance(EMPTY_VALUE);
				setNameProduct(EMPTY_VALUE);
				setStartDate(null);
				setEndDate(null);
				setPriority(null);
				setOrderType(null);
				setIdPolicyInstance(null);
			}
		} else {
			this.setProduct(null);
			this.loadProducts();
			this.loadProductPolicyInstanceAll();
		}
	}

	/**
	 * Loads an static product sent by the parent form.
	 *
	 * @param staticProduct
	 *            the static product
	 */
	public void loadProductsStatic(final ProductDetail staticProduct) {

		final List<ProductDetail> productDetails = new ArrayList<>();

		productDetails.add(staticProduct);

		final Map<Long, ProductDetail> productMapDetail = new LinkedHashMap<>();
		for (ProductDetail detail : productDetails) {
			productMapDetail.put(detail.getIdProduct(), detail);
		}

		this.setProductMap(productMapDetail);
	}

	/**
	 * Toggles the showPanel attribute used to show or hide the data panel.
	 */
	public void showPanel() {
		this.setShowPPIPanel(!this.getShowPPIPanel());
	}

	/**
	 * Inits the product policy instance bean. It clear the attributes and gets
	 * the user, sid, it and authorizations.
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
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(),
					ProductPolicyInstanceBean.TAB_COMP_ID, ProductPolicyInstanceBean.TAB_COMP_ID_PINSTANCE, nexusServiceEjb));
		}
		this.evaluateRol();
		loadPoliciesInstances();
		loadOrderTypes();
		cleanFields();
		getParentParam();
	}

	/**
	 * Refreshes the values of the xhtml and loads the data of the product
	 * policy instance accroding to the isStaticProduct attribute.
	 *
	 * @param button
	 *            defines the button that executes this function.
	 */
	public void refreshProductPolicyInstanceBean(final String button) {
		try {
			if (!this.getIsStaticProduct() && "search".equals(button)) {
				if (this.getProduct() != null && this.getProduct().getIdProduct() != 0L) {
					loadProductPolicyInstance(String.valueOf(this.getProduct().getIdProduct()));
				} else {
					loadProductPolicyInstanceAll();
				}
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.SEARCH.getCode(),
						"Busqueda en Product Policy Instance", String.valueOf((random).nextInt()), null);
			} else if (!this.getIsStaticProduct() && "refresh".equals(button)) {
				loadProductPolicyInstanceAll();
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(), NEXUS_REFRESH_MESSAGE,
						String.valueOf((random).nextInt()), null);
			} else {
				loadProductPolicyInstance(String.valueOf(this.getProduct().getIdProduct()));
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(), NEXUS_REFRESH_MESSAGE,
						String.valueOf((random).nextInt()), null);
			}
			cleanFields();
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Load order types and fills the orderTypeMapDetail attribute.
	 */
	private void loadOrderTypes() {
		final Map<String, String> orderTypeMapDetail = new HashMap<>();
		for (EnumOrderType enumItem : EnumOrderType.values()) {
			orderTypeMapDetail.put(enumItem.value(), enumItem.value());
		}
		setOrderTypeMap(orderTypeMapDetail);
	}

	/**
	 * Loads the list of products using the service and fills the
	 * productMapDetail attribute.
	 */
	private void loadProducts() {
		try {
			final ProductPageResponse productService = (ProductPageResponse) productEjb.getProducts(String.valueOf(WebConsumerConstants.CODE_CERO),
					String.valueOf(WebConsumerConstants.CODE_CERO), rollManager.getOriginPartition());
			final List<ProductDetail> productDetails = productService.getProducts().getProductDetails();

			final ProductDetail nullValue = new ProductDetail();
			nullValue.setIdProduct(0L);
			nullValue.setDescriptionProduct(null);
			nullValue.setIdProductFamily(0L);
			nullValue.setNameProduct(WebConsumerConstants.PRODUCT_LIST_NULL);
			nullValue.setNameProductFamily(EMPTY_VALUE);
			productDetails.add(0, nullValue);

			final Map<Long, ProductDetail> productMapDetail = new HashMap<>();
			for (ProductDetail detail : productDetails) {
				productMapDetail.put(detail.getIdProduct(), detail);
			}

			setProductMap(productMapDetail);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Builds the map of product policy instances and fills the
	 * policyInstanceMap attribute.
	 */
	public void loadPoliciesInstances() {
		try {
			final PolicyInstanceResponse policyResponse = (PolicyInstanceResponse) policyInstanceEjb.getPolicyInstance(rollManager.getOriginPartition());
			final List<PolicyInstanceDetail> policyInstanceDetails = policyResponse.getPolicieInstances().getPolicyInstanceDetails();

			final PolicyInstanceDetail nullValue = new PolicyInstanceDetail();
			nullValue.setIdPolicy(0L);
			nullValue.setIdPolicyInstance(0L);
			nullValue.setNamePolicyInstance(WebConsumerConstants.PINSTANCE_LIST_NULL);
			policyInstanceDetails.add(0, nullValue);

			final Map<String, PolicyInstanceDetail> policyInstanceMapDetail = new LinkedHashMap<>();
			for (PolicyInstanceDetail policyInstanceItem : policyInstanceDetails) {
				policyInstanceMapDetail.put(String.valueOf(policyInstanceItem.getIdPolicyInstance()), policyInstanceItem);
			}
			setPolicyInstanceMap(policyInstanceMapDetail);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Loads the product policy instance for a specific product id.
	 *
	 * @param idProduct
	 *            the id product
	 */
	public void loadProductPolicyInstance(final String idProduct) {
		this.setSearchByProduct(true);
		cleanFields();
		try {
			final ProductPolicyInstacePagedResponse policyResponse = (ProductPolicyInstacePagedResponse) productPolicyInstanceEjb.getProductPolicy(idProduct,
					rollManager.getOriginPartition());
			setProductPolicyInstanceDetail(policyResponse.getProductPolicyInstaces().getProductPolicyInstaceDetails());
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Load all the product policy instances.
	 */
	public void loadProductPolicyInstanceAll() {
		this.setSearchByProduct(false);
		cleanFields();
		try {
			final ProductPolicyInstacePagedResponse policyResponse = (ProductPolicyInstacePagedResponse) productPolicyInstanceEjb
					.getProductPolicyAll(rollManager.getOriginPartition());
			setProductPolicyInstanceDetail(policyResponse.getProductPolicyInstaces().getProductPolicyInstaceDetails());
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Clean the fields of the xhtml.
	 */
	private void cleanFields() {

		setIsEditable(false);
		setIdProductPolicyInstance(null);
		setIdPolicyInstance(null);
		setIdProduct(null);
		setNameProduct(EMPTY_VALUE);
		setNamePolicyInstance(EMPTY_VALUE);
		setStartDate(null);
		setEndDate(null);
		setIdPolicyInstance(null);
		setPriority(null);
		setOrderType(null);

		final PolicyInstanceDetail policyInstanceDetail = this.getPolicyInstanceMap().get("0");
		setPolicyInstance(policyInstanceDetail);

		if (this.getProductMap() != null && !this.isSearchByProduct()) {
			final ProductDetail productDetail = this.getProductMap().get(0L);
			setProduct(productDetail);
		}

	}

	/**
	 * Delete product policy instance using the IdProductPolicyInstanceDelete
	 * attribute.
	 */
	public void deleteProductPolicyInstance() {
		try {
			final JOSMResponse response = productPolicyInstanceEjb.deleteProductPolicy(String.valueOf(getIdProductPolicyInstanceDelete()),
					rollManager.getOriginPartition());

			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.DELETE.getCode(),
						"Eliminaci\u00F3n de un registro en ProductPolicyInstance", String.valueOf((random).nextInt()), null);
				if (!this.getIsStaticProduct()) {
					loadProductPolicyInstanceAll();
				} else {
					loadProductPolicyInstance(String.valueOf(this.getProduct().getIdProduct()));
				}
				response.setResponseCode(WebConsumerConstants.PIPRODUCT_DELETE);
			}
			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Updates the data of the selected product policy instance from the data
	 * table to the data panel.
	 *
	 * @param productPolicyDetailItem
	 *            the product policy detail item
	 */
	public void updateProductPolicyInstance(final ProductPolicyInstaceDetail productPolicyDetailItem) {

		Date initialDate = null;
		Date finalDate = null;
		Long priorityUpdate = null;

		if (productPolicyDetailItem.getStartDate() != null) {
			initialDate = productPolicyDetailItem.getStartDate().toGregorianCalendar().getTime();
		}

		if (productPolicyDetailItem.getEndDate() != null) {
			finalDate = productPolicyDetailItem.getEndDate().toGregorianCalendar().getTime();
		}

		if (productPolicyDetailItem.getPriority() != null) {
			priorityUpdate = Long.valueOf(productPolicyDetailItem.getPriority());
		}

		setIdProductPolicyInstance(productPolicyDetailItem.getIdProductPolicyInstance());

		final String idPolicyInstanceString = String.valueOf(productPolicyDetailItem.getIdPolicyInstance());
		setPolicyInstance(this.getPolicyInstanceMap().get(idPolicyInstanceString));

		final ProductDetail productDetail = this.getProductMap().get(productPolicyDetailItem.getIdProduct());
		setProduct(productDetail);

		setNameProduct(productPolicyDetailItem.getNameProduct());
		setNamePolicyInstance(productPolicyDetailItem.getNamePolicyInstance());
		setStartDate(initialDate);
		setEndDate(finalDate);
		setPriority(priorityUpdate);
		if (productPolicyDetailItem.getOrderType() != null) {
			setOrderType(EnumAction.valueOf(productPolicyDetailItem.getOrderType()));
		}
		setIsEditable(true);
		this.setShowPPIPanel(true);

	}

	/**
	 * Insert or edits a product policy instance according to the isEditable
	 * value.
	 *
	 * @param idProductPolicyInstance
	 *            the id product policy instance
	 * @param startDateTime
	 *            the start date time
	 * @param endDateTime
	 *            the end date time
	 * @param priority
	 *            the priority
	 * @param orderType
	 *            the order type
	 */
	public void insertProductPolicyInstance(final String idProductPolicyInstance, final Date startDateTime, final Date endDateTime, final Long priority,
			final EnumAction orderType) {

		JOSMResponse response = null;

		if (!this.validateFields(startDateTime, endDateTime)) {
			return;
		}

		final String startDateTimeString = convertDateToString(startDateTime);
		final String endDateTimeString = convertDateToString(endDateTime);

		final String idProductValue = String.valueOf(product.getIdProduct());
		final String idPolicyInstanceValue = String.valueOf(policyInstance.getIdPolicyInstance());

		final String priorityInsert = checkNullPriority(priority);
		try {
			if (isEditable) {
				response = productPolicyInstanceEjb.updateProductPolicy(idProductPolicyInstance, idProductValue, idPolicyInstanceValue, startDateTimeString,
						endDateTimeString, priorityInsert, orderType, rollManager.getOriginPartition());
				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {

					response.setResponseCode(generateLogAndResponse(AuthorizationsNexus.EDIT, "Edici\u00F3n de un registro en ProductPolicyInstance"));
				}
			} else {
				response = productPolicyInstanceEjb.insertProductPolicy(idProductValue, idPolicyInstanceValue, startDateTimeString, endDateTimeString,
						priorityInsert, orderType, rollManager.getOriginPartition());
				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {

					response.setResponseCode(generateLogAndResponse(AuthorizationsNexus.CREATE, "Creaci\u00F3n de un nuevo registro en ProductPolicyInstance"));

				}

			}

			LOGGER.info("Successful");
			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);

		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Validates the fields that cannot be validated via JSF.
	 *
	 * @param initDate
	 *            the inital date
	 * @param finalDate
	 *            the final date
	 * @return true if the values are valid or false if they are invalid.
	 */
	private boolean validateFields(final Date initDate, final Date finalDate) {
		boolean response = true;

		if (!this.validateProductPolicyInstanceLists()) {
			response = false;
		}

		if (initDate != null && finalDate != null && initDate.after(finalDate)) {

			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.PPINSTANCE_DATE_INVALID, "", "", null, TAB_COMP_ID);
			final RequestContext requestContext = RequestContext.getCurrentInstance();
			UtilServices.cssValidatorProductPolicyInstance(":_startDateValue", requestContext, getParent());
			UtilServices.cssValidatorProductPolicyInstance(":_endDateValue", requestContext, getParent());

			response = false;
		}

		return response;
	}

	/**
	 * Converts a Date to a String with the required format of the product
	 * policy instance service.
	 *
	 * @param date
	 *            the date to convert
	 * @return the date as string
	 */
	private String convertDateToString(final Date date) {
		String dateAsString = null;
		final DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS-00:00");
		if (date != null) {
			dateAsString = df.format(date);
		}
		return dateAsString;
	}

	/**
	 * Checks if the priority field is null.
	 *
	 * @param priority
	 *            the current priority
	 *
	 * @return boolean value
	 */
	private String checkNullPriority(final Long priority) {
		String retVal = null;
		if (priority == null || priority == 0) {
			retVal = null;
		} else {
			retVal = priority.toString();
		}

		return retVal;
	}

	/**
	 * Creates the nexus log and generates a new response code for the customize
	 * message.
	 *
	 * @param enumOperationNexus
	 *            the enum to send to nexus
	 * @param logMessage
	 *            the message to send to nexus
	 * @return the new response code
	 */
	private String generateLogAndResponse(final AuthorizationsNexus enumOperationNexus, final String logMessage) {
		String newResponseCode = "";
		try {
			nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, enumOperationNexus.getCode(), logMessage,
					String.valueOf((random).nextInt()), null);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
		if (!this.getIsEditable()) {
			newResponseCode = WebConsumerConstants.PIPRODUCT_CREATE;
		} else {
			newResponseCode = WebConsumerConstants.PIPRODUCT_EDIT;

		}
		if (!this.getIsStaticProduct()) {
			loadProductPolicyInstanceAll();
		} else {
			loadProductPolicyInstance(String.valueOf(this.getProduct().getIdProduct()));
		}

		return newResponseCode;
	}

	/**
	 * Converts a gregorian type to a date type to be shown on the table for
	 * each record.
	 *
	 * @param dateToConvert
	 *            the date to convert
	 * @return the converted date
	 */
	public Date convertGregorianToDate(final XMLGregorianCalendar dateToConvert) {
		Date dateToReturn = null;
		if (dateToConvert != null) {
			dateToReturn = dateToConvert.toGregorianCalendar().getTime();
		}

		return dateToReturn;

	}

	/**
	 * Converts a gregorian type to its representation in string type to be
	 * shown on the table for each record.
	 *
	 * @param dateToConvert
	 *            the date to convert
	 * @return the converted date as string
	 */
	public String convertGregorianToString(final XMLGregorianCalendar dateToConvert) {

		return UtilServices.convertGregorianToString(dateToConvert);

	}

	/**
	 * Validates the product policy instance list.
	 *
	 * @return true if the list is not null, false otherwise.
	 */
	private boolean validateProductPolicyInstanceLists() {
		boolean returnVal = true;
		JOSMResponse response = null;
		final RequestContext requestContext = RequestContext.getCurrentInstance();
		if (this.getProduct().getIdProduct() == 0) {
			response = new JOSMResponse();
			response.setResponseCode(WebConsumerConstants.PRODUCT_NULL_ERROR);

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(), "", null, TAB_COMP_ID);

			UtilServices.cssValidatorProductPolicyInstance(":_PPIProductList", requestContext, getParent());
			returnVal = false;
		}

		if (this.getPolicyInstance().getIdPolicyInstance() == 0) {
			response = new JOSMResponse();
			response.setResponseCode(WebConsumerConstants.PINSTANCE_NULL_ERROR);

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(), "", null, TAB_COMP_ID);

			UtilServices.cssValidatorProductPolicyInstance(":_idPolicyInstanceValue", requestContext, getParent());

			returnVal = false;
		}

		return returnVal;

	}

	/**
	 * Gets the product policy instance detail list that represents the data
	 * shown on the data table of the xhtml.
	 *
	 * @return the policy instance detail
	 */
	public List<ProductPolicyInstaceDetail> getProductPolicyInstanceDetail() {
		return productPolicyInstanceDetail;
	}

	/**
	 * Sets the policy instance detail list that represents the data shown on
	 * the data table of the xhtml.
	 *
	 * @param policyInstanceDetail
	 *            the new policy instance detail
	 */
	public void setProductPolicyInstanceDetail(final List<ProductPolicyInstaceDetail> policyInstanceDetail) {
		this.productPolicyInstanceDetail = policyInstanceDetail;
	}

	/**
	 * Gets the id of the product policy instance from the bean.
	 *
	 * @return the id product policy instance
	 */
	public Long getIdProductPolicyInstance() {
		return idProductPolicyInstance;
	}

	/**
	 * Sets the id of the product policy instance from the xhtml to the bean.
	 *
	 * @param idProductPolicyInstance
	 *            the new id product policy instance
	 */
	public void setIdProductPolicyInstance(final Long idProductPolicyInstance) {
		this.idProductPolicyInstance = idProductPolicyInstance;
	}

	/**
	 * Gets the id of the selected product from the list in the xhtml.
	 *
	 * @return the id product
	 */
	public Long getIdProduct() {
		return idProduct;
	}

	/**
	 * Sets the id of the selected product from the xhtml to the bean.
	 *
	 * @param idProduct
	 *            the new id product
	 */
	public void setIdProduct(final Long idProduct) {
		this.idProduct = idProduct;
	}

	/**
	 * Gets the name of product from the bean.
	 *
	 * @return the name product
	 */
	public String getNameProduct() {
		return nameProduct;
	}

	/**
	 * Sets the name of product from the xhtml to the bean.
	 *
	 * @param nameProduct
	 *            the new name product
	 */
	public void setNameProduct(final String nameProduct) {
		this.nameProduct = nameProduct;
	}

	/**
	 * Gets the id of the selected policy instance from the xhtml list.
	 *
	 * @return the id policy instance
	 */
	public Long getIdPolicyInstance() {
		return idPolicyInstance;
	}

	/**
	 * Gets the boolean that indicates if the search will be done by a specific
	 * product.
	 *
	 * @return the isSearchByProduct
	 */
	public boolean isSearchByProduct() {
		return isSearchByProduct;
	}

	/**
	 * Sets the value of the isSearchByProduct attribute from the page to the
	 * bean.
	 *
	 * @param isSearchByProduct
	 *            the isSearchByProduct to set
	 */
	public void setSearchByProduct(final boolean isSearchByProduct) {
		this.isSearchByProduct = isSearchByProduct;
	}

	/**
	 * Sets the id of the selected policy instance from the xhtml list to the
	 * bean.
	 *
	 * @param idPolicyInstance
	 *            the new id policy instance
	 */
	public void setIdPolicyInstance(final Long idPolicyInstance) {
		this.idPolicyInstance = idPolicyInstance;
	}

	/**
	 * Gets the name of the policy instance from the bean.
	 *
	 * @return the name policy instance
	 */
	public String getNamePolicyInstance() {
		return namePolicyInstance;
	}

	/**
	 * Sets the name of the policy instance from the xhtml to the bean.
	 *
	 * @param namePolicyInstance
	 *            the new name policy instance
	 */
	public void setNamePolicyInstance(final String namePolicyInstance) {
		this.namePolicyInstance = namePolicyInstance;
	}

	/**
	 * Gets the start date of the product policy instance from the bean.
	 *
	 * @return the start date
	 */
	public Date getStartDate() {
		return startDate;
	}

	/**
	 * Sets the start date of the product policy instance from the xhtml to the
	 * bean.
	 *
	 * @param startDate
	 *            the new start date
	 */
	public void setStartDate(final Date startDate) {
		this.startDate = startDate;
	}

	/**
	 * Gets the end date of the product policy instance from the bean.
	 *
	 * @return the end date
	 */
	public Date getEndDate() {
		return endDate;
	}

	/**
	 * Gets the policy instance map to fill the policy instance list in the
	 * xhtml.
	 *
	 * @return the policy instance map
	 */
	public Map<String, PolicyInstanceDetail> getPolicyInstanceMap() {
		return policyInstanceMap;
	}

	/**
	 * Sets the policy instance map from the service to the bean.
	 *
	 * @param policyInstanceMap
	 *            the policy instance map
	 */
	public void setPolicyInstanceMap(final Map<String, PolicyInstanceDetail> policyInstanceMap) {
		this.policyInstanceMap = policyInstanceMap;
	}

	/**
	 * Gets the selected policy instance object from the bean.
	 *
	 * @return the policy instance
	 */
	public PolicyInstanceDetail getPolicyInstance() {
		return policyInstance;
	}

	/**
	 * Sets the selected policy instance object from the xhtml list to the bean.
	 *
	 * @param policyInstance
	 *            the new policy instance
	 */
	public void setPolicyInstance(final PolicyInstanceDetail policyInstance) {
		this.policyInstance = policyInstance;
	}

	/**
	 * Sets the end date of the product policy instance from the xhtml to the
	 * bean.
	 *
	 * @param endDate
	 *            the new end date
	 */
	public void setEndDate(final Date endDate) {
		this.endDate = endDate;
	}

	/**
	 * Gets isEditable attribute that indicates if the operation is an edit or
	 * an insert.
	 *
	 * @return the checks if is editable
	 */
	public Boolean getIsEditable() {
		return isEditable;
	}

	/**
	 * Sets isEditable attribute that indicates if the operation is an edit or
	 * an insert.
	 *
	 * @param isEditable
	 *            the new checks if is editable
	 */
	public void setIsEditable(final Boolean isEditable) {
		this.isEditable = isEditable;
	}

	/**
	 * Gets the priority of the product policy instance of the bean.
	 *
	 * @return the priority
	 */
	public Long getPriority() {
		return priority;
	}

	/**
	 * Sets the priority of the product policy instance from the xhtml to the
	 * bean.
	 *
	 * @param priority
	 *            the new priority
	 */
	public void setPriority(final Long priority) {
		this.priority = priority;
	}

	/**
	 * Gets the order type from the bean to be shown on the xhtm.
	 *
	 * @return the order type
	 */
	public EnumAction getOrderType() {
		return orderType;
	}

	/**
	 * Sets the order type from the xhtml to the bean.
	 *
	 * @param orderType
	 *            the new order type
	 */
	public void setOrderType(final EnumAction orderType) {
		this.orderType = orderType;
	}

	/**
	 * Injects the product policy instance ejb used to consume the product
	 * policy instance service.
	 *
	 * @param productPolicyInstanceEjb
	 *            the new product policy instance ejb
	 */
	@EJB
	public void setProductPolicyInstanceEjb(final ProductPolicyInstanceEjb productPolicyInstanceEjb) {
		this.productPolicyInstanceEjb = productPolicyInstanceEjb;
	}

	/**
	 * Inject the policy instance ejb used to consume the policy instence
	 * service.
	 *
	 * @param policyInstanceEjb
	 *            the new policy instance ejb
	 */
	@EJB
	public void setPolicyInstanceEjb(final PolicyInstanceEjb policyInstanceEjb) {
		this.policyInstanceEjb = policyInstanceEjb;
	}

	/**
	 * Gets the id of the product policy instance that has been marked for
	 * elimination from the page.
	 *
	 * @return the ID of the Product Policy Instance to delete.
	 */
	public Long getIdProductPolicyInstanceDelete() {
		return idProductPolicyInstanceDelete;
	}

	/**
	 *
	 * Sets the id of the product policy instance to delete from the xhtml to
	 * the bean.
	 *
	 * @param idProductPolicyInstanceDelete
	 *            the ID Product Policy Instance Delete.
	 */
	public void setIdProductPolicyInstanceDelete(final Long idProductPolicyInstanceDelete) {
		this.idProductPolicyInstanceDelete = idProductPolicyInstanceDelete;
	}

	/**
	 * Gets the order type map to be shown in the xhtml.
	 *
	 * @return the order type map
	 */
	public Map<String, String> getOrderTypeMap() {
		return orderTypeMap;
	}

	/**
	 * Sets the order type map from the bean to the xhtml.
	 *
	 * @param orderTypeMap
	 *            the order type map
	 */
	public void setOrderTypeMap(final Map<String, String> orderTypeMap) {
		this.orderTypeMap = orderTypeMap;
	}

	/**
	 * Gets the product map from the bean to fill the xhtml product list.
	 *
	 * @return the product map
	 */
	public Map<Long, ProductDetail> getProductMap() {
		return productMap;
	}

	/**
	 * Sets the product map from the service to the bean.
	 *
	 * @param productMap
	 *            the product map
	 */
	public void setProductMap(final Map<Long, ProductDetail> productMap) {
		this.productMap = productMap;
	}

	/**
	 * Gets the selected product from the xhtml list stored on the bean.
	 *
	 * @return the product
	 */
	public ProductDetail getProduct() {
		return product;
	}

	/**
	 * Sets the selected product from the xhtml list to the bean.
	 *
	 * @param product
	 *            the new product
	 */
	public void setProduct(final ProductDetail product) {
		this.product = product;
	}

	/**
	 * Gets the isStaticProduct attribute that indicates if the bean must load
	 * the product map with a single product.
	 *
	 * @return the isStaticProduct
	 */
	public boolean getIsStaticProduct() {
		return isStaticProduct;
	}

	/**
	 * Sets the isStaticProduct attribute that indicates if the bean must load
	 * the product map with a single product.
	 *
	 * @param isStaticProduct
	 *            the isStaticProduct to set
	 */
	public void setIsStaticProduct(final boolean isStaticProduct) {
		this.isStaticProduct = isStaticProduct;
	}

	/**
	 * Gets the show ppi panel attribute that indicates if the data panel must
	 * be shown.
	 *
	 * @return the showPanel
	 */
	public boolean getShowPPIPanel() {
		return showPPIPanel;
	}

	/**
	 * Sets the show ppi panel attribute that indicates if the data panel must
	 * be shown.
	 *
	 * @param showPPIPanel
	 *            the new show ppi panel
	 */
	public void setShowPPIPanel(final boolean showPPIPanel) {
		this.showPPIPanel = showPPIPanel;
	}

	/**
	 * Gets the product policy instance detail filtered attribute that stores
	 * the filtered data of the data table of the xhtml.
	 *
	 * @return the productPolicyInstanceDetailFiltered
	 */
	public List<ProductPolicyInstaceDetail> getProductPolicyInstanceDetailFiltered() {
		return productPolicyInstanceDetailFiltered;
	}

	/**
	 * Sets the product policy instance detail filtered attribute that stores
	 * the filtered data of the data table of the xhtml.
	 *
	 * @param productPolicyInstanceDetailFiltered
	 *            the productPolicyInstanceDetailFiltered to set
	 */
	public void setProductPolicyInstanceDetailFiltered(final List<ProductPolicyInstaceDetail> productPolicyInstanceDetailFiltered) {
		this.productPolicyInstanceDetailFiltered = productPolicyInstanceDetailFiltered;
	}

	/**
	 * Injects the product ejb used to consume the product services.
	 *
	 * @param productEjb
	 *            the productEjb to set
	 */
	@EJB
	public void setProductEjb(final ProductEjb productEjb) {
		this.productEjb = productEjb;
	}

	/**
	 * Injects the nexus service ejb used to consume the nexus services.
	 *
	 * @param nexusServiceEjb
	 *            the nexusServiceEjb to set
	 */
	@EJB
	public void setNexusServiceEjb(final NexusServiceEjb nexusServiceEjb) {
		this.nexusServiceEjb = nexusServiceEjb;
	}

}
