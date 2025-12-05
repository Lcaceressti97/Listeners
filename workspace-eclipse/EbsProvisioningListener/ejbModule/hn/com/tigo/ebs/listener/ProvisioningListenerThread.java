package hn.com.tigo.ebs.listener;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.ebs.dto.EbsProvisioningDTO;
import hn.com.tigo.ebs.dto.SerialRangeDTO;
import hn.com.tigo.ebs.exception.CoreErrors;
import hn.com.tigo.ebs.exception.CoreException;
import hn.com.tigo.ebs.manager.ProvisioningManager;
import hn.com.tigo.ebs.service.uvcheader.OperatorInfo;
import hn.com.tigo.ebs.service.uvcheader.RequestHeader;
import hn.com.tigo.ebs.service.uvcheader.RequestHeader.TimeFormat;
import hn.com.tigo.ebs.service.uvcheader.ResultHeader;
import hn.com.tigo.ebs.service.uvcheader.SecurityInfo;
import hn.com.tigo.ebs.service.uvcservices.ModifyVoucherActbyRangeRequest;
import hn.com.tigo.ebs.service.uvcservices.ModifyVoucherActbyRangeRequestMsg;
import hn.com.tigo.ebs.service.uvcservices.ModifyVoucherActbyRangeResultMsg;
import hn.com.tigo.ebs.utils.CbsServiceProvider;
import hn.com.tigo.ebs.utils.ConstansListener;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;

/**
 * ProvisioningListenerThread
 * 
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 13/12/2024
 */
