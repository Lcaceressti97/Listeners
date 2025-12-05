package hn.com.tigo.josm.orchestrator.adapter.mobiquity.test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.mobiquity.util.MobiquityConstants;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapter;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.DataRow;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.GenericEntity;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.PaymentTransactionDto;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.PaymentTransactionEntity;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;

import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.COUNTRY_MERCHANT;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.EMPTY_STRING;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.LANGUAGE_MERCHANT;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_AMOUNT_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_BUSINESS_ID_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_COUNTRY_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_EXTERNAL_ID_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_LANGUAGE_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_MSISDN_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_PIN_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_PRODUCT_ID_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_SUBSCRIBER_PARAM;
import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.MERCHANT_TERMINAL_ID_PARAM;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Calendar;

import javax.ejb.EJB;
import javax.xml.bind.JAXBElement;

import org.apache.log4j.Logger;

import com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema.MerchantPaymentRequest;
import com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema.MerchantPaymentRequest.RequestBody;
import com.tigo.xmlns.requestheader.v3.GeneralConsumerInfoType;
import com.tigo.xmlns.requestheader.v3.RequestHeader;

/**
 * The class AdapterTest contains the <Usage of this class> for
 * SNEAdapterEJB project.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 08/06/2017
 */
public class AdapterTest  extends AbstractTest {
	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(MobiquityTest.class);
	/** The Constant ATTRIBUTE_TRANSACTIONID. */
	private static final String ATTRIBUTE_TRANSACTIONID = "PRUEBAS";
	/** The service session. */
	@EJB
	private ServiceSession serviceSession;

	private static Task mobiquityTaskCashIn;
	private static Task mobiquityTaskCusReg;
	private static Task mobiquityTaskCashInMoc;
	private static Task mobiquityTaskReverseTransaction;
	private static Task mobiquityMerchantPayment;

	public AdapterTest() throws Exception {
		super();
		mobiquityTaskCusReg = (Task)container.getContext().lookup("java:global/MobiquityAdapter/MobiquityCusRegTask");
		mobiquityTaskCashIn = (Task)container.getContext().lookup("java:global/MobiquityAdapter/MobiquityCashInTask");
		mobiquityTaskCashInMoc = (Task)container.getContext().lookup("java:global/MobiquityAdapter/MobiquityCashInMockTask");
		mobiquityTaskReverseTransaction = (Task)container.getContext().lookup("java:global/MobiquityAdapter/ReverseTransactionTask");
		mobiquityMerchantPayment = (Task)container.getContext().lookup("java:global/MobiquityAdapter/MerchantPaymentTask");
	}

	/**
	 * Execute task cash in.
	 */
	@org.junit.Test
	public void executeTaskCashIn(){
		LOGGER.info("EXECUTE TASK CASHIN");
		try {
			final TaskRequestType taskType = buildTaskRequestCahsIn(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
			mobiquityTaskCashIn.executeTask(taskType);
			Constructor<MobiquityAdapterConstants> reflection = MobiquityAdapterConstants.class.getDeclaredConstructor();
			reflection.setAccessible(true);
			MobiquityAdapterConstants constantes = reflection.newInstance();
			constantes.getClass();
		} catch (Exception e) {
			LOGGER.error(e );
			e.printStackTrace();
		}
	}

	/**
	 * Execute task cash in msisdn1 bad.
	 */
	@org.junit.Test
	public void executeTaskCashInMsisdn1Bad(){
		LOGGER.info("EXECUTE TASK CASHIN VALORES INCORRECTOS Msisdn1Bad");
		try {
			final TaskRequestType taskType = buildTaskRequestCahsIn(Boolean.FALSE, Boolean.TRUE, Boolean.TRUE);
			mobiquityTaskCashIn.executeTask(taskType);
		} catch (Exception e) {
			LOGGER.error(e );
			e.printStackTrace();
		}
	}

	/**
	 * Execute task cash in msisdn2 bad.
	 */
	@org.junit.Test
	public void executeTaskCashInMsisdn2Bad(){
		LOGGER.info("EXECUTE TASK CASHIN VALORES INCORRECTOS Msisdn2Bad");
		try {
			final TaskRequestType taskType = buildTaskRequestCahsIn(Boolean.TRUE, Boolean.FALSE, Boolean.TRUE);
			mobiquityTaskCashIn.executeTask(taskType);
		} catch (Exception e) {
			LOGGER.error(e );
			e.printStackTrace();
		}
	}

	/**
	 * Execute task cash in msisdn3 bad.
	 */
	@org.junit.Test
	public void executeTaskCashInMsisdn3Bad(){
		LOGGER.info("EXECUTE TASK CASHIN VALORES INCORRECTOS Msisdn3Bad");
		try {
			final TaskRequestType taskType = buildTaskRequestCahsIn(Boolean.TRUE, Boolean.TRUE, Boolean.FALSE);
			mobiquityTaskCashIn.executeTask(taskType);
		} catch (Exception e) {
			LOGGER.error(e );
			e.printStackTrace();
		}
	}

	/**
	 * Execute task mock.
	 *
	 * @throws NoSuchMethodException the no such method exception
	 * @throws SecurityException the security exception
	 * @throws InstantiationException the instantiation exception
	 * @throws IllegalAccessException the illegal access exception
	 * @throws IllegalArgumentException the illegal argument exception
	 * @throws InvocationTargetException the invocation target exception
	 */
	@org.junit.Test
	public void executeTaskCashInAmountBad() throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		LOGGER.info("EXECUTE TASK CASHIN VALORES INCORRECTOS Amount");
		try {
			final TaskRequestType taskType = buildTaskRequestCahsInAmount();
			mobiquityTaskCashIn.executeTask(taskType);
		} catch (AdapterException e) {
			LOGGER.info("AdapterException handled : " + e.getMessage());
		}
	}

