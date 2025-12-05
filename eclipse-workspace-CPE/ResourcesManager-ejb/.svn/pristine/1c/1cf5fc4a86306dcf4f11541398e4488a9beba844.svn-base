package com.millicom.rm.ejb.manager.audit;

import java.io.StringReader;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.lang.math.NumberUtils;
import org.apache.commons.lang.time.DateFormatUtils;
import org.apache.commons.lang.time.DateUtils;
import org.xml.sax.InputSource;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.ejb.mail.EmailSender;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.audit.WSAudit;
import com.millicom.rm.entity.audit.WSAuditMaster;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.audit.IManagerWSAuditRemote;

/**
 * The Class ManagerWSAuditBean.
 */
@Stateless(mappedName = "managerWSAuditBean")
public class ManagerWSAuditBean extends ManagerPersistence<WSAudit> implements IManagerWSAuditRemote {

	private static final String WS_RESPONSE_TYPE_OK = "OK";

	/**
	 * The Constant MESSAGE_ERROR_NOTIFY_DISABLED.
	 */
	private static final String MESSAGE_ERROR_NOTIFY_DISABLED = "message_error_notify_disabled";

	/**
	 * The Constant MESSAGE_ERROR_EMAIL_INVALID.
	 */
	private static final String MESSAGE_ERROR_EMAIL_INVALID = "message_error_email_invalid";

	/**
	 * The Constant EMAIL_DELIMITADOR.
	 */
	private static final String EMAIL_DELIMITADOR = ",";

	/**
	 * The Constant WS_REQUEST_ERROR_XML.
	 */
	private static final String WS_REQUEST_ERROR_XML = "ws-request-error.xml";

	/**
	 * The Constant MESSAGE_BODY_WS_NOTIFY.
	 */
	private static final String MESSAGE_BODY_WS_NOTIFY = "message_body_ws_notify";

	/**
	 * The Constant MESSAGE_SUBJECT_WS_NOTIFY.
	 */
	private static final String MESSAGE_SUBJECT_WS_NOTIFY = "message_subject_ws_notify";

	/**
	 * The Constant NOTIFY_DATE_FORMAT.
	 */
	private static final String NOTIFY_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

