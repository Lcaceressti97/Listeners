package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.primefaces.context.RequestContext;

import com.tigo.josm.component.productparamcomponent.v1.EnumAction;

import hn.com.tigo.component.parampagedresponse.v1.ParamDetail;
import hn.com.tigo.component.parampagedresponse.v1.ParamPagedResponse;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductPageResponse;
import hn.com.tigo.component.productparampagedresponse.v1.ProductParamDetail;
import hn.com.tigo.component.productparampagedresponse.v1.ProductParamPagedResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ParamEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductParamEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Class that manages the ProductParam.xhtml page.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 19/04/2016 16:42:29
 *
 */
@ManagedBean(name = "productParamBean")
@ViewScoped
public class ProductParamBean extends AbstractManagedBean implements Serializable {

	/**
	 * The default serial version.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "product_param";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID_PARAM = "param";

	/**
	 * The EJB that consumes the web services for the params.
	 */
	private ParamEjb paramEjb;

	/**
	 * The EJB that consumes the web services of products.
	 */
	private ProductEjb productEjb;

	/**
	 * The EJB that consumes the web services of product params.
	 */
	private ProductParamEjb pParamEjb;

	/**
	 * The Nexus service ejb.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * The id of the product param.
	 */
	private Long idProductParam;

	/**
	 * The id of the product param to delete.
	 */
	private Long idProductParamDelete;

	/**
	 * The enum for the OrderType.
	 */
	private EnumAction[] orderTypes;

	/**
	 * The selected order type.
	 */
	private EnumAction selectedOrderType;

	/**
	 * The value of the product param.
	 */
	private String valuePP;

	/**
	 * The is aditional attribute of the product param.
	 */
	private String isAdditional;

	/**
	 * The list of products.
	 */
	private Map<Long, ProductDetail> products;

	/**
	 * The selected product.
	 */
	private ProductDetail product;

	/**
	 * The list of params.
	 */
	private Map<Long, ParamDetail> params;

	/**
	 * The selected param.
	 */
	private ParamDetail paramSelected;

	/**
	 * The list of product params.
	 */
	private List<ProductParamDetail> productParams;

	/**
	 * The sub list of product params with the filtered values.
	 */
	private List<ProductParamDetail> productParamsFiltered;

	/**
	 * The isEdit attribute that determine the operation type.
	 */
	private boolean isEdit;

	/**
	 * The boolean value that indicates if this page is included in another
	 * (product).
	 */
	private boolean isStaticProduct = false;

	/**
	 * Attribute that defines if the data panel must show or not.
	 */
	private boolean showPPPanel = true;

	/**
	 * Attribute that represent the boolean value of the "is additional"
	 * attribute.
	 */
	private boolean bolIsAdditional;

	/**
	 * Instantiates a new message bean.
	 */
	public ProductParamBean() {
	}

	/**
	 * Injects the param ejb used to consume the param services.
	 *
	 * @param paramEjb
	 *            the paramEjb to set
	 */
	@EJB
	public void setParamEjb(final ParamEjb paramEjb) {
		this.paramEjb = paramEjb;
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
	 * Injects the product param ejb used to consume the product param services.
	 *
	 * @param pParamEjb
	 *            the pParamEjb to set
	 */
	@EJB
	public void setpParamEjb(final ProductParamEjb pParamEjb) {
		this.pParamEjb = pParamEjb;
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

	/**
	 * Validates the product param list.
	 *
	 * @return true if the list is not null, false otherwise.
	 */
	private boolean validateProductParamLists() {
		boolean returnVal = true;
		JOSMResponse response = null;
		final RequestContext requestContext = RequestContext.getCurrentInstance();
		if (this.getProduct().getIdProduct() == 0) {
			response = new JOSMResponse();
			response.setResponseCode(WebConsumerConstants.PRODUCT_NULL_ERROR);

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(), "", null, TAB_COMP_ID);
			UtilServices.cssValidatorProductPolicyInstance(":_productList", requestContext, getParent());

			returnVal = false;
		}

		if (this.getParamSelected().getIdParam() == 0 || this.getParamSelected() == null) {
			response = new JOSMResponse();
			response.setResponseCode(WebConsumerConstants.PARAM_NULL_ERROR);
			UtilServices.cssValidatorProductPolicyInstance(":_paramList", requestContext, getParent());

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(), "", null, TAB_COMP_ID);

			returnVal = false;
		}

		return returnVal;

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

		this.setShowPPPanel(!value);
		if (value) {
			this.setIsStaticProduct(true);
			this.setProduct(staticProduct);
			if (staticProduct != null) {
				this.cleanFields();
				this.loadProductParams();
				this.loadProductsStatic();
				this.setProductParamsFiltered(this.getProductParams());
			} else {
				this.setProductParams(null);
				this.setProductParamsFiltered(null);
				this.cleanFields();
			}
		} else {
			this.setProduct(null);
			this.loadProducts();
		}
	}

