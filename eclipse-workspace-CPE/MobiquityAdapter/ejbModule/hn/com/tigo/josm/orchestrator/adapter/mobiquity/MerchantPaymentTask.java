package hn.com.tigo.josm.orchestrator.adapter.mobiquity;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.mobiquity.driver.MobiquityDriver;
import hn.com.tigo.josm.mobiquity.executor.MerchantPaymentExecutor;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.MobiquityDriverConfig;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.PaymentTransactionEntity;
import hn.com.tigo.josm.persistence.core.ServiceSession;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;
import javax.xml.bind.JAXBElement;

import com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema.MerchantPaymentRequest;
import com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema.MerchantPaymentRequest.RequestBody;
import com.tigo.xmlns.requestheader.v3.ObjectFactory;
import com.tigo.xmlns.requestheader.v3.GeneralConsumerInfoType;
import com.tigo.xmlns.requestheader.v3.RequestHeader;

import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.*;

/**
 * <p>MerchantPaymentTask is the class used to execute merchant payment
 * method through method from MobiquityDriver and manage the Transactions parameters for
 * JMX Service and trace the LOG files.</p>
 * 
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since 15-sep-2016
 */
@WebService
@Stateless(mappedName = "MerchantPaymentTask")
public class MerchantPaymentTask extends AbstractTask<MerchantPaymentExecutor, MobiquityDriver, MobiquityDriverConfig> implements Task {

	/** The MobiquityAdapter adapter. */
	@EJB
	private MobiquityAdapter adapter;

	/** The service session. */
	@EJB
	private ServiceSession serviceSession;

	/** The product id. */
	private String productId;

	/** The entity. */
	private PaymentTransactionEntity entity;

	/**
	 * Instantiates a new Merchant Payment task.
	 */
	public MerchantPaymentTask() {
		super();
		entity = new PaymentTransactionEntity();
	}

