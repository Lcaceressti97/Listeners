package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.util.ArrayList;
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

import org.primefaces.context.RequestContext;

import hn.com.tigo.component.messagebundlepageresponse.v1.MessageBundleDetail;
import hn.com.tigo.component.messagebundlepageresponse.v1.MessageBundlePageResponse;
import hn.com.tigo.component.productmessagepageresponse.v1.ProductMessageDetail;
import hn.com.tigo.component.productmessagepageresponse.v1.ProductMessagePageResponse;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductPageResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.MessageBundleEjb;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductMessageEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 *
 * Class that manages the ProductMessage.xhtml page.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 13/04/2016 18:03:50
 *
 */
@ManagedBean(name = "productMessageBean")
@ViewScoped
public class ProductMessageBean extends AbstractManagedBean implements Serializable {

	/**
	 * The default serial version.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "product_message";

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID_MESSAGE = "message_bundle";

	/**
	 * The product message bundle ejb.
	 */
	private ProductMessageEjb productMessageEjb;

	/**
	 * The message bundle ejb.
	 */
	private MessageBundleEjb messageEjb;

	/**
	 * The product bundle ejb.
	 */
	private ProductEjb productEjb;

	/**
	 * The Nexus service ejb.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * The product message detail list.
	 */
	private List<ProductMessageDetail> productMessages;

	/**
	 * The product message detail list filtered.
	 */
	private List<ProductMessageDetail> productMessagesFiltered;

	/**
	 * The message detail list.
	 */
	private Map<Long, MessageBundleDetail> messages;

	/**
	 * The message bundle detail list.
	 */
	private Map<Long, ProductDetail> products;

	/**
	 * The selected message bundle.
	 */
	private MessageBundleDetail message;

	/**
	 * The selected product.
	 */
	private ProductDetail product;

	/**
	 * Attribute that determine the id of the product message to store.
	 */
	private Long idProductMessage;

	/**
	 * Attribute that determine the id product of the product message to store.
	 */
	private String idProduct;

	/**
	 * Attribute that determine the message text of the message to associate to
	 * the product.
	 */
	private String messageText;

	/**
	 * Attribute that determine the initial error to store.
	 */
	private Long initialError;

	/**
	 * Attribute that determine the final error to store.
	 */
	private Long finalError;

	/**
	 * Attribute that determine if the operation is an edit or a create. false:
	 * Create, true: Edit.
	 */
	private boolean isEdition = false;

	/**
	 * Attribute that determine the Id of the product message to delete.
	 */
	private Long idProductMessageDelete;

	/**
	 * The boolean value that indicates if this page is included in another
	 * (product).
	 */
	private boolean isStaticProduct = false;

	/**
	 * Attribute that determine if the bean has to search by product or get all
	 * the product messages.
	 */
	private boolean isSearchByProduct = false;

	/**
	 * Determines if the data panel must show.
	 */
	private boolean showPMPanel = true;

	/**
	 * Instantiates a new product message bean.
	 */
	public ProductMessageBean() {
	}

	/**
	 * Injects the Nexus Service Ejb used to consume the nexus services.
	 *
	 * @param nexusService
	 *            the nexus sevice to set.
	 */
	@EJB
	public void setNexusServiceEjb(final NexusServiceEjb nexusService) {
		this.nexusServiceEjb = nexusService;
	}

	/**
	 * Injects the product message Service Ejb used to consume the product
	 * message services.
	 *
	 * @param productMessageEjb
	 *            the product message ejb to set.
	 */
	@EJB
	public void setProductMessageEjb(final ProductMessageEjb productMessageEjb) {
		this.productMessageEjb = productMessageEjb;
	}

	/**
	 * Injects the message Service Ejb used to consume the message services.
	 *
	 * @param messageBundleEjb
	 *            the message ejb to set.
	 */
	@EJB
	public void setMessageEjb(final MessageBundleEjb messageBundleEjb) {
		this.messageEjb = messageBundleEjb;
	}

	/**
	 * Injects the product Service Ejb used to consume the product services.
	 *
	 * @param productEjb
	 *            the product ejb to set.
	 */
	@EJB
	public void setProductEjb(final ProductEjb productEjb) {
		this.productEjb = productEjb;
	}

