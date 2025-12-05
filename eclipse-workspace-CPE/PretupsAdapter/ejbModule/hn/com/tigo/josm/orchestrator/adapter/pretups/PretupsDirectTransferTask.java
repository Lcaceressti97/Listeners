package hn.com.tigo.josm.orchestrator.adapter.pretups;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.constants.PretupsConstantsAdapter;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.operations.TransferPretupsOperation;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.PretupsDirectTransferRequest;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

/**
 * The Class PretupsTask is used to execute the method transferPretups (PretupsDriver) .
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
@WebService
@Stateless(mappedName = "PretupsDirectTransferTask")
public class PretupsDirectTransferTask extends AbstractTask<TransferPretupsOperation, PretupsDriver> implements Task {
	
	/** The adapter. */
	@EJB
	private PretupsAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter <PretupsDriver> getSingletonAdapter() {
		return adapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected TransferPretupsOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		
		final String type = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_TYPE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_TYPE, type, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_TYPE, type);

		final String extnwcode = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE, extnwcode, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE, extnwcode);

		final String msisdn = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, msisdn, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, msisdn);

		final String extcode = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, extcode, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, extcode);

		final String productcode = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PRODUCTCODE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_PRODUCTCODE, productcode, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PRODUCTCODE, productcode);

		final String qty = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_QTY, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_QTY, qty, AdapterValidationType.DECIMAL, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_QTY, qty);

		final String trfcategory = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_TRFCATEGORY, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_TRFCATEGORY, trfcategory, AdapterValidationType.ALFANUMERIC, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_TRFCATEGORY, trfcategory);

		final String refnumber = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_REFNUMBER, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_REFNUMBER, refnumber, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_REFNUMBER, refnumber);

		final String paymenttype = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PAYMENTTYPE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_PAYMENTTYPE, paymenttype, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PAYMENTTYPE, paymenttype);

		final String remarks = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_REMARKS, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_REMARKS, remarks, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_REMARKS, remarks);

		final String extSequenceNmae = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTSEQUENCENAME, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTSEQUENCENAME, extSequenceNmae, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTSEQUENCENAME, extSequenceNmae);

		final String extPrefix = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTPREFIX, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTPREFIX, extPrefix, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTPREFIX, extPrefix);

		final PretupsDirectTransferRequest commiRequest = new PretupsDirectTransferRequest();
		final String formatDate = new SimpleDateFormat(PretupsConstantsAdapter.TRANSFER_DATE_FORMAT).format(Calendar.getInstance().getTime());

		commiRequest.setType(type);
		commiRequest.setExtnwCode(extnwcode);
		commiRequest.setMsisdn(msisdn);
		commiRequest.setExtCode(extcode);
		commiRequest.setExtTxnDate(formatDate);
		commiRequest.setProductCode(productcode);
		commiRequest.setQty(Double.parseDouble(qty));
		commiRequest.setTrfCategory(trfcategory);
		commiRequest.setRefnumber(refnumber);
		commiRequest.setPaymentType(paymenttype);
		commiRequest.setPaymentDate(formatDate);
		commiRequest.setRemarks(remarks);
		commiRequest.setExtSequenceName(extSequenceNmae);
		commiRequest.setExtprefix(extPrefix);

		return new TransferPretupsOperation(commiRequest);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final PretupsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}
}