	/**
	 * Method responsible to Creates the Merchant Payment request.
	 * 
	 * @param taskType is a request parameter represented by a set of parameters.
	 * @return MerchantPaymentRequest request for MerchantPayment method.
	 * @throws AdapterException the adapter exception
	 */
	protected MerchantPaymentExecutor createRequest(final TaskRequestType taskType)throws AdapterException {
		final String merchantMsisdn = MobiquityAdapter.getParameterValue(MERCHANT_MSISDN_PARAM, taskType);
		printParameterValue(MERCHANT_MSISDN_PARAM, merchantMsisdn);
		validateParameter(MERCHANT_MSISDN_PARAM, merchantMsisdn, AdapterValidationType.NUMERIC, Boolean.TRUE);

		final String merchantPin = MobiquityAdapter.getParameterValue(MERCHANT_PIN_PARAM, taskType);
		printParameterValue(MERCHANT_PIN_PARAM, merchantPin);
		validateParameter(MERCHANT_PIN_PARAM, merchantPin, AdapterValidationType.NUMERIC, Boolean.TRUE);

		final String subscriberMsisdn = MobiquityAdapter.getParameterValue(MERCHANT_SUBSCRIBER_PARAM, taskType);
		printParameterValue(MERCHANT_SUBSCRIBER_PARAM, subscriberMsisdn);
		validateParameter(MERCHANT_SUBSCRIBER_PARAM, subscriberMsisdn, AdapterValidationType.NUMERIC, Boolean.TRUE);

		final String amount = MobiquityAdapter.getParameterValue(MERCHANT_AMOUNT_PARAM, taskType);
		printParameterValue(MERCHANT_AMOUNT_PARAM, amount);
		validateParameter(MERCHANT_AMOUNT_PARAM, amount, AdapterValidationType.DECIMAL, Boolean.TRUE);

		final String businessId = MobiquityAdapter.getParameterValue(MERCHANT_BUSINESS_ID_PARAM, taskType);
		printParameterValue(MERCHANT_BUSINESS_ID_PARAM, businessId);
		validateParameter(MERCHANT_BUSINESS_ID_PARAM, businessId, AdapterValidationType.NUMERIC, Boolean.TRUE);

		final String terminalId = MobiquityAdapter.getParameterValue(MERCHANT_TERMINAL_ID_PARAM, taskType);
		printParameterValue(MERCHANT_TERMINAL_ID_PARAM, terminalId);
		validateParameter(MERCHANT_TERMINAL_ID_PARAM, terminalId, AdapterValidationType.NUMERIC, Boolean.TRUE);

		final String businessReference = MobiquityAdapter.getParameterValue(MERCHANT_EXTERNAL_ID_PARAM, taskType);
		printParameterValue(MERCHANT_EXTERNAL_ID_PARAM, businessReference);
		validateParameter(MERCHANT_EXTERNAL_ID_PARAM, businessReference, AdapterValidationType.NUMERIC, Boolean.TRUE);

		String language = MobiquityAdapter.getParameterValue(MERCHANT_LANGUAGE_PARAM, taskType);
		printParameterValue(MERCHANT_LANGUAGE_PARAM, language);
		validateParameter(MERCHANT_LANGUAGE_PARAM, language, AdapterValidationType.NUMERIC, Boolean.FALSE);

		String country = MobiquityAdapter.getParameterValue(MERCHANT_COUNTRY_PARAM, taskType);
		printParameterValue(MERCHANT_COUNTRY_PARAM, country);
		validateParameter(MERCHANT_COUNTRY_PARAM, country, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);

		productId = MobiquityAdapter.getParameterValue(MERCHANT_PRODUCT_ID_PARAM, taskType);
		printParameterValue(MERCHANT_PRODUCT_ID_PARAM, productId);
		validateParameter(MERCHANT_PRODUCT_ID_PARAM, productId, AdapterValidationType.NUMERIC, Boolean.TRUE);

		if (language == null) {
			language = LANGUAGE_MERCHANT;
		}
		if (country == null) {
			country = COUNTRY_MERCHANT;
		}
		MerchantPaymentRequest request = new MerchantPaymentRequest();
		RequestHeader header = new RequestHeader();
		RequestBody body = new RequestBody();
		GeneralConsumerInfoType info = new GeneralConsumerInfoType();
		ObjectFactory factory = new ObjectFactory();
		GeneralConsumerInfoType customerId = factory.createGeneralConsumerInfoType();
		GeneralConsumerInfoType transactionId = factory.createGeneralConsumerInfoType();
		info.setConsumerID(customerId.getConsumerID());
		info.setTransactionID(transactionId.getTransactionID());
		info.setCorrelationID(EMPTY_STRING);
		info.setCountry(country);
		header.setGeneralConsumerInformation(info);
		body.setMerchantMsisdn(merchantMsisdn);
		body.setMerchantPin(merchantPin);
		body.setSubscriberMsisdn(subscriberMsisdn);
		body.setAmount(Double.valueOf(amount));
		body.setBusinessId(businessId);
		body.setTerminalId(terminalId);
		body.setBusinessReference(businessReference);
		body.setLanguage(language);
		request.setRequestBody(body);
		request.setRequestHeader(header);

		return new MerchantPaymentExecutor(request);
	}

	/**
	 * Method main responsible to execute merchant payment task.
	 *
	 * @param driver the driver
	 * @return taskResponse is a object response with Code and Description attributes and the response expected in the parameters of the adapter.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(MobiquityDriver driver) throws AdapterException {
		TaskResponseType response = null;
		try{
			response = driver.executeDriver(_request);
			entity.savePaymentTransactionLog(response, null, productId, _request.getRequest(), serviceSession, Boolean.FALSE);
		}catch(AdapterException ex){
			entity.savePaymentTransactionLog(response, ex, productId, _request.getRequest(), serviceSession, Boolean.TRUE);
			throw ex;
		}
		return response;
	}

	/**
	 * Method used to get Singleton for MobiquityDriver.
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<MobiquityDriver, MobiquityDriverConfig> getSingletonAdapter() {
		return adapter;
	}
}