	/**
	 * Sets the static product object if the page is included in another and
	 * needs should not load all the products using the service. This is used in
	 * the Product.xhtml page.
	 *
	 * @param value
	 *            boolean that indicates if the page is included or not.
	 * @param staticProduct
	 *            the product object to fill the list with.
	 */
	public void setStaticProductObject(final boolean value, final ProductDetail staticProduct) {
		this.setShowPMPanel(!value);
		if (value) {
			this.setIsStaticProduct(true);
			this.setProduct(staticProduct);
			this.setIsSearchByProduct(true);
			if (staticProduct != null) {
				cleanFields();
				this.setIdProduct(String.valueOf(staticProduct.getIdProduct()));
				this.loadProductsStatic();
				loadProductMessagesPaginated();
				this.setProductMessagesFiltered(this.getProductMessages());
			} else {
				this.setIdProduct(null);
				this.setProductMessages(null);
				this.setProductMessagesFiltered(null);
				cleanFields();
			}
		} else {
			try {
				loadProducts();
				loadProductMessagesPaginated();
			} catch (CacheException e) {
				LOGGER.error(e.getMessage(), e);
				UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
			}

		}
	}

	/**
	 * Toggles the showPanel attribute used to show and hide the data panel.
	 */
	public void showPanel() {
		this.setShowPMPanel(!this.getShowPMPanel());
	}

	/**
	 * Fills the product map that fills the list on the screen with a single
	 * product. It uses the product attribute that is filled by the
	 * setIsStaticProduct method when this page is included within another.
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
	 * Starts the product message Bean. Also used to refresh the attributes and
	 * get the user, sid, it and authorizations.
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
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), ProductMessageBean.TAB_COMP_ID,
					ProductMessageBean.TAB_COMP_ID_MESSAGE, nexusServiceEjb));
		}
		this.evaluateRol();
		cleanFields();
		loadMessages();
		getParentParam();
	}

	/**
	 * Clean all the fields except the table.
	 */
	private void cleanFields() {
		setIdProductMessage(null);
		setIdProduct("");
		setInitialError(null);
		setFinalError(null);
		setEdition(false);
		setMessage(new MessageBundleDetail());
		setMessageText();
	}

	/**
	 * Refreshes all the elements in the xhtml except the information of the
	 * product.
	 */
	public void refreshByProduct() {
		setIdProductMessage(null);
		setInitialError(null);
		setFinalError(null);
		setEdition(false);
		setMessage(new MessageBundleDetail());
		setMessageText();
		loadMessages();
		loadProductMessagesPaginated();
	}