	/**
	 * Execute task mock.
	 *
	 * @throws NoSuchMethodException the no such method exception
	 * @throws SecurityException the security exception
	 * @throws InstantiationException the instantiation exception
	 * @throws IllegalAccessException the illegal access exception
	 * @throws IllegalArgumentException the illegal argument exception
	 * @throws InvocationTargetException the invocation target exception
	 */
	@org.junit.Test
	public void executeTaskMock() throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		LOGGER.info("Execute executeTaskMock");
		try {
			final TaskRequestType taskType = buildTaskRequestCahsIn(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
			mobiquityTaskCashInMoc.executeTask(taskType);
		} catch (AdapterException e) {
			LOGGER.info("AdapterException handled : " + e.getMessage());
		}
	}

	/**
	 * Execute task cus reg.
	 */
	@org.junit.Test
	public void executeTaskCusReg(){
		LOGGER.info("EXECUTE TASK CUSREG");
		try {
			final TaskRequestType taskType = buildTaskRequestCusReg(Boolean.FALSE);
			mobiquityTaskCusReg.executeTask(taskType);
		} catch (Exception e) {
			LOGGER.error(e );
			e.printStackTrace();
		}
	}

	/**
	 * Execute task reverse.
	 */
	@org.junit.Test
	public void executeTaskReverse(){
		LOGGER.info("EXECUTE TASK REVESE");
		try {
			final TaskRequestType taskType = buildTaskRequestReverse();
			mobiquityTaskReverseTransaction.executeTask(taskType);
		} catch (Exception e) {
			LOGGER.error(e );
			e.printStackTrace();
		}
	}

	/**
	 * Execute task reverse No Lang.
	 */
	@org.junit.Test
	public void executeTaskReverseNoLang(){
		LOGGER.info("EXECUTE TASK REVESE NO LANG");
		try {
			final TaskRequestType taskType = buildTaskRequestReverseNoLang();
			mobiquityTaskReverseTransaction.executeTask(taskType);
		} catch (Exception e) {
			LOGGER.error(e );
			e.printStackTrace();
		}
	}