	/**
	 * Toggles the showPanel attribute used to show or hide the data panel.
	 */
	public void showPanel() {
		this.setShowPPPanel(!this.getShowPPPanel());
	}

	/**
	 * Starts the product param Bean. Also used to refresh the attributes.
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
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), ProductParamBean.TAB_COMP_ID,
					ProductParamBean.TAB_COMP_ID_PARAM, nexusServiceEjb));
		}
		this.evaluateRol();
		cleanFields();
		getParentParam();
		this.loadParams();

	}

	/**
	 * Clear all the fields except the list.
	 */
	private void cleanFields() {
		this.setIdProductParam(null);
		this.setBolIsAdditional(false);
		this.setParamSelected(null);
		this.setIdProductParamDelete(null);
		this.setIsAdditional(null);
		this.setIsEdit(false);
		this.setSelectedOrderType(null);
		this.setValuePP(null);
		this.setOrderTypes();
	}

	/**
	 * Loads the all params using the service. Fills the map to be shown by the
	 * list on the screen.
	 *
	 */
	public void loadParams() {
		try {
			final ParamPagedResponse paramService = (ParamPagedResponse) paramEjb.getPaginatedParams(String.valueOf(WebConsumerConstants.CODE_CERO),
					String.valueOf(WebConsumerConstants.CODE_CERO), rollManager.getOriginPartition());
			final List<ParamDetail> paramDetails = paramService.getParams().getParamDetails();
			final ParamDetail nullValue = new ParamDetail();
			nullValue.setIdParam(0L);
			nullValue.setNameParam(WebConsumerConstants.PARAM_LIST_NULL);

			paramDetails.add(0, nullValue);

			final Map<Long, ParamDetail> paramMap = new LinkedHashMap<>();
			for (ParamDetail detail : paramDetails) {
				paramMap.put(detail.getIdParam(), detail);
			}

			this.setParams(paramMap);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Loads the product map with the static product sent by the product form.
	 */
	public void loadProductsStatic() {

		final List<ProductDetail> productDetails = new ArrayList<>();

		productDetails.add(this.getProduct());

		final Map<Long, ProductDetail> productMap = new LinkedHashMap<>();
		for (ProductDetail detail : productDetails) {
			productMap.put(detail.getIdProduct(), detail);
		}

		this.setProducts(productMap);
	}

	/**
	 * Loads all the products from the service. Fills the map that is shown by
	 * the list on the screen.
	 */
	public void loadProducts() {
		try {
			final ProductPageResponse productService = (ProductPageResponse) productEjb.getProducts(String.valueOf(WebConsumerConstants.CODE_CERO),
					String.valueOf(WebConsumerConstants.CODE_CERO), rollManager.getOriginPartition());
			final List<ProductDetail> productDetails = productService.getProducts().getProductDetails();

			final ProductDetail nullValue = new ProductDetail();
			nullValue.setIdProduct(0L);
			nullValue.setNameProduct(WebConsumerConstants.PRODUCT_LIST_NULL);

			productDetails.add(0, nullValue);

			final Map<Long, ProductDetail> productMap = new LinkedHashMap<>();
			for (ProductDetail detail : productDetails) {
				productMap.put(detail.getIdProduct(), detail);
			}

			this.setProducts(productMap);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Loads the product params that match the selected product and/or the param
	 * from the screen. If none is selected then it loads all the product
	 * params.
	 */
	public void loadProductParams() {

		String idProduct = null;
		final String idParam = null;

		if (this.getProduct() != null && this.getProduct().getIdProduct() != 0) {
			idProduct = String.valueOf(this.getProduct().getIdProduct());
		}

		try {
			final ProductParamPagedResponse pPService = (ProductParamPagedResponse) pParamEjb.getProductParamByProductAndParam(idProduct, idParam,
					rollManager.getOriginPartition());
			final List<ProductParamDetail> pPDetail = pPService.getProductParams().getProductParamDetails();

			this.setProductParams(pPDetail);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Refreshes all the elements and fills the table acording with the product
	 * and param selected.
	 *
	 * @param isSearch
	 *            boolean that defines if the data table must be fill with all
	 *            the data or the data of an specific product.
	 */
	public void refreshProductParam(final boolean isSearch) {

		if (!this.getIsStaticProduct()) {
			try {
				if (isSearch) {
					this.loadProductParams();
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.SEARCH.getCode(),
							"Busqueda en Product Param", String.valueOf((random).nextInt()), null);
				} else {
					this.setProduct(this.getProducts().get(Long.valueOf(WebConsumerConstants.CODE_CERO)));
					this.setProductParams(new ArrayList<ProductParamDetail>());
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(),
							"Limpieza y Carga en Product Param", String.valueOf((random).nextInt()), null);
				}
			} catch (CacheException e) {
				LOGGER.error(e.getMessage(), e);
				UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
			}
		} else {
			this.loadProductParams();
		}

		this.init();

	}

	/**
	 * Updates the product param data for an edit.
	 *
	 * @param detail
	 *            the dto with de data.
	 */
	public void updateProductParamDetail(final ProductParamDetail detail) {
		this.setIdProductParam(detail.getProductParam());
		this.setProduct(this.getProducts().get(detail.getIdProduct().longValue()));
		this.setParamSelected(this.getParams().get(detail.getIdParam()));
		this.setSelectedOrderType(EnumAction.valueOf(detail.getOrderType()));
		this.setValuePP(detail.getValue());
		this.setIsAdditional(detail.getIsAdditional());
		if (detail.getIsAdditional().compareTo(String.valueOf(WebConsumerConstants.CODE_CERO)) == 0) {
			this.setBolIsAdditional(false);
		} else {
			this.setBolIsAdditional(true);
		}

		this.setIsEdit(true);
		this.setShowPPPanel(true);

	}

	/**
	 * Saves the product param to the database using the attributes of the
	 * class.
	 */
	public void saveProductParam() {

		if (!this.validateProductParamLists()) {
			return;
		}

		if (checkValueNull()) {
			this.setValuePP(null);
		}
		String idProduct = null;
		String idParam = null;

		if (product != null) {
			idProduct = String.valueOf(product.getIdProduct());
		}

		if (paramSelected != null) {
			idParam = String.valueOf(paramSelected.getIdParam());
		}

		if (this.getBolIsAdditional()) {
			this.setIsAdditional("1");
		} else {
			this.setIsAdditional("0");
		}

		this.executeSaveProductParam(idProduct, idParam);

	}

	/**
	 * Execute save product param.
	 *
	 * @param idProduct
	 *            the id product
	 * @param idParam
	 *            the id param
	 */
	private void executeSaveProductParam(final String idProduct, final String idParam) {
		final JOSMResponse response;
		try {
			if (!this.getIsEdit()) {
				response = pParamEjb.createProductParam(idProduct, selectedOrderType, idParam, valuePP, getIsAdditional(), rollManager.getOriginPartition());
				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CREATE.getCode(),
							"Creaci\u00F3n de un nuevo registro en ProductParam", String.valueOf((random).nextInt()), null);
					response.setResponseCode(WebConsumerConstants.PRODUCTPARAM_CREATE);
					this.refreshProductParam(true);
				}

			} else {
				response = pParamEjb.editProductParam(String.valueOf(idProductParam), idProduct, selectedOrderType, idParam, valuePP, getIsAdditional(),
						rollManager.getOriginPartition());
				if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EDIT.getCode(),
							"Edici\u00F3n de un registro en ProductParam", String.valueOf((random).nextInt()), null);
					response.setResponseCode(WebConsumerConstants.PRODUCTPARAM_EDIT);
					this.refreshProductParam(true);
				}

			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Checks if the field "value" is empty.
	 *
	 * @return the boolean value
	 */
	private boolean checkValueNull() {
		return this.getValuePP() == null || this.getValuePP().compareTo("") == 0;
	}

	/**
	 * Deletes the message using the idProductParamDelete.
	 */
	public void deleteProductParam() {
		try {
			final JOSMResponse response = pParamEjb.deleteProductParam(String.valueOf(idProductParamDelete), rollManager.getOriginPartition());

			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.DELETE.getCode(),
						"Eliminaci\u00F3n de un registro en ProductParam", String.valueOf((random).nextInt()), null);
				this.refreshProductParam(true);
				response.setResponseCode(WebConsumerConstants.PRODUCTPARAM_DELETE);
			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Gets the id of the product param attribute from the bean.
	 *
	 * @return the idProductParam
	 */
	public Long getIdProductParam() {
		return idProductParam;
	}

	/**
	 * Sets the id of the product param to the bean from the xhtml element.
	 *
	 * @param idProductParam
	 *            the idProductParam to set
	 */
	public void setIdProductParam(final Long idProductParam) {
		this.idProductParam = idProductParam;
	}

	/**
	 * Gets the id of the product param to delete stored in the bean.
	 *
	 * @return the idProductParamDelete
	 */
	public Long getIdProductParamDelete() {
		return idProductParamDelete;
	}

	/**
	 * Sets the id of the product param to delete from the xhtml element.
	 *
	 * @param idProductParamDelete
	 *            the idProductParamDelete to set
	 */
	public void setIdProductParamDelete(final Long idProductParamDelete) {
		this.idProductParamDelete = idProductParamDelete;
	}

	/**
	 * Gets the selected order type attribute stored in the bean.
	 *
	 * @return the selectedOrderType
	 */
	public EnumAction getSelectedOrderType() {
		return selectedOrderType;
	}

	/**
	 * Sets the selected order type from de xhtml element.
	 *
	 * @param selectedOrderType
	 *            the selectedOrderType to set
	 */
	public void setSelectedOrderType(final EnumAction selectedOrderType) {
		this.selectedOrderType = selectedOrderType;
	}

	/**
	 * Gets the value of the product param stored in the bean.
	 *
	 * @return the valuePP
	 */
	public String getValuePP() {
		return valuePP;
	}

	/**
	 * Sets the value of the product param from the xhtml element.
	 *
	 * @param valuePP
	 *            the valuePP to set
	 */
	public void setValuePP(final String valuePP) {
		this.valuePP = valuePP;
	}

	/**
	 * Gets the is additional attribute stored in the bean.
	 *
	 * @return the isAdditional
	 */
	public String getIsAdditional() {
		return isAdditional;
	}

	/**
	 * Sets the isAdditional attribute of the bean from the xhtml element.
	 *
	 * @param isAdditional
	 *            the isAdditional to set
	 */
	public void setIsAdditional(final String isAdditional) {
		this.isAdditional = isAdditional;
	}

	/**
	 * Gets the products map to be shown on the xhtml element.
	 *
	 * @return the products
	 */
	public Map<Long, ProductDetail> getProducts() {
		return products;
	}

	/**
	 * Sets the products map to be shown in the xhtml element.
	 *
	 * @param products
	 *            the products to set
	 */
	public void setProducts(final Map<Long, ProductDetail> products) {
		this.products = products;
	}

	/**
	 * Gets the product selected in the xhtml element from the drop down list.
	 *
	 * @return the product
	 */
	public ProductDetail getProduct() {
		return product;
	}

	/**
	 * Sets the product selected in the xhtml element from the drop down list.
	 *
	 * @param product
	 *            the product to set
	 */
	public void setProduct(final ProductDetail product) {
		this.product = product;
	}

	/**
	 * Gets the params map to be shown in the xhtml.
	 *
	 * @return the params
	 */
	public Map<Long, ParamDetail> getParams() {
		return params;
	}

	/**
	 * Sets the params map to be shown in the xhtml.
	 *
	 * @param params
	 *            the params to set
	 */
	public void setParams(final Map<Long, ParamDetail> params) {
		this.params = params;
	}

	/**
	 * Gets the selected param from the xhtml list.
	 *
	 * @return the paramSelected
	 */
	public ParamDetail getParamSelected() {
		return paramSelected;
	}

	/**
	 * Sets the selected param from the xhtml list.
	 *
	 * @param paramSelected
	 *            the paramSelected to set
	 */
	public void setParamSelected(final ParamDetail paramSelected) {
		this.paramSelected = paramSelected;
	}

	/**
	 * Gets the list of the product params to be shown in the table of the
	 * xhtml.
	 *
	 * @return the productParams
	 */
	public List<ProductParamDetail> getProductParams() {
		return productParams;
	}

	/**
	 * Sets the product params to be shown in the table of the xhtml.
	 *
	 * @param productParams
	 *            the productParams to set
	 */
	public void setProductParams(final List<ProductParamDetail> productParams) {
		this.productParams = productParams;
	}

	/**
	 * Gets the isEdit attribute of the bean. It marks the transaction for a new
	 * or edit operation.
	 *
	 * @return the isEdit
	 */
	public boolean getIsEdit() {
		return isEdit;
	}

	/**
	 * Sets the isEdit attribute of the bean. It marks the transaction for a new
	 * or edit operation.
	 *
	 * @param isEdit
	 *            the isEdit to set
	 */
	public void setIsEdit(final boolean isEdit) {
		this.isEdit = isEdit;
	}

	/**
	 * Gets the order types that the EnumAction Enum has. It forces the set
	 * operation in case the get executes before the set when the xhtml loads
	 * the first time.
	 *
	 * @return the orderTypes
	 */
	public EnumAction[] getOrderTypes() {
		this.setOrderTypes();
		return orderTypes;
	}

	/**
	 * Sets the order types based on the EnumAction enum.
	 */
	public void setOrderTypes() {
		this.orderTypes = EnumAction.values();
	}

	/**
	 * Gets the list of product param list that represent the filtered data from
	 * the table in the xhtml.
	 *
	 * @return the productParamsFiltered
	 */
	public List<ProductParamDetail> getProductParamsFiltered() {
		return productParamsFiltered;
	}

	/**
	 * Sets the product param list that represent the filtered data from the
	 * table in the xhtml. This is reseted every time a filter is applied.
	 *
	 * @param productParamsFiltered
	 *            the productParamsFiltered to set
	 */
	public void setProductParamsFiltered(final List<ProductParamDetail> productParamsFiltered) {
		this.productParamsFiltered = productParamsFiltered;
	}

	/**
	 * Gets the boolean that indicates if the page was included by product page.
	 *
	 * @return the isStaticProduct
	 */
	public boolean getIsStaticProduct() {
		return isStaticProduct;
	}

	/**
	 * Sets the boolean that indicates if the page was included by product.
	 * Default value: false.
	 *
	 * @param staticProduct
	 *            the isStaticProduct to set
	 */
	public void setIsStaticProduct(final boolean staticProduct) {
		this.isStaticProduct = staticProduct;
	}

	/**
	 * Gets the boolean value to be used to show or hide the data panel of the
	 * screen.
	 *
	 * @return the showPanel
	 */
	public boolean getShowPPPanel() {
		return showPPPanel;
	}

	/**
	 * Sets the boolean value to be used to show or hide the data panel of the
	 * screen.
	 *
	 * @param showPPPanel
	 *            the boolean to set.
	 */
	public void setShowPPPanel(final boolean showPPPanel) {
		this.showPPPanel = showPPPanel;
	}

	/**
	 * Gets the isAdditional boolean representation to be used in the switch
	 * component.
	 *
	 * @return the bolIsAdditional
	 */
	public boolean getBolIsAdditional() {
		return bolIsAdditional;
	}

	/**
	 * Sets the isAdditional boolean representation to be used in the switch
	 * component.
	 *
	 * @param bolIsAdditional
	 *            the bolIsAdditional to set
	 */
	public void setBolIsAdditional(final boolean bolIsAdditional) {
		this.bolIsAdditional = bolIsAdditional;
	}

}