	/**
	 * Refresh the idProduct value of the bean if the refresh is by product or
	 * by all productmessages.
	 *
	 * @param isSearch
	 *            boolean that defines if the search must be done by an specific
	 *            product.
	 */
	public void refreshProductMessageBean(final boolean isSearch) {

		if (this.getIsStaticProduct()) {
			this.setIsSearchByProduct(true);
		} else {
			this.setIsSearchByProduct(isSearch);
		}

		try {
			if (this.getIsSearchByProduct()) {
				this.setIdProduct(String.valueOf(product.getIdProduct()));
				this.refreshByProduct();
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.SEARCH.getCode(),
						"Busqueda en Product Message", String.valueOf((random).nextInt()), null);
			} else {
				this.init();
				loadProducts();
				loadProductMessagesPaginated();
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(),
						"Limpieza y Carga en Product Message", String.valueOf((random).nextInt()), null);
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Loads the product messages. If the isSearchByProduct is true it searches
	 * by the selected product from the list, on the contrary it loads all the
	 * product messages from the service.
	 */
	public void loadProductMessagesPaginated() {

		ProductMessagePageResponse productMessageService = null;
		JOSMResponse resp = null;
		try {
			if (!this.getIsSearchByProduct()) {
				resp = productMessageEjb.getAll(String.valueOf(WebConsumerConstants.CODE_CERO), String.valueOf(WebConsumerConstants.CODE_CERO),
						rollManager.getOriginPartition());
			} else {
				resp = productMessageEjb.getByProduct(this.getIdProduct(), rollManager.getOriginPartition());
			}

			if(resp!=null){
				productMessageService = (ProductMessagePageResponse) resp;
				final List<ProductMessageDetail> pMessageDetail = productMessageService.getProductMessages().getProductMessageDetails();
				setProductMessages(pMessageDetail);
			}
			
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Loads the list of messages using the service. Loads the map to show on
	 * the list of the screen.
	 */
	public void loadMessages() {
		try {
			final MessageBundlePageResponse messageService = (MessageBundlePageResponse) messageEjb.getMessageBundle(rollManager.getOriginPartition());
			final List<MessageBundleDetail> messageDetails = messageService.getMessageBundles().getMessageBundleDetails();

			final MessageBundleDetail nullValue = new MessageBundleDetail();
			nullValue.setIdMessage(0L);
			nullValue.setMessageText(WebConsumerConstants.MESSAGE_LIST_NULL);

			messageDetails.add(0, nullValue);

			final Map<Long, MessageBundleDetail> messageMap = new LinkedHashMap<>();
			for (MessageBundleDetail detail : messageDetails) {
				messageMap.put(detail.getIdMessage(), detail);
			}

			setMessages(messageMap);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Loads the list of products using the service. Loads the map of the list
	 * to be shown on the screen.
	 * 
	 * @throws CacheException
	 */
	private void loadProducts() throws CacheException {
		final ProductPageResponse productService = (ProductPageResponse) productEjb.getProducts(String.valueOf(WebConsumerConstants.CODE_CERO),
				String.valueOf(WebConsumerConstants.CODE_CERO), rollManager.getOriginPartition());
		final List<ProductDetail> productDetails = productService.getProducts().getProductDetails();

		final ProductDetail nullValue = new ProductDetail();
		nullValue.setIdProduct(0L);
		nullValue.setNameProduct(WebConsumerConstants.PRODUCT_LIST_NULL);

		productDetails.add(0, nullValue);

		final Map<Long, ProductDetail> productMap = new HashMap<>();
		for (ProductDetail detail : productDetails) {
			productMap.put(detail.getIdProduct(), detail);
		}

		setProducts(productMap);
	}

	/**
	 * Validate the product message list.
	 *
	 * @return true if the value is not null, false otherwise.
	 */
	private boolean validateProductMessageLists() {
		boolean returnVal = true;
		JOSMResponse response = null;
		final RequestContext requestContext = RequestContext.getCurrentInstance();
		if (this.getProduct().getIdProduct() == 0) {
			response = new JOSMResponse();
			response.setResponseCode(WebConsumerConstants.PRODUCT_NULL_ERROR);

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(), "", null, TAB_COMP_ID);
			UtilServices.cssValidatorProductPolicyInstance(":_PMProductList", requestContext, getParent());

			returnVal = false;
		}

		if (this.getMessage().getIdMessage() == 0) {
			response = new JOSMResponse();
			response.setResponseCode(WebConsumerConstants.MESSAGE_NULL_ERROR);

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(), "", null, TAB_COMP_ID);

			UtilServices.cssValidatorProductPolicyInstance(":_messageList", requestContext, getParent());

			returnVal = false;
		}

		return returnVal;

	}

	/**
	 * Updates the values for the edition of a product message.
	 *
	 * @param detail
	 *            The dto with the product message details
	 */
	public void updateProductMessageDetails(final ProductMessageDetail detail) {

		setIdProductMessage(detail.getIdProductMessage());
		setProduct(this.products.get(detail.getIdProduct()));
		setMessage(this.messages.get(detail.getIdMessage()));
		setMessageText();
		setInitialError(detail.getStartErrorCode());
		setFinalError(detail.getEndErrorCode());
		setEdition(true);
		this.setShowPMPanel(true);

	}

	/**
	 * Saves the product message to the database. It uses the attributes from
	 * the class.
	 */
	public void saveProductMessage() {
		JOSMResponse response = null;
		if (!this.validateProductMessageLists()) {
			return;
		}
		try {
			if (!this.getIsEdition()) {
				response = productMessageEjb.create(String.valueOf(product.getIdProduct()), String.valueOf(message.getIdMessage()),
						String.valueOf(initialError), String.valueOf(finalError), rollManager.getOriginPartition());
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CREATE.getCode(),
						"Creaci\u00F3n de un nuevo registro en ProductMessage", String.valueOf((random).nextInt()), null);
			} else {
				response = productMessageEjb.edit(String.valueOf(idProductMessage), String.valueOf(product.getIdProduct()),
						String.valueOf(message.getIdMessage()), String.valueOf(initialError), String.valueOf(finalError), rollManager.getOriginPartition());
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EDIT.getCode(),
						"Edici\u00F3n de un registro en ProductMessage", String.valueOf((random).nextInt()), null);
			}
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				if (!this.getIsEdition()) {
					response.setResponseCode(WebConsumerConstants.PMESSAGE_CREATE);
				} else {
					response.setResponseCode(WebConsumerConstants.PMESSAGE_EDIT);
				}
				this.refreshProductMessageBean(true);

			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);

		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Deletes the product message using the idProductMessageDelete.
	 */
	public void deleteProductMessage() {
		try {
			final JOSMResponse response = productMessageEjb.delete(String.valueOf(this.getIdProductMessageDelete()), rollManager.getOriginPartition());
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.DELETE.getCode(),
						"Eliminaci\u00F3n de unregistro en la tabla ProductMessage", String.valueOf((random).nextInt()), null);
				response.setResponseCode(WebConsumerConstants.PMESSAGE_DELETE);
				this.refreshProductMessageBean(false);

			}

			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}
	}

