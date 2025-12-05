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

import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherResponseType;

import hn.com.tigo.core.exception.CoreErrors;
import hn.com.tigo.core.exception.CoreException;
import hn.com.tigo.core.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.pdf.PdfInvoice;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.utils.States;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.invoice.service.DEIServiceProviderGetVoucher;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * ProcessInvoiceMasterCreatedThread.
 * 
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 11/02/2020 11:10:03 AM 2020
 */
public class ProcessInvoiceMasterCreatedThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessInvoiceDistMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ProcessInvoiceMasterCreatedThread.class);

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
	

	public ProcessInvoiceMasterCreatedThread(final InvoiceUtils utils, final int thread) throws CoreException {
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
				final PdfInvoice pdfInvoice = new PdfInvoice(this.utils);
				ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, InvoiceConstantListener.DATASOURCE_CPE);
				final HashMap<String, String> params = manager.listAllParamByProcess(1001);
				List<ListenerProcessFileDTO> dirProcess = manager.getListProcessFile(3);
				if (!dirProcess.isEmpty()) {
					for (ListenerProcessFileDTO pro : dirProcess) {
						Calendar dateInit = Calendar.getInstance();
						dateInit.setTime(pro.getDateInit());
						List<ListenerDistFileDTO> dirPaths = manager.getListDistFilNotNull(pro.getId(), thread);
						DEIServiceProviderGetVoucher service = new DEIServiceProviderGetVoucher(params.get("DEI_URL"), params);
						for (ListenerDistFileDTO dist : dirPaths) {
							Calendar fechaAdd = Calendar.getInstance();
							fechaAdd.setTime(dist.getDateAdd());
							fechaAdd.add(Calendar.MINUTE, Integer.valueOf(params.get("MINUTE_GET_VOUCHER")));
							if(Calendar.getInstance().after(fechaAdd)) {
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
										}else if(InvoiceConstantListener.ZERO_00.equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE())){ 
											throw new Exception(InvoiceConstantListener.EXCHANGE_RATE_NULL);
										}else if(response.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE() == null){ 
											throw new Exception(InvoiceConstantListener.EXCHANGE_RATE_NULL);
										}else if("".equalsIgnoreCase(response.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())){ 
											throw new Exception(InvoiceConstantListener.EXCHANGE_RATE_NULL);
										}else {
											VoucherResponseType responseService = service.getVoucher(Long.valueOf(dist.getIdReference()), this.utils, response);
											Calendar deadLine=responseService.getInternal().getDeadLine().toGregorianCalendar();
											SimpleDateFormat formatter = new SimpleDateFormat(InvoiceConstantListener.DATE_FORMAT_VOUCHER);
											String jsonNotify = manager.saveInvoice(responseService.getInternal().getNumberDEI(), responseService.getInternal().getCAI(), dist.getTax(), String.valueOf(responseService),pro.getCompany(),dist.getId(), pdfInvoice.pdf(dist.getId(), response, responseService.getInternal().getNumberDEI(), responseService.getInternal().getCAI(), formatter.format(deadLine.getTime()), responseService.getInternal().getRange().getDeinumberStart(), responseService.getInternal().getRange().getDeinumberStop()), response, service.getGetVoucherResponse(), dist.getSubTotal(), pro.getCycle(), formatter.format(deadLine.getTime()), responseService.getInternal().getRange().getDeinumberStart(), responseService.getInternal().getRange().getDeinumberStop(), dist.getIdReference());
											manager.updateDistDei(this.utils.contructDistDTOUpdate(dist, dateInit, Calendar.getInstance(), InvoiceConstantListener.INVOICE_SUCCESS, 1, jsonNotify, dist.getIdReference(), Calendar.getInstance().getTime()));
											Thread.sleep(Integer.valueOf(params.get("SLEEP_FACT_PROCESS")));
										}
									}catch (PersistenceException e) {
										NewRelicImpl.addNewRelicError(e);
										manager.updateDistDei(this.utils.contructDistDTOUpdate(dist, dateInit, Calendar.getInstance(), e.getMessage(), -1, null, dist.getIdReference(), Calendar.getInstance().getTime()));
										LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
									}catch (Exception e) {
										NewRelicImpl.addNewRelicError(e);
										LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
										if(InvoiceConstantListener.ERROR_NO_DEI_NULL.equalsIgnoreCase(e.getMessage())) {
											continue;											
										}else if (e.getMessage().contains("Error Get Voucher: ")) { 
											continue;
										}if(e.getMessage().contains(InvoiceConstantListener.ERROR_DOCUMENT_HAS_NO_PAGE)) {
											continue;
										}else if(e.getMessage().equalsIgnoreCase("Error al Generar Base 64: GIF image exception.")){
											continue;
										}else if(e.getMessage().equalsIgnoreCase("Error al Generar Base 64: I/O exception.")){
											continue;
										}else {
										
											manager.updateDistDei(this.utils.contructDistDTOUpdate(dist, dateInit, Calendar.getInstance(), e.getMessage(), -1, null, dist.getIdReference(), Calendar.getInstance().getTime()));
										}
										LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
									}
								}else {
									manager.updateDistDei(this.utils.contructDistDTOUpdate(dist, dateInit, Calendar.getInstance(), InvoiceConstantListener.ARCHIVO_NO_VALIDO, -1, null, dist.getIdReference(), Calendar.getInstance().getTime()));
								}
							}
						}
					}
				}
				long endTime = System.nanoTime();
				long duration = (endTime - startTime);
				NewRelicImpl.addNewRelicMetric("Custom/ProcessInvoiceMasterCreated",duration / 1000000);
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
