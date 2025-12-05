/**
 * ProcessExtractFeeDeductionMasterThread.java
 * ProcessExtractFeeDeductionMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.ac.listener;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import com.google.gson.Gson;

import hn.com.tigo.ac.listener.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.dto.AutoConsumoTempDTO;
import hn.com.tigo.core.invoice.dto.ChargeCodeAutoConsumoDTO;
import hn.com.tigo.core.invoice.dto.LogProcessAutoconsumoDTO;
import hn.com.tigo.core.invoice.dto.ToCbsFeeDetailsdDTO;
import hn.com.tigo.core.invoice.manager.DWHManager;
import hn.com.tigo.core.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.utils.States;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * ProcessExtractFeeDeductionMasterThread.
 * 
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 11/02/2020 11:10:03 AM 2020
 */
public class ProcessExtractFeeDeductionMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExtractFeeDeductionMasterThread
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProcessExtractFeeDeductionMasterThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;
	

	public ProcessExtractFeeDeductionMasterThread() {
		try {
			initialize();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error(InvoiceConstantListener.UNABLE_INIZIALIZE + e.getMessage(), e);
		}
	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(100);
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
			DWHManager managerDWH = null;
			try{
				long startTime = System.nanoTime();
				ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
				ServiceSessionEJBLocal<DWHManager> serviceSessionDWH = ServiceSessionEJB.getInstance();
				managerDWH = (DWHManager) serviceSessionDWH.getSessionDataSource(DWHManager.class, InvoiceConstantListener.DATASOURCE_DWH);
				SimpleDateFormat df = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DATE_FORMAT);
				Calendar entryDate = Calendar.getInstance();
				entryDate.add(Calendar.DATE, -1);
				List<LogProcessAutoconsumoDTO> dtoProcLog = manager.filesInLog(df.format(entryDate.getTime()));
				List<AutoConsumoTempDTO> validateData = manager.selectAutoConsumoTempByDate(df.format(entryDate.getTime()));
					if(validateData.isEmpty()) {
						List<ToCbsFeeDetailsdDTO> dto = managerDWH.selectToCbsFeeDetails(df.format(entryDate.getTime()));
						if(!dto.isEmpty()) {
							int cont=0;
							for (ToCbsFeeDetailsdDTO detail : dto) {
								AutoConsumoTempDTO dtoAC = new AutoConsumoTempDTO();
								dtoAC.setId(UUID.randomUUID().toString());
								dtoAC.setStatus(0);
								dtoAC.setCycle(detail.getBillCycleId());
								dtoAC.setFreeItemAmount(detail.getFeeItemAmount());
								dtoAC.setDiscountedAmount(detail.getDiscountedAmount());
								dtoAC.setExtAttribute(detail.getExtAttribute());
								dtoAC.setProductId(detail.getProductId());
								ExtAttributeModel model = new Gson().fromJson(detail.getExtAttribute(), ExtAttributeModel.class);
								String[] modelSplit = model.getC_L3_SN().split(",");
								ChargeCodeAutoConsumoDTO dtoCC = manager.selectByItemName(modelSplit[4]);
								if(dtoCC== null) {
									dtoAC.setChargeCodeType(InvoiceConstantListener.NO_CHARGE_CODE);
								}else {
									dtoAC.setChargeCodeType(dtoCC.getChargeCode());
								}
								dtoAC.setPrimaryIdentity(detail.getPriIdentOfSubsc());
								dtoAC.setDataDate(detail.getDataDate());
								manager.insertAutoConsumoTemp(dtoAC);
								cont++;
							}
						if(dtoProcLog.isEmpty()) {
							manager.insertLogProcessAutoConsumo(df.format(entryDate.getTime()), cont);
						}else {
							manager.updateLogProcessAutoConsumo(df.format(entryDate.getTime()), cont);
						}
						
					}else {
						// REGISTRAR QUE NO HAY REGISTROS
						// SI YA ESTABA REGISTRADA ESA FECHA
						if(dtoProcLog.isEmpty()) {
							manager.insertLogProcessAutoConsumo(df.format(entryDate.getTime()), 0);
						}
						
					}
				}
				long endTime = System.nanoTime();
				long duration = (endTime - startTime);
				NewRelicImpl.addNewRelicMetric("Custom/ProcessExtractFeeDeduction",duration / 1000000);
			}catch(Exception error){
				NewRelicImpl.addNewRelicError(error);
				try {
					manager.insertLogAutoConsumoTemp(error.getMessage(),InvoiceConstantListener.NAME_LISTENER_FEE_DEDUCTION);
				} catch (PersistenceException e) {
					NewRelicImpl.addNewRelicError(e);
					e.printStackTrace();
				}
				LOGGER.error(InvoiceConstantListener.NAME_LISTENER_FEE_DEDUCTION + this.getClass().getName() + error.getMessage(), error);
			}finally{
				if(manager != null){
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						try {
							manager.insertLogAutoConsumoTemp(e.getMessage(),InvoiceConstantListener.NAME_LISTENER_FEE_DEDUCTION);
						} catch (PersistenceException e1) {
							NewRelicImpl.addNewRelicError(e1);
							e1.printStackTrace();
						}
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER_FEE_DEDUCTION + e.getMessage(), e);
					}
				}
				if(managerDWH != null){
					try {
						managerDWH.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						try {
							manager.insertLogAutoConsumoTemp(e.getMessage(),InvoiceConstantListener.NAME_LISTENER_FEE_DEDUCTION);
						} catch (PersistenceException e1) {
							NewRelicImpl.addNewRelicError(e1);
							e1.printStackTrace();
						}
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER_FEE_DEDUCTION + e.getMessage(), e);
					}
				}
				this.sleepThread(20000);
			}
		}
		executorService.shutdown();
	}
	
	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error(InvoiceConstantListener.NAME_LISTENER_FEE_DEDUCTION + e.getMessage(), e);
		}
	}
	
}
