package hn.com.tigo.josm.orchestrator.adapter.cbs;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import com.huawei.bme.cbsinterface.cbscommon.OperatorInfo;
import com.huawei.bme.cbsinterface.cbscommon.OwnershipInfo;
import com.huawei.bme.cbsinterface.cbscommon.RequestHeader;
import com.huawei.bme.cbsinterface.cbscommon.RequestHeader.TimeFormat;
import com.huawei.bme.cbsinterface.cbscommon.SecurityInfo;

import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The class contains all structure for create Header the services CBS.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 01/17/2017
 */
public final class CreateRequestHeader {

	/**
	 * Instantiates a new creates the request header.
	 */
	private CreateRequestHeader() {

	}

	/**
	 * Creates the request header.
	 *
	 * @param taskType
	 *            the task type
	 * @param config
	 *            the config
	 * @param ip
	 *            the ip
	 * @return the created request header.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static RequestHeader createRequestHeader(final TaskRequestType taskType, final AdapterConfig config,
			final String ip) throws AdapterException {
		SimpleDateFormat fechaIdTrans = new SimpleDateFormat(CbsAdapterConstants.TRANSACTION_DATE_FORMAT, new Locale(
				CbsAdapterConstants.TRANSACTION_FORMAT_LANGUAJE, CbsAdapterConstants.TRANSACTION_FORMAT_COUNTRY));
		String fechaTrans = fechaIdTrans.format(Calendar.getInstance().getTime());
		RequestHeader header = new RequestHeader();
		String remoteIp = ip;
		SecurityInfo securiy = new SecurityInfo();
		OperatorInfo operationInfo = new OperatorInfo();
		TimeFormat timeFormat = new TimeFormat();
		securiy.setLoginSystemCode(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.LOGIN_SYSTEM_CODE));
		securiy.setRemoteIP(remoteIp);
		securiy.setPassword(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.PASSWORD));
		operationInfo.setOperatorID(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.OPERATOR_ID));
		operationInfo.setChannelID(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.CHANNEL_ID));
		timeFormat.setTimeType(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.TIME_TYPE));
		timeFormat.setTimeZoneID(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.TIMEZONE_ID));
		header.setVersion(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.VERSION));
		header.setBusinessCode(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.BUSSINES_CODE));
		header.setMessageSeq(new StringBuffer().append(taskType.getTransactionId())
				.append(CbsAdapterConstants.TRANSACTION_SEPARATOR).append(fechaTrans).toString());
		header.setAccessSecurity(securiy);
		header.setOperatorInfo(operationInfo);
		header.setTimeFormat(timeFormat);
		return header;
	}

	/**
	 * Creates the request header.
	 *
	 * @param config
	 *            the config
	 * @param ip
	 *            the ip
	 * @return the created request header.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static RequestHeader createRequestHeader(final AdapterConfig config, final String ip)
			throws AdapterException {
		RequestHeader header = new RequestHeader();
		SimpleDateFormat fechaIdTrans = new SimpleDateFormat(CbsAdapterConstants.TRANSACTION_DATE_FORMAT, new Locale(
				CbsAdapterConstants.TRANSACTION_FORMAT_LANGUAJE, CbsAdapterConstants.TRANSACTION_FORMAT_COUNTRY));
		String fechaTrans = fechaIdTrans.format(Calendar.getInstance().getTime());
		String remoteIp = ip;
		SecurityInfo securiy = new SecurityInfo();
		OperatorInfo operationInfo = new OperatorInfo();
		OwnershipInfo ownerInfo = new OwnershipInfo();
		TimeFormat timeFormat = new TimeFormat();
		securiy.setLoginSystemCode(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.LOGIN_SYSTEM_CODE));
	    securiy.setRemoteIP(remoteIp);
	    securiy.setPassword(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.PASSWORD));
		operationInfo.setOperatorID(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.OPERATOR_ID));
		operationInfo.setChannelID(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.CHANNEL_ID));
		ownerInfo.setBEID(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.BEID));
		ownerInfo.setBRID(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.BRID));
		timeFormat.setTimeType(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.TIME_TYPE));
		timeFormat.setTimeZoneID(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.TIMEZONE_ID));
		header.setVersion(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.VERSION));
		header.setBusinessCode(config.getDriverConfig().getConnections().
				get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.BUSSINES_CODE));
		header.setMessageSeq(fechaTrans);
		header.setAccessSecurity(securiy);
		header.setOperatorInfo(operationInfo);
		header.setTimeFormat(timeFormat);
		header.setOwnershipInfo(ownerInfo);
		return header;
	}
}
