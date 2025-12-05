package hn.com.tigo.printInvoice.listener;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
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
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.create.CreateListNormalSP;
import hn.com.tigo.printInvoice.create.CreateListResumeSP;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistPrintDTO;
import hn.com.tigo.printInvoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.printInvoice.manager.PrintInvoiceManager;
import hn.com.tigo.printInvoice.utils.EmailServiceProvider;
import hn.com.tigo.printInvoice.utils.InvoiceConstantListener;
import hn.com.tigo.printInvoice.utils.PrintInvoiceUtils;
import hn.com.tigo.core.utils.SFtpDriverPrint;

public class ListClientPrintResumeThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for PrintInvoiceListenerMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ListClientPrintResumeThread.class);
	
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
	
	public ListClientPrintResumeThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error(InvoiceConstantListener.UNABLE_INITIALIZE + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD,e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
		LOGGER.info(InvoiceConstantListener.WORKING_QUEUE);
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS,
				workingQueue);
		state = States.STARTED;
		LOGGER.info(InvoiceConstantListener.INITIALIZE_QUEUE);
	}

	/**
	 * Shutdown.
	 */
	public void shutdown() {
		state = States.SHUTTINGDOWN;
		executorService.shutdownNow();
	}

	@SuppressWarnings("unchecked")
	public void run() {
		while (state == States.STARTED) {
			utils = new PrintInvoiceUtils();
			PrintInvoiceManager manager = null;
			final SFtpDriverPrint ftpDriver = new SFtpDriverPrint();
			try{
				utilsInvoice = new InvoiceUtils();
				ServiceSessionEJBLocal<PrintInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (PrintInvoiceManager) serviceSession.getSessionDataSource(PrintInvoiceManager.class, "Invoice");
				final HashMap<String, String> params = manager.listAllParamByProcess(5005);
				InvoiceProcessPrintListDTO row = manager.getListPrint();
				if (row!= null) {
					boolean connectSftp = false;
					try {
						ftpDriver.disconet();
						connectSftp = ftpDriver.conection(params.get("FTP_IP_PRINT"),Integer.valueOf(params.get("FTP_PORT_PRINT")),params.get("FTP_USER_PRINT"), params.get("FTP_PASS_PRINT"));
						if(!connectSftp) {
							throw new CoreException(CoreErrors.CONTROL, "Connection Reset SFTP Retry");
						}
						if(row.getType_()==1) {
							List<ListenerDistPrintDTO> listNormal = manager.getListDistNormalPrintFile(row.getIdProcess(),row.getRouteId(),row.getAccountCategory());
							List<ListenerDistPrintDTO> listNormalAnexos = manager.getListDistNormalAnexos(row.getIdProcess(),row.getRouteId(),row.getAccountCategory());
							List<ListenerDistPrintDTO> listNormalNoDir = manager.getListDistNormalNoDirPrintFile(row.getIdProcess(),row.getRouteId(),row.getAccountCategory());
						
							if(!listNormal.isEmpty() || !listNormalAnexos.isEmpty() || !listNormalNoDir.isEmpty()) {
								CreateListNormalSP createListNormal = new CreateListNormalSP(params);
								String documentList=createListNormal.createListNormalSP(row.getCycle(),listNormal,row.getRouteId(),row.getAccountCategory());
								String documentListNoDir=createListNormal.createListEnBlanco(row.getCycle(),listNormalNoDir,row.getRouteId(),row.getAccountCategory());
								String documentAcuses=createListNormal.createAcuses(row.getCycle(),listNormal,row.getRouteId(),manager,utilsInvoice);
								String documentListAnexos=createListNormal.createListAnexos(row.getCycle(),listNormalAnexos,row.getRouteId(),manager,utilsInvoice,row.getAccountCategory());
								
								saveFile(ftpDriver, manager, params, documentList, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_NORMAL_LIST_NORMAL"), true, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), row.getAccountCategory(),row.getId());
								saveFile(ftpDriver, manager, params, documentListNoDir, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_NODIR_LIST_NORMAL"), true, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), row.getAccountCategory(),row.getId());
								saveFile(ftpDriver, manager, params, documentAcuses, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_ACUSES_LIST_NORMAL"), true, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), row.getAccountCategory(),row.getId());
								saveFile(ftpDriver, manager, params, documentListAnexos, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_ANEXOS_LIST_NORMAL"), true, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), row.getAccountCategory(),row.getId());
								
								String territorio="";
								if(InvoiceConstantListener._01.equalsIgnoreCase(row.getRouteId())) {
									territorio = InvoiceConstantListener.T1;
								}else if(InvoiceConstantListener._02.equalsIgnoreCase(row.getRouteId())){
									territorio = InvoiceConstantListener.T2;
								}else if(InvoiceConstantListener._03.equalsIgnoreCase(row.getRouteId())){
									territorio = InvoiceConstantListener.T3;
								}
								String company = "";
								if(InvoiceConstantListener.ZERO_STRING.equalsIgnoreCase(row.getAccountCategory())) {
									company = InvoiceConstantListener.CELTEL;
								}else if(InvoiceConstantListener.ZERO_STRING.equalsIgnoreCase(row.getAccountCategory())) {
									company = InvoiceConstantListener.NAVEGA;
								}
								// CUANDO TERMINA EL PROCESO DE CICLO NORMAL SE DEBE MANDAR A HACER EL LISTADO DEL CICLO RESUMEN
								if(InvoiceConstantListener.STATUS_BILL_NORMAL_04.equalsIgnoreCase(row.getCycle().substring(6,8)) || InvoiceConstantListener.STATUS_BILL_NORMAL_16.equalsIgnoreCase(row.getCycle().substring(6,8)) || InvoiceConstantListener.STATUS_BILL_NORMAL_26.equalsIgnoreCase(row.getCycle().substring(6,8))) {
									InvoiceProcessPrintListDTO resumeProcessPrint = manager.getCicloResumenByNormal(row.getCycle(), row.getRouteId());
									if(resumeProcessPrint!=null) {
										manager.updatePrintListByIdProcess(resumeProcessPrint.getId(),1,0);
									}
								}
								manager.updatePrintListByIdProcess(row.getId(),1,1);
								/*try {
									serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
									sendEmail(params.get("EMAILS_DTA"), row.getCycle(), territorio, company, listNormal.size(), params.get("SYSTEMS"),"Invoice Bill Run Normal Cycle: ",false);
								} catch (Exception e) {
									LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
								}*/
							}else {
								manager.updatePrintListByIdProcess(row.getId(),1,1);
							}
							
						}
						
						if(row.getType_()==2) {
							ListenerProcessFileExoDTO listenerProcessFileExo = manager.getListenerProcessFileExoCycle(row.getIdProcess());
							
							List<ListenerDistPrintDTO> listNormal = manager.getListDistExoPrintFile(row.getIdProcess(),listenerProcessFileExo.getCycle(),row.getRouteId(),row.getAccountCategory());
							List<ListenerDistPrintDTO> listNormalAnexos = manager.getListDistExoAnexos(row.getIdProcess(),listenerProcessFileExo.getCycle(),row.getRouteId(),row.getAccountCategory(), row.getCycle());
							List<ListenerDistPrintDTO> listNormalNoDir = manager.getListDistExoNoDirPrintFile(row.getIdProcess(),listenerProcessFileExo.getCycle(),row.getRouteId(),row.getAccountCategory(), row.getCycle());
						
							if(!listNormal.isEmpty() || !listNormalAnexos.isEmpty() || !listNormalNoDir.isEmpty()) {
								CreateListNormalSP createListNormal = new CreateListNormalSP(params);
								String documentList=createListNormal.createListNormalSP(row.getCycle(),listNormal,row.getRouteId(),row.getAccountCategory());
								String documentListNoDir=createListNormal.createListEnBlanco(row.getCycle(),listNormalNoDir,row.getRouteId(),row.getAccountCategory());
								String documentAcuses=createListNormal.createAcuses(row.getCycle(),listNormal,row.getRouteId(),manager,utilsInvoice);
								String documentListAnexos=createListNormal.createListAnexos(row.getCycle(),listNormalAnexos,row.getRouteId(),manager,utilsInvoice,row.getAccountCategory());
								//FileUtils.writeByteArrayToFile(new File("./properties/PrintInvoicePruebas/listaExo-"+row.getIdProcess()+"-"+row.getAccountCategory()+"-"+row.getRouteId()), documentList.getBytes());
								saveFile(ftpDriver, manager, params, documentList, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_NORMAL_LIST_NORMAL"), true, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), row.getAccountCategory(),row.getId());
								saveFile(ftpDriver, manager, params, documentListNoDir, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_NODIR_LIST_NORMAL"), true, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), row.getAccountCategory(),row.getId());
								saveFile(ftpDriver, manager, params, documentAcuses, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_ACUSES_LIST_NORMAL"), true, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), row.getAccountCategory(),row.getId());
								saveFile(ftpDriver, manager, params, documentListAnexos, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_ANEXOS_LIST_NORMAL"), true, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), row.getAccountCategory(),row.getId());
								
								String territorio="";
								if(InvoiceConstantListener._01.equalsIgnoreCase(row.getRouteId())) {
									territorio = InvoiceConstantListener.T1;
								}else if(InvoiceConstantListener._02.equalsIgnoreCase(row.getRouteId())){
									territorio = InvoiceConstantListener.T2;
								}else if(InvoiceConstantListener._03.equalsIgnoreCase(row.getRouteId())){
									territorio = InvoiceConstantListener.T3;
								}
								String company = "";
								if(InvoiceConstantListener.ZERO_STRING.equalsIgnoreCase(row.getAccountCategory())) {
									company = InvoiceConstantListener.CELTEL;
								}else if(InvoiceConstantListener.ZERO_STRING.equalsIgnoreCase(row.getAccountCategory())) {
									company = InvoiceConstantListener.NAVEGA;
								}
								manager.updatePrintListByIdProcess(row.getId(),1,1);
								/*try {
									serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
									sendEmail(params.get("EMAILS_DTA"), row.getCycle(), territorio, company, listNormal.size(), params.get("SYSTEMS"),"Invoice BillRun Exonerados Cycle: ",false);
								} catch (Exception e) {
									LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
								}*/
							}else {
								manager.updatePrintListByIdProcess(row.getId(),1,1);
							}
						}
						
						if(row.getType_()==3) {
							// YA TERMINO EL PROCESO NORMAL O EXONERADO DE ESTE CICLO RESUMEN PARA ESTA LOCALIDAD
							List<InvoiceProcessPrintListDTO> listProcess = manager.getListPrintNormalByCycle(row.getCycle(), row.getRouteId());
							if(listProcess.isEmpty()) {
								List<ListenerDistPrintDTO> listResumeAnexos = manager.getListDistResumeAnexos(row.getIdProcess(),row.getRouteId());
								if(!listResumeAnexos.isEmpty()) {
									boolean isExo=(row.getCycle().endsWith("94"))?true:false;
									CreateListResumeSP createListResume = new CreateListResumeSP();
									String documentList=createListResume.createListResumeSP(row.getCycle(),listResumeAnexos,row.getRouteId(),manager,utilsInvoice,row.getReprocess(),isExo);
									saveFile(ftpDriver, manager, params, documentList, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_NORMAL_LIST_RESUM"), false, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), null,row.getId());
									//FileUtils.writeByteArrayToFile(new File("./properties/PrintInvoicePruebas/listResume-"+row.getIdProcess()+"-"+row.getRouteId()), documentList.getBytes());
									String documentListResumeByClient=createListResume.createListResumenByClient(row.getCycle(),listResumeAnexos,row.getRouteId(),manager,utilsInvoice,row.getReprocess(),isExo);
									saveFile(ftpDriver, manager, params, documentListResumeByClient, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_CLIENT_LIST_RESUM"), false, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), null,row.getId());
									//FileUtils.writeByteArrayToFile(new File("./properties/PrintInvoicePruebas/listResumeByClient-"+row.getIdProcess()+"-"+row.getRouteId()), documentListResumeByClient.getBytes());
									String documentAcuses=createListResume.createAcuses(row.getCycle(),listResumeAnexos,row.getRouteId(),manager,utilsInvoice,row.getReprocess(),isExo);
									saveFile(ftpDriver, manager, params, documentAcuses, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_ACUSES_LIST_RESUM"), false, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), null,row.getId());
									//FileUtils.writeByteArrayToFile(new File("./properties/PrintInvoicePruebas/listAcuses"+row.getIdProcess()+"-"+row.getRouteId()), documentAcuses.getBytes());
									String documentAnexos=createListResume.createListAnexos(row.getCycle(),listResumeAnexos,row.getRouteId(),manager,utilsInvoice,row.getReprocess(),isExo);
									saveFile(ftpDriver, manager, params, documentAnexos, params.get("PREFIX_FILENAME_PRINT")+row.getRouteId()+params.get("FILENAME_ANEXOS_LIST_RESUM"), false, row.getCycle(), row.getBillType(), row.getRouteId(), row.getReprocess(), null,row.getId());
									//FileUtils.writeByteArrayToFile(new File("./properties/PrintInvoicePruebas/listAnexos-"+row.getIdProcess()+"-"+row.getRouteId()), documentAnexos.getBytes());
									String territorio="";
									if(InvoiceConstantListener._01.equalsIgnoreCase(row.getRouteId())) {
										territorio = InvoiceConstantListener.T1;
									}else if(InvoiceConstantListener._02.equalsIgnoreCase(row.getRouteId())){
										territorio = InvoiceConstantListener.T2;
									}else if(InvoiceConstantListener._03.equalsIgnoreCase(row.getRouteId())){
										territorio = InvoiceConstantListener.T3;
									}
									String company = "";
									if(InvoiceConstantListener.ZERO_STRING.equalsIgnoreCase(row.getAccountCategory())) {
										company = InvoiceConstantListener.CELTEL;
									}else if(InvoiceConstantListener.ZERO_STRING.equalsIgnoreCase(row.getAccountCategory())) {
										company = InvoiceConstantListener.NAVEGA;
									}
									/*try {
										serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
										sendEmail(params.get("EMAILS_DTA"), row.getCycle(), territorio, company, listResumeAnexos.size(), params.get("SYSTEMS"),"Invoice Bill Run Resume Cycle: ",true);
									} catch (Exception e) {
										LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
									}*/
									manager.updatePrintListByIdProcess(row.getId(),1,1);
								}else {
									manager.updatePrintListByIdProcess(row.getId(),1,1);
								}
							}else {
								manager.updatePrintListByIdProcess(row.getId(),1,1);
							}	
						}
					} catch (Exception e) {
						e.printStackTrace();
						if(connectSftp) {
							String typeInvoice=InvoiceConstantListener.LIST_NORMAL;
							if(row.getType_()==3) {
								typeInvoice=InvoiceConstantListener.LIST_RESUMEN;
							}
							manager.insertFile(this.utils.contructPrintInvoice(typeInvoice,
									row.getCycle(), ""+row.getIdProcess(), "", "", "-1",
									InvoiceConstantListener.ERROR + e.getMessage(), "", ""));
							
							manager.updatePrintListByIdProcess(row.getId(),1,-1);
							LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
						}
					}
				}
			}catch(Exception error){
				LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + error.getMessage()+InvoiceConstantListener.THREAD+this.thread, error);
			}finally{
				if(ftpDriver!=null) {
					try {
						ftpDriver.disconet();
					} catch (IOException e) {
						LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage()+InvoiceConstantListener.THREAD+this.thread, e);
					}
				}
				if(manager != null){
					try {
						manager.close();
					} catch (PersistenceException e) {
						LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage()+InvoiceConstantListener.THREAD+this.thread, e);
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
			LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage()+InvoiceConstantListener.THREAD+this.thread, e);
		}
	}
	
	private void saveFile(final SFtpDriverPrint ftpDriver,PrintInvoiceManager manager,final HashMap<String, String> params, final String documentList, final String fileName, final boolean isNormal, final String cycle,final String billType, final String routeId, final long reProcess, final String accountCategory,final String uuid) throws CoreException, IOException, PersistenceException {
		String typeInvoice = (isNormal)?InvoiceConstantListener.LIST_NORMAL:InvoiceConstantListener.LIST_RESUMEN;
		try {
			ftpDriver.saveFile(documentList.getBytes(StandardCharsets.UTF_8),fileName, isNormal, cycle, routeId, reProcess, accountCategory);
		} catch (Exception e) {
			manager.updatePrintListByIdProcess(uuid,-1,0);
			manager.insertFile(this.utils.contructPrintInvoice(typeInvoice,
					cycle, ""+billType, "", "", "-1",
					InvoiceConstantListener.FTP_ERROR + e.getMessage(), "", ""));
			throw new CoreException(CoreErrors.CONTROL, e);
		}
	}
}
