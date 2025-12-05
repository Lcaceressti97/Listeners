package hn.com.tigo.josm.orchestrator.ckg.driver.operations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.bind.JAXBElement;

import com.tigo.resource.ckg.v1.schema.GetSeqCKGReqType;
import com.tigo.resource.ckg.v1.schema.ObjectFactory;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ckg.driver.constants.CkgConstantsDriverResponse;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.AbstractDriver;

/**
 * CkgGetKeyOperation This class defines the operation needed for CkgGetKeyTask
 * that uses request GetKey from the web service.
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
public class CkgGetKeyOperation extends AbstractDriver {

	/** Constants used for matching patterns in the soap request */
	private static final Pattern PATTERNUTI = Pattern.compile(CkgConstantsDriverResponse.MATCH_UTI);
	private static final Pattern PATTERNSTATUS = Pattern.compile(CkgConstantsDriverResponse.MATCH_STATUS);
	private static final Pattern PATTERNCODE = Pattern.compile(CkgConstantsDriverResponse.MATCH_CODE);
	private static final Pattern PATTERNMESSAGE = Pattern.compile(CkgConstantsDriverResponse.MATCH_MESSAGE);
	private static final Pattern PATTERNSEQUENCE = Pattern.compile(CkgConstantsDriverResponse.MATCH_SEQUENCE);

	/** Attribute for the operation´s request */
	private final JAXBElement<GetSeqCKGReqType> request;

	/**
	 * Instantiates CkgGetKeyOperation.
	 *
	 * @param request
	 *            The request to use in the web service (GetKey).
	 */
	public CkgGetKeyOperation(final GetSeqCKGReqType request) {
		super();
		ObjectFactory objectFactory = new ObjectFactory();
		this.request = objectFactory.createGetSeqCKGRequest(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ckg.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = null;
		final ParameterArray arrayParam = new ParameterArray();
		final String requestStr = createRequestHttp2(request);
		final String soapBody = super.invoke(requestStr);
		Matcher matcher = PATTERNUTI.matcher(soapBody);
		String uti = findValue(matcher);
		matcher = PATTERNSTATUS.matcher(soapBody);
		String status = findValue(matcher);
		matcher = PATTERNCODE.matcher(soapBody);
		String code = findValue(matcher);
		matcher = PATTERNMESSAGE.matcher(soapBody);
		String message = findValue(matcher);
		matcher = PATTERNSEQUENCE.matcher(soapBody);
		String sequence = findValue(matcher);
		if (CkgConstantsDriverResponse.CODE_EXITO_1.equals(code) || CkgConstantsDriverResponse.CODE_EXITO_2.equals(code)
				|| CkgConstantsDriverResponse.CODE_EXITO_3.equals(code)
				|| CkgConstantsDriverResponse.CODE_EXITO_4.equals(code)) {
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_UTIL, uti));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_CODE, code));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_MESSAGE, message));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_STATUS, status));
			arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_SEQUENCE, sequence));
			response = createResponse(CkgConstantsDriverResponse.CODE_SUCCESSFUL,
					CkgConstantsDriverResponse.TITLE_SUCCESSFUL, arrayParam);
		}

		return response;
	}

}
