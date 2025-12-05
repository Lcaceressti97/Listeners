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
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.core.exception.CoreErrors;
import hn.com.tigo.core.exception.CoreException;
import hn.com.tigo.core.invoice.dto.ListenerDistFileResumeParamDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.resume3.BILLLIST;
import hn.com.tigo.core.utils.SFtpDriverPrint;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.create.CreateNormalSp;
import hn.com.tigo.printInvoice.create.CreateResumeSp;
import hn.com.tigo.printInvoice.dto.DeptoMuniDTO;
import hn.com.tigo.printInvoice.dto.InvoiceListResumeDTO;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintDTO;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistPrintDTO;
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
public class PrintInvoiceListenerResumenThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for
	 * PrintInvoiceListenerMasterThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(PrintInvoiceListenerResumenThread.class);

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
	
	private String templateNormal=null;
	
	private String templateResum=null;
	
	public PrintInvoiceListenerResumenThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
			this.utilsInvoice = new InvoiceUtils();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize PrintInvoiceListenerResumenThread: " + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(3);
		LOGGER.info("workingQueue PrintInvoiceListenerResumenThread correctly");
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
		state = States.STARTED;
		LOGGER.info("Iinitialize Queue PrintInvoiceListenerResumenThread Finalized.");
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
			PrintInvoiceManager manager = null;
			String nDocument = null;
			String nDocumentNormal = null;
			FileInputStream tResumFileInput=null;
			FileInputStream tNormalFileInput=null;
			try {
				
				final SFtpDriverPrint ftpDriver = new SFtpDriverPrint();
				boolean errorNormal = false;
				ServiceSessionEJBLocal<PrintInvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (PrintInvoiceManager) serviceSession.getSessionDataSource(PrintInvoiceManager.class, "Invoice");
				final HashMap<String, String> params = manager.listAllParamByProcess(5005);
				InvoiceProcessPrintListDTO dtoPrint = manager.selectInvoiceProcessPrintByStatus(0, 3, this.thread);
				tResumFileInput = new FileInputStream(params.get("DIR_TEMPLATE_RESUME_GROUP"));
				tNormalFileInput= new FileInputStream(params.get("DIR_TEMPLATE_NORMAL"));
				templateResum=utils.returnText(tResumFileInput,true);
				templateNormal=utils.returnText(tNormalFileInput,true);
				tResumFileInput.close();
				tNormalFileInput.close();
				String dtaTemp="";
				if (dtoPrint != null) {
					long contIdFile = dtoPrint.getCountFiles();
					try {
						ListenerProcessFileResumeDTO pro = manager.getListProcessFileResumeById(dtoPrint.getIdProcess());
						if (pro != null) {
							// ACTUALIZAR TODOS POR CONFIGURACION INVALIDA EN ACCOUNT_BILL
				            boolean isExo=(pro.getCycle().endsWith("94"))?true:false;
				            long isExoInt=(pro.getCycle().endsWith("94"))?1:0;
				            manager.updateAllDist(1, 0, isExoInt, pro.getId(), pro.getCycle(), '0'+String.valueOf(this.thread),"");
							List<ListenerDistPrintDTO> dirPaths = manager.getListDistResumePrintFile(pro.getId(),String.valueOf(this.thread),dtoPrint.getReprocess(),0,1);
							if(!dirPaths.isEmpty()) {
								String resumenCliente="";
								HashMap<String, String> mapNames = new HashMap<String, String>();
								int dtasGuardados=0;
								String nAnterior="";
								int cantDTA=1;
								for (ListenerDistPrintDTO dist : dirPaths) {
									int countAcct = 0;
									InvoiceListResumeDTO invoiceList = manager.getInvoiceListResume(dist.getId());
									if (invoiceList != null) {
										if (invoiceList.getAddress() == null || !InvoiceConstantListener.NA.equalsIgnoreCase(invoiceList.getAddress())) {
											// COMPROBAR SI DEBE MANDARSE A IMPRIMIR
												ListenerDistFileResumeParamDTO dtoResume = null;
												try {
															dtoResume = manager.getDistFileResumeXml(dist.getUuid());
															BILLLIST.BILLINFO responseResume = this.utilsInvoice.getResultResume(dtoResume.getXml());
															CreateResumeSp createSP = new CreateResumeSp();
															nDocument = createSP.createSp(templateResum, responseResume,params,isExo).replace("REPLACE", "%\r\n1 %R");
															nDocumentNormal= "";
															//nDocumentNormal=InvoiceConstantListener.INIT_DOC_DTA;
															try {
																if(dist.getAccounts()!=null) {
																	if(nAnterior!="") {
																		if(dist.getName()!=nAnterior) {
																			cantDTA++;
																		}
																	}
																	nAnterior=dist.getName();
																	String[] accounts = dist.getAccounts().split(",");
																	countAcct=0;
																	for (String acct : accounts) {
																		ListenerDistFileDTO distIndi = manager.getDistFileNormalByAcctCodeAndCycle2(acct,pro.getCycle(), 0,isExo);
																		if(distIndi!=null) {
																			//TODO ############################################
																				if (distIndi.getAddress() != null || !InvoiceConstantListener.NA.equalsIgnoreCase(
																						distIndi.getAddress())) {
																						ListenerDistFileDTO dtoNormal = null;
																						try {
																									String fileNameNormal="";
																									dtoNormal = manager.getDistFileNormalXmlByUuid(distIndi.getUuid(), isExo);
																									BILLINFO objBillNormal = this.utilsInvoice.getResultNormal(dtoNormal.getXml());
																									String nombreDepto=objBillNormal.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR3();
																									String nombreMuni=objBillNormal.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getZONE();
																									// BUSCAR SUS CODIGOS Y TRAERLOS
																									DeptoMuniDTO deptoMuni = manager.getDeptoMuni(nombreDepto, nombreMuni);
																									if(deptoMuni.getDepto()!=null && deptoMuni.getMuni()!=null) {
																										CreateNormalSp createSPNormal = new CreateNormalSp();
																										String[] responseDta = createSPNormal.createSp(templateNormal,objBillNormal,dtoNormal,false,params,this.utilsInvoice);
																										nDocumentNormal+=responseDta[0].replace("-FACTURA-", "1  %F");
																										int pag_num=Integer.valueOf(responseDta[1]);
																										fileNameNormal = params.get("PREFIX_FILENAME_PRINT")+cantDTA+"-"+(countAcct+1)+"R"+params.get("FILENAME_NORMAL");
																										errorNormal = false;
																										manager.updateDist(this.utils.contructDistDTOUpdate(distIndi, InvoiceConstantListener.PRINT_SUCCESS, 1), dtoPrint.getReprocess(), isExo, fileNameNormal,deptoMuni.getDepto(),deptoMuni.getMuni(),pag_num);
																										countAcct++;
																									}else {
																										manager.updateDist(this.utils.contructDistDTOUpdate(distIndi, InvoiceConstantListener.NO_PRINTING_ADDRESS, 4), dtoPrint.getReprocess(), isExo, null,"","",0);
																									}
																						} catch (Exception e) {
																							errorNormal = false;
																							LOGGER.error(InvoiceConstantListener.THREAD_RESUME
																									+ e.getMessage() + InvoiceConstantListener.THREAD
																									+ this.thread, e);
																						}
																				} else {
																					manager.updateDist(this.utils.contructDistDTOUpdate(distIndi, InvoiceConstantListener.NO_PRINTING_ADDRESS, 4), dtoPrint.getReprocess(), isExo, null,"","",0);
																				}
																			//TODO ########################################################
																		}
																	}
																}
																
																if(countAcct>0) {
																	String fileNameR = params.get("PREFIX_FILENAME_PRINT") + contIdFile + params.get("EXTENSION_FILE_PRINT");
																	contIdFile = contIdFile + 1;
																	manager.updateDistResume(this.utils
																			.contructDistResumeDTOUpdate2(dist, InvoiceConstantListener.PRINT_SUCCESS, 1), dtoPrint.getReprocess(), fileNameR);
																	resumenCliente+=nDocument+"\r\n"+nDocumentNormal+"\r\n";
																}else {
																	manager.updateDistResume(
																			this.utils.contructDistResumeDTOUpdate2(dist, InvoiceConstantListener.NO_PRINTING_REQUIRED, 3), dtoPrint.getReprocess(), null);
																}
																
															} catch (Exception e) {
																LOGGER.error(e.getMessage(), e);
															}
												} catch (Exception e) {
													manager.updateDistResume(this.utils.contructDistResumeDTOUpdate2(dist,
															e.getMessage(), -1), dtoPrint.getReprocess(), null);
													LOGGER.error(InvoiceConstantListener.THREAD_RESUME + e.getMessage() + InvoiceConstantListener.THREAD
															+ this.thread, e);
												}finally {
													if (tResumFileInput != null) {
														try {
															tResumFileInput.close();
														} catch (IOException e) {
															LOGGER.error(InvoiceConstantListener.THREAD_RESUME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
														}
													}
													if (tNormalFileInput != null) {
														try {
															tNormalFileInput.close();
														} catch (IOException e) {
															LOGGER.error(InvoiceConstantListener.THREAD_RESUME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
														}
													}
												}
											} else {
												manager.updateDistResume(
														this.utils.contructDistResumeDTOUpdate2(dist, InvoiceConstantListener.NO_PRINTING_REQUIRED, 3), dtoPrint.getReprocess(), null);
											}
										} else {
											manager.updateDistResume(this.utils.contructDistResumeDTOUpdate2(dist,
													InvoiceConstantListener.NO_PRINTING_ADDRESS, 4), dtoPrint.getReprocess(), null);	
										}
									if(countAcct>0) {
										if (!mapNames.containsKey(dist.getName())) {
											if(mapNames.size()>0) {
												for (Entry<String, String> entry : mapNames.entrySet()) {
													String fileNameClient=params.get("PREFIX_FILENAME_PRINT") + (dtasGuardados+1) + params.get("EXTENSION_FILE_PRINT");
													boolean connectSftp = false;
													ftpDriver.disconet();
													connectSftp = ftpDriver.conection(params.get("FTP_IP_PRINT"),Integer.valueOf(params.get("FTP_PORT_PRINT")),params.get("FTP_USER_PRINT"), params.get("FTP_PASS_PRINT"));
													if(!connectSftp) {
														manager.insertFile(this.utils.contructPrintInvoice(InvoiceConstantListener.DTA_RESUMEN,
																pro.getCycle(), ""+dtasGuardados+1, "", "", "-1",
																InvoiceConstantListener.ERROR + "Connection Reset SFTP", "", ""));
														throw new CoreException(CoreErrors.CONTROL, "Connection Reset SFTP Retry");
													}
													ftpDriver.saveFile(entry.getValue().getBytes(), fileNameClient, false,
															pro.getCycle(), "0"+String.valueOf(this.thread), dtoPrint.getReprocess(), null);
													ftpDriver.disconet();
													dtasGuardados++;
										 		}
												mapNames.clear();
											}
											// NOMBRE NO ESTA 
											mapNames.put((String) dist.getName(), resumenCliente);
				 	 					} else {
				 	 						// SI ESTA 
				 	 						String valoresOld = mapNames.get(dist.getName());
				 	 						mapNames.put((String) dist.getName(), valoresOld+resumenCliente);
				 	 					}
										resumenCliente="";
									}
									
								}
								
								if(mapNames.size()>0) {
									for (Entry<String, String> entry : mapNames.entrySet()) {
										String fileNameClient=params.get("PREFIX_FILENAME_PRINT") + (dtasGuardados+1) + params.get("EXTENSION_FILE_PRINT");
										boolean connectSftp = false;
										ftpDriver.disconet();
										connectSftp = ftpDriver.conection(params.get("FTP_IP_PRINT"),Integer.valueOf(params.get("FTP_PORT_PRINT")),params.get("FTP_USER_PRINT"), params.get("FTP_PASS_PRINT"));
										if(!connectSftp) {
											manager.insertFile(this.utils.contructPrintInvoice(InvoiceConstantListener.DTA_RESUMEN,
												pro.getCycle(), ""+dtasGuardados+1, "", "", "-1",
												InvoiceConstantListener.ERROR + "Connection Reset SFTP", "", ""));
										throw new CoreException(CoreErrors.CONTROL, "Connection Reset SFTP Retry");
										}
										ftpDriver.saveFile(entry.getValue().getBytes(), fileNameClient, false,
												pro.getCycle(), "0"+String.valueOf(this.thread), dtoPrint.getReprocess(), null);
										dtasGuardados++;
							 		}
									mapNames.clear();
								}
								
								dirPaths = manager.getListDistResumePrintFile(pro.getId(),String.valueOf(this.thread),dtoPrint.getReprocess(),0,0);
								if (dirPaths.isEmpty()) {
									ListenerProcessFileDTO processNormal = manager.getListProcessFileByCycle(pro.getCycle(),isExo);
									if(processNormal!=null) {
										// EXISTEN CICLOS YA CREADOS
										InvoiceProcessPrintListDTO normalPrint = manager.getCicloNormalByResume(pro.getCycle(), dtoPrint.getRouteId(),isExo);
										if(normalPrint==null) {
											InvoiceProcessPrintDTO dtoPrintInvoice = new InvoiceProcessPrintDTO();
											dtoPrintInvoice.setTypeProcess(InvoiceConstantListener.TYPE_PROCESS_PRINT);
											if(isExo) {
												dtoPrintInvoice.setTypeProcess(InvoiceConstantListener.TYPE_PROCESS_PRINT_EXO);
											}
											dtoPrintInvoice.setStatus(InvoiceConstantListener.STATUS_PROCESS_PRINT);
											dtoPrintInvoice.setBillType(InvoiceConstantListener.BILLTYPE_ONE);
											dtoPrintInvoice.setCreatedBy(dtoPrint.getCreatedBy());
											dtoPrintInvoice.setReProcess(dtoPrint.getReprocess());
											dtoPrintInvoice.setGroupName(null);
											dtoPrintInvoice.setRouteId(dtoPrint.getRouteId());
											dtoPrintInvoice.setIdProcess(processNormal.getId());
											dtoPrintInvoice.setCompanyCategory(InvoiceConstantListener.COMPANY_ZERO);
											manager.saveInvoiceProcessPrint(dtoPrintInvoice);
											dtoPrintInvoice.setCompanyCategory(InvoiceConstantListener.COMPANY_TWO);
											manager.saveInvoiceProcessPrint(dtoPrintInvoice);
										}
									}
									manager.updateInvoiceProcessPrint(1, dtoPrint.getId(),contIdFile);
								}else {
									manager.updateInvoiceProcessPrint(0, dtoPrint.getId(),0);
								}
							}else {
								manager.updateInvoiceProcessPrint(1, dtoPrint.getId(),0);
							}
						}
					} catch (Exception e) {
						LOGGER.error(InvoiceConstantListener.THREAD_RESUME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
						manager.updateInvoiceProcessPrint(-1, dtoPrint.getId(),0);
					}finally {
						ftpDriver.disconet();
					}
				}
			} catch (Exception error) {
				LOGGER.error(InvoiceConstantListener.THREAD_RESUME + error.getMessage() + InvoiceConstantListener.THREAD + this.thread, error);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						LOGGER.error(InvoiceConstantListener.THREAD_RESUME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
					}
				}
				if (tResumFileInput != null) {
					try {
						tResumFileInput.close();
					} catch (IOException e) {
						LOGGER.error(InvoiceConstantListener.THREAD_RESUME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
					}
				}
				if (tNormalFileInput != null) {
					try {
						tNormalFileInput.close();
					} catch (IOException e) {
						LOGGER.error(InvoiceConstantListener.THREAD_RESUME + e.getMessage() + InvoiceConstantListener.THREAD + this.thread, e);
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
