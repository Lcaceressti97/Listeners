package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import hn.com.tigo.component.messagebundlepageresponse.v1.MessageBundleDetail;
import hn.com.tigo.component.messagebundlepageresponse.v1.MessageBundlePageResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.MessageBundleEjb;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 *
 * Class that manages the messageBundle.xhtml page.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 13/04/2016 18:03:50
 *
 */
@ManagedBean(name = "messageBean")
@ViewScoped
public class MessageBean extends AbstractManagedBean implements Serializable {

	/**
	 * The default serial version.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "message_bundle";

	/**
	 * Defines the name of the Tab associated.
	 */
	private static final String ACTION_TAB = "product_message";

	/**
	 * The message bundle ejb.
	 */
	private MessageBundleEjb messageEjb;

	/**
	 * The Nexus service ejb.
	 */
	private NexusServiceEjb nexusServiceEjb;

	/**
	 * The message bundle detail list.
	 */
	private List<MessageBundleDetail> messages;

	/**
	 * The message bundle detail list (filtered).
	 */
	private List<MessageBundleDetail> messagesFiltered;

	/**
	 * Attribute that determine the id of the message to store.
	 */
	private Long idMessage;

	/**
	 * Attribute that determine the message text of the message to store.
	 */
	private String messageText;

	/**
	 * Attribute that determine the message from of the message to store.
	 */
	private String messageFrom;

	/**
	 * Attribute that determine if the operation is an edit or a create. false:
	 * Create, true: Edit.
	 */
	private boolean isEdition = false;

	/**
	 * Attribute that determine the Id of the message to delete.
	 */
	private Long idMessageDelete;

	/**
	 * Attribute that determines if this page comes from a parent page.
	 */
	private boolean isFromParent = false;

	/**
	 * Instantiates a new message bean.
	 */
	public MessageBean() {
	}

	/**
	 * Injects the Message Ejb used to consume the message services.
	 *
	 * @param message
	 *            The message ejb to set to the bean.
	 */
	@EJB
	public void setMessageEjb(final MessageBundleEjb message) {
		this.messageEjb = message;
	}

