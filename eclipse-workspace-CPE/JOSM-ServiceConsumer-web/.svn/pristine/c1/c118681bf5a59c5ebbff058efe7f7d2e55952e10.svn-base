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

import com.tigo.josm.component.datatransfer.v1.EnumAction;

import hn.com.tigo.component.productbpmversionpagedresponse.v1.ProductBpmVersionDetail;
import hn.com.tigo.component.productbpmversionpagedresponse.v1.ProductBpmVersionPagedResponse;
import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyDetail;
import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyPagedResponse;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductPageResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.DataTransferEJB;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductBpmVersionEJB;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductFamilyEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Class that manages the Product.xhtml page.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 21/04/2016 09:06:12
 *
 */
@ManagedBean(name = "productBean")
@ViewScoped
public class ProductBean extends AbstractManagedBean implements Serializable {

	/**
	 * The default serial version.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Defines the name of the Tab associated.
	 */
	private static final String ACTION_TAB = "pp_instance, product_param, product_message";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "product";

	/**
	 * The EJB that consumes the services for the products.
	 */
	private ProductEjb productEjb;

	/**
	 * The RJB that consumes the services for the product families.
	 */
	private ProductFamilyEjb pFamilyEjb;

	/**
	 * The EJB that consumes the services of product bpm version.
	 */
	private ProductBpmVersionEJB pBVersionEjb;

	/**
	 * The EJB that consumes the services of the data transfer service.
	 */
	private DataTransferEJB dataTransferEjb;

	/**
	 * The id of the product.
	 */
	private Long idProduct;

	/**
	 * The name of the product.
	 */
	private String name;

	/**
	 * The description of the product.
	 */
	private String description;

	/**
	 * The message bundle detail list.
	 */
	private Map<Long, ProductFamilyDetail> productsFamilys;

	/**
	 * The list of the products to show.
	 */
	private List<ProductDetail> products;

	/**
	 * The list of the filtered products to show.
	 */
	private List<ProductDetail> filteredProducts;

	/**
	 * The id of the product to delete.
	 */
	private Long idProductDelete;

	/**
	 * The flag that marks the operation type.
	 */
	private boolean isEdit;

	/**
	 * The is product family edit.
	 */
	private boolean isProductFamilyEdit;

	/**
	 * The list of all the product families.
	 */
	private List<ProductFamilyDetail> productFamilies;

	/**
	 * The product family selected.
	 */
	private ProductFamilyDetail productFamilySelected;

	/**
	 * The selected product from the table.
	 */
	private ProductDetail selectedProductFromTable;

	/**
	 * Indicates that the search will be done by a product family.
	 */
	private boolean searchByFamily = false;

	/**
	 * The attribute that determines if this is included in another page.
	 */
	private boolean isStaticProductFamily = false;

	/**
	 * The is search by product.
	 */
	private boolean isSearchByProduct = false;

	/**
	 * The boolean attribute that determines the if the data panel must show on
	 * screen.
	 */
	private boolean showPMPanel = true;

	/**
	 * The Nexus service ejb.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * The order type list.
	 */
	private List<String> orderTypes;

	/**
	 * The selected order type.
	 */
	private String selectedOrderType;

	/**
	 * The id of the product to export.
	 */
	private Long idProductToExport;

	private Long idProductToClone;

	private String nameProductClone;

	private String descriptionClone;

	/**
	 * Instantiates a new product bean.
	 */
	public ProductBean() {
	}

	/**
	 * Injects the product EJB used to consume the product services.
	 *
	 * @param product
	 *            the new product ejb
	 */
	@EJB
	public void setProductEjb(final ProductEjb product) {
		this.productEjb = product;
	}

