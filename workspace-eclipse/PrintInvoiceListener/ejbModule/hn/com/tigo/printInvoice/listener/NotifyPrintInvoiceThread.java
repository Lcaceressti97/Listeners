package hn.com.tigo.printInvoice.listener;

import java.net.MalformedURLException;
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
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;
import hn.com.tigo.printInvoice.dto.NotifyPrintInvoiceDTO;
import hn.com.tigo.printInvoice.manager.PrintInvoiceManager;
import hn.com.tigo.printInvoice.utils.EmailServiceProvider;
import hn.com.tigo.printInvoice.utils.InvoiceConstantListener;
import hn.tigo.resources.emailservice.SentDTO;
import hn.tigo.resources.emailservice.ToDto;

public class NotifyPrintInvoiceThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for PrintInvoiceListenerMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(NotifyPrintInvoiceThread.class);
	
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
	
	public NotifyPrintInvoiceThread(final int thread) throws CoreException {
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
			PrintInvoiceManager manager = null;
			try{
				ServiceSessionEJBLocal<PrintInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (PrintInvoiceManager) serviceSession.getSessionDataSource(PrintInvoiceManager.class, "Invoice");
				final HashMap<String, String> params = manager.listAllParamByProcess(5005);
				NotifyPrintInvoiceDTO row = manager.getNotifyPrintInvoice(0);
				if (row!= null && row.getStatus()==0) {
					try {
						if(row.getType()==1 || row.getType()==2) {
							String cycle="";
							String stats="";
							List<InvoiceProcessPrintListDTO> lista = manager.selectListPrintInvoice(row.getIdProcess(), 1, row.getType());
							if(lista.size()==6) {
								// VERIFICAR SI YA HAN TERMINADO LOS 6 PROCESOS
								for (InvoiceProcessPrintListDTO dto : lista) {
									String territorio="";
									long countFile=0;
									cycle=dto.getCycle();
									if(InvoiceConstantListener._01.equalsIgnoreCase(dto.getRouteId())) {
										territorio = InvoiceConstantListener.T1;
									}else if(InvoiceConstantListener._02.equalsIgnoreCase(dto.getRouteId())){
										territorio = InvoiceConstantListener.T2;
									}else if(InvoiceConstantListener._03.equalsIgnoreCase(dto.getRouteId())){
										territorio = InvoiceConstantListener.T3;
									}
									String company = "";
									if(InvoiceConstantListener.ZERO_STRING.equalsIgnoreCase(dto.getAccountCategory())) {
										company = InvoiceConstantListener.CELTEL;
									}else if(InvoiceConstantListener.COMPANY_TWO.equalsIgnoreCase(dto.getAccountCategory())) {
										company = InvoiceConstantListener.NAVEGA;
									}
									if(dto.getCountFiles()!=0) {
										countFile=dto.getCountFiles()-1;
									}
									stats+="<tr><td>"+territorio+"</td><td>"+company+"</td><td>"+countFile+"</td></tr>";
								}
					            boolean isExo=(cycle.endsWith("94"))?true:false;
					            String title="Invoice Bill Run Normal Cycle: ";
					            if(isExo) {
					            	title="Invoice Bill Run Exonerado Cycle: ";
					            }
								try {
									serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
									sendEmail(params.get("EMAILS_DTA"),cycle,"<!DOCTYPE html> <html> <head> <style> #table { font-family: Arial, Helvetica, sans-serif; border-collapse: collapse; width: 332px; }\r\n" + 
											"#table td, #table th { border: 1px solid #ddd; padding: 8px; }\r\n" + 
											"#table tr:nth-child(even){background-color: #f2f2f2;}\r\n" + 
											"#table tr:hover {background-color: #ddd;}\r\n" + 
											"#table th { padding-top: 12px; padding-bottom: 12px; text-align: left; background-color: #003b8d; color: white; } </style> </head> <body>\r\n" + 
											"<p style=\"margin-top:0px;font-weight:600;color:#3f3f3f;margin-bottom: 0px;\">"+InvoiceConstantListener.DTA_COMPLETE+"</p> <p style=\"margin-top: 0px;font-weight: 600;color: #3f3f3f;\">"+title+cycle+"</p>\r\n" + 
											"<table id=\"table\" style=\"font-size: 12px;\"> <tr> <th>Localidad</th> <th>Compañía</th> <th>No. Archivos</th></tr>"+stats+"</table> <p style=\"margin-bottom: 0px;\">Sistema: "+params.get("SYSTEMS")+"</p></body></html>",title+cycle);
									manager.UpdateNotify(1, params.get("EMAILS_DTA"), "", row.getIdProcess());
								} catch (Exception e) {
									manager.UpdateNotify(-1, params.get("EMAILS_DTA"), e.getMessage(), row.getIdProcess());
									LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
								}
							}
							
						}else if(row.getType()==3) {
							// VERIFICAR SI YA HAN TERMINADO LOS 3 PROCESOS 
							String cycle="";
							String stats="";
							List<InvoiceProcessPrintListDTO> lista = manager.selectListPrintInvoice(row.getIdProcess(), 1, 3);
							if(lista.size()==3) {
								for (InvoiceProcessPrintListDTO dto : lista) {
									String territorio="";
									long countFile=0;
									cycle=dto.getCycle();
									if(InvoiceConstantListener._01.equalsIgnoreCase(dto.getRouteId())) {
										territorio = InvoiceConstantListener.T1;
									}else if(InvoiceConstantListener._02.equalsIgnoreCase(dto.getRouteId())){
										territorio = InvoiceConstantListener.T2;
									}else if(InvoiceConstantListener._03.equalsIgnoreCase(dto.getRouteId())){
										territorio = InvoiceConstantListener.T3;
									}
									if(dto.getCountFiles()!=0) {
										countFile=dto.getCountFiles()-1;
									}
									stats+="<tr><td>"+territorio+"</td><td>"+countFile+"</td></tr>";
								}
								try {
									serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
									sendEmail(params.get("EMAILS_DTA"),cycle,"<!DOCTYPE html> <html> <head> <style> #table { font-family: Arial, Helvetica, sans-serif; border-collapse: collapse; width: 332px; }\r\n" + 
											"#table td, #table th { border: 1px solid #ddd; padding: 8px; }\r\n" + 
											"#table tr:nth-child(even){background-color: #f2f2f2;}\r\n" + 
											"#table tr:hover {background-color: #ddd;}\r\n" + 
											"#table th { padding-top: 12px; padding-bottom: 12px; text-align: left; background-color: #003b8d; color: white; } </style> </head> <body>\r\n" + 
											"<p style=\"margin-top:0px;font-weight:600;color:#3f3f3f;margin-bottom: 0px;\">"+InvoiceConstantListener.DTA_COMPLETE+"</p> <p style=\"margin-top: 0px;font-weight: 600;color: #3f3f3f;\">Invoice Bill Run Resume Cycle: "+cycle+"</p>\r\n" + 
											"<table id=\"table\" style=\"font-size: 12px;\"> <tr> <th>Localidad</th> <th>No. Archivos</th></tr>"+stats+"</table> <p style=\"margin-bottom: 0px;\">Sistema: "+params.get("SYSTEMS")+"</p></body></html>","Invoice Bill Run Resume Cycle: "+cycle);
									manager.UpdateNotify(1, params.get("EMAILS_DTA"), "", row.getIdProcess());
								} catch (Exception e) {
									manager.UpdateNotify(-1, params.get("EMAILS_DTA"), e.getMessage(), row.getIdProcess());
									LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
								}
							}
						}
					} catch (Exception e) {
						e.printStackTrace();
						LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
					}
				}
			}catch(Exception error){
				LOGGER.error(InvoiceConstantListener.THREAD_LIST_NAME + error.getMessage()+InvoiceConstantListener.THREAD+this.thread, error);
			}finally{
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
	
	private void sendEmail(final String correos, final String cycle, final String body, final String type) throws MalformedURLException {
		SentDTO sendTo = new SentDTO();
		String[] emails = correos.split(";");
		for (String ml : emails) {
			ToDto email = new ToDto();
			email.setTo(ml);
			sendTo.getSend().add(email);
		}
		
		//String textBodyMessage=InvoiceConstantListener.DTA_COMPLETE+ labelTypeCycle + cycle +InvoiceConstantListener.DTA_LOCATION + territorio +InvoiceConstantListener.DTA_COMPANY + company + InvoiceConstantListener.DTA_COUNT + count + InvoiceConstantListener.DTA_SYSTEM + sistema;
		//textBodyMessage=InvoiceConstantListener.DTA_COMPLETE+ labelTypeCycle + cycle +InvoiceConstantListener.DTA_LOCATION + territorio +InvoiceConstantListener.DTA_COUNT + count + InvoiceConstantListener.DTA_SYSTEM + sistema;
		serviceEmail.sendMessage(InvoiceConstantListener.DTA_EMAIL_TITLE + cycle,sendTo,"",type,body,null);
	}
}
