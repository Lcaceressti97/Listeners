package hn.com.tigo.josm.orchestrator.adapter.amsys;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.amsys.core.AmsysDriver;
import hn.com.tigo.amsys.operations.LogRechargeOperation;
import hn.com.tigo.amsys.util.AmsysLogRequest;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

/**
 * This class obtains requests from the client, 
 * which has parameters cliente, idproducto, tag, status, duration,
 * position, comentario, useid, startdate, enddate, statusse, gui,
 * errorstr, iderror.
 * 
 * @author Edwin Zambrano edwin.zambrano@tigo.com.hn
 * @version 1.2
 * @since 02/10/2017 04:12:40 PM 2015
 */
@WebService
@Stateless(mappedName = "AmsysLogRecargaTask")
public class AmsysLogRecargaTask extends AbstractTask<LogRechargeOperation, AmsysDriver> implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private AmsysAdapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected LogRechargeOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final AmsysLogRequest request = new AmsysLogRequest();

		final String cliente = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE, cliente,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE, cliente);
		request.setCliente(cliente);

		final String idproducto = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDPRODUCTO,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDPRODUCTO, idproducto,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDPRODUCTO, idproducto);
		request.setIdproducto(idproducto);

		final String tag = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_TAG, taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_TAG, tag, AdapterValidationType.ALFANUMERIC_EXTENDED,
				true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_TAG, tag);
		request.setTag(tag);

		final String status = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STATUS, taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STATUS, status,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STATUS, status);
		request.setStatus(status);

		final String duration = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_DURATION,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_DURATION, duration,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_DURATION, duration);
		request.setDuration(duration);

		final String position = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_POSITION,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_POSITION, position,
				AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_POSITION, position);
		request.setPosition(position);

		final String comentario = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_COMENTARIO,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_COMENTARIO, comentario,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_COMENTARIO, comentario);
		request.setComentario(comentario);

		final String useid = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_USERID, taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_USERID, useid,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_USERID, useid);
		request.setUserId(useid);

		final String startdate = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STARTDATE,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STARTDATE, startdate,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STARTDATE, startdate);
		request.setStartDate(startdate);

		final String enddate = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ENDDATE,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ENDDATE, enddate,
				AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ENDDATE, enddate);
		request.setEndDate(enddate);

		final String statusse = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STATUSSE,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STATUSSE, statusse,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_STATUSSE, statusse);
		request.setStatusSe(statusse);

		final String gui = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_GUID, taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_GUID, gui,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_GUID, gui);
		request.setGuid(gui);

		final String errorstr = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ERRORSTR,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ERRORSTR, errorstr,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ERRORSTR, errorstr);
		request.setErrorStr(errorstr);

		final String iderror = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDERROR,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDERROR, iderror,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDERROR, iderror);
		request.setIdError(iderror);

		return new LogRechargeOperation(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AmsysDriver driver) throws AdapterException {
		return driver.execute(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AmsysDriver> getSingletonAdapter() {
		return adapter;
	}

}
