/**
 * PrintInvoiceListenerNormalThread.java
 * PrintInvoiceListenerNormalThread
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
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.manager.PrintInvoiceManager;
import hn.com.tigo.printInvoice.utils.EmailServiceProvider;
import hn.com.tigo.printInvoice.utils.InvoiceConstantListener;
import hn.com.tigo.printInvoice.utils.PrintInvoiceUtils;

/**
 * PrintInvoiceListenerNormalThread.
 * 
 *
 * @author LeonardoVijil
 * @version 1.0.0
 * @since 08/05/2021 11:10:03 AM 2021
 */
public class PrintInvoiceListenerNormalCanceledThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for
	 * PrintInvoiceListenerMasterThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(PrintInvoiceListenerNormalCanceledThread.class);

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

	public PrintInvoiceListenerNormalCanceledThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
			this.utilsInvoice = new InvoiceUtils();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize PrintInvoiceListenerNormalCanceledThread: " + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(3);
		LOGGER.info("workingQueue PrintInvoiceListenerNormalCanceledThread correctly");
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
		state = States.STARTED;
		LOGGER.info("Iinitialize Queue PrintInvoiceListenerNormalCanceledThread Finalized.");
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
			FileInputStream dtaCreado = null;
			PrintInvoiceManager manager = null;
			try {
				ServiceSessionEJBLocal<PrintInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (PrintInvoiceManager) serviceSession.getSessionDataSource(PrintInvoiceManager.class, "Invoice");
				InvoiceProcessPrintListDTO dtoPrint = manager.selectInvoiceProcessPrintCanceledByStatus(0, 1,this.thread);
				if (dtoPrint != null) {
					final SFtpDriverPrint ftpDriver = new SFtpDriverPrint();
					HashMap<String, String> params = manager.listAllParamByProcess(5005);
					serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
					template = new FileInputStream(params.get("DIR_TEMPLATE_NORMAL"));
					templateNormal=utils.returnText(template, true);
					template.close();
					long contIdFile = dtoPrint.getCountFiles();
					ListenerProcessFileDTO pro = manager.getListProcessFileById(dtoPrint.getIdProcess(), false);
					int archivosProcesados=0;
					String archivoFinal=InvoiceConstantListener.INIT_DOC_DTA;
					if (pro != null) {
						List<ListenerDistFileDTO> dirPaths = manager.getListDistFilePrintCanceled(pro.getId(), 0, thread, false, dtoPrint.getAccountCategory(), dtoPrint.getBillType());
						for (ListenerDistFileDTO dist : dirPaths) {
							String fileName = "";
							ListenerDistFileDTO dtoNormal = null;
							try {
								CreateNormalSp createSP = new CreateNormalSp();
								dtoNormal = manager.getDistFileNormalXmlByUuid(dist.getUuid(), false);
								BILLINFO objBill = this.utilsInvoice.getResultNormal(dtoNormal.getXml());
								String[] responseDta = createSP.createSp(templateNormal,objBill,dtoNormal,false,params,this.utilsInvoice);
								int pag_num=Integer.valueOf(responseDta[1]);
								fileName = params.get("PREFIX_FILENAME_PRINT") + contIdFile + params.get("FILENAME_NORMAL");
								contIdFile = contIdFile + 1;
								archivoFinal+=responseDta[0].replace("-FACTURA-", "1  %F");
								archivosProcesados++;
								manager.updateDistCanceled(this.utils.contructDistDTOUpdate(dist, InvoiceConstantListener.PRINT_SUCCESS, 1), dtoPrint.getReprocess(), false, fileName,null,null,pag_num);
							} catch (Exception e) {
								manager.updateDist(
										this.utils.contructDistDTOUpdate(dist, e.getMessage(), -1), dtoPrint.getReprocess(), false, null,null,null,0);
								LOGGER.error(InvoiceConstantListener.THREAD_NORMAL_NAME + e.getMessage() + InvoiceConstantListener.THREAD
										+ this.thread, e);
								e.printStackTrace();
							}finally {
								if (template != null) {
									try {
										template.close();
									} catch (IOException e) {
										LOGGER.error(InvoiceConstantListener.THREAD_NORMAL_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
									}
								}
							}
								
						}
						dirPaths = manager.getListDistFilePrint(pro.getId(), 0, this.thread, dtoPrint.getReprocess(), false, dtoPrint.getAccountCategory(), dtoPrint.getBillType(), pro.getCycle());
						if (dirPaths.isEmpty() && archivosProcesados>0) {
							boolean errorFtp=false;
							boolean connectSftp = false;
							try {
								ftpDriver.disconet();
								connectSftp = ftpDriver.conection(params.get("FTP_IP_PRINT"),Integer.valueOf(params.get("FTP_PORT_PRINT")),params.get("FTP_USER_PRINT"), params.get("FTP_PASS_PRINT"));
								if(!connectSftp) {
									throw new CoreException(CoreErrors.CONTROL, "Connection Reset SFTP Retry");
								}else {
									ftpDriver.saveFileCanceled(archivoFinal.getBytes(), "SP"+dtoPrint.getRouteId()+"-F.DTA", true,
									pro.getCycle(),dtoPrint.getRouteId(), dtoPrint.getReprocess(), dtoPrint.getAccountCategory());
									manager.updateInvoiceProcessCanceledPrint(1, dtoPrint.getId(),contIdFile);
								}
							} catch (Exception e) {
								manager.updateInvoiceProcessCanceledPrint(-1, dtoPrint.getId(),contIdFile);
								LOGGER.error(InvoiceConstantListener.THREAD_NORMAL_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
							}finally {
								ftpDriver.disconet();
							}
							
						}else {
							manager.updateInvoiceProcessCanceledPrint(1, dtoPrint.getId(),0);
						}
					}
				}

			} catch (Exception error) {
				error.printStackTrace();
				LOGGER.error(InvoiceConstantListener.THREAD_NORMAL_NAME + error.getMessage() + InvoiceConstantListener.THREAD + this.thread, error);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						LOGGER.error(InvoiceConstantListener.THREAD_NORMAL_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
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