	/**
	 * Gets the list of product messages from the bean to be show on screen.
	 *
	 * @return the productMessages
	 */
	public List<ProductMessageDetail> getProductMessages() {
		return productMessages;
	}

	/**
	 * Sets the list of product messages from the service to the bean.
	 *
	 * @param productMessages
	 *            the productMessages to set
	 */
	public void setProductMessages(final List<ProductMessageDetail> productMessages) {
		this.productMessages = productMessages;
	}

	/**
	 * Gets the id of current the product message from the bean to the screen.
	 *
	 * @return the idProductMessage
	 */
	public Long getIdProductMessage() {
		return idProductMessage;
	}

	/**
	 * Sets the id of the current product message on screen to the bean.
	 *
	 * @param idProductMessage
	 *            the idProductMessage to set
	 */
	public void setIdProductMessage(final Long idProductMessage) {
		this.idProductMessage = idProductMessage;
	}

	/**
	 * Gets the id of the product that is search for when searching by a
	 * product.
	 *
	 * @return the idProduct
	 */
	public String getIdProduct() {
		return idProduct;
	}

	/**
	 * Sets the id of the product to be used to search the product messages.
	 *
	 * @param idProduct
	 *            the idProduct to set
	 */
	public void setIdProduct(final String idProduct) {
		this.idProduct = idProduct;
	}

	/**
	 * Gets the message text. It forces the setMessage according to the message
	 * selected on the list.
	 *
	 * @return the messageText
	 */
	public String getMessageText() {
		this.messageText = message.getMessageText();
		return messageText;
	}

	/**
	 * Sets the messageText. If forces the value according to the message
	 * selected on the list.
	 *
	 */
	public void setMessageText() {
		this.messageText = message.getMessageText();
	}

	/**
	 * Gets the inital error from the bean to be show on the screen.
	 *
	 * @return the initialError
	 */
	public Long getInitialError() {
		return initialError;
	}

	/**
	 * Sets the inital error from the screen to the bean.
	 *
	 * @param initialError
	 *            the initialError to set
	 */
	public void setInitialError(final Long initialError) {
		this.initialError = initialError;
	}

	/**
	 * Get the is edition attribute that indicates if the operation is an edit
	 * or a create.
	 *
	 * @return the isEdition
	 */
	public boolean getIsEdition() {
		return isEdition;
	}

	/**
	 * Set the is edition attribute that indicates if the operation is an edit
	 * or a create.
	 *
	 * @param isEdition
	 *            the isEdition to set
	 */
	public void setEdition(final boolean isEdition) {
		this.isEdition = isEdition;
	}

	/**
	 * Get the id of the product message to delete from the bean to be used in
	 * the delete operation.
	 *
	 * @return the idProductMessageDelete
	 */
	public Long getIdProductMessageDelete() {
		return idProductMessageDelete;
	}

	/**
	 * Set the id of the product message to delete from the selected product on
	 * the data table of the screen.
	 *
	 * @param idProductMessageDelete
	 *            the idProductMessageDelete to set
	 */
	public void setIdProductMessageDelete(final Long idProductMessageDelete) {
		this.idProductMessageDelete = idProductMessageDelete;
	}

