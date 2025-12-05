package hn.com.tigo.josm.orchestrator.ckg.driver.operations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.bind.JAXBElement;

import com.tigo.resource.ckg.v1.schema.ObjectFactory;
import com.tigo.resource.ckg.v1.schema.SetCKGReqType;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ckg.driver.constants.CkgConstantsDriverResponse;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.AbstractDriver;

/**
 * CkgSetOperation This class defines the operation needed for CkgSetTask that
 * uses request Set from the web service.
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
public class CkgSetOperation extends AbstractDriver {

	/** Attribute for the operation´s request */
	private final JAXBElement<SetCKGReqType> request;

	/** Constants used for matching patterns in the soap request */
	private static final Pattern PATTERNUTI = Pattern.compile(CkgConstantsDriverResponse.MATCH_UTI);
	private static final Pattern PATTERNSTATUS = Pattern.compile(CkgConstantsDriverResponse.MATCH_STATUS);
	private static final Pattern PATTERNCODE = Pattern.compile(CkgConstantsDriverResponse.MATCH_CODE);
	private static final Pattern PATTERNMESSAGE = Pattern.compile(CkgConstantsDriverResponse.MATCH_MESSAGE);

	/**
	 * Instantiates a new adjustment operation.
	 *
	 * @param request
	 *            The request to use in the web service (Set).
	 */
	public CkgSetOperation(final SetCKGReqType request) {
		ObjectFactory objectFactory = new ObjectFactory();
		this.request = objectFactory.createSetCKGRequest(request);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.orchestrator.ckg.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType response = null;
		final ParameterArray arrayParam = new ParameterArray();
		String requestStr = createRequestHttp2(request);
		LOGGER.info(CkgConstantsDriverResponse.SET_METHOD + CkgConstantsDriverResponse.REQUEST_TOKEN + requestStr);
		final String soapBody = super.invoke(requestStr);
		LOGGER.info(CkgConstantsDriverResponse.SET_METHOD + CkgConstantsDriverResponse.RESPONSE_TOKEN + soapBody);
		Matcher matcher = null;
		matcher = PATTERNUTI.matcher(soapBody);
		String uti = findValue(matcher);
		matcher = PATTERNSTATUS.matcher(soapBody);
		String status = findValue(matcher);
		matcher = PATTERNCODE.matcher(soapBody);
		String code = findValue(matcher);
		matcher = PATTERNMESSAGE.matcher(soapBody);
		String message = findValue(matcher);
		if (CkgConstantsDriverResponse.CODE_EXITO_1.equals(code)) {
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_UTIL, uti));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_CODE, code));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_MESSAGE, message));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_STATUS, status));
			response = createResponse(CkgConstantsDriverResponse.CODE_SUCCESSFUL,
					CkgConstantsDriverResponse.TITLE_SUCCESSFUL, arrayParam);
		} else {
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_UTIL, uti));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_CODE, code));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_MESSAGE, message));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_STATUS, status));
			response = createResponse(CkgConstantsDriverResponse.CODE_SUCCESSFUL,
					CkgConstantsDriverResponse.TITLE_SUCCESSFUL, arrayParam);
		}

		return response;
	}

}
