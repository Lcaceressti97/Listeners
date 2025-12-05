package hn.com.tigo.cpe.siebel.driver.operation;

import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;
import org.json.JSONObject;

import com.google.gson.JsonSyntaxException;

import hn.com.tigo.cpe.siebel.driver.common.SiebelDriverConstants;
import hn.com.tigo.cpe.siebel.driver.common.SiebelResponse;
import hn.com.tigo.cpe.siebel.driver.core.AbstractDriver;
import hn.com.tigo.cpe.siebel.driver.request.AssetManagementUpdateRequest;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * AssetManagementUpdateOperation this task is to update Siebel assets when they were modified by an external channel, 
 * and will consume the AssetManagementUpdate_Siebel_RA service from MDW.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:13:26 AM 2019
 */
public class AssetManagementUpdateOperation extends AbstractDriver<Object> {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GetScoring.class);
	
	/** Attribute that determine request. */
	private final AssetManagementUpdateRequest request;

	/**
	 * Instantiates a new asset management update operation.
	 *
	 * @param request the request
	 * @throws AdapterException the adapter exception
	 */
	public AssetManagementUpdateOperation(final AssetManagementUpdateRequest request) throws AdapterException {

		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.siebel.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		String result = null;
		final String requestStr = this.generateRequest().replaceAll("null", "");
		try {
			LOGGER.info(requestStr);
			result = this.httpConnectorAMU.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(result);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, SiebelDriverConstants.MESSAGE_FAIL_AMU,
					String.valueOf(SiebelDriverConstants.CODE_FAIL), null);
		}
		ParameterArray parameterArray = new ParameterArray();

		if (result.contains(SiebelDriverConstants.ASSETMGMT_ASSET_HEADER)) {

			parameterArray.getParameter()
					.add(getParemeter(SiebelDriverConstants.CODE, SiebelDriverConstants.CODE_SUCCES));

			parameterArray.getParameter()
					.add(getParemeter(SiebelDriverConstants.MESSAGE, SiebelDriverConstants.MESSAGE_SUCCESS));

			parameterArray.getParameter()
					.add(getParemeter(SiebelDriverConstants.STATUS, SiebelDriverConstants.STATUS_SUCCES));

			final JSONObject jsonObject = super.getJsonResponse(
					getChain(result, SiebelDriverConstants.ASSETMGMT_UPDATE_HEADER_START,
							SiebelDriverConstants.ASSETMGMT_ASSET_HEADER_END_UPDATE));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.DETAILS, jsonObject.toString()));

			responseType.setResponseCode(SiebelResponse.SUCCES.getCode());
			responseType.setResponseDescription(SiebelResponse.SUCCES.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			responseType.setResponseCode(SiebelDriverConstants.CODE_FAIL);
			responseType.setResponseDescription(SiebelDriverConstants.MESSAGE_FAIL_AMU);

			if (result.contains(SiebelDriverConstants.MESSAGE_ERROR_START)) {
				responseType.setResponseCode(Integer.parseInt(getChain(result,
						SiebelDriverConstants.MESSAGE_ERROR_START, SiebelDriverConstants.MESSAGE_ERROR_END)));
				responseType.setResponseDescription(getChain(result, SiebelDriverConstants.MESSAGE_ERROR_START,
						SiebelDriverConstants.MESSAGE_ERROR_END));
			}

		}
		return validateResponse(responseType);
	}

	/**
	 * Generate request.
	 *
	 * @return the string
	 * @throws AdapterException the adapter exception
	 */
	private String generateRequest() throws AdapterException {
		final StringBuilder xmlCommand = new StringBuilder(SiebelDriverConstants.AMU_HEADER);
		xmlCommand.append(SiebelDriverConstants.AMU_BODY);
		try {
			return String.format(xmlCommand.toString(),
					request.getAssetManagementComplexUpdate_Input().getListOfAssetManagementUpdate().getId(),
					request.getAssetManagementComplexUpdate_Input().getListOfAssetManagementUpdate()
							.getAccountLocation(),
					request.getAssetManagementComplexUpdate_Input().getListOfAssetManagementUpdate()
							.getListOfAssetMgmtUpdate().getId(),
					request.getAssetManagementComplexUpdate_Input().getListOfAssetManagementUpdate()
							.getListOfAssetMgmtUpdate().getAssetMgmtUpdate().getId(),
					request.getAssetManagementComplexUpdate_Input().getListOfAssetManagementUpdate()
							.getListOfAssetMgmtUpdate().getAssetMgmtUpdate().getListOfAssetMgmtUpdateXa().getId(),
					request.getAssetManagementComplexUpdate_Input().getListOfAssetManagementUpdate()
							.getListOfAssetMgmtUpdate().getAssetMgmtUpdate().getListOfAssetMgmtUpdateXa().getValue(),
					request.getAssetManagementComplexUpdate_Input().getlOVLanguageMode());
		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, SiebelDriverConstants.CORRECT_JSON_STRUCTURE,
					e);
		}
	}
}
