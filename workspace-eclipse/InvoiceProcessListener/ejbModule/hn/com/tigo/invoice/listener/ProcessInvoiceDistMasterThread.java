/**
 * ProcessInvoiceDistMasterThread.java
 * ProcessInvoiceDistMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.invoice.listener;

import java.io.IOException;
import java.io.InputStream;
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
import hn.com.tigo.core.invoice.dto.ConfigFileStatusDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.utils.States;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.utils.SFtpDriver;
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
public class ProcessInvoiceDistMasterThread extends Thread {
	/**
	 * This attribute will store an instance of log4j for
	 * ProcessInvoiceProcessDistMasterThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ProcessInvoiceDistMasterThread.class);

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

	private int initDistFolders;

	private int endDistFolders;

	public ProcessInvoiceDistMasterThread(final InvoiceUtils utils, final int thread, final String distFolders)
			throws CoreException {
		try {
			initialize();
			this.utils = utils;
			this.thread = thread;
			this.initDistFolders = Integer.parseInt(distFolders.split("-")[0]);
			this.endDistFolders = Integer.parseInt(distFolders.split("-")[1]);
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize : " + e.getMessage(), e);
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}
	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(100);
		LOGGER.info("workingQueue correctly");
		executorService = new ThreadPoolExecutor(1, 2, 1, TimeUnit.MILLISECONDS, workingQueue);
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
			InputStream inputStream = null;
			String pathFinal = "";
			try {
				long startTime = System.nanoTime();
				final SFtpDriver ftpDriver = new SFtpDriver();
				ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,
						InvoiceConstantListener.DATASOURCE_CPE);
				final HashMap<String, String> params = manager.listAllParamByProcess(1001);
				final List<ListenerProcessFileDTO> dirPaths = manager.getListProcessFile(0);
				if (!dirPaths.isEmpty()) {
					try {
						for (ListenerProcessFileDTO dirPath : dirPaths) {
							Calendar startProcess = Calendar.getInstance();
							ConfigFileStatusDTO validProcess = manager.getValidThread(dirPath.getId(), 0,
									String.valueOf(thread));
							if (validProcess != null) {
								manager.updateConfigFileStatus(1, dirPath.getId(), String.valueOf(thread));
								List<ConfigFileStatusDTO> validAllProcess = manager.getValidAllThread(dirPath.getId(),
										0);
								if (validAllProcess.isEmpty()) {
									manager.updateProcess(utils.contructDTO(dirPath, startProcess, null, 1));
								}
								String[] hosts = params.get("HOST_FTP").split(";");
								for (String host : hosts) {
									ftpDriver.disconet();
									boolean connectSftp = ftpDriver.conection(host, Integer.valueOf(params.get("PORT_FTP")),
											params.get("USER_FTP"), params.get("PASS_FTP"));
									if(!connectSftp) {
										manager.updateConfigFileStatus(0, dirPath.getId(), String.valueOf(thread));
										manager.updateProcess(utils.contructDTO(dirPath, startProcess, null, 0));
										throw new CoreException(CoreErrors.CONTROL, "Connection Reset SFTP Retry");
									}
									if (!ftpDriver.exitsDirectory(
											dirPath.getPath() + dirPath.getCycle() + InvoiceConstantListener.PLECA)) {
										manager.saveLog(this.utils.constructLog(String.valueOf(dirPath.getId()), "1",
												InvoiceConstantListener.ERROR_PROCESS
														+ InvoiceConstantListener.PATH_NO_VALID,
												dirPath.getPath() + dirPath.getCycle() + InvoiceConstantListener.PLECA,
												null));
										manager.updateProcess(
												utils.contructDTO(dirPath, Calendar.getInstance(), null, -1));

									} else {
										try {
											long contador = 0;
											ftpDriver
													.changeDirectory(dirPath.getPath() + InvoiceConstantListener.PLECA);
											int count = 1;
											for (int fld = initDistFolders; fld <= endDistFolders; fld++) {
												String folder = String.valueOf(fld);
												if (folder.length() == 1) {
													folder = InvoiceConstantListener._00 + folder;
												} else if (folder.length() == 2) {
													folder = InvoiceConstantListener._0 + folder;
												}
												LOGGER.info(InvoiceConstantListener.CARPETA_VALIDA + folder);
												String[] filesSTR = ftpDriver.fileName(dirPath.getPath()
														+ dirPath.getCycle() + InvoiceConstantListener.PLECA + folder
														+ InvoiceConstantListener.PLECA);
												if (filesSTR != null) {
													for (String fl : filesSTR) {
														try {
															pathFinal = dirPath.getPath() + dirPath.getCycle()
																	+ InvoiceConstantListener.PLECA + folder
																	+ InvoiceConstantListener.PLECA + fl;
															manager.insertCyclesTemp(pathFinal, dirPath.getCycle(),
																	Long.valueOf(thread));
															inputStream = ftpDriver.readFile(dirPath.getPath()
																	+ dirPath.getCycle() + InvoiceConstantListener.PLECA
																	+ folder + InvoiceConstantListener.PLECA
																	+ fl.toString());
															final String xmlString = utils.readerXml(inputStream, true);
															BILLINFO response = utils.getResult(xmlString);
															if (fl.endsWith(InvoiceConstantListener.END_WITH)
																	|| fl.endsWith(InvoiceConstantListener.XML_MIN)) {
																contador = contador + 1;
																LOGGER.info(
																		InvoiceConstantListener.ARCHIVO_VALIDO + fl);
																try {
																	String primaryIdentityOrAccInfo3="";
																	
																	if (!response.getBILLRUN().get(0).getACCTINFO()
																			.get(0).getSUBSINFO().isEmpty()) {
																		
																		primaryIdentityOrAccInfo3=response.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER();
																		
																		if("B2B Corp SMS".equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
																			primaryIdentityOrAccInfo3=response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3();																	
																		}
																		
																		if(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5() != null) {
																			if(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().contains("Unificada")) {
																			String[] parts = response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().split("-");
																			primaryIdentityOrAccInfo3=parts[1].toString().trim();
																		 }
																		}
																		if (response.getBILLRUN().get(0).getACCTINFO()
																				.get(0).getSUBSINFO().size() > 1) {
																			manager.saveDist(utils.contructDistDTO(
																					dirPath, pathFinal, count,
																					xmlString,
																					response.getBILLRUN().get(0)
																							.getCUSTOMINFO()
																							.getCUSTCODE(),
																					response.getBILLRUN().get(0)
																							.getBILLPROP()
																							.getINVOICEID(),
																							primaryIdentityOrAccInfo3,
																					1, host,
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP().getROUTEID(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTCATEGORY(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO1()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO1():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO2()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO2():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO3()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO3():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO4()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO4():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO5()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO5():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getSUBSCOUNT()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getSUBSCOUNT():"0"));
																		} else {
																			manager.saveDist(utils.contructDistDTO(
																					dirPath, pathFinal, count,
																					xmlString,
																					response.getBILLRUN().get(0)
																							.getCUSTOMINFO()
																							.getCUSTCODE(),
																					response.getBILLRUN().get(0)
																							.getBILLPROP()
																							.getINVOICEID(),
																							primaryIdentityOrAccInfo3,
																					0, host,
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP().getROUTEID(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTCATEGORY(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO1()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO1():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO2()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO2():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO3()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO3():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO4()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO4():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO5()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO5():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getSUBSCOUNT()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getSUBSCOUNT():"0"));
																		}
																		count = count + 1;
																		if (count > 20) {
																			count = 1;
																		}
																	} else if (!response.getBILLRUN().get(0)
																			.getACCTINFO().get(0).getCROSSPAYSUBS()
																			.isEmpty()) {
																		
																		primaryIdentityOrAccInfo3=response.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER();
																		
																		if("B2B Corp SMS".equalsIgnoreCase(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
																			primaryIdentityOrAccInfo3=response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3();																	
																		}
																		
																		if(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5() != null) {
																			if(response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().contains("Unificada")) {
																			String[] parts = response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().split("-");
																			primaryIdentityOrAccInfo3=parts[1].toString().trim();
																		  }
																		}
																		
																		if (response.getBILLRUN().get(0).getACCTINFO()
																				.get(0).getCROSSPAYSUBS().size() > 1) {
																			manager.saveDist(utils.contructDistDTO(
																					dirPath, pathFinal, count,
																					xmlString,
																					response.getBILLRUN().get(0)
																							.getCUSTOMINFO()
																							.getCUSTCODE(),
																					response.getBILLRUN().get(0)
																							.getBILLPROP()
																							.getINVOICEID(),
																					primaryIdentityOrAccInfo3,
																					1, host,
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP().getROUTEID(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTCATEGORY(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO1()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO1():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO2()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO2():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO3()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO3():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO4()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO4():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO5()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO5():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getSUBSCOUNT()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getSUBSCOUNT():"0"));
																		} else {
																			manager.saveDist(utils.contructDistDTO(
																					dirPath, pathFinal, count,
																					xmlString,
																					response.getBILLRUN().get(0)
																							.getCUSTOMINFO()
																							.getCUSTCODE(),
																					response.getBILLRUN().get(0)
																							.getBILLPROP()
																							.getINVOICEID(),
																					primaryIdentityOrAccInfo3,
																					0, host,
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP().getROUTEID(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTCATEGORY(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO1()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO1():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO2()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO2():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO3()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO3():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO4()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO4():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO5()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO5():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getSUBSCOUNT()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getSUBSCOUNT():"0"));
																		}
																		count = count + 1;
																		if (count > 20) {
																			count = 1;
																		}
																	} else if (response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5() != null && 
																			   response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().contains("Unificada")) {
																																																			
																	   String[] parts = response.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().split("-");
																	   primaryIdentityOrAccInfo3=parts[1].toString().trim();
																	   																	   
																	   manager.saveDist(utils.contructDistDTO(
																				dirPath, pathFinal, count,
																				xmlString,
																				response.getBILLRUN().get(0)
																						.getCUSTOMINFO()
																						.getCUSTCODE(),
																				response.getBILLRUN().get(0)
																						.getBILLPROP()
																						.getINVOICEID(),
																				primaryIdentityOrAccInfo3,
																				1, host,
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP().getROUTEID(),
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTCATEGORY(),
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO1()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO1():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO2()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO2():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO3()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO3():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO4()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO4():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO5()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO5():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getSUBSCOUNT()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getSUBSCOUNT():"0"));
																		
																		
																	} else if (!"".equalsIgnoreCase(response
																			.getBILLRUN().get(0).getACCTINFO().get(0)
																			.getACCTPROP().getACCOUNTINFO3())) {
																		manager.saveDist(utils.contructDistDTO(dirPath,
																				pathFinal, count, xmlString,
																				response.getBILLRUN().get(0)
																						.getCUSTOMINFO().getCUSTCODE(),
																				response.getBILLRUN().get(0)
																						.getBILLPROP().getINVOICEID(),
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO3(),
																				0, host,
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP().getROUTEID(),
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTCATEGORY(),
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO1()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO1():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO2()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO2():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO3()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO3():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO4()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO4():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getACCOUNTINFO5()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getACCOUNTINFO5():"",
																				response.getBILLRUN().get(0)
																						.getACCTINFO().get(0)
																						.getACCTPROP()
																						.getSUBSCOUNT()!=null?response.getBILLRUN().get(0)
																								.getACCTINFO().get(0)
																								.getACCTPROP()
																								.getSUBSCOUNT():"0"));
																		count = count + 1;
																		if (count > 20) {
																			count = 1;
																		}
																	} else {
																		if (!response.getBILLRUN().get(0).getACCTINFO()
																				.get(0).getBILLEDCHARGESUMM()
																				.getDISPFEECATEGORY().isEmpty()) {
																			manager.saveDist(utils.contructDistDTO(
																					dirPath, pathFinal, count,
																					xmlString,
																					response.getBILLRUN().get(0)
																							.getCUSTOMINFO()
																							.getCUSTCODE(),
																					response.getBILLRUN().get(0)
																							.getBILLPROP()
																							.getINVOICEID(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCTCODE(),
																					0, host,
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP().getROUTEID(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTCATEGORY(),
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO1()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO1():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO2()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO2():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO3()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO3():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO4()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO4():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getACCOUNTINFO5()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getACCOUNTINFO5():"",
																					response.getBILLRUN().get(0)
																							.getACCTINFO().get(0)
																							.getACCTPROP()
																							.getSUBSCOUNT()!=null?response.getBILLRUN().get(0)
																									.getACCTINFO().get(0)
																									.getACCTPROP()
																									.getSUBSCOUNT():"0"));
																			count = count + 1;
																			if (count > 20) {
																				count = 1;
																			}
																		} else {
																			manager.saveLog(this.utils.constructLog(
																					String.valueOf(dirPath.getId()),
																					InvoiceConstantListener._0,
																					InvoiceConstantListener.FTP_INVALIDO,
																					pathFinal, xmlString));
																			continue;
																		}
																	}

																} catch (Exception e) {
																	NewRelicImpl.addNewRelicError(e);
																	LOGGER.error(
																			InvoiceConstantListener.FTP_INVALIDO + fl);
																	manager.saveLog(this.utils.constructLog(
																			String.valueOf(dirPath.getId()),
																			InvoiceConstantListener._0,
																			InvoiceConstantListener.FTP_INVALIDO,
																			pathFinal, xmlString));
																	continue;
																}
															} else {
																manager.saveLog(this.utils.constructLog(
																		String.valueOf(dirPath.getId()),
																		InvoiceConstantListener._0,
																		InvoiceConstantListener.ARCHIVO_INVALIDO,
																		pathFinal, null));
																LOGGER.info(
																		InvoiceConstantListener.ARCHIVO_INVALIDO + fl);
															}
														} catch (Exception e) {
															NewRelicImpl.addNewRelicError(e);
															manager.saveLog(this.utils.constructLog(
																	String.valueOf(dirPath.getId()),
																	InvoiceConstantListener._0,
																	InvoiceConstantListener.ERROR_PROCESS
																			+ e.getMessage(),
																	pathFinal, null));
															LOGGER.info(InvoiceConstantListener.ERROR_PROCESS
																	+ e.getMessage());
														}
													}
												}
											}

										} catch (Exception e) {
											manager.saveLog(this.utils.constructLog(String.valueOf(dirPath.getId()),
													InvoiceConstantListener._0,
													InvoiceConstantListener.ERROR_PROCESS + e.getMessage(), pathFinal,
													null));
											LOGGER.info(InvoiceConstantListener.ERROR_PROCESS + e.getMessage());
										}

									}
								}
							}
							validProcess = manager.getValidThread(dirPath.getId(), 1, String.valueOf(thread));
							if (validProcess != null) {
								manager.updateConfigFileStatus(2, dirPath.getId(), String.valueOf(thread));
							}
						}
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
						throw new CoreException(CoreErrors.SQL, e);
					} catch (IOException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
						throw new CoreException(CoreErrors.IO, e);
					} catch (Exception e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
						throw new CoreException(CoreErrors.CONTROL, e);
					} finally {
						ftpDriver.disconet();
					}
				}
				long endTime = System.nanoTime();
				long duration = (endTime - startTime);
				NewRelicImpl.addNewRelicMetric("Custom/ProcessInvoiceDist",duration / 1000000);
			} catch (IOException | CoreException | PersistenceException error) {
				NewRelicImpl.addNewRelicError(error);
				LOGGER.error(InvoiceConstantListener.NAME_LISTENER + this.getClass().getName()
						+ InvoiceConstantListener.MESSAGE_ERROR_PROCESS, error);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
					}
				}
				if (inputStream != null) {
					try {
						inputStream.close();
					} catch (IOException e) {
						NewRelicImpl.addNewRelicError(e);
						LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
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
			LOGGER.error(InvoiceConstantListener.NAME_LISTENER + e.getMessage(), e);
		}
	}
}
