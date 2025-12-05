/**
 * ProcessExampleMasterThread.java
 * ProcessExampleMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.processemail.listener;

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
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.processemail.dto.ProcessEmailNotifyDTO;
import hn.com.tigo.processemail.dto.ReportCycleDetailDTO;
import hn.com.tigo.processemail.dto.ReportDtaDTO;
import hn.com.tigo.processemail.dto.ReportInvoiceDTO;
import hn.com.tigo.processemail.manager.ProcessEmailManager;
import hn.com.tigo.processemail.utils.ConstansListener;
import hn.com.tigo.processemail.utils.EmailServiceProvider;
import hn.com.tigo.processemail.utils.ExcelGenerate;
import hn.tigo.resources.emailservice.AttachmentDto;
import hn.tigo.resources.emailservice.AttachmentsDTO;
import hn.tigo.resources.emailservice.SentDTO;
import hn.tigo.resources.emailservice.ToDto;

/**
 * ProcessExampleMasterThread.
 * 
 *
 * @author Kerim Fortin
 * @version 1.0.0
 * @since 08/02/2021 11:10:03 AM 
 */
public class ProcessEmailNotifyListenerMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExampleMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ProcessEmailNotifyListenerMasterThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;
		
	private int thread;

	EmailServiceProvider serviceEmail;
	
	
	public ProcessEmailNotifyListenerMasterThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error(ConstansListener.UNABLE_INIZIALIZE + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD,e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
		LOGGER.info(ConstansListener.WORKING_CORRECTLY);
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS,
				workingQueue);
		state = States.STARTED;
		LOGGER.info(ConstansListener.INIZIALIZE_FINALIZED);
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
			ProcessEmailManager manager = null;
			try{
				long startTime = System.nanoTime();
				ServiceSessionEJBLocal<ProcessEmailManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (ProcessEmailManager) serviceSession.getSessionDataSource(ProcessEmailManager.class, "Invoice"); 
				List<ProcessEmailNotifyDTO> listNotify = manager.selectProcessEmailNotifyByStatus();
				final HashMap<String, String> params = manager.listAllParamByProcess(5002);
				serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
				String idCiclo="";
				try {
					for (ProcessEmailNotifyDTO itemNotify : listNotify) {
						System.out.println(itemNotify.getCycle());
						idCiclo=itemNotify.getUuid();
						manager.updateProcessEmailNotify(4,null,idCiclo,null);
						String[] arrayReturn=new String[2];
						
						if(itemNotify.getTypeInvoice()==2) {
							if(itemNotify.getType_()==1) {
								List<ReportCycleDetailDTO> listReportNotify = manager.selectCycleNotifyDetail(Integer.parseInt(itemNotify.getId()),false);
								arrayReturn = ExcelGenerate.generarExcelNotificaciones(listReportNotify,itemNotify.getCycle());
								
							}else if(itemNotify.getType_()==2) {
								List<ReportCycleDetailDTO> listReportNotify = manager.selectCycleNotifyDetail(Integer.parseInt(itemNotify.getId()),true);
								arrayReturn = ExcelGenerate.generarExcelNotificaciones(listReportNotify,itemNotify.getCycle());
							}
						}else if(itemNotify.getTypeInvoice()==1) {
							if(itemNotify.getType_()==1) {
								List<ReportInvoiceDTO> listReportInvoice = manager.selectCycleInvoicesDetail(itemNotify.getId(),false);
								arrayReturn = ExcelGenerate.generarExcelInvoices(listReportInvoice,itemNotify.getCycle());
								
							}else if(itemNotify.getType_()==2) {
								List<ReportInvoiceDTO> listReportInvoice = manager.selectCycleInvoicesDetail(itemNotify.getId(),true);
								arrayReturn = ExcelGenerate.generarExcelInvoices(listReportInvoice,itemNotify.getCycle());
							}
						}else if(itemNotify.getTypeInvoice()==3) {
							if(itemNotify.getType_()==1) {
								List<ReportDtaDTO> listReportInvoice = manager.selectProcessReportDTA(Long.parseLong(itemNotify.getId()),false);
								arrayReturn = ExcelGenerate.generarExcelDTA(listReportInvoice,itemNotify.getCycle());
								
							}else if(itemNotify.getType_()==2) {
								List<ReportDtaDTO> listReportInvoice = manager.selectProcessReportDTA(Long.parseLong(itemNotify.getId()),true);
								arrayReturn = ExcelGenerate.generarExcelDTA(listReportInvoice,itemNotify.getCycle());
							}
						}
						AttachmentsDTO attachments = new AttachmentsDTO();
						AttachmentDto file = new AttachmentDto();
						file.setAttachContent(arrayReturn[0]);
						file.setAttachName(arrayReturn[1]);
						file.setMimeType(ConstansListener.MIME_TYPE);
						attachments.getAttachments().add(file);
						SentDTO sendTo = new SentDTO();
						for (String mail : itemNotify.getEmail().split(";")) {
							ToDto email = new ToDto();
							email.setTo(mail);
							sendTo.getSend().add(email);
						}
						if(itemNotify.getTypeInvoice()==2) {
							serviceEmail.sendMessage("Reporte notificaciones ciclo - "+itemNotify.getCycle(),sendTo,"","Reporte notificaciones ciclo - "+itemNotify.getCycle(),"Se adjunta el reporte de notificaciones para el ciclo " + itemNotify.getCycle(),attachments);
						}else if(itemNotify.getTypeInvoice()==1) {
							serviceEmail.sendMessage("Reporte Facturas ciclo - "+itemNotify.getCycle(),sendTo,"","Reporte Facturas ciclo - "+itemNotify.getCycle(),"Se adjunta el reporte de facturas generadas para el ciclo " + itemNotify.getCycle(),attachments);
						}else if(itemNotify.getTypeInvoice()==3) {
							serviceEmail.sendMessage("Reporte de DTA - "+itemNotify.getCycle(),sendTo,"","Reporte de DTA - "+itemNotify.getCycle(),"Se adjunta el reporte de DTA generados para el ciclo " + itemNotify.getCycle(),attachments);
						}
						manager.updateProcessEmailNotify(5,arrayReturn[0],idCiclo,null);
					}
					long endTime = System.nanoTime();
					long duration = (endTime - startTime);
					NewRelicImpl.addNewRelicMetric("Custom/ProcessEmailNotifyListener",duration / 1000000);
				}catch(Exception error){
					manager.updateProcessEmailNotify(-1,null,idCiclo,error.getMessage());
					LOGGER.error(ConstansListener.NAME_THREAD + error.getMessage(), error);
					error.printStackTrace();
				}
			}catch(Exception error){
				NewRelicImpl.addNewRelicError(error);
			    error.printStackTrace();
			}finally{
				if(manager != null){
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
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
			LOGGER.error(ConstansListener.NAME_THREAD + e.getMessage(), e);
		}
	}
}

