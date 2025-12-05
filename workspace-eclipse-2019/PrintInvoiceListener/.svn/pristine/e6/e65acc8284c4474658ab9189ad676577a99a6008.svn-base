/**
 * PrintInvoiceListenerExoneradosThread.java
 * PrintInvoiceListenerExoneradosThread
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
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.utils.SFtpDriverPrint;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.create.CreateNormalSp;
import hn.com.tigo.printInvoice.dto.DeptoMuniDTO;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.manager.PrintInvoiceManager;
import hn.com.tigo.printInvoice.utils.EmailServiceProvider;
import hn.com.tigo.printInvoice.utils.InvoiceConstantListener;
import hn.com.tigo.printInvoice.utils.PrintInvoiceUtils;

/**
 * PrintInvoiceListenerExoneradosThread.
 * 
 *
 * @author LeonardoVijil
 * @version 1.0.0
 * @since 08/05/2021 11:10:03 AM 2021
 */
public class PrintInvoiceListenerExoneradosThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for
	 * PrintInvoiceListenerExoneradosThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(PrintInvoiceListenerExoneradosThread.class);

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
	
	EmailServiceProvider serviceEmail;
	
	private String templateNormal=null;
	
	private String templateNormalUnified=null;

	public PrintInvoiceListenerExoneradosThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
			this.utilsInvoice = new InvoiceUtils();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize PrintInvoiceListenerExoneradosThread: " + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(3);
		LOGGER.info("workingQueue PrintInvoiceListenerExoneradosThread correctly");
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
		state = States.STARTED;
		LOGGER.info("Iinitialize Queue PrintInvoiceListenerExoneradosThread Finalized.");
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
			FileInputStream templateUnified = null;
			PrintInvoiceManager manager = null;
			try {
				final SFtpDriverPrint ftpDriver = new SFtpDriverPrint();
				ServiceSessionEJBLocal<PrintInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (PrintInvoiceManager) serviceSession.getSessionDataSource(PrintInvoiceManager.class, "Invoice");
				HashMap<String, String> params = manager.listAllParamByProcess(5005);
				template = new FileInputStream(params.get("DIR_TEMPLATE_NORMAL"));
				templateUnified = new FileInputStream(params.get("DIR_TEMPLATE_UNIFIED"));
				templateNormal=utils.returnText(template, true);
				templateNormalUnified=utils.returnText(templateUnified, true);
				template.close();
				templateUnified.close();
				InvoiceProcessPrintListDTO dtoPrint = manager.selectInvoiceProcessPrintByStatus(0, 2, this.thread);
				boolean connectSftp = false;
				if (dtoPrint != null) {
					long contIdFile = dtoPrint.getCountFiles();
					try {
						ListenerProcessFileDTO pro = manager.getListProcessFileById(dtoPrint.getIdProcess(), true);
						String archivoFinal="";
						int archivosProcesados=0;
						if (pro != null) {
							archivoFinal=InvoiceConstantListener.INIT_DOC_DTA;
							manager.updateAllDist(0, 0, 1, pro.getId(), pro.getCycle(), '0'+String.valueOf(this.thread),dtoPrint.getAccountCategory());
							List<ListenerDistFileDTO> dirPaths = manager.getListDistFilePrint(pro.getId(), 0, thread, dtoPrint.getReprocess(), true, dtoPrint.getAccountCategory(), 
									dtoPrint.getBillType(), pro.getCycle());
							for (ListenerDistFileDTO dist : dirPaths) {
									if (dist.getAddress() == null || !InvoiceConstantListener.NA.equalsIgnoreCase(dist.getAddress())) {
										String fileName = "";
											ListenerDistFileDTO dtoNormal = null;
									try {
										CreateNormalSp createSP = new CreateNormalSp();
										dtoNormal = manager.getDistFileNormalXmlByUuid(dist.getUuid(), true);
										BILLINFO objBill = this.utilsInvoice.getResultNormal(dtoNormal.getXml());
										String nombreDepto = objBill.getBILLRUN().get(0).getACCTINFO().get(0)
												.getACCTPROP().getADDRESSTYPE().getADDR3();
										String nombreMuni = objBill.getBILLRUN().get(0).getACCTINFO().get(0)
												.getACCTPROP().getADDRESSTYPE().getZONE();
										// BUSCAR SUS CODIGOS Y TRAERLOS
										DeptoMuniDTO deptoMuni = manager.getDeptoMuni(nombreDepto, nombreMuni);
										boolean flag = false;

										if (deptoMuni.getDepto() != null && deptoMuni.getMuni() != null) {

											if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5() != null) {
												if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().contains("Unificada")) {

													String[] responseDta = createSP.createSpUnified(templateNormalUnified, objBill, dtoNormal, 
															false, params, this.utilsInvoice);
													int pag_num = Integer.valueOf(responseDta[1]);
													fileName = params.get("PREFIX_FILENAME_PRINT") + contIdFile
															+ params.get("FILENAME_NORMAL");
													contIdFile = contIdFile + 1;
													archivoFinal += responseDta[0].replace("-FACTURA-", "1  %U");
													archivosProcesados++;
													manager.updateDist(
															this.utils.contructDistDTOUpdate(dist, InvoiceConstantListener.PRINT_SUCCESS, 1),
															dtoPrint.getReprocess(), false, fileName,
															deptoMuni.getDepto(), deptoMuni.getMuni(), pag_num);
													flag = true;
												}
											}
											if (!flag) {
												String[] responseDta = createSP.createSp(templateNormal, objBill, dtoNormal, 
														true, params, this.utilsInvoice);
												int pag_num = Integer.valueOf(responseDta[1]);
												fileName = params.get("PREFIX_FILENAME_PRINT") + contIdFile
														+ params.get("FILENAME_NORMAL");
												contIdFile = contIdFile + 1;
												archivoFinal += responseDta[0].replace("-FACTURA-", "1  %F");
												archivosProcesados++;
												manager.updateDist(
														this.utils.contructDistDTOUpdate(dist, InvoiceConstantListener.PRINT_SUCCESS, 1),
														dtoPrint.getReprocess(), true, fileName, deptoMuni.getDepto(),
														deptoMuni.getMuni(), pag_num);
											}
										} else {
											manager.updateDist(this.utils.contructDistDTOUpdate(dist, InvoiceConstantListener.NO_PRINTING_ADDRESS, 4),
													dtoPrint.getReprocess(), true, null, "", "", 0);
										}
									} catch (Exception e) {
										manager.updateDist(
												this.utils.contructDistDTOUpdate(dist, e.getMessage(), -1), dtoPrint.getReprocess(), true, null, null, null, 0);
										LOGGER.error(InvoiceConstantListener.THREAD_EXO_NAME + e.getMessage() + InvoiceConstantListener.THREAD + 
												this.thread, e);
									} finally {
										if (template != null) {
											try {
												template.close();
											} catch (IOException e) {
												LOGGER.error(InvoiceConstantListener.THREAD_NORMAL_NAME + e.getMessage()
														+ InvoiceConstantListener.THREAD + this.thread, e);
											}
										}
										
										if (templateUnified != null) {
											try {
												templateUnified.close();
											} catch (IOException e) {
												LOGGER.error(InvoiceConstantListener.THREAD_NORMAL_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
											}
										}
									}
									} else {
										manager.updateDist(
												this.utils.contructDistDTOUpdate(dist, InvoiceConstantListener.NO_PRINTING_ADDRESS, 4), dtoPrint.getReprocess(), true, null,null,null,0);
									}
							}
							dirPaths = manager.getListDistFilePrint(pro.getId(), 0, thread, dtoPrint.getReprocess(), true, dtoPrint.getAccountCategory(), dtoPrint.getBillType(), pro.getCycle());
							if (dirPaths.isEmpty()) {
								if(archivosProcesados>0) {
									boolean errorFtp=false;
									connectSftp = false;
									try {
										ftpDriver.disconet();
										connectSftp = ftpDriver.conection(params.get("FTP_IP_PRINT"),Integer.valueOf(params.get("FTP_PORT_PRINT")),params.get("FTP_USER_PRINT"), params.get("FTP_PASS_PRINT"));
										if(!connectSftp) {
											throw new CoreException(CoreErrors.CONTROL, "Connection Reset SFTP Retry");
										}else {
											ftpDriver.saveFile(archivoFinal.getBytes(), "SP"+dtoPrint.getRouteId()+"-F.DTA", true,
												    pro.getCycle(),dtoPrint.getRouteId(), dtoPrint.getReprocess(), dtoPrint.getAccountCategory());
											manager.updateInvoiceProcessPrint(1, dtoPrint.getId(),contIdFile);
										}
									} catch (Exception e) {
										errorFtp=true;
										manager.updateInvoiceProcessPrint(-1, dtoPrint.getId(),contIdFile);
										LOGGER.error(InvoiceConstantListener.THREAD_NORMAL_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
									}finally {
										ftpDriver.disconet();
									}
								}else {
									manager.updateInvoiceProcessPrint(1, dtoPrint.getId(),0);
								}
							}else {
								manager.updateInvoiceProcessPrint(0, dtoPrint.getId(),0);
							}
						}
					} catch (Exception e) {
						if(connectSftp) {
							manager.updateInvoiceProcessPrint(-1, dtoPrint.getId(),contIdFile);
						}
						LOGGER.error(InvoiceConstantListener.THREAD_EXO_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
					}finally {
						ftpDriver.disconet();
					}
				}

			} catch (Exception error) {
				LOGGER.error(InvoiceConstantListener.THREAD_EXO_NAME + error.getMessage() + InvoiceConstantListener.THREAD + this.thread, error);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						LOGGER.error(InvoiceConstantListener.THREAD_EXO_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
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