	/**
	 * Injects the Nexus Service Ejb used to consume the nexus services.
	 *
	 * @param nexusService
	 *            the nexus service to set to the bean.
	 */
	@EJB
	public void setNexusServiceEjb(final NexusServiceEjb nexusService) {
		this.nexusServiceEjb = nexusService;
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
	 * Starts the message Bean. Also used to refresh the attributes and gets the
	 * user, sid, it and authorizations.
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
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), MessageBean.TAB_COMP_ID, null,
					nexusServiceEjb));
		}
		this.evaluateRol();
		setIdMessage(null);
		setMessageFrom("");
		setMessageText("");
		setIdMessageDelete(0L);
		setEdition(false);
		this.loadMessages();

	}

	/**
	 * Load messages consuming the messageEjb exposed method.
	 */
	public void loadMessages() {

		MessageBundlePageResponse messageService;
		try {
			messageService = (MessageBundlePageResponse) messageEjb.getMessageBundle(rollManager.getOriginPartition());
			setMessages(messageService.getMessageBundles().getMessageBundleDetails());
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Updates the values for the edition of a message.
	 *
	 * @param detail
	 *            The dto with the message details from the table.
	 */
	public void updateMessageDetails(final MessageBundleDetail detail) {

		setIdMessage(detail.getIdMessage());
		setMessageFrom(detail.getMessageFrom());
		setMessageText(detail.getMessageText());
		setEdition(true);

	}

	/**
	 * Saves the message to the database. It uses the attributes id, messageText
	 * and messageFrom and executes the method from the EJB according to the
	 * isEdition attribute.
	 */
	public void saveMessage() {
		JOSMResponse response = null;
		try {
			if (!this.getIsEdition()) {

				response = messageEjb.createMessagBundle(getMessageText(), getMessageFrom(), rollManager.getOriginPartition());

			} else {
				response = messageEjb.editMessagBundle(String.valueOf(getIdMessage()), getMessageText(), getMessageFrom(), rollManager.getOriginPartition());
			}
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				if (!this.getIsEdition()) {
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CREATE.getCode(),
							"Creaci\u00F3n de un nuevo registro en la tabla MessageBundle", String.valueOf((random).nextInt()), null);
				} else {
					nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EDIT.getCode(),
							"Edici\u00F3n de registro en la tabla MessageBundle", String.valueOf((random).nextInt()), null);
				}
				if (!this.getIsEdition()) {
					response.setResponseCode(WebConsumerConstants.MESSAGE_CREATE);
				} else {
					response.setResponseCode(WebConsumerConstants.MESSAGE_EDIT);
				}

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
	 * Deletes the message using the idMessageDelete.
	 */
	public void deleteMessage() {
		JOSMResponse response;
		try {
			response = messageEjb.deleteMessagBundle(String.valueOf(this.getIdMessageDelete()), rollManager.getOriginPartition());
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {

				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.DELETE.getCode(),
						"Eliminaci\u00F3n de registro en la tabla MessageBundle", String.valueOf((random).nextInt()), null);
				response.setResponseCode(WebConsumerConstants.MESSAGE_DELETE);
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
	 * Refresh the page and stores the log.
	 */
	public void refreshMessageBean() {
		init();
		try {
			nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(),
					"Limpieza y Carga en Message Bundle", String.valueOf((random).nextInt()), null);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Checks if exists an authorization for an specific button.
	 *
	 * @param button
	 *            the id of the button
	 * @return boolean
	 */
	public boolean getAuthorizationForButton(final String button) {
		return this.getAuthorizations().contains(button);
	}

	/**
	 * Returns the message list to show on screen.
	 *
	 * @return the messages
	 */
	public List<MessageBundleDetail> getMessages() {
		return messages;
	}

	/**
	 * Sets a new message list from the database.
	 *
	 * @param messages
	 *            the messages to set
	 *
	 */
	public void setMessages(final List<MessageBundleDetail> messages) {
		this.messages = messages;
	}

	/**
	 * Gets the id message from the bean to show on screen.
	 *
	 * @return the idMessage
	 */
	public Long getIdMessage() {
		return idMessage;
	}

	/**
	 * Sets the id message from the screen to the bean.
	 *
	 * @param idMessage
	 *            the idMessage to set
	 */
	public void setIdMessage(final Long idMessage) {
		this.idMessage = idMessage;
	}

	/**
	 * Gets the message text from the bean to show on screen.
	 *
	 * @return the messageText
	 */
	public String getMessageText() {
		return messageText;
	}

	/**
	 * Sets the message text from the screen to the bean.
	 *
	 * @param messageText
	 *            the messageText to set
	 */
	public void setMessageText(final String messageText) {
		this.messageText = messageText;
	}

	/**
	 * Gets the message from of the bean to the screen.
	 *
	 * @return the messageFrom
	 */
	public String getMessageFrom() {
		return messageFrom;
	}

	/**
	 * Sets the message from shown on screen to the bean.
	 *
	 * @param messageFrom
	 *            the messageFrom to set
	 */
	public void setMessageFrom(final String messageFrom) {
		this.messageFrom = messageFrom;
	}

	/**
	 * Gets the is edition attribute that define if the operation is an edit or
	 * a create.
	 *
	 * @return the isEdition
	 */
	public boolean getIsEdition() {
		return isEdition;
	}

	/**
	 * Sets the is edition attribute that define if the operation is an edit or
	 * a create.
	 *
	 * @param isEdition
	 *            the isEdition to set
	 */
	public void setEdition(final boolean isEdition) {
		this.isEdition = isEdition;
	}

	/**
	 * Gets the id message delete from the bean to be used for the delete
	 * operation.
	 *
	 * @return the idMessageDelete
	 */
	public Long getIdMessageDelete() {
		return idMessageDelete;
	}

	/**
	 * Sets the id message delete from the screen to be used in the delete
	 * operation. This is set from the dataTable of the screen.
	 *
	 * @param idMessageDelete
	 *            the idMessageDelete to set
	 */
	public void setIdMessageDelete(final Long idMessageDelete) {
		this.idMessageDelete = idMessageDelete;
	}

	/**
	 * Gets the list of filtered messages used in the data table.
	 *
	 * @return the messagesFiltered
	 */
	public List<MessageBundleDetail> getMessagesFiltered() {
		return messagesFiltered;
	}

	/**
	 * Sets the list of filtered messages used in the data table.
	 *
	 * @param messagesFiltered
	 *            the messagesFiltered to set
	 */
	public void setMessagesFiltered(final List<MessageBundleDetail> messagesFiltered) {
		this.messagesFiltered = messagesFiltered;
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
	 *            the parent form to be set.
	 */
	public void setIsFromParent(final boolean fromParent) {
		this.isFromParent = fromParent;
	}

}