	/**
	 * The Constant JPA_DELETE.
	 */
	private static final String JPA_DELETE = "DELETE FROM WSAudit w WHERE FUNC('TRUNC', w.requestDate) <= FUNC('TRUNC', :DATE_LIMIT)";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The em.
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(ManagerWSAuditBean.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.audit.IManagerWSAuditRemote#
	 * deleteHistoricalWsAudit(java.lang.Integer)
	 */
	public void deleteHistoricalWsAudit(Integer numbersDayToPreserve) {
		int reverseDays = numbersDayToPreserve * NumberUtils.INTEGER_MINUS_ONE;
		Date currentDate = DateUtils.addDays(new Date(), reverseDays);

		try {
			Integer rows = em.createQuery(JPA_DELETE).setParameter("DATE_LIMIT", currentDate, TemporalType.TIMESTAMP)
					.executeUpdate();

			LOGGER.debug("Delete " + rows + " RM_WS_AUDIT rows ");

			em.flush();
		} catch (Exception e) {
			LOGGER.error("Error on delete RM_WS_AUDIT", e);
		}
	}

	/**
	 * Notify ws errors.
	 *
	 * @throws BaseException
	 *             the base exception
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	public void notifyWsErrors() throws BaseException, BasePersistenceException {
		List<String> webServiceToNotify = getWebServiceToNotify();

		if (webServiceToNotify != null && !webServiceToNotify.isEmpty()) {

			String emails = HandlerLookupEjb.getSystemParameterManager()
					.getSystemParameterStringValue(EnumSystemParameterName.ADMIN_EMAIL);

			StringTokenizer tokenizer = new StringTokenizer(emails, EMAIL_DELIMITADOR);

			while (tokenizer.hasMoreTokens()) {

				String currentMail = tokenizer.nextToken();

				if (!RMUtil.getInstance().isValidEmail(currentMail)) {
					LOGGER.error(
							"El email " + currentMail + " no es valido, por favor verificar el parámetro de sistema "
									+ EnumSystemParameterName.ADMIN_EMAIL);
					throw new BaseException(MessagesProperties.getProperty(MESSAGE_ERROR_EMAIL_INVALID, currentMail,
							EnumSystemParameterName.ADMIN_EMAIL));
				}
			}

			List<WSAudit> listToNotify = getListToNotify(webServiceToNotify);

			if (listToNotify != null && !listToNotify.isEmpty()) {
				for (WSAudit wsAudit : listToNotify) {
					notifyRequestError(wsAudit, emails);
				}

				em.flush();

			} else {
				LOGGER.info("No se encontraron servicios fallidos");
			}

		} else {
			LOGGER.error("La notificacion de error está desactivada para todos los servicios");
			throw new BaseException(MessagesProperties.getProperty(MESSAGE_ERROR_NOTIFY_DISABLED));
		}
	}

	/**
	 * Gets the web service to notify.
	 *
	 * @return the web service to notify
	 */
	@SuppressWarnings("unchecked")
	private List<String> getWebServiceToNotify() {
		return (List<String>) em.createNamedQuery(WSAuditMaster.NAMED_QUERY_WEB_SERVICE_TO_NOTIFY)
				.setParameter("IS_AUDITABLE", Boolean.TRUE).setParameter("NOTIFY_ERROR", Boolean.TRUE)
				.setParameter("STATUS", EnumStatus.ACTIVE).getResultList();
	}

	/**
	 * Gets the list to notify.
	 *
	 * @param webServices
	 *            the web services
	 * @return the list to notify
	 */
	@SuppressWarnings("unchecked")
	private List<WSAudit> getListToNotify(List<String> webServices) {
		return (List<WSAudit>) em.createNamedQuery(WSAudit.WS_ERROR_TO_NOTIFY).setParameter("NOTIFIED", Boolean.FALSE)
				.setParameter("RESPONSE_TYPE_OK", WS_RESPONSE_TYPE_OK).setParameter("WEB_SERVICES", webServices)
				.getResultList();

	}

	/**
	 * Notify request error.
	 *
	 * @param audit
	 *            the audit
	 * @param recipients
	 *            the recipients
	 * @throws BaseException
	 *             the base exception
	 */
	private void notifyRequestError(WSAudit audit, String recipients) throws BaseException {

		String text;
		String requestDate = DateFormatUtils.format(audit.getRequestDate(), NOTIFY_DATE_FORMAT);
		String subject = MessagesProperties.getProperty(MESSAGE_SUBJECT_WS_NOTIFY, audit.getWebService(), requestDate);

		if (audit.getWebService().equals("AssignmentComplete")) {
			XPath xpath = XPathFactory.newInstance().newXPath();
			InputSource xml = new InputSource(new StringReader(audit.getRequest()));
			String callId = "";
			try {
				callId = (String) xpath.evaluate("//Task/CallID", xml, XPathConstants.STRING);
			} catch (XPathExpressionException e) {
				LOGGER.error(e.getMessage());
			}

			text = MessagesProperties.getProperty(MESSAGE_BODY_WS_NOTIFY, audit.getWebService(),
					MessagesProperties.getProperty("message_assignment_complete_description"), requestDate,
					audit.getSummaryError(), MessagesProperties.getProperty("message_work_order_number", callId));
		} else
			text = MessagesProperties.getProperty(MESSAGE_BODY_WS_NOTIFY, audit.getWebService(), "", requestDate,
					audit.getSummaryError(), "");

		String request = audit.getRequest();

		EmailSender.sendAsyncMail(subject, text, recipients, request, WS_REQUEST_ERROR_XML);

		audit.setNotified(Boolean.TRUE);
		em.merge(audit);

	}

}