	/**
	 * Execute task merchant payment.
	 */
	@org.junit.Test
	public void executeTaskMerchantPaymentOk(){
		LOGGER.info("EXECUTE TASK MERCHANT PAYMENT");
		try {
			final TaskRequestType taskType = buildTaskRequestMerchantPayment(false, false);
			mobiquityMerchantPayment.executeTask(taskType);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Execute task merchant payment whit less values.
	 */
	@org.junit.Test
	public void executeTaskMerchantPaymentLess(){
		LOGGER.info("EXECUTE TASK MERCHANT PAYMENT LESS");
		try {
			final TaskRequestType taskType = buildTaskRequestMerchantPayment(false, true);
			mobiquityMerchantPayment.executeTask(taskType);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	@org.junit.Test
	public void pruebasDeClases(){
		LOGGER.info("EXECUTE CLASS TEST");
		try {
			DataRow row = new DataRow();
			row.toString();
			PaymentTransactionDto dto = new PaymentTransactionDto();
			dto.getId();
			dto.getMerchantId();
			dto.getSubscriberId();
			dto.getBusinessId();
			dto.getTerminalId();
			dto.getExternalId();
			dto.getCorrelationId();
			dto.getTransactionId();
			dto.getAmount();
			dto.getResponseType();
			dto.getResponseCode();
			dto.getResponseStatus();
			dto.getResponseMessage();
			dto.getResponseDescription();
			dto.getStatus();
			MobiquityAdapterConstants.setDATASOURCE(MobiquityAdapterConstants.getDATASOURCE());
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Execute task merchant payment Fault.
	 */
	@org.junit.Test
	public void executeTaskMerchantPaymentFault(){
		LOGGER.info("EXECUTE TASK MERCHANT PAYMENT FAULT");
		try {
			MobiquityConstants.setTEST_ENDPOINT("error");
			final TaskRequestType taskType = buildTaskRequestMerchantPayment(true, false);
			TaskResponseType response = mobiquityMerchantPayment.executeTask(taskType);
			PaymentTransactionEntity entity = new PaymentTransactionEntity();
			AdapterException ex = new AdapterException(0,"Error for Test.");

			final String merchantMsisdn = MobiquityAdapter.getParameterValue(MERCHANT_MSISDN_PARAM, taskType);
			final String merchantPin = MobiquityAdapter.getParameterValue(MERCHANT_PIN_PARAM, taskType);
			final String subscriberMsisdn = MobiquityAdapter.getParameterValue(MERCHANT_SUBSCRIBER_PARAM, taskType);
			final String amount = MobiquityAdapter.getParameterValue(MERCHANT_AMOUNT_PARAM, taskType);
			final String businessId = MobiquityAdapter.getParameterValue(MERCHANT_BUSINESS_ID_PARAM, taskType);
			final String terminalId = MobiquityAdapter.getParameterValue(MERCHANT_TERMINAL_ID_PARAM, taskType);
			final String businessReference = MobiquityAdapter.getParameterValue(MERCHANT_EXTERNAL_ID_PARAM, taskType);
			String language = MobiquityAdapter.getParameterValue(MERCHANT_LANGUAGE_PARAM, taskType);
			String country = MobiquityAdapter.getParameterValue(MERCHANT_COUNTRY_PARAM, taskType);
			final String productId = MobiquityAdapter.getParameterValue(MERCHANT_PRODUCT_ID_PARAM, taskType);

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
			com.tigo.xmlns.requestheader.v3.ObjectFactory factory = new com.tigo.xmlns.requestheader.v3.ObjectFactory();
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
			entity.savePaymentTransactionLog(null, ex, productId, request, serviceSession, Boolean.TRUE);
			entity.savePaymentTransactionLog(response, ex, productId, request, serviceSession, Boolean.TRUE);
			entity.savePaymentTransactionLog(response, null, productId, request, serviceSession, Boolean.FALSE);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Builds the task request.
	 *
	 * @return TaskRequestType
	 * @throws AdapterException the adapter exception
	 */
	private TaskRequestType buildTaskRequestCahsInAmount() throws AdapterException {
		final ParameterType msisdn = new ParameterType();
		msisdn.setName("MSISDN");
		msisdn.setValue("94609426");

		final ParameterType msisdn2 = new ParameterType();
		msisdn2.setName("MSISDN2");
		msisdn2.setValue("99999999");

		final ParameterType msisdn3 = new ParameterType();
		msisdn3.setName("MSISDN3");
		msisdn3.setValue("99490070");

		final ParameterType requestoreId = new ParameterType();
		requestoreId.setName("REQUESTORID");
		requestoreId.setValue("0801198755665");

		final ParameterType amount = new ParameterType();
		amount.setName("AMOUNT");
		amount.setValue("..");

		final ParameterType pin = new ParameterType();
		pin.setName("PIN");
		pin.setValue("1357");

		final ParameterArray array = new ParameterArray();
		array.getParameter().add(msisdn);
		array.getParameter().add(msisdn2);
		array.getParameter().add(msisdn3);
		array.getParameter().add(requestoreId);
		array.getParameter().add(amount);
		array.getParameter().add(pin);

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(ATTRIBUTE_TRANSACTIONID);
		request.setParameters(array);
		return request;
	}

	/**
	 * Builds the task request.
	 *
	 * @param valueMSISDN the value msisdn
	 * @param valueMSISDN2 the value msisd n2
	 * @param valueMSISDN3 the value msisd n3
	 * @return TaskRequestType
	 * @throws AdapterException the adapter exception
	 */
	private TaskRequestType buildTaskRequestCahsIn(Boolean valueMSISDN, Boolean valueMSISDN2, Boolean valueMSISDN3) throws AdapterException {
		final ParameterType msisdn = new ParameterType();
		msisdn.setName("MSISDN");
		msisdn.setValue("946094268");
		if(valueMSISDN){
			msisdn.setValue("94609426");
		}

		final ParameterType msisdn2 = new ParameterType();
		msisdn2.setName("MSISDN2");
		msisdn2.setValue("9");
		if(valueMSISDN2){
			msisdn2.setValue("99999999");
		}

		final ParameterType msisdn3 = new ParameterType();
		msisdn3.setName("MSISDN3");
		msisdn3.setValue("99");
		if(valueMSISDN3){
			msisdn3.setValue("99490070");
		}

		final ParameterType requestoreId = new ParameterType();
		requestoreId.setName("REQUESTORID");
		requestoreId.setValue("0801198755665");

		final ParameterType amount = new ParameterType();
		amount.setName("AMOUNT");
		amount.setValue("1.2");

		final ParameterType pin = new ParameterType();
		pin.setName("PIN");
		pin.setValue("1357");

		final ParameterArray array = new ParameterArray();
		array.getParameter().add(msisdn);
		array.getParameter().add(msisdn2);
		array.getParameter().add(msisdn3);
		array.getParameter().add(requestoreId);
		array.getParameter().add(amount);
		array.getParameter().add(pin);

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(ATTRIBUTE_TRANSACTIONID);
		request.setParameters(array);
		System.out.println(request.toString());
		return request;
	}

	/**
	 * Builds the task request.
	 *
	 * @param Mock the mock
	 * @return TaskRequestType
	 * @throws AdapterException the adapter exception
	 */
	private TaskRequestType buildTaskRequestCusReg(Boolean Mock) throws AdapterException {
		String genderValue = "MALE";
		final ParameterType fname = new ParameterType();
		fname.setName("FNAME");
		fname.setValue("Fernando");

		final ParameterType lname = new ParameterType();
		lname.setName("LNAME");
		lname.setValue("99999999");

		final ParameterType msisdn = new ParameterType();
		msisdn.setName("MSISDN");
		msisdn.setValue("94609426");

		final ParameterType msisdn2 = new ParameterType();
		msisdn2.setName("MSISDN2");
		msisdn2.setValue("94523006");

		final ParameterType idnumber = new ParameterType();
		idnumber.setName("IDNUMBER");
		idnumber.setValue("0801198707354");

		final ParameterType gender = new ParameterType();
		gender.setName("GENDER");
		if(!Mock){
			genderValue = "Male";
		}
		gender.setValue(genderValue);

		final ParameterType pin = new ParameterType();
		pin.setName("PIN");
		pin.setValue("1357");

		final ParameterType dob = new ParameterType();
		dob.setName("DOB");
		dob.setValue("08041987");

		final ParameterArray array = new ParameterArray();
		array.getParameter().add(fname);
		array.getParameter().add(lname);
		array.getParameter().add(msisdn);
		array.getParameter().add(msisdn2);
		array.getParameter().add(idnumber);
		array.getParameter().add(gender);
		array.getParameter().add(pin);
		array.getParameter().add(dob);

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(ATTRIBUTE_TRANSACTIONID);
		request.setParameters(array);
		return request;
	}

	/**
	 * Builds the task request reverse.
	 *
	 * @return the task request type
	 * @throws AdapterException the adapter exception
	 */
	private TaskRequestType buildTaskRequestReverse() throws AdapterException {
		final ParameterType type = new ParameterType();
		type.setName("TYPE");
		type.setValue("REQOARVTXN");

		final ParameterType msisdn = new ParameterType();
		msisdn.setName("MSISDN");
		msisdn.setValue("94609270");

		final ParameterType txnid = new ParameterType();
		txnid.setName("TXNID");
		txnid.setValue("CA160104.1445.T00034");

		final ParameterType requestoreId = new ParameterType();
		requestoreId.setName("REQUESTID");
		requestoreId.setValue("0801198607269");

		final ParameterType pin = new ParameterType();
		pin.setName("PIN");
		pin.setValue("1357");

		final ParameterType language = new ParameterType();
		language.setName("LANGUAGE1");
		language.setValue("3");

		final ParameterArray array = new ParameterArray();
		array.getParameter().add(type);
		array.getParameter().add(msisdn);
		array.getParameter().add(txnid);
		array.getParameter().add(requestoreId);
		array.getParameter().add(pin);
		array.getParameter().add(language);

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(ATTRIBUTE_TRANSACTIONID);
		request.setParameters(array);
		return request;
	}

	/**
	 * Builds the task request reverse.
	 *
	 * @return the task request type
	 * @throws AdapterException the adapter exception
	 */
	private TaskRequestType buildTaskRequestReverseNoLang() throws AdapterException {
		final ParameterType type = new ParameterType();
		type.setName("TYPE");
		type.setValue("REQOARVTXN");

		final ParameterType msisdn = new ParameterType();
		msisdn.setName("MSISDN");
		msisdn.setValue("94609270");

		final ParameterType txnid = new ParameterType();
		txnid.setName("TXNID");
		txnid.setValue("CA160104.1445.T00034");

		final ParameterType requestoreId = new ParameterType();
		requestoreId.setName("REQUESTID");
		requestoreId.setValue("0801198607269");

		final ParameterType pin = new ParameterType();
		pin.setName("PIN");
		pin.setValue("1357");

		final ParameterArray array = new ParameterArray();
		array.getParameter().add(type);
		array.getParameter().add(msisdn);
		array.getParameter().add(txnid);
		array.getParameter().add(requestoreId);
		array.getParameter().add(pin);

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(ATTRIBUTE_TRANSACTIONID);
		request.setParameters(array);
		return request;
	}

	/**
	 * Builds the task request merchant payment.
	 *
	 * @return the task request type
	 * @throws AdapterException the adapter exception
	 */
	private TaskRequestType buildTaskRequestMerchantPayment(final boolean fault, final boolean lessValues) throws AdapterException {
		final ParameterType merchant = new ParameterType();
		merchant.setName(MobiquityAdapterConstants.MERCHANT_MSISDN_PARAM);
		merchant.setValue("94609101");

		final ParameterType pin = new ParameterType();
		pin.setName(MobiquityAdapterConstants.MERCHANT_PIN_PARAM);
		pin.setValue("1357");

		final ParameterType subscriber = new ParameterType();
		subscriber.setName(MobiquityAdapterConstants.MERCHANT_SUBSCRIBER_PARAM);
		subscriber.setValue("99490070");

		final ParameterType amount = new ParameterType();
		amount.setName(MobiquityAdapterConstants.MERCHANT_AMOUNT_PARAM);
		amount.setValue("1.0");

		final ParameterType businessId = new ParameterType();
		businessId.setName(MobiquityAdapterConstants.MERCHANT_BUSINESS_ID_PARAM);
		businessId.setValue("1");

		final ParameterType terminalId = new ParameterType();
		terminalId.setName(MobiquityAdapterConstants.MERCHANT_TERMINAL_ID_PARAM);
		terminalId.setValue("001");

		final ParameterType externalId = new ParameterType();
		externalId.setName(MobiquityAdapterConstants.MERCHANT_EXTERNAL_ID_PARAM);
		if(fault){
			externalId.setValue("1");
		}else{
			externalId.setValue("77777777777779999"+""+Calendar.getInstance().get(Calendar.SECOND)+""+Calendar.getInstance().get(Calendar.MILLISECOND));
		}

		final ParameterArray array = new ParameterArray();

		final ParameterType productId = new ParameterType();
		productId.setName(MobiquityAdapterConstants.MERCHANT_PRODUCT_ID_PARAM);
		productId.setValue("1");

		if(lessValues){
			final ParameterType language = new ParameterType();
			language.setName(MobiquityAdapterConstants.MERCHANT_LANGUAGE_PARAM);
			language.setValue("2");

			final ParameterType country = new ParameterType();
			country.setName(MobiquityAdapterConstants.MERCHANT_COUNTRY_PARAM);
			country.setValue("HND");

			array.getParameter().add(language);
			array.getParameter().add(country);
		}

		array.getParameter().add(merchant);
		array.getParameter().add(pin);
		array.getParameter().add(subscriber);
		array.getParameter().add(amount);
		array.getParameter().add(businessId);
		array.getParameter().add(terminalId);
		array.getParameter().add(externalId);
		array.getParameter().add(productId);

		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId(ATTRIBUTE_TRANSACTIONID);
		request.setParameters(array);
		return request;
	}
}
