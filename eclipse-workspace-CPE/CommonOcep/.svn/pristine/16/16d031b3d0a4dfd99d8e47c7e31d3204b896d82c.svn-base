package hn.com.tigo.ne.as400.entity;

import java.io.Serializable;

import com.datastax.driver.mapping.annotations.Column;
import com.datastax.driver.mapping.annotations.Table;

import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.dao.EntityBase;
import hn.com.tigo.ne.as400.constants.AS400Constants;

/**
 * AS400DTO.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 15/03/2018 08:25:45 AM 2018
 */
@Table(keyspace = AS400Constants.KEY_SPACE, name = AS400Constants.TABLE)
public class AS400DTO extends EntityBase<AS400DTO> implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine transaction. */
	@Column(name = "transaction_id")
	private String transaction;

	/** Attribute that determine subscirber. */
	@Column(name = "subscriber")
	private String subscirber;

	/** Attribute that determine event. */
	@Column(name = "event")
	private String event;

	/** Attribute that determine subevent. */
	@Column(name = "subevent")
	private String subevent;

	/** Attribute that determine subscriberType. */
	@Column(name = "subscribertype")
	private String subscriberType;

	/** Attribute that determine typePlan. */
	@Column(name = "type_plan")
	private String typePlan;

	/** Attribute that determine annex. */
	@Column(name = "annex")
	private String annex;

	/** Attribute that determine additionalParams. */
	@Column(name = "additional_params")
	private String additionalsParams;

	/** Attribute that determine responseCode. */
	@Column(name = "response_code")
	private int responseCode;

	/** Attribute that determine responseDescription. */
	@Column(name = "response_description")
	private String responseDescription;

	/** Attribute that determine externalTransaction. */
	@Column(name = "external_transaction")
	private String externalTransaction;

	/** Attribute that determine retries. */
	@Column(name = "retries")
	private int retries;

	/** Attribute that determine hostIp. */
	@Column(name = "ip_host")
	private String hostIp;
	
	/** Attribute that determine timeTransaction. */
	@Column(name = "trans_datetime_in")
	private String timeTransaction;

	/**
	 * Instantiates a new a s400 dto.
	 */
	public AS400DTO() {
		super();
	}

	/**
	 * Instantiates a new as400dto.
	 *
	 * @param connectionManager
	 *            the connection manager
	 */
	public AS400DTO(final ConnectionManager connectionManager) {
		super(connectionManager, AS400DTO.class);
	}

	/**
	 * Gets the subscirber.
	 *
	 * @return the subscirber
	 */
	public String getSubscirber() {
		return subscirber;
	}

	/**
	 * Sets the subscirber.
	 *
	 * @param subscirber
	 *            the new subscirber
	 */
	public void setSubscirber(String subscirber) {
		this.subscirber = subscirber;
	}

	/**
	 * Gets the event.
	 *
	 * @return the event
	 */
	public String getEvent() {
		return event;
	}

	/**
	 * Sets the event.
	 *
	 * @param event
	 *            the new event
	 */
	public void setEvent(String event) {
		this.event = event;
	}

	/**
	 * Gets the subevent.
	 *
	 * @return the subevent
	 */
	public String getSubevent() {
		return subevent;
	}

	/**
	 * Sets the subevent.
	 *
	 * @param subevent
	 *            the new subevent
	 */
	public void setSubevent(String subevent) {
		this.subevent = subevent;
	}

	/**
	 * Gets the subscriber type.
	 *
	 * @return the subscriber type
	 */
	public String getSubscriberType() {
		return subscriberType;
	}

	/**
	 * Sets the subscriber type.
	 *
	 * @param subscriberType
	 *            the new subscriber type
	 */
	public void setSubscriberType(String subscriberType) {
		this.subscriberType = subscriberType;
	}

	/**
	 * Gets the type plan.
	 *
	 * @return the type plan
	 */
	public String getTypePlan() {
		return typePlan;
	}

	/**
	 * Sets the type plan.
	 *
	 * @param typePlan
	 *            the new type plan
	 */
	public void setTypePlan(String typePlan) {
		this.typePlan = typePlan;
	}

	/**
	 * Gets the annex.
	 *
	 * @return the annex
	 */
	public String getAnnex() {
		return annex;
	}

	/**
	 * Sets the annex.
	 *
	 * @param annex
	 *            the new annex
	 */
	public void setAnnex(String annex) {
		this.annex = annex;
	}

	/**
	 * Gets the transaction.
	 *
	 * @return the transaction
	 */
	public String getTransaction() {
		return transaction;
	}

	/**
	 * Sets the transaction.
	 *
	 * @param transaction
	 *            the new transaction
	 */
	public void setTransaction(String transaction) {
		this.transaction = transaction;
	}

	/**
	 * Gets the additionals params.
	 *
	 * @return the additionals params
	 */
	public String getAdditionalsParams() {
		return additionalsParams;
	}

	/**
	 * Sets the additionals params.
	 *
	 * @param additionalsParams
	 *            the new additionals params
	 */
	public void setAdditionalsParams(String additionalsParams) {
		this.additionalsParams = additionalsParams;
	}

	/**
	 * Gets the response code.
	 *
	 * @return the response code
	 */
	public int getResponseCode() {
		return responseCode;
	}

	/**
	 * Sets the response code.
	 *
	 * @param responseCode
	 *            the new response code
	 */
	public void setResponseCode(int responseCode) {
		this.responseCode = responseCode;
	}

	/**
	 * Gets the response description.
	 *
	 * @return the response description
	 */
	public String getResponseDescription() {
		return responseDescription;
	}

	/**
	 * Sets the response description.
	 *
	 * @param responseDescription
	 *            the new response description
	 */
	public void setResponseDescription(String responseDescription) {
		this.responseDescription = responseDescription;
	}

	/**
	 * Gets the external transaction.
	 *
	 * @return the external transaction
	 */
	public String getExternalTransaction() {
		return externalTransaction;
	}

	/**
	 * Sets the external transaction.
	 *
	 * @param externalTransaction
	 *            the new external transaction
	 */
	public void setExternalTransaction(String externalTransaction) {
		this.externalTransaction = externalTransaction;
	}

	/**
	 * Gets the retries.
	 *
	 * @return the retries
	 */
	public int getRetries() {
		return retries;
	}

	/**
	 * Sets the retries.
	 *
	 * @param retries
	 *            the new retries
	 */
	public void setRetries(int retries) {
		this.retries = retries;
	}

	/**
	 * Gets the host ip.
	 *
	 * @return the host ip
	 */
	public String getHostIp() {
		return hostIp;
	}

	/**
	 * Sets the host ip.
	 *
	 * @param hostIp
	 *            the new host ip
	 */
	public void setHostIp(String hostIp) {
		this.hostIp = hostIp;
	}

	/**
	 * Gets the time transaction.
	 *
	 * @return the time transaction
	 */
	public String getTimeTransaction() {
		return timeTransaction;
	}

	/**
	 * Sets the time transaction.
	 *
	 * @param timeTransaction the new time transaction
	 */
	public void setTimeTransaction(String timeTransaction) {
		this.timeTransaction = timeTransaction;
	}

}
