/**
 * ProcessExtractEchangeRateMasterThread.java
 * ProcessExtractEchangeRateMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.invoice.er.listener;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import com.tigo.electronicbilling.service.exchangerate.v1.schema.ExchangeResponseType;
import com.tigo.electronicbilling.service.exchangerate.v1.schema.ExchangeTypeG;

import hn.com.tigo.core.invoice.dto.ConfigExchangeRateDTO;
import hn.com.tigo.core.invoice.dto.ExchangeRateTBODTO;
import hn.com.tigo.core.invoice.manager.DWHManager;
import hn.com.tigo.core.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.utils.States;
import hn.com.tigo.invoice.er.utils.ExchangeRateServiceProvider;
import hn.com.tigo.invoice.er.utils.InvoiceConstantListener;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * ProcessExtractEchangeRateMasterThread.
 * 
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 11/02/2020 11:10:03 AM 2020
 */
public class ProcessExtractEchangeRateMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExtractEchangeRateMasterThread
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProcessExtractEchangeRateMasterThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;
	

	public ProcessExtractEchangeRateMasterThread() {
		try {
			initialize();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error(InvoiceConstantListener.UNABLE_INIZIALIZE + e.getMessage(), e);
		}
	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
		LOGGER.info(InvoiceConstantListener.WORKING_CORRECTLY);
		executorService = new ThreadPoolExecutor(1, 2, 1, TimeUnit.MILLISECONDS,
				workingQueue);
		// Starting master thread
		state = States.STARTED;
		LOGGER.info(InvoiceConstantListener.INIZIALIZE_FINALIZED);
	}

	/**
	 * Shutdown.
	 */
	public void shutdown() {
		state = States.SHUTTINGDOWN;
		executorService.shutdownNow();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Thread#run()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void run() {
		while (state == States.STARTED) {
			InvoiceManager manager = null;
			//DWHManager managerDWH = null;
			try{
				long startTime = System.nanoTime();
				Calendar fechaActual = Calendar.getInstance();
				ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
				final HashMap<String, String> params = manager.listAllParamByProcess(5009);
				if(fechaActual.get(Calendar.HOUR_OF_DAY) == Integer.parseInt(params.get("HOUR_EXTRACT_EXCHANCE_RATE")))  {
					SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DATE_FORMAT);
					Calendar entryDate = Calendar.getInstance();
					entryDate.add(Calendar.DAY_OF_MONTH, -1);
					List<ConfigExchangeRateDTO> validateExchangeRate =manager.selectEchangeRate(df.format(entryDate.getTime()));
					if(validateExchangeRate.isEmpty()) {
						ExchangeRateServiceProvider service = new ExchangeRateServiceProvider(params.get("ENDPOINT_EXCHANGE_RATE"), params);
						ExchangeTypeG request = new ExchangeTypeG();
						request.setIDSource(2);
						request.setIDTarget(1);
						ExchangeResponseType response = service.callService(request);
						if(response!=null) {
							manager.insertExchangeRate(df.format(entryDate.getTime()), String.valueOf(response.getExchange().get(0).getSalePrice()),String.valueOf(response.getExchange().get(0).getPurchasePrice()));
						}
					}
				}
				long endTime = System.nanoTime();
				long duration = (endTime - startTime);
				NewRelicImpl.addNewRelicMetric("Custom/ProcessExtractEchangeRate",duration / 1000000);
			}catch(Exception error){
				NewRelicImpl.addNewRelicError(error);
				LOGGER.error(InvoiceConstantListener.NAME_LISTENER + this.getClass().getName() + error.getMessage(), error);
			}finally{
				if(manager != null){
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
					}
				}
				/**if(managerDWH != null){
					try {
						managerDWH.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
					}
				}*/
				this.sleepThread(20000);
			}
		}
		executorService.shutdown();
	}
	
	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
		}
	}
	
}
