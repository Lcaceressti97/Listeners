/**
 * ProcessInvoiceDistMasterThread.java
 * ProcessInvoiceDistMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.invoice.listener;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.core.exception.CoreErrors;
import hn.com.tigo.core.exception.CoreException;
import hn.com.tigo.core.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.utils.States;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.invoice.service.DEIServiceProviderAddVoucher;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * ProcessInvoiceDistMasterThread.
 * 
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 11/02/2020 11:10:03 AM 2020
 */
public class ProcessInvoiceMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessInvoiceDistMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ProcessInvoiceMasterThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;
	
	private InvoiceUtils utils = null;
	
	private int thread;
	

	public ProcessInvoiceMasterThread(final InvoiceUtils utils, final int thread) throws CoreException {
		try {
			initialize();
			this.utils = utils;
			this.thread = thread;
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize : " + e.getMessage(), e);
			throw new CoreException(CoreErrors.CREATETHREAD,e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(100);
		LOGGER.info("workingQueue correctly");
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS,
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
			try{
				long startTime = System.nanoTime();
				ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
				final HashMap<String, String> params = manager.listAllParamByProcess(1001);
				List<ListenerProcessFileDTO> dirProcess = manager.getListProcessFile(3);
				if (!dirProcess.isEmpty()) {
					for (ListenerProcessFileDTO pro : dirProcess) {
						Calendar dateInit = Calendar.getInstance();
						dateInit.setTime(pro.getDateInit());
						List<ListenerDistFileDTO> dirPaths = manager.getListDistFile(pro.getId(), thread);
						DEIServiceProviderAddVoucher service = new DEIServiceProviderAddVoucher(params.get("DEI_URL"), params);
						for (ListenerDistFileDTO dist : dirPaths) {
							if (dist.getFileName().endsWith(InvoiceConstantListener.END_WITH) || dist.getFileName().endsWith(InvoiceConstantListener.XML_MIN)) {
								try {
									BILLINFO response = this.utils.getResult(dist.getXml());
									String sumSpecialRental="";
									for (DISPFEECATEGORY objDif : response.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
										for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
							            	if ("C_SPEC_RENTAL".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
							            		sumSpecialRental=objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL();
							            	}
							            }
							        }
									if(response.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE().equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getSPECIALCHARGES()) && response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTSUMFEE().get(0).getCHGFEE().equalsIgnoreCase(sumSpecialRental)) {
										throw new Exception(InvoiceConstantListener.NEW_CHARGE_AND_ACCOUNT_TOTAL_EQUALS_SPECIAL_CHARGES);
									}else if(InvoiceConstantListener.ZERO_00.equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE())) {
										throw new Exception(InvoiceConstantListener.VALUE_CERO);
									}else if(response.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE() == null){ 
										throw new Exception(InvoiceConstantListener.EXCHANGE_RATE_NULL);
									}else if("".equalsIgnoreCase(response.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())){ 
										throw new Exception(InvoiceConstantListener.EXCHANGE_RATE_NULL);
									}else {
										service.addVoucher(response, thread, this.utils);
										SimpleDateFormat dfVoucherDate = new SimpleDateFormat(params.get("DEI_DT_FORMAT_VOUCHER_DATE"));
										Calendar voucherDate = Calendar.getInstance();
										voucherDate.setTime(dfVoucherDate.parse(response.getBILLRUN().get(0).getBILLPROP().getTODATE()));
										voucherDate.add(Calendar.DAY_OF_YEAR, -1);
										manager.updateDist(this.utils.contructDistDTOUpdate(dist, dateInit, Calendar.getInstance(), InvoiceConstantListener.INVOICE_SUCCESS, 0, null, service.getIdRef(), Calendar.getInstance().getTime()), service.getSbTotal(), service.getTt(), service.getTax(), voucherDate.getTime());
										service.setIdRef(null);
									}
								}catch (PersistenceException e) {
									NewRelicImpl.addNewRelicError(e);
									manager.updateDist(this.utils.contructDistDTOUpdate(dist, dateInit, Calendar.getInstance(), e.getMessage(), -1, null, service.getIdRef(), Calendar.getInstance().getTime()), service.getSbTotal(), service.getTt(), service.getTax(), null);
									LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
								}catch (Exception e) {
									NewRelicImpl.addNewRelicError(e);
									if(!InvoiceConstantListener.ERROR_NO_DEI_NULL.equalsIgnoreCase(e.getMessage())) {
										manager.updateDist(this.utils.contructDistDTOUpdate(dist, dateInit, Calendar.getInstance(), e.getMessage(), -1, null, service.getIdRef(), Calendar.getInstance().getTime()), service.getSbTotal(), service.getTt(), service.getTax(), null);
									}
									LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
								}
							}else {
								manager.updateDist(this.utils.contructDistDTOUpdate(dist, dateInit, Calendar.getInstance(), InvoiceConstantListener.ARCHIVO_NO_VALIDO, -1, null, service.getIdRef(), Calendar.getInstance().getTime()), service.getSbTotal(), service.getTt(), service.getTax(), null);
							}
						}
					}
				}
				long endTime = System.nanoTime();
				long duration = (endTime - startTime);
				NewRelicImpl.addNewRelicMetric("Custom/ProcessInvoice",duration / 1000000);
			}catch(Exception error){
				NewRelicImpl.addNewRelicError(error);
				LOGGER.error(InvoiceConstantListener.NAME_LISTENER + this.getClass().getName() + InvoiceConstantListener.MESSAGE_ERROR_PROCESS, error);
			}finally{
				if(manager != null){
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
					}
				}
				this.sleepThread(10000);
				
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
