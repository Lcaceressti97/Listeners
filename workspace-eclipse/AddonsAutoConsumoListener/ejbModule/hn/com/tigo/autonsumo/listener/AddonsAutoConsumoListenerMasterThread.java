/**
 * ProcessExampleMasterThread.java
 * ProcessExampleMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.autonsumo.listener;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import hn.com.tigo.autoconsumo.dto.AutoConsumoTempDTO;
import hn.com.tigo.autoconsumo.dto.AutoConsumoTempSendEmailsDTO;
import hn.com.tigo.autoconsumo.dto.ParametersDTO;
import hn.com.tigo.autoconsumo.manager.AutoConsumoManager;
import hn.com.tigo.autoconsumo.utils.AddonsUtils;
import hn.com.tigo.autoconsumo.utils.ConstansListener;
import hn.com.tigo.autoconsumo.utils.EmailServiceProvider;
import hn.com.tigo.autoconsumo.utils.ExcelGenerate;
import hn.com.tigo.core.exception.CoreErrors;
import hn.com.tigo.core.exception.CoreException;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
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
 * @since 08/02/2021 11:10:03 AM 2020
 */
public class AddonsAutoConsumoListenerMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExampleMasterThread
	 * class.
	 */
	final static Logger LOGGER = LoggerFactory.getLogger(AddonsAutoConsumoListenerMasterThread.class);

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
	
	private AddonsUtils utils = null;
	
	public AddonsAutoConsumoListenerMasterThread(final int thread) throws CoreException {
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
		workingQueue = new ArrayBlockingQueue<Runnable>(100);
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
			AutoConsumoManager manager = null;
			utils=new AddonsUtils();
			try{
				long startTime = System.nanoTime();
				ServiceSessionEJBLocal<AutoConsumoManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (AutoConsumoManager) serviceSession.getSessionDataSource(AutoConsumoManager.class, ConstansListener.DATASOURCE_CPE); 
				final HashMap<String, String> params = manager.listAllParamByProcess(5002);
				serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
				Calendar calendar = Calendar.getInstance(); 
				int mesReport=Integer.valueOf(params.get("MONTH_REPORT_ADDONS"));
				calendar.set(Calendar.MONTH, calendar.get(Calendar.MONTH)+mesReport);
				int ultimoDiaMes=calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
				int paramDay= Integer.valueOf(params.get("GENERATION_DAY_REPORT_EMAIL_ADDONS"));
				int mesAnterior = calendar.get(Calendar.MONTH);
				int year = calendar.get(Calendar.YEAR);
				Date fechaActual=calendar.getTime();
				List<AutoConsumoTempSendEmailsDTO> listEmailSend=null;
				if(paramDay>0 && paramDay<=31) {
					listEmailSend = manager.getAutoConsumoTempSendEmails(mesAnterior+1,year);
					if(paramDay>ultimoDiaMes) {
						calendar.set(Calendar.DAY_OF_MONTH,ultimoDiaMes);
					}else {
						calendar.set(Calendar.DAY_OF_MONTH,paramDay);
					}
				}else {
					LOGGER.info(ConstansListener.DAY_0_OR_31);
					break;
				}
				Date dayRunReport=calendar.getTime();
				if((fechaActual.getTime()>=dayRunReport.getTime() && listEmailSend.isEmpty())) {
					
					List<AutoConsumoTempDTO> listAutoConsumo = manager.getAutoCosumoTempAddons(String.valueOf(mesReport));
					if (!listAutoConsumo.isEmpty()) {
						String[] arrayReturn=ExcelGenerate.generarExcel(listAutoConsumo,mesAnterior);
						if(!"ERROR".equalsIgnoreCase(arrayReturn[0])) {
							String[] correos = params.get("EMAILS_GENERACION_EXCEL_ADDONS").split(";");
							SentDTO sendTo = new SentDTO();
							for (String mail : correos) {
								ToDto email = new ToDto();
								email.setTo(mail);
								sendTo.getSend().add(email);
							}
							AttachmentsDTO attachments = new AttachmentsDTO();
							AttachmentDto file = new AttachmentDto();
							file.setAttachContent(arrayReturn[0]);
							file.setAttachName(arrayReturn[3]);
							file.setMimeType(ConstansListener.MIME_TYPE);
							attachments.getAttachments().add(file);
							serviceEmail.sendMessage(ConstansListener.TITLE_REPORT + arrayReturn[1]+ConstansListener.CONTENT_REPORT2+arrayReturn[2], sendTo, "",
									ConstansListener.TITLE_REPORT, ConstansListener.CONTENT_REPORT1 + arrayReturn[1]+ConstansListener.CONTENT_REPORT2+arrayReturn[2], attachments);
							manager.insertSendEmails( utils.constructAutoConsumoTempSendEmails(params.get("EMAILS_GENERACION_EXCEL_ADDONS"),arrayReturn[0],ConstansListener.EXTENSION_REPORT,arrayReturn[1], arrayReturn[2],mesAnterior+1,year,ConstansListener.CODE_SUCESS,ConstansListener.MESSAGE_SUCESS) );
							long endTime = System.nanoTime();
							long duration = (endTime - startTime);
							NewRelicImpl.addNewRelicMetric("Custom/AddonsAutoConsumoListener",duration / 1000000);
						}else {
							manager.insertSendEmails( utils.constructAutoConsumoTempSendEmails("","","","","",0,0,"-1",arrayReturn[1]) );
							NewRelicImpl.addNewRelicErrorMessage(arrayReturn[1]);
						}
						
					}
				}
			}catch(Exception error){
				NewRelicImpl.addNewRelicError(error);
				LOGGER.error(ConstansListener.NAME_THREAD + error.getMessage(), error);
			}finally{
				if(manager != null){
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(ConstansListener.NAME_THREAD + e.getMessage(), e);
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

