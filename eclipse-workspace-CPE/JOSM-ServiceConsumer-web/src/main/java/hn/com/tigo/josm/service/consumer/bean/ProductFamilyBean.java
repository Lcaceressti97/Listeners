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

import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyDetail;
import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyPagedResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductFamilyEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Class that manage the productFamiliy.xhtml page.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 22/04/2016 10:00:34 AM 2016
 */
@ManagedBean(name = "productFamilyBean")
@ViewScoped
public class ProductFamilyBean extends AbstractManagedBean implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "product_family";

	/**
	 * Defines the name of the Tab associated.
	 */
	private static final String ACTION_TAB = "product, bpmn";

	/**
	 * The Constant LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(PolicyBean.class);

	/**
	 * The Constant EMPTY_VALUE.
	 */
	private static final String EMPTY_VALUE = "";

	/**
	 * The Constant EMPTY_PAGE.
	 */
	private static final String EMPTY_PAGE = "0";

	/**
	 * The policy detail.
	 */
	private List<ProductFamilyDetail> productFamilyDetail;

	/**
	 * The product family detail filter.
	 */
	private List<ProductFamilyDetail> productFamilyDetailFilter;

	/**
	 * The selected product family detail.
	 */
	private ProductFamilyDetail selectedProductFamilyDetail;

	/**
	 * The Id policy.
	 */
	private Long idProductFamily;

	/**
	 * The id policy delete.
	 */
	private Long idproductFamiliyDelete;

	/**
	 * The name.
	 */
	private String name;

	/**
	 * The jndi.
	 */
	private String description;

	/**
	 * The is editable.
	 */
	private Boolean isEditable;

	/**
	 * The product family ejb.
	 */
	private ProductFamilyEjb prodcutFamilyEjb;

	/**
	 * The Nexus service ejb.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * Instantiates a new policy bean.
	 */
	public ProductFamilyBean() {
	}

	/**
	 * Refreshes the page and creates the log.
	 */
	public void refreshProductFamily() {
		init();
		try {
			nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(),
					"Limpieza y Carga en Product Family", String.valueOf((random).nextInt()), null);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Load the product families using the service.
	 */
	public void loadProductFamily() {
		setIsEditable(false);
		setIdProductFamily(null);
		setName(EMPTY_VALUE);
		setDescription(EMPTY_VALUE);
		setSelectedProductFamilyDetail(null);
		try {
			final ProductFamilyPagedResponse productFamilyResponse = (ProductFamilyPagedResponse) prodcutFamilyEjb.getProductFamilies(EMPTY_PAGE, EMPTY_PAGE,
					rollManager.getOriginPartition());
			final List<ProductFamilyDetail> produFamilyDetails = productFamilyResponse.getProductFamilys().getProductFamilyDetail();
			setProductFamilyDetail(produFamilyDetails);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Inits the product family bean. It also clean the screen and gets the
	 * user, sid, it and the authorizations.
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
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), ProductFamilyBean.TAB_COMP_ID,
					null, nexusServiceEjb));
		}
		this.evaluateRol();
		loadProductFamily();
	}

	/**
	 * Delete product family using the idproductFamilyDelete attribute from the
	 * bean.
	 */
	public void deleteProductFamily() {
		try {
			final JOSMResponse response = prodcutFamilyEjb.deleteProductFamiliy(String.valueOf(idproductFamiliyDelete), rollManager.getOriginPartition());

			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				loadProductFamily();
				response.setResponseCode(WebConsumerConstants.PF_DELETE);

				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.DELETE.getCode(),
						"Eliminaci\u00F3n de un registro en ProductFamily", String.valueOf((random).nextInt()), null);
			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Update the data from the product family selected from the data table of
	 * the xhtml to the data panel.
	 *
	 * @param productDetailItem
	 *            the product detail item
	 */
	public void updateProductFamily(final ProductFamilyDetail productDetailItem) {
		setIdProductFamily(productDetailItem.getIdProductFamily());
		setName(productDetailItem.getNameProductFamily());
		setDescription(productDetailItem.getDescriptionProductFamily());
		setIsEditable(true);

	}

	/**
	 * Insert or edits a product family according to the isEditable attribute.
	 *
	 * @param productFamilyId
	 *            the product family id
	 * @param productFamilyName
	 *            the product family name
	 * @param productFamilyDescription
	 *            the product family description
	 */
	public void insertProductFamily(final String productFamilyId, final String productFamilyName, final String productFamilyDescription) {
		JOSMResponse response = null;
		try {
			if (isEditable) {
				response = prodcutFamilyEjb.updateProductFamiliy(productFamilyId, productFamilyName, productFamilyDescription, rollManager.getOriginPartition());
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EDIT.getCode(),
						"Edici\u00F3n de un registro en ProductFamily", String.valueOf((random).nextInt()), null);
			} else {
				response = prodcutFamilyEjb.insertProductFamiliy(productFamilyName, productFamilyDescription, rollManager.getOriginPartition());
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CREATE.getCode(),
						"Creaci\u00F3n de un nuevo registro en ProductFamily", String.valueOf((random).nextInt()), null);
			}

			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				if (!this.getIsEditable()) {
					response.setResponseCode(WebConsumerConstants.PF_CREATE);
				} else {
					response.setResponseCode(WebConsumerConstants.PF_EDIT);
				}
				loadProductFamily();
				LOGGER.info("Successful");

			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), ACTION_TAB, TAB_COMP_ID);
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
	 * Gets the product family detail list that represents the data to be shown
	 * on the data table of the xhtml.
	 *
	 * @return the product family detail
	 */
	public List<ProductFamilyDetail> getProductFamilyDetail() {
		return productFamilyDetail;
	}

	/**
	 * Sets the product family detail list from the service that represents the
	 * data to be shown on the data table of the xhtml.
	 *
	 * @param productFamilyDetail
	 *            the new product family detail
	 */
	public void setProductFamilyDetail(final List<ProductFamilyDetail> productFamilyDetail) {
		this.productFamilyDetail = productFamilyDetail;
	}

	/**
	 * Gets the id of the product family from the bean.
	 *
	 * @return the id product family
	 */
	public Long getIdProductFamily() {
		return idProductFamily;
	}

	/**
	 * Sets the id of the product family from the xhtml to the bean.
	 *
	 * @param idProductFamily
	 *            the new id product family
	 */
	public void setIdProductFamily(final Long idProductFamily) {
		this.idProductFamily = idProductFamily;
	}

	/**
	 * Gets the id of the product familiy to delete.
	 *
	 * @return the idproduct familiy delete
	 */
	public Long getIdproductFamiliyDelete() {
		return idproductFamiliyDelete;
	}

	/**
	 * Sets the id of the product familiy from the xhtml to delete.
	 *
	 * @param idproductFamiliyDelete
	 *            the new idproduct familiy delete
	 */
	public void setIdproductFamiliyDelete(final Long idproductFamiliyDelete) {
		this.idproductFamiliyDelete = idproductFamiliyDelete;
	}

	/**
	 * Gets the name of the product family from the bean.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name of the product family from the xhtml to the bean.
	 *
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the description of the product family from the bean.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets the description of the product family from the xhtml to the bean.
	 *
	 * @param description
	 *            the new description
	 */
	public void setDescription(final String description) {
		this.description = description;
	}

	/**
	 * Gets attribute that indicates if the operation is an update or an insert
	 * from the bean.
	 *
	 * @return the checks if is editable
	 */
	public Boolean getIsEditable() {
		return isEditable;
	}

	/**
	 * Sets attribute that indicates if the operation is an update or an insert
	 * from the xhtml.
	 *
	 * @param isEditable
	 *            the new checks if is editable
	 */
	public void setIsEditable(final Boolean isEditable) {
		this.isEditable = isEditable;
	}

	/**
	 * Injects the product family ejb used to consume the product family
	 * services.
	 *
	 * @param prodcutFamilyEjb
	 *            the new product family ejb
	 */
	@EJB
	public void setProdcutFamilyEjb(final ProductFamilyEjb prodcutFamilyEjb) {
		this.prodcutFamilyEjb = prodcutFamilyEjb;
	}

	/**
	 * Gets the product family detail filter attribute that represents the
	 * filtered data of the data table in the xhtml.
	 *
	 * @return the product family detail filter
	 */
	public List<ProductFamilyDetail> getProductFamilyDetailFilter() {
		return productFamilyDetailFilter;
	}

	/**
	 * Sets the product family detail filter attribute that represents the
	 * filtered data of the data table in the xhtml.
	 *
	 * @param productFamilyDetailFilter
	 *            the new product family detail filter
	 */
	public void setProductFamilyDetailFilter(final List<ProductFamilyDetail> productFamilyDetailFilter) {
		this.productFamilyDetailFilter = productFamilyDetailFilter;
	}

	/**
	 * Gets the selected product family stored in the bean.
	 *
	 * @return the selected product family detail
	 */
	public ProductFamilyDetail getSelectedProductFamilyDetail() {
		return selectedProductFamilyDetail;
	}

	/**
	 * Sets the selected product family from the xhtml to the bean.
	 *
	 * @param selectedProductFamilyDetail
	 *            the new selected product family detail
	 */
	public void setSelectedProductFamilyDetail(final ProductFamilyDetail selectedProductFamilyDetail) {
		this.selectedProductFamilyDetail = selectedProductFamilyDetail;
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
