package hn.com.tigo.josm.mobiquity.driver;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * Class responsible for exposing the different drivers to the adapter and that it can consume the different methods from the specific task of them.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @since Sep 7, 2017
 */
public class MobiquityDriver {

	/** The connect time out. */
	private int connectTimeOut;
	/** The request time out. */
	private int requestTimeOut;
	/** The endpoint. */
	private String endpoint;
	/** The endpoint merchant. */
	private String endpointMerchant;

	/**
	 * Instantiates a new mobiquity driver.
	 *
	 * @param endpoint the endpoint
	 * @param conectionTimeOut the conection time out
	 * @param requestTimeOut the request time out
	 * @param endpointMerchant the endpoint merchant
	 */
	public MobiquityDriver(String endpoint, int conectionTimeOut, int requestTimeOut, String endpointMerchant) {
		this.connectTimeOut = conectionTimeOut;
		this.requestTimeOut = requestTimeOut;
		this.endpoint = endpoint;
		this.endpointMerchant = endpointMerchant;
	}

	/**
	 * Execute driver for CashIn operation.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(final CashInAbstractDriver<?> abstractDriver) throws AdapterException {
		abstractDriver.createHttpService(endpoint, connectTimeOut, requestTimeOut);
		return abstractDriver.execute();
	}

	/**
	 * Execute driver for CustReg Operation.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(final CustRegAbstractDriver<?> abstractDriver) throws AdapterException {
		abstractDriver.createHttpService(endpoint, connectTimeOut, requestTimeOut);
		return abstractDriver.execute();
	}

	/**
	 * Execute driver for Reverse Operation.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(final ReverseAbstractDriver<?> abstractDriver) throws AdapterException {
		abstractDriver.createHttpService(endpoint, connectTimeOut, requestTimeOut);
		return abstractDriver.execute();
	}

	/**
	 * Execute driver for Merchant Operation.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(final MerchantPaymentAbstractDriver<?> abstractDriver) throws AdapterException {
		abstractDriver.createHttpService(endpointMerchant, connectTimeOut, requestTimeOut);
		return abstractDriver.execute();
	}
}