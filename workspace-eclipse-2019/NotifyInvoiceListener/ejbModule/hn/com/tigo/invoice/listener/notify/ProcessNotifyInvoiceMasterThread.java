/**
 * ProcessNotifyInvoiceMasterThread.java
 * ProcessNotifyInvoiceMasterThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.invoice.listener.notify;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;

import hn.com.tigo.core.invoice.dto.AccountBillDTO;
import hn.com.tigo.core.invoice.dto.InvoiceConfigCycleDTO;
import hn.com.tigo.core.invoice.dto.InvoiceListB64;
import hn.com.tigo.core.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.model.NotifyMessageDTO;
import hn.com.tigo.core.invoice.model.NotifyModel;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.kannel.AdapterException_Exception;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.resources.emailservice.AttachmentDto;
import hn.tigo.resources.emailservice.AttachmentsDTO;
import hn.tigo.resources.emailservice.GeneralResponse;
import hn.tigo.resources.emailservice.SentDTO;
import hn.tigo.resources.emailservice.ToDto;

/**
 * ProcessNotifyInvoiceMasterThread.
 * 
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 11/02/2020 11:10:03 AM 2020
 */
public class ProcessNotifyInvoiceMasterThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for
	 * ProcessNotifyInvoiceMasterThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ProcessNotifyInvoiceMasterThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	private KannelAdapterServiceProvider service = null;
	private EmailServiceProvider serviceEmail;

	private HashMap<String, String> params = null;

	public ProcessNotifyInvoiceMasterThread(final int thread) {
		try {
			this.thread = thread;
			initialize();
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error("Unable to initialize : " + e.getMessage(), e);
		}
	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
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
			SimpleDateFormat df2 = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DATEFORMAT_DATEHOUR);
			SimpleDateFormat df3 = new SimpleDateFormat(InvoiceConstantListener.SIMPLE_DATEFORMAT_DATE);
			Gson json = new Gson();
			long id = 0;
			String cycle = null;
			ObjectMapper mapper = new ObjectMapper();
			GeneralResponse responseEmailObj = null;
			List<TaskResponseType> responseSmsObj = new ArrayList<TaskResponseType>();

			long startTime = System.nanoTime();
			try {
				ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class,
						InvoiceConstantListener.DATASOURCE_CPE);
				params = manager.listAllParamByProcess(5006);
				service = new KannelAdapterServiceProvider(params.get("KANNEl_SEND_SMS"));
				serviceEmail = new EmailServiceProvider(params.get("EMAIL_SERVICE_PROVIDER"));
				List<ListenerProcessFileDTO> dirProcess = manager.getListProcessFile(7);
				if (!dirProcess.isEmpty()) {
					for (ListenerProcessFileDTO pro : dirProcess) {
						List<ListenerDistFileDTO> dirPaths = manager.getListDistFileNotify(pro.getId(), thread);
						if (!dirPaths.isEmpty()) {
							for (ListenerDistFileDTO dto : dirPaths) {
								id = dto.getId();
								NotifyMessageDTO obj = json.fromJson(dto.getNotifyJson(), NotifyMessageDTO.class);
								cycle = obj.getCycle();
								obj.setCycle(null);
								NotifyMessageDTO obj2 = json.fromJson(obj.getAdditionalsParams().get(0).getValue(),
										NotifyMessageDTO.class);
								boolean responseEmail = false;
								boolean responseSms = false;
								String responseEmailOrTopic = null;
								String responseSmsString = null;
								String errorAccountBill = null;
								String typeNotification = null;
								NotifyModel notify = json.fromJson(obj2.getAdditionalsParams().get(0).getValue(),
										NotifyModel.class);
								String[] period = notify.getPeriodBilling().split("-");
								Date limitPaymentDay = df2.parse(notify.getLimitPaymentDay());
								String primaryIdentity = null;
								String email1 = null;
								String email2 = null;
								String email3 = null;
								String email4 = null;
								String email5 = null;
								if ("1".equalsIgnoreCase(params.get("NOTIFY_CLIENT_INVOICE"))) {
									try {
										InvoiceListB64 invoiceList = manager.selectByIdProcess(dto.getId());
										if (invoiceList != null) {
											AccountBillDTO accountBill = manager
													.selectByIdIntegration(invoiceList.getAcctCode());
											if (accountBill != null) {
												String[] emails = accountBill.getEmail().split(";");
												for (int i = 0; i < emails.length; i++) {
													if (i == 0) {
														email1 = emails[i];
													} else if (i == 1) {
														email2 = emails[i];
													} else if (i == 2) {
														email3 = emails[i];
													} else if (i == 3) {
														email4 = emails[i];
													} else if (i == 4) {
														email5 = emails[i];
													}
												}
												if (accountBill.getBillmedium() == null) {
													responseEmail = false;
													manager.updateDistNotify(dto.getId(), -1);
													errorAccountBill = "Error no Account Bill.";
												} else {
													if (ConstansLocal.ECOFACTURA
															.equalsIgnoreCase(accountBill.getBillmedium())
															|| ConstansLocal.ECOFACTURA_FISICA
																	.equalsIgnoreCase(accountBill.getBillmedium())) {
														List<InvoiceListB64> invoiceClient = manager
																.getInvoiceAcctCodeAndBillCycle(
																		accountBill.getIntegrationid(), pro.getCycle());
														if (!invoiceClient.isEmpty()) {

															InvoiceConfigCycleDTO configStatus = manager
																	.getConfigStatusByCycle(
																			getCycle(Long.parseLong(pro.getCycle())));

															if (configStatus.getStatus() == 1) {
																String emailAddr = (invoiceList.getEmailaddr() != null)
																		? invoiceList.getEmailaddr()
																		: "";
																responseEmailObj = processNotification(
																		accountBill.getEmail(), emailAddr,
																		invoiceClient, manager, invoiceList);
																responseEmailOrTopic = mapper
																		.writeValueAsString(responseEmailObj);

																responseEmailOrTopic = callToService(json.toJson(obj),
																		params);

																if (responseEmailOrTopic.contains("{\"code\":\"01\"")
																		|| responseEmailOrTopic
																				.contains("{\"code\":\"0\"")) {
																	responseEmail = true;
																} else {
																	responseEmail = false;
																}
																typeNotification = "INVOICING Y BRAZE";

															} else if (configStatus.getStatus() == 2) {
																responseEmailOrTopic = callToService(json.toJson(obj),
																		params);

																responseEmail = responseEmailOrTopic
																		.contains("{\"code\":\"0\"") ? true : false;

																typeNotification = "BRAZE";

															} else if (configStatus.getStatus() == 3) {
																String emailAddr = (invoiceList.getEmailaddr() != null)
																		? invoiceList.getEmailaddr()
																		: "";
																responseEmailObj = processNotification(
																		accountBill.getEmail(), emailAddr,
																		invoiceClient, manager, invoiceList);
																responseEmailOrTopic = mapper
																		.writeValueAsString(responseEmailObj);

																responseEmail = responseEmailOrTopic
																		.contains("{\"code\":\"01\"") ? true : false;

																typeNotification = "INVOICING";
															}
														} else {
															responseEmail = false;
															errorAccountBill = "Non response B64";
														}
													} else {
														responseEmail = false;
														errorAccountBill = "BillMedium not valid";
													}
												}

											} else {
												responseEmail = false;
												errorAccountBill = "Error no Account Bill.";
											}
										} else {
											responseEmail = false;
											errorAccountBill = "Error no InvoiceList.";
										}
										if ("1".equalsIgnoreCase(params.get("SEND_MESSAGE_NOTIFY"))) {
											InvoiceListB64 invoiceListSms = manager.selectByIdProcess(dto.getId());
											if (invoiceListSms != null) {
												String billingCycleId = invoiceListSms.getBillingcycleid()
														.replaceAll("^.*(.{2})$", "$1");
												TaskResponseType notifyResponse = null;
												TaskResponseType notifyInvoice = null;

												if (invoiceList.getAccountInfo5() == null) {
													if (billingCycleId.equals("05") || billingCycleId.equals("25")) {
														notifyResponse = service.excuteKannelAdapterWResponse(
																constructKannelRequestMessage2(
																		InvoiceConstantListener.PREFIX_HN
																				+ invoiceListSms.getSmsaddr(),
																		invoiceListSms.getEmailaddr()));
														notifyInvoice = service
																.excuteKannelAdapterWResponse(constructKannelRequest(
																		InvoiceConstantListener.PREFIX_HN
																				+ invoiceListSms.getSmsaddr(),
																		period[0], period[1],
																		df3.format(limitPaymentDay), dto.getTotal()));
														primaryIdentity = invoiceListSms.getSmsaddr();

													} else {
														notifyResponse = service.excuteKannelAdapterWResponse(
																constructKannelRequestMessage2(
																		InvoiceConstantListener.PREFIX_HN
																				+ invoiceListSms.getPrimaryidentity(),
																		invoiceListSms.getEmailaddr()));
														notifyInvoice = service
																.excuteKannelAdapterWResponse(constructKannelRequest(
																		InvoiceConstantListener.PREFIX_HN
																				+ invoiceListSms.getPrimaryidentity(),
																		period[0], period[1],
																		df3.format(limitPaymentDay), dto.getTotal()));
														primaryIdentity = invoiceListSms.getPrimaryidentity();
													}
												} else {
													if (invoiceList.getAccountInfo5().contains("Unificada")) {
														notifyResponse = service.excuteKannelAdapterWResponse(
																constructKannelRequestMessage2(
																		InvoiceConstantListener.PREFIX_HN
																				+ invoiceListSms.getSmsaddr(),
																		invoiceListSms.getEmailaddr()));
														notifyInvoice = service
																.excuteKannelAdapterWResponse(constructKannelRequest(
																		InvoiceConstantListener.PREFIX_HN
																				+ invoiceListSms.getSmsaddr(),
																		period[0], period[1], df3.format(limitPaymentDay),
																		dto.getTotal()));
														primaryIdentity = invoiceListSms.getSmsaddr();
													} else {
														if (billingCycleId.equals("05") || billingCycleId.equals("25")) {
															notifyResponse = service.excuteKannelAdapterWResponse(
																	constructKannelRequestMessage2(
																			InvoiceConstantListener.PREFIX_HN
																					+ invoiceListSms.getSmsaddr(),
																			invoiceListSms.getEmailaddr()));
															notifyInvoice = service
																	.excuteKannelAdapterWResponse(constructKannelRequest(
																			InvoiceConstantListener.PREFIX_HN
																					+ invoiceListSms.getSmsaddr(),
																			period[0], period[1],
																			df3.format(limitPaymentDay), dto.getTotal()));
															primaryIdentity = invoiceListSms.getSmsaddr();

														} else {
															notifyResponse = service.excuteKannelAdapterWResponse(
																	constructKannelRequestMessage2(
																			InvoiceConstantListener.PREFIX_HN
																					+ invoiceListSms.getPrimaryidentity(),
																			invoiceListSms.getEmailaddr()));
															notifyInvoice = service
																	.excuteKannelAdapterWResponse(constructKannelRequest(
																			InvoiceConstantListener.PREFIX_HN
																					+ invoiceListSms.getPrimaryidentity(),
																			period[0], period[1],
																			df3.format(limitPaymentDay), dto.getTotal()));
															primaryIdentity = invoiceListSms.getPrimaryidentity();
														}
													}
												}
								

												notifyResponse.setResponseDescription(
														"(Notificacion) " + notifyResponse.getResponseDescription());
												notifyInvoice.setResponseDescription(
														"(Factura) " + notifyInvoice.getResponseDescription());
												responseSmsObj.add(notifyResponse);
												responseSmsObj.add(notifyInvoice);
												responseSmsString = mapper.writeValueAsString(responseSmsObj);
												responseSms = true;
											}
										} else {
											responseSms = true;
										}
										
									} catch (Exception e) {	
										responseSmsString = e.getMessage();
										responseSms = false;
										e.printStackTrace();
									} finally {
										int statusNotify = 1;
										if (!responseEmail && errorAccountBill == null) {
											statusNotify = -1;
										}

										if (!responseEmail && errorAccountBill != null) {
											statusNotify = -2;
										}
										 manager.updateDistNotify(dto.getId(), statusNotify);
									}
									
								} else {
									if (InvoiceConstantListener.NUMBER_ONE
											.equalsIgnoreCase(params.get("NOTIFY_LIST_BLANK_INVOICE"))) {
										String[] msisdnList = params.get("NOTIFY_MSISDN_LIST_BLANK_INVOICE").split(",");
										for (String phone : msisdnList) {
											if (phone.equalsIgnoreCase(notify.getMsisdn())) {
												InvoiceListB64 invoiceList = manager.selectByIdProcess(dto.getId());
												if (invoiceList != null) {
													AccountBillDTO accountBill = manager
															.selectByIdIntegration(invoiceList.getAcctCode());
													if (accountBill != null) {
														String[] emails = accountBill.getEmail().split(";");
														for (int i = 0; i < emails.length; i++) {
															if (i == 0) {
																email1 = emails[i];
															} else if (i == 1) {
																email2 = emails[i];
															} else if (i == 2) {
																email3 = emails[i];
															} else if (i == 3) {
																email4 = emails[i];
															} else if (i == 4) {
																email5 = emails[i];
															}
														}
														if (ConstansLocal.ECOFACTURA
																.equalsIgnoreCase(accountBill.getBillmedium())
																|| ConstansLocal.ECOFACTURA_FISICA.equalsIgnoreCase(
																		accountBill.getBillmedium())) {
															List<InvoiceListB64> invoiceClient = manager
																	.getInvoiceAcctCodeAndBillCycle(
																			accountBill.getIntegrationid(),
																			pro.getCycle());

															if (!invoiceClient.isEmpty()) {
																InvoiceConfigCycleDTO configStatus = manager
																		.getConfigStatusByCycle(getCycle(
																				Long.parseLong(pro.getCycle())));

																if (configStatus.getStatus() == 1) {
																	String emailAddr = (invoiceList
																			.getEmailaddr() != null)
																					? invoiceList.getEmailaddr()
																					: "";
																	responseEmailObj = processNotification(
																			accountBill.getEmail(), emailAddr,
																			invoiceClient, manager, invoiceList);
																	responseEmailOrTopic = mapper
																			.writeValueAsString(responseEmailObj);

																	responseEmailOrTopic = callToService(
																			json.toJson(obj), params);

																	if (responseEmailOrTopic
																			.contains("{\"code\":\"01\"")
																			|| responseEmailOrTopic
																					.contains("{\"code\":\"0\"")) {
																		responseEmail = true;
																	} else {
																		responseEmail = false;
																	}
																	typeNotification = "INVOICING Y BRAZE";

																} else if (configStatus.getStatus() == 2) {
																	responseEmailOrTopic = callToService(
																			json.toJson(obj), params);

																	responseEmail = responseEmailOrTopic
																			.contains("{\"code\":\"0\"") ? true : false;

																	typeNotification = "BRAZE";

																} else if (configStatus.getStatus() == 3) {
																	String emailAddr = (invoiceList
																			.getEmailaddr() != null)
																					? invoiceList.getEmailaddr()
																					: "";
																	responseEmailObj = processNotification(
																			accountBill.getEmail(), emailAddr,
																			invoiceClient, manager, invoiceList);
																	responseEmailOrTopic = mapper
																			.writeValueAsString(responseEmailObj);

																	responseEmail = responseEmailOrTopic.contains(
																			"{\"code\":\"01\"") ? true : false;

																	typeNotification = "INVOICING";
																}
															}
														}
													}
												}
												String billingCycleId = null;

												if ("1".equalsIgnoreCase(params.get("SEND_MESSAGE_NOTIFY"))) {
													InvoiceListB64 invoiceListSms = manager
															.selectByIdProcess(dto.getId());
													if (invoiceListSms != null) {

														billingCycleId = invoiceListSms.getBillingcycleid()
																.replaceAll("^.*(.{2})$", "$1");
														TaskResponseType notifyResponse = null;
														TaskResponseType notifyInvoice = null;

														if (invoiceList.getAccountInfo5() == null) {
															if (billingCycleId.equals("05") || billingCycleId.equals("25")) {
																notifyResponse = service.excuteKannelAdapterWResponse(
																		constructKannelRequestMessage2(
																				InvoiceConstantListener.PREFIX_HN
																						+ invoiceListSms.getSmsaddr(),
																				invoiceListSms.getEmailaddr()));
																notifyInvoice = service
																		.excuteKannelAdapterWResponse(constructKannelRequest(
																				InvoiceConstantListener.PREFIX_HN
																						+ invoiceListSms.getSmsaddr(),
																				period[0], period[1],
																				df3.format(limitPaymentDay), dto.getTotal()));
																primaryIdentity = invoiceListSms.getSmsaddr();

															} else {
																notifyResponse = service.excuteKannelAdapterWResponse(
																		constructKannelRequestMessage2(
																				InvoiceConstantListener.PREFIX_HN
																						+ invoiceListSms.getPrimaryidentity(),
																				invoiceListSms.getEmailaddr()));
																notifyInvoice = service
																		.excuteKannelAdapterWResponse(constructKannelRequest(
																				InvoiceConstantListener.PREFIX_HN
																						+ invoiceListSms.getPrimaryidentity(),
																				period[0], period[1],
																				df3.format(limitPaymentDay), dto.getTotal()));
																primaryIdentity = invoiceListSms.getPrimaryidentity();
															}
														} else {
															if (invoiceList.getAccountInfo5().contains("Unificada")) {
																notifyResponse = service.excuteKannelAdapterWResponse(
																		constructKannelRequestMessage2(
																				InvoiceConstantListener.PREFIX_HN
																						+ invoiceListSms.getSmsaddr(),
																				invoiceListSms.getEmailaddr()));
																notifyInvoice = service
																		.excuteKannelAdapterWResponse(constructKannelRequest(
																				InvoiceConstantListener.PREFIX_HN
																						+ invoiceListSms.getSmsaddr(),
																				period[0], period[1], df3.format(limitPaymentDay),
																				dto.getTotal()));
																primaryIdentity = invoiceListSms.getSmsaddr();
															} else {
																if (billingCycleId.equals("05") || billingCycleId.equals("25")) {
																	notifyResponse = service.excuteKannelAdapterWResponse(
																			constructKannelRequestMessage2(
																					InvoiceConstantListener.PREFIX_HN
																							+ invoiceListSms.getSmsaddr(),
																					invoiceListSms.getEmailaddr()));
																	notifyInvoice = service
																			.excuteKannelAdapterWResponse(constructKannelRequest(
																					InvoiceConstantListener.PREFIX_HN
																							+ invoiceListSms.getSmsaddr(),
																					period[0], period[1],
																					df3.format(limitPaymentDay), dto.getTotal()));
																	primaryIdentity = invoiceListSms.getSmsaddr();

																} else {
																	notifyResponse = service.excuteKannelAdapterWResponse(
																			constructKannelRequestMessage2(
																					InvoiceConstantListener.PREFIX_HN
																							+ invoiceListSms.getPrimaryidentity(),
																					invoiceListSms.getEmailaddr()));
																	notifyInvoice = service
																			.excuteKannelAdapterWResponse(constructKannelRequest(
																					InvoiceConstantListener.PREFIX_HN
																							+ invoiceListSms.getPrimaryidentity(),
																					period[0], period[1],
																					df3.format(limitPaymentDay), dto.getTotal()));
																	primaryIdentity = invoiceListSms.getPrimaryidentity();
																}
															}
														}

														notifyResponse.setResponseDescription("(Notificacion) "
																+ notifyResponse.getResponseDescription());
														notifyInvoice.setResponseDescription(
																"(Factura) " + notifyInvoice.getResponseDescription());
														responseSmsObj.add(notifyResponse);
														responseSmsObj.add(notifyInvoice);
														responseSmsString = mapper.writeValueAsString(responseSmsObj);
														responseSms = true;
													}
												} else {
													responseSms = true;
												}
												int statusNotify = 1;
												if (!responseEmail && errorAccountBill == null) {
													statusNotify = -1;
												}
												if (!responseEmail && errorAccountBill != null) {
													statusNotify = -2;
												}
												manager.updateDistNotify(dto.getId(), statusNotify);
											}
										}
									}
								}
								
								int statusNotifyEmail = 1;
								if (!responseEmail && errorAccountBill == null) {
									statusNotifyEmail = -1;
								}
								if (!responseEmail && errorAccountBill != null) {
									statusNotifyEmail = 0;
								}
								List<ListenerDistFileDTO> dirPathsValid = manager.getListDistFileNotify(pro.getId(), 0);
								manager.insertNotifyStatus(dto.getId(), statusNotifyEmail, responseSms ? 1 : 0,
										dto.getNotifyPrint() == 1 ? 1 : dto.getNotifyPrint(), cycle, errorAccountBill,
										null, null, responseEmailOrTopic, responseSmsString, typeNotification, email1,
										email2, email3, email4, email5, primaryIdentity);
								if (dirPathsValid.isEmpty()) {
									manager.updateProcessNotify(pro.getId());
									try {
										sendEmailStatus(params.get("EMAILS_NOTIFY_NORMAL_BILLRUN"), pro.getCycle(),
												params.get("SYSTEMS"));
									} catch (Exception ex) {
										LOGGER.info(InvoiceConstantListener.NAME_THREAD_NOTIFY_EXO + " "
												+ InvoiceConstantListener.ERROR_PROCESS_NOTIFICATION + ex.getMessage());
									}
								}

								long endTime = System.nanoTime();
								long duration = (endTime - startTime);
								NewRelicImpl.addNewRelicMetric("Custom/ProcessNotifyInvoiceTime", duration / 1000000);

								errorAccountBill = null;
								typeNotification = null;
							}
						} else {
							List<ListenerDistFileDTO> dirPathsValid = manager.getListDistFileNotify(pro.getId(), 0);
							if (dirPathsValid.isEmpty()) {
								manager.updateProcessNotify(pro.getId());
							}
						}
					}
				}
			} catch (PersistenceException e) {
				NewRelicImpl.addNewRelicError(e.getMessage());
				if (id > 0) {
					try {
						manager.updateDistNotify(id, -1);
						manager.insertNotifyStatus(id, -1, -1, 0, cycle, e.getMessage(), e.getMessage(), e.getMessage(),
								null, null, e.getMessage(), null, null, null, null, null, null);
					} catch (PersistenceException e1) {
						LOGGER.error(InvoiceConstantListener.NAME_THREAD + this.getClass().getName(), e1);
					}
				}
				e.printStackTrace();
				LOGGER.error(InvoiceConstantListener.NAME_THREAD + this.getClass().getName(), e);
			} catch (Exception e) {
				NewRelicImpl.addNewRelicError(e.getMessage());
				if (id > 0) {
					try {
						manager.updateDistNotify(id, -1);
						manager.insertNotifyStatus(id, -1, -1, 0, cycle, e.getMessage(), e.getMessage(), e.getMessage(),
								null, null, e.getMessage(), null, null, null, null, null, null);
					} catch (PersistenceException e1) {
						LOGGER.error(InvoiceConstantListener.NAME_THREAD + this.getClass().getName(), e1);
					}
				}
				e.printStackTrace();
				LOGGER.error(InvoiceConstantListener.NAME_THREAD + this.getClass().getName(), e);
			} finally {
				if (manager != null) {
					try {
						manager.close();
					} catch (PersistenceException e) {
						LOGGER.error(InvoiceConstantListener.NAME_THREAD + e.getMessage(), e);
					}
				}
				this.sleepThread(20000);
			}
		}
		executorService.shutdown();
	}

	private GeneralResponse processNotification(final String acctBillEmail, final String emailAddr,
			final List<InvoiceListB64> invoiceClient, final InvoiceManager manager, final InvoiceListB64 invoiceList)
			throws AdapterException_Exception, PersistenceException {
		SentDTO sendTo = new SentDTO();
		String[] emails = acctBillEmail.split(";");

		if (invoiceList.getAccountInfo5() != null) {

			if (invoiceList.getAccountInfo5().contains("Unificada")) {
				if (!emailAddr.equals("")) {
					String[] emailInvList = emailAddr.split(";");
					for (String mlIl : emails) {
						if (validateEmail(mlIl)) {
							ToDto emailIl = new ToDto();
							emailIl.setTo(mlIl);
							sendTo.getSend().add(emailIl);
						}
					}
				} else {
					emailDefault(emailAddr, sendTo, emails);
				}
			} else {
				emailDefault(emailAddr, sendTo, emails);
			}
		} else {
			emailDefault(emailAddr, sendTo, emails);
		}

		AttachmentsDTO attachments = new AttachmentsDTO();
		AttachmentDto file = new AttachmentDto();
		file.setAttachContent(manager.getInvoiceB64(invoiceClient.get(0).getUuid())
				.replace(InvoiceConstantListener.MIME_TYPE_PDF1, ""));
		file.setAttachName(invoiceClient.get(0).getBillingcycleid() + invoiceClient.get(0).getPrimaryidentity()
				+ InvoiceConstantListener.EXTENSION_FILE_EMAIL);
		file.setMimeType(InvoiceConstantListener.MIME_TYPE_PDF2);
		attachments.getAttachments().add(file);
		String mensaje = InvoiceConstantListener.INVOICE_FACTUR_FILE + InvoiceConstantListener.BILLCLIENT
				+ invoiceClient.get(0).getPrimaryidentity() + "\n" + InvoiceConstantListener.PERIOD
				+ invoiceClient.get(0).getBillingcycleid().substring(0, 6) + "\n";
		return serviceEmail.sendMessage(InvoiceConstantListener.INVOICE_FACTURA, sendTo, "",
				InvoiceConstantListener.INVOICE_SUBJECT, mensaje, attachments);

	}

	private void emailDefault(final String emailAddr, SentDTO sendTo, String[] emails) {
		for (String ml : emails) {
			ToDto email = new ToDto();
			email.setTo(ml);
			sendTo.getSend().add(email);
		}

		if (!emailAddr.equals("")) {
			String[] emailInvList = emailAddr.split(";");
			for (String mlIl : emailInvList) {
				ToDto emailIl = new ToDto();
				emailIl.setTo(mlIl);
				sendTo.getSend().add(emailIl);
			}
		}
	}

	private TaskRequestType constructKannelRequest(final String msisdn, final String beginInit, final String beginEnd,
			final String dueDate, final String amount) {
		TaskRequestType request = new TaskRequestType();
		request.setTransactionId(UUID.randomUUID().toString());
		ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("FROM");
		param.setValue("FACTURA");
		params.getParameter().add(param);
		param = new ParameterType();
		param.setName("TO");
		param.setValue(msisdn);
		params.getParameter().add(param);
		param = new ParameterType();
		param.setName("MESSAGE");
		param.setValue(InvoiceConstantListener.SMS_BODY1 + beginInit + InvoiceConstantListener.SMS_BODY2 + beginEnd
				+ InvoiceConstantListener.SMS_BODY3 + amount + InvoiceConstantListener.SMS_BODY4 + dueDate
				+ InvoiceConstantListener.SMS_BODY5);
		params.getParameter().add(param);
		request.setParameters(params);
		return request;
	}

	private TaskRequestType constructKannelRequestMessage2(final String msisdn, final String email) {
		TaskRequestType request = new TaskRequestType();
		request.setTransactionId(UUID.randomUUID().toString());
		ParameterArray params_ = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("FROM");
		param.setValue("FACTURA");
		params_.getParameter().add(param);
		param = new ParameterType();
		param.setName("TO");
		param.setValue(msisdn);
		params_.getParameter().add(param);
		param = new ParameterType();
		param.setName("MESSAGE");
		param.setValue(params.get("MESSAGE_SMS_NOTIFY_INVOICE") + email);
		params_.getParameter().add(param);
		request.setParameters(params_);
		return request;
	}

	private String callToService(final String json, final HashMap<String, String> params) {
		try {

			URL url = new URL(params.get("NOTIFY_URL"));// your url i.e fetch data from .
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty(InvoiceConstantListener.NOTIFICATION_LABEL_ACEPT_SERVICE,
					InvoiceConstantListener.NOTIFICATION_APLICATION_JSON);
			conn.setRequestProperty(InvoiceConstantListener.NOTIFICATION_LABEL_CONTENT_SERVICE,
					InvoiceConstantListener.NOTIFICATION_APLICATION_JSON);
			conn.setDoOutput(true);
			OutputStream os = conn.getOutputStream();
			os.write(json.getBytes());
			os.flush();
			os.close();
			if (conn.getResponseCode() != 200) {
				throw new RuntimeException(InvoiceConstantListener.ERROR_SERVICE_NOTIFICATION + conn.getResponseCode());
			}
			InputStreamReader in = new InputStreamReader(conn.getInputStream());
			BufferedReader br = new BufferedReader(in);
			String output;
			String result = "";
			while ((output = br.readLine()) != null) {
				System.out.println(output);
				result += output;
			}
			conn.disconnect();
			return result;
		} catch (Exception e) {
			System.out.println(InvoiceConstantListener.EXCEPTION_SERVICE_NOTIFICATION + e);
			return e.toString();
		}

	}

	private void sendEmailStatus(final String correos, final String cycle, final String sistema)
			throws MalformedURLException {
		SentDTO sendTo = new SentDTO();
		String[] emails = correos.split(";");
		for (String ml : emails) {
			ToDto email = new ToDto();
			email.setTo(ml);
			sendTo.getSend().add(email);
		}
		serviceEmail.sendMessage(InvoiceConstantListener.TITLE_EMAIL_INVOICE_BILL_RUN + cycle, sendTo, "",
				InvoiceConstantListener.TITLE_EMAIL_INVOICE_BILL_RUN + cycle,
				InvoiceConstantListener.BODY_PDF_SEND_EMAIL_NORMAL_NOTIFY + "\n"
						+ InvoiceConstantListener.TITLE_EMAIL_INVOICE_BILL_RUN + cycle + "\nSistema: " + sistema,
				null);
	}

	public static String getCycle(long cycle) {

		String lastTwoDigits = String.valueOf(cycle).substring(6);
		return lastTwoDigits;

	}

	private void sleepThread(final int milliSecounds) {
		try {
			Thread.sleep(milliSecounds);
		} catch (InterruptedException e) {
			LOGGER.error("ProcessNotifyInvoiceMasterThread" + e.getMessage(), e);
		}
	}

	public static Boolean validateEmail(String email) {
		Pattern pattern = Pattern.compile("^([0-9a-zA-Z]+[-._+&])*[0-9a-zA-Z]+@([-0-9a-zA-Z]+[.])+[a-zA-Z]{2,6}$");
		Matcher matcher = pattern.matcher(email);
		return matcher.matches();
	}

}