public class ProvisioningListenerThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProvisioningListenerThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(ProvisioningListenerThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	public ProvisioningListenerThread(final int thread) throws CoreException {
		try {
			initialize();
			this.thread = thread;
		} catch (Exception e) {
			state = States.SHUTTINGDOWN;
			LOGGER.error(ConstansListener.UNABLE_INIZIALIZE + e.getMessage(), e);
			System.out.println(e.getMessage());
			throw new CoreException(CoreErrors.CREATETHREAD, e);
		}

	}

	public void initialize() {
		workingQueue = new ArrayBlockingQueue<Runnable>(1);
		LOGGER.info(ConstansListener.WORKING_CORRECTLY);
		executorService = new ThreadPoolExecutor(1, 1, 1, TimeUnit.MILLISECONDS, workingQueue);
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

	@SuppressWarnings("unchecked")
	@Override
	public void run() {
		while (state == States.STARTED) {
			ProvisioningManager manager = null;

			try {
				ServiceSessionEJBLocal<ProvisioningManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (ProvisioningManager) serviceSession.getSessionDataSource(ProvisioningManager.class, "bsim");
				List<EbsProvisioningDTO> listProvisionings = manager.getEbsProvisioning();

				if (!listProvisionings.isEmpty()) {
					for (EbsProvisioningDTO ebsProvisioningDTO : listProvisionings) {
						try {
							// Obtener y validar los rangos de series
							List<SerialRangeDTO> serialRanges = manager.getSerialRanges(ebsProvisioningDTO.getFileId())
									.stream().filter(range -> range.getFileId() == ebsProvisioningDTO.getFileId())
									.collect(Collectors.toList());

					        if (serialRanges.isEmpty()) {
	                            LOGGER.warn("No se encontraron rangos válidos para el FILE_ID: " + ebsProvisioningDTO.getFileId());

	                            // Si es el primer intento, dejar en estado "PENDIENTE" y esperar 5 min
	                            if (ebsProvisioningDTO.getRetryNumber() == 0) {
	                                LOGGER.info("Primer intento fallido, esperando 5 minutos antes de reintentar...");
	                                manager.incrementRetryNumber(ebsProvisioningDTO.getId());
	                                Thread.sleep(1000); // Esperar 2 minutos
	                                continue;
	                            }

	                            // Si es el segundo intento, marcar como error
	                            if (ebsProvisioningDTO.getRetryNumber() >= 1) {
	                                manager.updateStatusEbsProvisioning(
	                                    "E",
	                                    0,
	                                    "No se encontraron rangos después de 2 intentos",
	                                    "{\"error\":\"No se encontraron rangos después de 2 intentos\"}",
	                                    ebsProvisioningDTO.getRetryNumber() + 1,
	                                    ebsProvisioningDTO.getId()
	                                );
	                            }
	                            continue;
	                        }

							StringBuilder detailBuilder = new StringBuilder();
							StringBuilder jsonResponse = new StringBuilder();
							boolean hasError = false;
							int count = 0;

							// Procesar solo los rangos para este ID específico
							for (SerialRangeDTO range : serialRanges) {
								count++;
								String startSerialNo = range.getInitialRange();
								String stopSerialNo = range.getEndRange();

								// Validación adicional
								if (startSerialNo == null || stopSerialNo == null) {
									LOGGER.warn("Rango inválido encontrado para FILE_ID: "
											+ ebsProvisioningDTO.getFileId());
									continue;
								}

								ModifyVoucherActbyRangeRequestMsg requestMsg = new ModifyVoucherActbyRangeRequestMsg();
								ModifyVoucherActbyRangeRequest modifyRequest = new ModifyVoucherActbyRangeRequest();

								RequestHeader requestHeader = new RequestHeader();
								requestHeader.setVersion(ConstansListener.VERSION);
								requestHeader.setBusinessCode(ConstansListener.BUSINESS_CODE);
								requestHeader.setMessageSeq(UUID.randomUUID().toString());

								SecurityInfo accessSecurity = new SecurityInfo();
								accessSecurity.setLoginSystemCode(ConstansListener.LOGIN_SYSTEM_CODE);
								accessSecurity.setPassword(ConstansListener.PASSWORD);
								accessSecurity.setRemoteIP(ConstansListener.REMOTE_IP);
								requestHeader.setAccessSecurity(accessSecurity);

								OperatorInfo operatorInfo = new OperatorInfo();
								operatorInfo.setOperatorID(ConstansListener.OPERATOR_ID);
								operatorInfo.setChannelID(ConstansListener.CHANNEL_ID);
								requestHeader.setOperatorInfo(operatorInfo);

								TimeFormat timeFormat = new TimeFormat();
								timeFormat.setTimeType(ConstansListener.TIME_TYPE);
								timeFormat.setTimeZoneID(ConstansListener.TIME_ZONE_ID);
								requestHeader.setTimeFormat(timeFormat);

								modifyRequest.setStartSerialNo(startSerialNo);
								modifyRequest.setStopSerialNo(stopSerialNo);
								modifyRequest.setOperationType(ConstansListener.OPERATION_TYPE);

								requestMsg.setRequestHeader(requestHeader);
								requestMsg.setModifyVoucherActbyRangeRequest(modifyRequest);

								// Consumo del servicio
								ModifyVoucherActbyRangeResultMsg result = new CbsServiceProvider(
										ConstansListener.SERVICE_PROVIDER_PORT).modifyVoucherActbyRange(requestMsg);

								if (result != null) {
									ResultHeader resultHeader = result.getResultHeader();
									String resultCode = resultHeader.getResultCode();
									String resultDesc = resultHeader.getResultDesc();

									jsonResponse.append("{\"startSerialNo\":\"").append(startSerialNo)
											.append("\",\"stopSerialNo\":\"").append(stopSerialNo)
											.append("\",\"resultCode\":\"").append(resultCode)
											.append("\",\"resultDesc\":\"").append(resultDesc).append("\"},");

									detailBuilder.append(startSerialNo).append(",").append(stopSerialNo).append(";");

									if (!"0".equals(resultCode)) {
										hasError = true;
									}
								}
							}

							// Solo actualizar si hay rangos procesados
							if (count > 0) {
								String detail = detailBuilder.toString();
								String jsonResponseStr = jsonResponse.toString();

								// Remover la última coma del JSON si existe
								if (jsonResponseStr.endsWith(",")) {
									jsonResponseStr = jsonResponseStr.substring(0, jsonResponseStr.length() - 1);
								}

								LOGGER.info("Actualizando estado para ebsProvisioningDTO ID: "
										+ ebsProvisioningDTO.getId());
								LOGGER.info("Detail: " + detail);
								LOGGER.info("Quantity: " + count);
								LOGGER.info("JSON Response: " + jsonResponseStr);

								if (hasError) {
									manager.updateStatusEbsProvisioning("E", count, detail, jsonResponseStr,
											ebsProvisioningDTO.getRetryNumber(), ebsProvisioningDTO.getId());
								} else {
									manager.updateStatusEbsProvisioning("F", count, detail, jsonResponseStr,
											ebsProvisioningDTO.getRetryNumber(), ebsProvisioningDTO.getId());
								}
							}

						} catch (Exception e) {
							e.printStackTrace();
							LOGGER.error("Error al procesar ebsProvisioningDTO con ID: " + ebsProvisioningDTO.getId(),
									e);
						}
					}
				}
			} catch (Exception e) {
				NewRelicImpl.addNewRelicError(e.getMessage());
				LOGGER.error(ConstansListener.THREAD_NAME + thread + " " + this.getClass().getName(), e);
			} finally {
				try {
					if (manager != null) {
						manager.close();
					}
				} catch (Exception e) {
					LOGGER.error("Error al cerrar el ProvisioningManager", e);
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
			LOGGER.error(ConstansListener.THREAD_NAME + e.getMessage(), e);
		}
	}
}