	/**
	 * Initializes the product Bean values. Also used to refresh the attributes
	 * and get the user, sid, it and authorizations.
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
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(),
					this.getCurrentTransactionId(), ProductBean.TAB_COMP_ID, null, nexusServiceEjb));
		}
		this.evaluateRol();
		clearFields();
		getParentParam();

	}

	/**
	 * Clone produt.
	 *
	 * @param idProduct
	 *            the id product
	 */
	public void cloneProdut() {
		try {
			final JOSMResponse response = productEjb.cloneProduct(String.valueOf(idProductToClone), nameProductClone,
					descriptionClone, rollManager.getOriginPartition());
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				this.clearFields();
				this.loadData();

				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null,
						AuthorizationsNexus.EXECUTE.getCode(), "Clonacion de producto",
						String.valueOf((random).nextInt()), null);

				response.setResponseCode(WebConsumerConstants.PRODUCT_CLONATION);
			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(),
					response.getResponseMessage(), response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null,
					null);
		}

		this.clearFields();
	}

	/**
	 * Refreshes the fields of the page depending if the search is done by
	 * family or not.
	 *
	 * @param isByProductFamily
	 *            Indicates if the search is by family or not.
	 * @param button
	 *            indicates which button is calling the function.
	 */
	public void refreshProductBean(final boolean isByProductFamily, final String button) {
		try {
			if (!isByProductFamily && "search".equals(button)) {
				this.setSearchByFamily(true);
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null,
						AuthorizationsNexus.SEARCH.getCode(), "Busqueda en Product", String.valueOf((random).nextInt()),
						null);
			} else if (isByProductFamily && "refresh".equals(button)) {
				this.setSearchByFamily(true);
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null,
						AuthorizationsNexus.CLEAR.getCode(), "Limpieza y Carga en Product",
						String.valueOf((random).nextInt()), null);
			} else {
				this.setSearchByFamily(false);
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null,
						AuthorizationsNexus.CLEAR.getCode(), "Limpieza y Carga en Product",
						String.valueOf((random).nextInt()), null);
			}

			this.loadData();
			this.clearFields();
			this.setSelectedProductFromTable(null);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null,
					null);
		}
	}

	/**
	 * Load the data from the bean to the screen. It checks if the search is
	 * done by product family and if the page is included in another one.
	 */
	public void loadData() {
		if (!this.searchByFamily) {
			setProductFamilySelected(null);
			this.loadProducts();
		} else {
			this.loadProducts();
		}
		if (!this.isStaticProductFamily) {
			this.loadProductFamily();
		}
	}

	/**
	 * Clear fields of the bean to update the screen.
	 */
	public void clearFields() {
		this.idProductToClone = null;
		this.nameProductClone = null;
		this.descriptionClone = null;
		this.setIdProduct(null);
		this.setName(null);
		this.setDescription(null);
		this.setIdProductDelete(null);
		this.setIsEdit(false);
		if (!isStaticProductFamily && !this.searchByFamily) {
			setProductFamilySelected(null);
		}
		if (!this.searchByFamily) {
			setProductFamilySelected(null);
		}
		this.setSelectedProductFromTable(null);

	}

	/**
	 * Loads the products from the service. It checks if the search is done by a
	 * specific product family.
	 */
	public void loadProducts() {
		try {
			if (isStaticProductFamily || this.getIsSearchByFamily()) {
				final String idProductFamiliy = String.valueOf(getProductFamilySelected().getIdProductFamily());
				JOSMResponse response = null;
				if (String.valueOf(WebConsumerConstants.CODE_CERO).equals(idProductFamiliy)
						|| idProductFamiliy == null) {
					response = productEjb.getProducts(String.valueOf(WebConsumerConstants.CODE_CERO),
							String.valueOf(WebConsumerConstants.CODE_CERO), rollManager.getOriginPartition());
				} else {
					response = productEjb.getProductsByFamily(idProductFamiliy, rollManager.getOriginPartition());
				}
				if (String.valueOf(WebConsumerConstants.CODE_CERO).equals(response.getResponseCode())) {
					final ProductPageResponse productService = (ProductPageResponse) response;
					final List<ProductDetail> productDet = productService.getProducts().getProductDetails();
					this.setProducts(productDet);
				} else {
					this.init();
					this.setProducts(null);
				}
			} else {
				final ProductPageResponse productService = (ProductPageResponse) productEjb.getProducts(
						String.valueOf(WebConsumerConstants.CODE_CERO), String.valueOf(WebConsumerConstants.CODE_CERO),
						rollManager.getOriginPartition());
				final List<ProductDetail> productDet = productService.getProducts().getProductDetails();
				this.setProducts(productDet);
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null,
					null);
		}
	}

	/**
	 * Loads all the product families.
	 */
	public void loadProductFamily() {
		try {
			final ProductFamilyPagedResponse pFamilyService = (ProductFamilyPagedResponse) pFamilyEjb
					.getProductFamilies(String.valueOf(WebConsumerConstants.CODE_CERO),
							String.valueOf(WebConsumerConstants.CODE_CERO), rollManager.getOriginPartition());
			final List<ProductFamilyDetail> pFDetail = pFamilyService.getProductFamilys().getProductFamilyDetail();

			final Map<Long, ProductFamilyDetail> productFamilyMap = new LinkedHashMap<>();
			final ProductFamilyDetail productNull = new ProductFamilyDetail();
			productNull.setIdProductFamily(0L);
			productNull.setNameProductFamily(WebConsumerConstants.PRODUCTFAMILY_LIST_NULL);
			productFamilyMap.put(0L, productNull);
			for (ProductFamilyDetail detail : pFDetail) {
				productFamilyMap.put(detail.getIdProductFamily(), detail);
			}

			setProductsFamilys(productFamilyMap);

			final ProductFamilyDetail nullValue = new ProductFamilyDetail();
			nullValue.setIdProductFamily(0L);
			nullValue.setNameProductFamily(WebConsumerConstants.PRODUCTFAMILY_LIST_NULL);
			nullValue.setDescriptionProductFamily(null);

			pFDetail.add(0, nullValue);

			this.setProductFamilies(pFDetail);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null,
					null);
		}
	}

	/**
	 * Load the product family list with a single product family. Used when the
	 * page is included in the product family page.
	 *
	 * @param productFamily
	 *            the product family object b
	 */
	public void loadStaticProductFamily(final ProductFamilyDetail productFamily) {

		final List<ProductFamilyDetail> pFDetail = new ArrayList<>();
		pFDetail.add(productFamily);

		this.setProductFamilies(pFDetail);

		final Map<Long, ProductFamilyDetail> pFMap = new LinkedHashMap<>();
		pFMap.put(productFamily.getIdProductFamily(), productFamily);

		this.setProductsFamilys(pFMap);
	}

	/**
	 * Updates the values for the edition of a product. Changes the isEdit
	 * attribute to "true".
	 *
	 * @param detail
	 *            The dto with the message details
	 */
	public void updateProductDetail(final ProductDetail detail) {
		this.setIdProduct(detail.getIdProduct());
		this.setName(detail.getNameProduct());
		this.setDescription(detail.getDescriptionProduct());
		this.setProductFamilySelected(getProductsFamilys().get(detail.getIdProductFamily()));
		this.setIsEdit(true);
		this.setShowPMPanel(true);

	}

	/**
	 * Saves the product. It creates a new one or edits an existing one
	 * according to the value in the isEdit attribute.
	 */
	public void saveProduct() {

		JOSMResponse response = null;
		if (this.getProductFamilySelected().getIdProductFamily() == 0) {
			response = new JOSMResponse();
			response.setResponseCode(WebConsumerConstants.PRODUCT_FAMILY_NULL_ERROR);

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(),
					response.getResponseMessage(), response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);
			final RequestContext requestContext = RequestContext.getCurrentInstance();
			UtilServices.cssValidatorProductPolicyInstance(":_productFamilyList", requestContext, getParent());
			return;
		}
		try {
			if (!this.getIsEdit()) {
				response = productEjb.createProducts(name, description,
						String.valueOf(productFamilySelected.getIdProductFamily()), rollManager.getOriginPartition());
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null,
						AuthorizationsNexus.CREATE.getCode(), "Creaci\u00F3n en la tabla Product",
						String.valueOf((random).nextInt()), null);
			} else {
				response = productEjb.editProducts(String.valueOf(idProduct), name, description,
						String.valueOf(productFamilySelected.getIdProductFamily()), rollManager.getOriginPartition());
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null,
						AuthorizationsNexus.EDIT.getCode(), "Edici\u00F3n en la tabla Product",
						String.valueOf((random).nextInt()), null);
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null,
					null);
		}
		if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
			if (!this.getIsEdit()) {
				response.setResponseCode(WebConsumerConstants.PRODUCT_CREATE);
			} else {
				response.setResponseCode(WebConsumerConstants.PRODUCT_EDIT);
			}
			this.clearFields();
			this.loadData();

		}

		UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(),
				response.getResponseMessage(), response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);

	}

	/**
	 * deletes a product using the idProductDelete attribute.
	 */
	public void deleteProduct() {
		try {
			final JOSMResponse response = productEjb.deleteProduct(String.valueOf(idProductDelete),
					rollManager.getOriginPartition());
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				this.clearFields();
				this.loadData();

				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null,
						AuthorizationsNexus.DELETE.getCode(), "Borrado en la tabla Product",
						String.valueOf((random).nextInt()), null);

				response.setResponseCode(WebConsumerConstants.PRODUCT_DELETE);
			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(),
					response.getResponseMessage(), response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null,
					null);
		}

	}

	/**
	 * Loads the order types associated to the product family of the product to
	 * export.
	 *
	 * @param pFamilyId
	 *            the product family id to get the order types.
	 */
	public void loadOrderTypes(final Long pFamilyId) {
		try {
			final JOSMResponse resp = pBVersionEjb.getProductBpmVersion(null, String.valueOf(pFamilyId),
					rollManager.getOriginPartition());
			if (resp.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				final ProductBpmVersionPagedResponse pList = (ProductBpmVersionPagedResponse) resp;
				final List<String> orderList = new ArrayList<>();
				for (ProductBpmVersionDetail detail : pList.getProductBpmVersions().getProductBpmVersionDetails()) {
					orderList.add(detail.getOrderType());
				}

				this.setOrderTypes(orderList);
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null,
					null);
		}
	}

	/**
	 * Execute the operation for the selected product and order type.
	 */
	public void executeExport() {
		final EnumAction ottoExport = EnumAction.fromValue(this.getSelectedOrderType());
		try {
			final JOSMResponse resp = dataTransferEjb.export(String.valueOf(this.getIdProductToExport()), ottoExport,
					rollManager.getOriginPartition(), rollManager.getDestinyPartition());

			if (resp.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null,
						AuthorizationsNexus.EXECUTE.getCode(), "Exportaci\u00F3n en la tabla Data Transfer",
						String.valueOf((random).nextInt()), null);
				resp.setResponseCode(WebConsumerConstants.PRODUCT_EXPORT);
			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), resp.getResponseCode(),
					resp.getResponseMessage(), resp.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null,
					null);
		}
	}

	/**
	 * Toggles the showPanel attribute used to show or hide the data panel.
	 */
	public void showPanel() {
		final Boolean showPanel = !this.getShowPMPanel();
		this.setShowPMPanel(showPanel);
	}

	/**
	 * Gets the id product from the bean to the screen.
	 *
	 * @return the idProduct
	 */
	public Long getIdProduct() {
		return idProduct;
	}

	/**
	 * Sets the id product from the screen to the bean.
	 *
	 * @param idProduct
	 *            the idProduct to set
	 */
	public void setIdProduct(final Long idProduct) {
		this.idProduct = idProduct;
	}

	/**
	 * Gets the name of the product from the bean to the screen.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name of the product from the screen to the bean.
	 *
	 * @param name
	 *            the name to set
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the description of the product from the bean to the screen.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets the description from the screen to the bean.
	 *
	 * @param description
	 *            the description to set
	 */
	public void setDescription(final String description) {
		this.description = description;
	}

	/**
	 * Gets the products list to fill the data table of the screen.
	 *
	 * @return the products
	 */
	public List<ProductDetail> getProducts() {
		return products;
	}

	/**
	 * Sets the products list from the service to show on the data table of the
	 * screen.
	 *
	 * @param products
	 *            the products to set
	 */
	public void setProducts(final List<ProductDetail> products) {
		this.products = products;
	}

	/**
	 * Gets the filtered products to fill the data table of the screen.
	 *
	 * @return the filteredProducts
	 */
	public List<ProductDetail> getFilteredProducts() {
		return filteredProducts;
	}

	/**
	 * Sets the filtered products based on the product list.
	 *
	 * @param filteredProducts
	 *            the filteredProducts to set
	 */
	public void setFilteredProducts(final List<ProductDetail> filteredProducts) {
		this.filteredProducts = filteredProducts;
	}

	/**
	 * Gets the id of the product to delete.
	 *
	 * @return the idProductDelete
	 */
	public Long getIdProductDelete() {
		return idProductDelete;
	}

	/**
	 * Sets the id of the product to delete that has been selected from the data
	 * table.
	 *
	 * @param idProductDelete
	 *            the idProductDelete to set
	 */
	public void setIdProductDelete(final Long idProductDelete) {
		this.idProductDelete = idProductDelete;
	}

	/**
	 * Gets the boolean value that determine if the next operation is an edit.
	 *
	 * @return the isEdit
	 */
	public boolean getIsEdit() {
		return isEdit;
	}

	/**
	 * Sets the boolean value that determine if the next operation is an edit.
	 *
	 * @param isEdit
	 *            the isEdit to set
	 */
	public void setIsEdit(final boolean isEdit) {
		this.isEdit = isEdit;
	}

	/**
	 * Gets the product families list to show on screen.
	 *
	 * @return the productFamilies
	 */
	public List<ProductFamilyDetail> getProductFamilies() {
		return productFamilies;
	}

	/**
	 * Sets the product families from the service to show on screen.
	 *
	 * @param productFamilies
	 *            the productFamilies to set
	 */
	public void setProductFamilies(final List<ProductFamilyDetail> productFamilies) {
		this.productFamilies = productFamilies;
	}

	/**
	 * Gets the selected product from the data table.
	 *
	 * @return the selectedProductFromTable
	 */
	public ProductDetail getSelectedProductFromTable() {
		return selectedProductFromTable;
	}

	/**
	 * Sets the selected product of the data table.
	 *
	 * @param selectedProductFromTable
	 *            the selectedProductFromTable to set
	 */
	public void setSelectedProductFromTable(final ProductDetail selectedProductFromTable) {
		this.selectedProductFromTable = selectedProductFromTable;
	}

	/**
	 * Sets the static product family object.
	 *
	 * @param value
	 *            the value
	 * @param staticProductFamily
	 *            the static product family
	 */
	public void setStaticProductFamilyObject(final boolean value, final ProductFamilyDetail staticProductFamily) {

		this.setShowPMPanel(!value);
		this.setIsStaticProductFamily(value);
		this.setSearchByFamily(value);
		if (value) {
			this.clearFields();
			if (staticProductFamily != null) {
				this.setIdProductDelete(null);
				this.setIsEdit(false);
				this.setIdProduct(null);
				this.setName(null);
				this.setDescription(null);
				this.setProductFamilySelected(staticProductFamily);
				this.loadStaticProductFamily(staticProductFamily);
				this.loadProducts();
			} else {
				this.setIsEdit(false);
				this.setIdProduct(null);
				this.setProducts(null);
				this.setSelectedProductFromTable(null);
				this.setIdProductDelete(null);
				this.setName(null);
				this.setDescription(null);
			}
		} else {
			this.loadData();
			this.clearFields();
		}
	}

	/**
	 * Clean ordertype.
	 */
	public void cleanOrdertype() {
		this.orderTypes = null;
	}

	/**
	 * Gets the checks if is search by family attribute that determine if the
	 * load of the products is by product.
	 *
	 * @return the searchByFamily
	 */
	public boolean getIsSearchByFamily() {
		return searchByFamily;
	}

	/**
	 * Sets the search by family attribute that determine if the load of the
	 * products is by product.
	 *
	 * @param searchByFamily
	 *            the searchByFamily to set
	 */
	public void setSearchByFamily(final boolean searchByFamily) {
		this.searchByFamily = searchByFamily;
	}

	/**
	 * Checks if is static product family attribute that determine if the page
	 * is included in another one.
	 *
	 * @return true, if is static product family
	 */
	public boolean getIsStaticProductFamily() {
		return isStaticProductFamily;
	}

	/**
	 * Sets the static product family attribute that determine if the page is
	 * included in another one.
	 *
	 * @param isStaticProductFamily
	 *            the new static product family
	 */
	public void setIsStaticProductFamily(final boolean isStaticProductFamily) {
		this.isStaticProductFamily = isStaticProductFamily;
	}

	/**
	 * Checks if is search is done by product family.
	 *
	 * @return true, if is search by product
	 */
	public boolean isSearchByProduct() {
		return isSearchByProduct;
	}

	/**
	 * Sets the attribute that determine if the search is done by product
	 * family.
	 *
	 * @param isSearchByProduct
	 *            the new search by product family
	 */
	public void setSearchByProduct(final boolean isSearchByProduct) {
		this.isSearchByProduct = isSearchByProduct;
	}

	/**
	 * Checks if is product family edit.
	 *
	 * @return true, if is product family edit
	 */
	public boolean isProductFamilyEdit() {
		return isProductFamilyEdit;
	}

	/**
	 * Sets the product family edit.
	 *
	 * @param isProductFamilyEdit
	 *            the new product family edit
	 */
	public void setProductFamilyEdit(final boolean isProductFamilyEdit) {
		this.isProductFamilyEdit = isProductFamilyEdit;
	}

	/**
	 * Gets the show pm panel attribute that determine if the data panel must be
	 * rendered on the xhtml.
	 *
	 * @return the show pm panel
	 */
	public boolean getShowPMPanel() {
		return showPMPanel;
	}

	/**
	 * Sets the show pm panel attribute that determine if the data panel must be
	 * rendered on the xhtml.
	 *
	 * @param showPMPanel
	 *            the new show pm panel
	 */
	public void setShowPMPanel(final boolean showPMPanel) {
		this.showPMPanel = showPMPanel;
	}

	/**
	 * Gets the products families map to be shown on the list of the xhtml.
	 *
	 * @return the products familys
	 */
	public Map<Long, ProductFamilyDetail> getProductsFamilys() {
		return productsFamilys;
	}

	/**
	 * Sets the products families map from the service to fill the list of the
	 * xhtml.
	 *
	 * @param productsFamilys
	 *            the products familys
	 */
	public void setProductsFamilys(final Map<Long, ProductFamilyDetail> productsFamilys) {
		this.productsFamilys = productsFamilys;
	}

	/**
	 * Gets the product family selected from the list of the xhtml.
	 *
	 * @return the product family selected
	 */
	public ProductFamilyDetail getProductFamilySelected() {
		return productFamilySelected;
	}

	/**
	 * Sets the product family selected from the list of the xhtml.
	 *
	 * @param productFamilySelected
	 *            the new product family selected
	 */
	public void setProductFamilySelected(final ProductFamilyDetail productFamilySelected) {
		this.productFamilySelected = productFamilySelected;
	}

	/**
	 * Injects the product family EJB used to consume the product family
	 * services.
	 *
	 * @param pFamilyEjb
	 *            the pFamilyEjb to set
	 */
	@EJB
	public void setpFamilyEjb(final ProductFamilyEjb pFamilyEjb) {
		this.pFamilyEjb = pFamilyEjb;
	}

	/**
	 * Injects the Nexus Service Ejb used to consume the nexus services.
	 *
	 * @param nexusService
	 *            the new nexus service ejb
	 */
	@EJB
	public void setNexusServiceEjb(final NexusServiceEjb nexusService) {
		this.nexusServiceEjb = nexusService;
	}

	/**
	 * Injects the product bpm version ejb used to consume the product bpm
	 * version services.
	 *
	 * @param pBVersionEjb
	 *            the pBVersionEjb to set
	 */
	@EJB
	public void setpBVersionEjb(final ProductBpmVersionEJB pBVersionEjb) {
		this.pBVersionEjb = pBVersionEjb;
	}

	/**
	 * Injects the data transfer ejb used to consume the data transfers
	 * services.
	 *
	 * @param dataTransferEjb
	 *            the dataTransferEjb to set
	 */
	@EJB
	public void setDataTransferEjb(final DataTransferEJB dataTransferEjb) {
		this.dataTransferEjb = dataTransferEjb;
	}

	/**
	 * Gets the order tyes to be shown on the xhtml from the bean.
	 *
	 * @return the orderTypes
	 */
	public List<String> getOrderTypes() {
		return orderTypes;
	}

	/**
	 * Sets the order types list from the service to the xhtml.
	 *
	 * @param orderTypes
	 *            the orderTypes to set
	 */
	public void setOrderTypes(final List<String> orderTypes) {
		this.orderTypes = orderTypes;
	}

	/**
	 * Gets the selected order type stored on the bean.
	 *
	 * @return the selectedOrderType
	 */
	public String getSelectedOrderType() {
		return selectedOrderType;
	}

	/**
	 * Sets the selected order type from the order type list in the xhtml to the
	 * bean.
	 *
	 * @param selectedOrderType
	 *            the selectedOrderType to set
	 */
	public void setSelectedOrderType(final String selectedOrderType) {
		this.selectedOrderType = selectedOrderType;
	}

	/**
	 * Gets the id of the product to export using the data transfer service.
	 *
	 * @return the idProductToExport
	 */
	public Long getIdProductToExport() {
		return idProductToExport;
	}

	/**
	 * Sets the id of the product to export from the selected product of the
	 * data table usig the button.
	 *
	 * @param idProductToExport
	 *            the idProductToExport to set
	 */
	public void setIdProductToExport(final Long idProductToExport) {
		this.idProductToExport = idProductToExport;
	}

	public Long getIdProductToClone() {
		return idProductToClone;
	}

	public void setIdProductToClone(final Long idProductToClone) {
		this.idProductToClone = idProductToClone;
	}

	public String getNameProductClone() {
		return nameProductClone;
	}

	public void setNameProductClone(final String nameProductClone) {
		this.nameProductClone = nameProductClone;
	}

	public String getDescriptionClone() {
		return descriptionClone;
	}

	public void setDescriptionClone(final String descriptionClone) {
		this.descriptionClone = descriptionClone;
	}

}
