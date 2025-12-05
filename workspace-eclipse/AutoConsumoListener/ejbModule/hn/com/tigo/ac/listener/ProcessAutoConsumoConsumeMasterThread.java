/**
 * ProcessAutoConsumoConsumeMasterThread.java
 * ProcessAutoConsumoConsumeMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.ac.listener;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;

import hn.com.tigo.ac.listener.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.dto.AutoConsumoTempDTO;
import hn.com.tigo.core.invoice.utils.States;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.como.tigo.ac.manager.InvoiceManager;

/**
 * ProcessAutoConsumoConsumeMasterThread.
 * 
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 11/02/2020 11:10:03 AM 2020
 */
public class ProcessAutoConsumoConsumeMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessAutoConsumoConsumeMasterThread
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProcessAutoConsumoConsumeMasterThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;
	

	public ProcessAutoConsumoConsumeMasterThread() {
		try {
			initialize();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize : " + e.getMessage(), e);
		}
	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(100);
		LOGGER.info("workingQueue correctly");
		executorService = new ThreadPoolExecutor(1, 2, 1, TimeUnit.MILLISECONDS,
				workingQueue);
		// Starting master thread
		state = States.STARTED;
		LOGGER.info("Iinitialize Finalized.");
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
			FeeDeductionServiceProvider service;
			try{
				long startTime = System.nanoTime();
				Calendar fechaActual = Calendar.getInstance();
				Calendar dateEnd = Calendar.getInstance();
				dateEnd.set(Calendar.DAY_OF_MONTH, 28);
				if(fechaActual.get(Calendar.DAY_OF_MONTH) == dateEnd.get(Calendar.DAY_OF_MONTH)) {
					ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
					manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
					final HashMap<String, String> params = manager.listAllParamByProcess(5008);
					final List<AutoConsumoTempDTO> dirPaths = manager.selectAutoConsumoTemp();
					if (!dirPaths.isEmpty()) {
						service = new FeeDeductionServiceProvider(params.get("FEE_DEDUCTION_PROVIDER"));
						for (AutoConsumoTempDTO dto : dirPaths) {
							try {
								if(dto.getFreeItemAmount().equalsIgnoreCase(dto.getDiscountedAmount())) {
									TaskResponseType response = service.excuteSimpleOrder(constructRequestConsult(dto.getPrimaryIdentity(), InvoiceConstantListener.REMARKS, dto.getFreeItemAmount(), dto.getChargeCodeType()));
									manager.updateAutoConsumoTemp(1, response.getResponseDescription(), dto.getId());
								}else {
									manager.updateAutoConsumoTemp(2, InvoiceConstantListener.NO_EQUALS_AMMOUNT, dto.getId());
								}
							}catch(Exception e) {
								NewRelicImpl.addNewRelicError(e);
								manager.updateAutoConsumoTemp(-1, e.getMessage(), dto.getId());
							}
						}
					}
				}
				long endTime = System.nanoTime();
				long duration = (endTime - startTime);
				NewRelicImpl.addNewRelicMetric("Custom/ProcessAutoConsumoConsume",duration / 1000000);
			}catch(Exception error){
				NewRelicImpl.addNewRelicError(error);
				try {
					manager.insertLogAutoConsumoTemp(error.getMessage(),InvoiceConstantListener.NAME_LISTENER_AUTOCONSUMO);
				} catch (PersistenceException e) {
					e.printStackTrace();
				}
				LOGGER.error(InvoiceConstantListener.NAME_LISTENER_AUTOCONSUMO + this.getClass().getName() + error.getMessage(), error);
			}finally{
				if(manager != null){
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						try {
							manager.insertLogAutoConsumoTemp(e.getMessage(),InvoiceConstantListener.NAME_LISTENER_AUTOCONSUMO);
						} catch (PersistenceException e1) {
							NewRelicImpl.addNewRelicError(e1);
							e1.printStackTrace();
						}
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER_AUTOCONSUMO + e.getMessage(), e);
					}
				}
				this.sleepThread(20000);
			}
		}
		executorService.shutdown();
	}

	private TaskRequestType constructRequestConsult(final String msisdn, final String remarks, final String amount, final String chargeCode) {
		SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.DATE_FORMAT);
		TaskRequestType request = new TaskRequestType();
		request.setTransactionId(UUID.randomUUID().toString());
		ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("SUBPRIMARY_IDENTITY");
		param.setValue("99999999");
		params.getParameter().add(param);
		param = new ParameterType();
		param.setName("DEDUCT_SERIAL_NO");
		param.setValue(df.format(Calendar.getInstance().getTime()));
		params.getParameter().add(param);
		param = new ParameterType();
		param.setName("CHARGE_AMT");
		param.setValue(formatAmount(Double.valueOf(amount) / 1000000));
		params.getParameter().add(param);
		param = new ParameterType();
		param.setName("C_REMARKS");
		param.setValue(remarks);
		params.getParameter().add(param);
		param = new ParameterType();
		param.setName("CHARGE_CODE");
		param.setValue(chargeCode);
		params.getParameter().add(param);
		param = new ParameterType();
		param.setName("CURRENCY_ID");
		param.setValue("1153");
		params.getParameter().add(param);
		request.setParameters(params );
		return request;
	}
	
	public String formatAmount(Double monto) {
        return String.format("%.2f", monto);
    }
	
	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(InvoiceConstantListener.NAME_LISTENER_AUTOCONSUMO + e.getMessage(), e);
		}
	}
	
}
