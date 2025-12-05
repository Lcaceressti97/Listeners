/**
 * PrintInvoiceListenerResumenThread.java
 * PrintInvoiceListenerResumenThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.printInvoice.listener;

import java.io.FileInputStream;
import java.io.IOException;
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
import hn.com.tigo.core.invoice.dto.AccountBillDTO;
import hn.com.tigo.core.invoice.dto.ListenerDistFileResumeParamDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.resume3.BILLLIST;
import hn.com.tigo.core.utils.SFtpDriverPrint;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.create.CreateNormalSp;
import hn.com.tigo.printInvoice.create.CreateResumeSp;
import hn.com.tigo.printInvoice.dto.InvoiceList;
import hn.com.tigo.printInvoice.dto.InvoiceListResumeDTO;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.manager.PrintInvoiceManager;
import hn.com.tigo.printInvoice.utils.InvoiceConstantListener;
import hn.com.tigo.printInvoice.utils.PrintInvoiceUtils;

/**
 * PrintInvoiceListenerResumenThread.
 * 
 *
 * @author Kerim Fortin
 * @version 1.0.0
 * @since 08/02/2021 11:10:03 AM 2020
 */
public class PrintInvoiceListenerResumenGrupoThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for
	 * PrintInvoiceListenerMasterThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(PrintInvoiceListenerResumenGrupoThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	private PrintInvoiceUtils utils = null;

	private InvoiceUtils utilsInvoice = null;

	public PrintInvoiceListenerResumenGrupoThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
			this.utilsInvoice = new InvoiceUtils();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize PrintInvoiceListenerResumenGrupoThread: " + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
		LOGGER.info("workingQueue PrintInvoiceListenerResumenGrupoThread correctly");
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
		state = States.STARTED;
		LOGGER.info("Iinitialize Queue PrintInvoiceListenerResumenGrupoThread Finalized.");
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
			utils = new PrintInvoiceUtils();
			FileInputStream template = null;
			PrintInvoiceManager manager = null;
			String nDocument = null;
			try {
				final SFtpDriverPrint ftpDriver = new SFtpDriverPrint();
				boolean errorNormal = false;
				ServiceSessionEJBLocal<PrintInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (PrintInvoiceManager) serviceSession.getSessionDataSource(PrintInvoiceManager.class, "Invoice");
				final HashMap<String, String> params = manager.listAllParamByProcess(5005);
				InvoiceProcessPrintListDTO dtoPrint = manager.selectInvoiceProcessPrintByGroup(0);
				if (dtoPrint != null) {
					boolean connectSftp = false;
					try {
						ftpDriver.disconet();
						connectSftp = ftpDriver.conection(params.get("FTP_IP_PRINT"),Integer.valueOf(params.get("FTP_PORT_PRINT")),params.get("FTP_USER_PRINT"), params.get("FTP_PASS_PRINT"));
						if(!connectSftp) {
							throw new CoreException(CoreErrors.CONTROL, "Connection Reset SFTP Retry");
						}
						ListenerProcessFileResumeDTO pro = manager.getListProcessFileResumeById(dtoPrint.getIdProcess());
						if (pro != null) {
							List<ListenerDistFileResumeParamDTO> dirPaths =null;
							if(dtoPrint.getType_() == 7) {
								dirPaths = manager.getDistFileResumePrintByAcct(pro.getId(),
										this.thread, dtoPrint.getClient(),dtoPrint.getRouteId());
							}else {
								dirPaths = manager.getDistFileResumePrintByAcctAndGrupo(pro.getId(),
										this.thread, dtoPrint.getClient(), dtoPrint.getGroupName(),dtoPrint.getRouteId());
							}
							for (ListenerDistFileResumeParamDTO dist : dirPaths) {
								InvoiceListResumeDTO invoiceList = manager.getInvoiceListResume(dist.getId());
								if (invoiceList != null) {
										if (invoiceList.getAddress() == null || !InvoiceConstantListener.NA.equalsIgnoreCase(invoiceList.getAddress())) {
											// COMPROBAR SI DEBE MANDARSE A IMPRIMIR
											AccountBillDTO responseAccountBill = manager
													.selectByIdIntegration(dist.getAcctCode());
											String fileName = "";
											if (responseAccountBill != null) {
												ListenerDistFileResumeParamDTO dtoResume = null;
												try {
													if (InvoiceConstantListener.FISICA.equalsIgnoreCase(responseAccountBill.getBillmedium())
															|| InvoiceConstantListener.ECOFACTURA_FISICA.equalsIgnoreCase(
																	responseAccountBill.getBillmedium())) {
														dtoResume = manager.getDistFileResumeXml(dist.getUuid());
														BILLLIST.BILLINFO responseResume = this.utilsInvoice
																.getResultResume(dtoResume.getXml());
														template = new FileInputStream(
																params.get("DIR_TEMPLATE_RESUME_GROUP"));
														CreateResumeSp createSP = new CreateResumeSp();
														boolean isExo=(pro.getCycle().endsWith("94"))?true:false;
														nDocument = createSP
																.createSp(utils.returnText(template, true), responseResume,params,isExo)
																.replace("REPLACE", "%");
														template.close();
														fileName = params.get("PREFIX_FILENAME_PRINT") + dist.getId() + params.get("EXTENSION_FILE_PRINT");
														//manager.insertFile(this.utils.contructPrintInvoice(String.valueOf(dtoPrint.getTypeProcess()),pro.getCycle(), String.valueOf(dtoPrint.getIdProcess()), "", "", "1","Invoice Success", "", ""));
														ftpDriver.saveFile(nDocument.getBytes(), fileName, false,
																pro.getCycle(), dist.getRouteId(), dtoPrint.getReprocess(), dtoPrint.getAccountCategory());
														manager.insertFileGroup(dtoPrint.getId(), fileName,1,null);
														manager.updateDistResume(this.utils
																.contructDistResumeDTOUpdate(dist, InvoiceConstantListener.PRINT_SUCCESS, 1), dtoPrint.getReprocess(), fileName);
														
														//TODO ############################################
														try {
															String fileNameIndi = "";
															String nDocumentNormal = null;
															if (!"GLOBAL".equalsIgnoreCase(dist.getAccountInfo1())) {
																nDocumentNormal=InvoiceConstantListener.INIT_DOC_DTA;
																String[] accounts = invoiceList.getAccounts().split(",");
																ListenerDistFileDTO distIndi = null;
																int countAcct = 1;
																int totalAcct = accounts.length;
																for (String acct : accounts) {
																	errorNormal = true;
																	distIndi = manager.getDistFileNormalByAcctCode("0", acct,
																			invoiceList.getBillingcycleid(), dtoPrint.getReprocess(), this.thread);
																	if (distIndi != null) {
																		InvoiceList invoiceListIndi = manager
																				.getInvoiceListNormal(distIndi.getId());
																		if (invoiceListIndi != null) {
																			if (invoiceListIndi.getAddress() == null
																					|| !InvoiceConstantListener.NA.equalsIgnoreCase(
																							invoiceList.getAddress())) {
																				// COMPROBAR SI DEBE MANDARSE A IMPRIMIR
																				AccountBillDTO responseAccountBillIndi = manager
																						.selectByIdIntegration(
																								acct);
																				if (responseAccountBillIndi != null) {
																					ListenerDistFileDTO dtoNormal = null;
																					try {
																						if (InvoiceConstantListener.FISICA.equalsIgnoreCase(
																								responseAccountBillIndi
																										.getBillmedium())
																								|| InvoiceConstantListener.ECOFACTURA_FISICA
																										.equalsIgnoreCase(
																												responseAccountBillIndi
																														.getBillmedium())) {
																							dtoNormal = manager
																									.getDistFileNormalXmlByUuid(
																											distIndi.getUuid(), false);
																							template = new FileInputStream(
																									params.get("DIR_TEMPLATE_NORMAL"));
																							CreateNormalSp createSPNormal = new CreateNormalSp();
																							String[] responseDta =  createSPNormal.createSp(utils.returnText(template,true),this.utilsInvoice
																													.getResultNormal(dtoNormal.getXml()),dtoNormal,false,params,this.utilsInvoice);//.replace("<REPLACE>","%");
																							nDocumentNormal+=responseDta[0];
																							template.close();
																							fileNameIndi = params.get("PREFIX_FILENAME_PRINT") + dtoNormal.getId()
																									+ params.get("FILENAME_NORMAL");
																							errorNormal = false;
																							manager.insertFileGroup(dtoPrint.getId(), fileName,1,null);
																						} else {
																							errorNormal = true;
																							manager.insertFileGroup(dtoPrint.getId(), fileName,2,null);
																						}
																					} catch (Exception e) {
																						errorNormal = true;
																						LOGGER.error(InvoiceConstantListener.THREAD_RESUME
																								+ e.getMessage() + InvoiceConstantListener.THREAD
																								+ this.thread, e);
																					}
																				}
																			} else {
																				manager.insertFileGroup(dtoPrint.getId(), fileName,4,null);
																				errorNormal = true;
																			}
																		} else {
																			manager.insertFileGroup(dtoPrint.getId(), fileName,2,null);
																			errorNormal = true;
																		}
																	}
																	if (!errorNormal && nDocumentNormal != "$XLP ENV=CELTEL,END;") {
																		ftpDriver.saveFile(nDocumentNormal.getBytes(),
																				fileNameIndi, false, pro.getCycle(),
																				dist.getRouteId(), dtoPrint.getReprocess(), dtoPrint.getAccountCategory());
																	}
																}
																
															}
														} catch (Exception e) {
															LOGGER.error(e.getMessage(), e);
														}
														//TODO ########################################################
														}else {
															manager.insertFileGroup(dtoPrint.getId(),null,3,InvoiceConstantListener.NO_PRINTING_REQUIRED);
														}
												} catch (Exception e) {
													manager.insertFileGroup(dtoPrint.getId(),null,-1,e.getMessage());
													LOGGER.error(InvoiceConstantListener.THREAD_RESUME_NAME + e.getMessage() + InvoiceConstantListener.THREAD
															+ this.thread, e);
												}
											}else {
												manager.insertFileGroup(dtoPrint.getId(),null,2,null);
											}
										}else {
											manager.insertFileGroup(dtoPrint.getId(),null,4,InvoiceConstantListener.NO_PRINTING_ADDRESS);
										}
								}
							}
						}
						manager.updateInvoiceProcessPrint(1, dtoPrint.getId(), 1);
					} catch (Exception e) {
						if(connectSftp) {
							manager.updateInvoiceProcessPrint(-1, dtoPrint.getId(), 1);
						}
						LOGGER.error(InvoiceConstantListener.THREAD_RESUME_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
					}finally {
						ftpDriver.disconet();
						if (template != null) {
							try {
								template.close();
							} catch (IOException e) {
								LOGGER.error(InvoiceConstantListener.THREAD_RESUME_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
							}
						}
					}
				}
			} catch (Exception error) {
				LOGGER.error(InvoiceConstantListener.THREAD_RESUME_NAME + error.getMessage() + InvoiceConstantListener.THREAD + this.thread, error);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						LOGGER.error(InvoiceConstantListener.THREAD_RESUME_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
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
