package hn.com.tigo.decommissioning.listener;

import java.math.BigDecimal;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.tigo.tigoebs.ebsreceipt.ebsreceipt.FaultMessage;
import com.tigo.xsd.ebsreceipt.CreateReceiptRequest;
import com.tigo.xsd.ebsreceipt.Receipt;
import com.tigo.xsd.ebsreceipt.User;

import hn.com.tigo.decommissioning.dto.PaymentsNavegaDTO;
import hn.com.tigo.decommissioning.exception.CoreErrors;
import hn.com.tigo.decommissioning.exception.CoreException;
import hn.com.tigo.decommissioning.manager.PaymentsProcessManager;
import hn.com.tigo.decommissioning.utils.ConstansListener;
import hn.com.tigo.decommissioning.utils.EBSReceiptProvider;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;

public class PaymentsProcessListenerThread extends Thread {

	/**
	 * This attribute will store an instance of log4j for ProcessExampleMasterThread
	 * class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(PaymentsProcessListenerThread.class);

	/**
	 * The executor service, allows the execution of a thread pool.
	 */
	private ThreadPoolExecutor executorService;

	/** The working queue. */
	private BlockingQueue<Runnable> workingQueue;

	/** The state. */
	private States state;

	private int thread;

	EBSReceiptProvider serviceReceipt;

	public PaymentsProcessListenerThread(final int thread) throws CoreException {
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
			PaymentsProcessManager manager = null;

			try {
				ServiceSessionEJBLocal<PaymentsProcessManager> serviceSession = ServiceSessionEJB.getInstance();
				manager = (PaymentsProcessManager) serviceSession.getSessionDataSource(PaymentsProcessManager.class,
						"asdcmmssi");
				final HashMap<String, String> params = manager.listAllParamByProcess(1000);
				List<PaymentsNavegaDTO> listPayments = manager.getListPayment();

				serviceReceipt = new EBSReceiptProvider(params.get("EBS_RECEIPT_PROVIDER"));
				
				if (!listPayments.isEmpty()) {
					for (PaymentsNavegaDTO paymentsNavegaDTO : listPayments) {
						try {
							System.out.println(paymentsNavegaDTO.getTransactionSts());

							GregorianCalendar calendar = new GregorianCalendar();
							XMLGregorianCalendar receiptDate = DatatypeFactory.newInstance()
									.newXMLGregorianCalendar(calendar);

							CreateReceiptRequest receiptRequest = new CreateReceiptRequest();
							User userInformation = receiptRequest.getUserInformation();
							userInformation.setUserName(params.get("USER_NAME_RECEIPT"));
							userInformation.setPassword(params.get("PASSWORD_RECEIPT"));
							userInformation.setOrgName(params.get("ORGNAME_RECEIPT"));

							Receipt receipt = receiptRequest.getReceipt();
							receipt.setOuName(paymentsNavegaDTO.getOuName());
							receipt.setSynchron(paymentsNavegaDTO.getSynchron());
							receipt.setRecMethod(paymentsNavegaDTO.getRecMethod());
							receipt.setBank(paymentsNavegaDTO.getBank());
							receipt.setBankAcct(paymentsNavegaDTO.getBankAcct());
							receipt.setReceiptDate(receiptDate);
							receipt.setGlDate(receiptDate);
							receipt.setRecNumber(paymentsNavegaDTO.getRecNumber());
							receipt.setRecAmount(new BigDecimal(10000));
							receipt.setCustAcctNum(paymentsNavegaDTO.getCustAcctNum());
							receipt.setComments(paymentsNavegaDTO.getComments());
							receipt.setAttributeCat(paymentsNavegaDTO.getAttributeCat());
							receipt.setAttribute1(paymentsNavegaDTO.getAttribute1());
							receipt.setAttribute2(paymentsNavegaDTO.getAttribute2());
							receipt.setAttribute3(paymentsNavegaDTO.getAttribute3());

							try {
								com.tigo.xsd.ebsreceipt.CreateReceiptResponse createReceipt = serviceReceipt
										.createReceipt(receiptRequest);
								System.out.println(createReceipt);

								manager.updateStatusPayment("F", createReceipt.getResponse().getReceiptNumber(),
										paymentsNavegaDTO.getId());
							} catch (FaultMessage e) {
								LOGGER.error("Error al procesar paymentsNavegaasdasdasdasDTO con ID: "
										+ paymentsNavegaDTO.getId(), e);
								System.out.println(e.getMessage());

							}

						} catch (Exception e) {
							e.printStackTrace();
							LOGGER.error("Error al procesar paymentsNavegaDTO con ID: " + paymentsNavegaDTO.getId(), e);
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
					LOGGER.error("Error al cerrar el SimcardManager", e);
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