	/**
	 * Gets the final error from the bean to the screen.
	 *
	 * @return the finalError
	 */
	public Long getFinalError() {
		return finalError;
	}

	/**
	 * Sets the final error from the screen to the bean.
	 *
	 * @param finalError
	 *            the finalError to set
	 */
	public void setFinalError(final Long finalError) {
		this.finalError = finalError;
	}

	/**
	 * Gets the messages map from the bean to fill the message list on the
	 * screen.
	 *
	 * @return the messages
	 */
	public Map<Long, MessageBundleDetail> getMessages() {
		return messages;
	}

	/**
	 * Sets the messages map from the service to te bean.
	 *
	 * @param messages
	 *            the messages to set
	 */
	public void setMessages(final Map<Long, MessageBundleDetail> messages) {
		this.messages = messages;
	}

	/**
	 * Gets the products map from the bean to fill the product list on the
	 * screen.
	 *
	 * @return the products
	 */
	public Map<Long, ProductDetail> getProducts() {
		return products;
	}

	/**
	 * Sets the products map from the service to the bean.
	 *
	 * @param products
	 *            the products to set
	 */
	public void setProducts(final Map<Long, ProductDetail> products) {
		this.products = products;
	}

	/**
	 * Gets the message object that represents the current message selected on
	 * the screen.
	 *
	 * @return the message
	 */
	public MessageBundleDetail getMessage() {
		return message;
	}

	/**
	 * Sets the message object from the list that represent the selected message
	 * on the screen.
	 *
	 * @param message
	 *            the message to set
	 */
	public void setMessage(final MessageBundleDetail message) {
		this.message = message;
	}

	/**
	 * Gets the product object that represents the selected product on the
	 * screen.
	 *
	 * @return the product
	 */
	public ProductDetail getProduct() {
		return product;
	}

	/**
	 * Sets the product object from the product list of the screen.
	 *
	 * @param product
	 *            the product to set
	 */
	public void setProduct(final ProductDetail product) {
		this.product = product;
	}

	/**
	 * Gets the is search by product attribute that determine if the refresh
	 * operation is goint to be by product or not.
	 *
	 * @return the isSearchByProduct
	 */
	public boolean getIsSearchByProduct() {
		return isSearchByProduct;
	}

	/**
	 * Sets the is search by product from the screen (button refresh or search
	 * by product).
	 *
	 * @param isSearchByProduct
	 *            the isSearchByProduct to set
	 */
	public void setIsSearchByProduct(final boolean isSearchByProduct) {
		this.isSearchByProduct = isSearchByProduct;
	}

	/**
	 * Sets the isStaticProduct attribute that tells the bean if the page is
	 * included within another or it is stand alone.
	 *
	 * @return the isStaticProduct
	 */
	public boolean getIsStaticProduct() {
		return isStaticProduct;
	}

	/**
	 * Gets the isStaticProduct used in the bean to decide to fill the product
	 * list and which loadProductMessage use.
	 *
	 * @param isStaticProduct
	 *            the isStaticProduct to set
	 */
	public void setIsStaticProduct(final boolean isStaticProduct) {
		this.isStaticProduct = isStaticProduct;
	}

	/**
	 * Gets the list of product messages filtered from the data table.
	 *
	 * @return the productMessagesFiltered
	 */
	public List<ProductMessageDetail> getProductMessagesFiltered() {
		return productMessagesFiltered;
	}

	/**
	 * Sets the list of product messages filtered from the data table using the
	 * filters of the screen.
	 *
	 * @param productMessagesFiltered
	 *            the productMessagesFiltered to set
	 */
	public void setProductMessagesFiltered(final List<ProductMessageDetail> productMessagesFiltered) {
		this.productMessagesFiltered = productMessagesFiltered;
	}

	/**
	 * Gets the boolean value to be used to show or hide the data panel.
	 *
	 * @return the showPanel
	 */
	public boolean getShowPMPanel() {
		return showPMPanel;
	}

	/**
	 * Sets the boolean value to be used to show or hide the data panel.
	 *
	 * @param showPMPanel
	 *            the boolean to set.
	 */
	public void setShowPMPanel(final boolean showPMPanel) {
		this.showPMPanel = showPMPanel;
	}

}
