package hn.com.tigo.cpe.siebel.driver.operation;

import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;
import org.json.JSONObject;

import com.google.gson.JsonSyntaxException;

import hn.com.tigo.cpe.siebel.driver.common.SiebelDriverConstants;
import hn.com.tigo.cpe.siebel.driver.common.SiebelResponse;
import hn.com.tigo.cpe.siebel.driver.core.AbstractDriver;
import hn.com.tigo.cpe.siebel.driver.request.AssetManagementQueryRequest;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * AssetManagementQueryOperation this task is to query the asset in Siebel, 
 * and it will consume the MDW ws AssetManagementQuery_Siebel_RA.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:14:09 AM 2019
 */
public class AssetManagementQueryOperation extends AbstractDriver<Object> {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GetScoring.class);
	
	/** Attribute that determine request. */
	private final AssetManagementQueryRequest request;

	/**
	 * Instantiates a new asset management query operation.
	 *
	 * @param request the request
	 * @throws AdapterException the adapter exception
	 */
	public AssetManagementQueryOperation(final AssetManagementQueryRequest request) throws AdapterException {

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
			result = this.httpConnectorAMQ.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(result);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, SiebelDriverConstants.MESSAGE_FAIL_AMQ,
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
					getChain(result, SiebelDriverConstants.ASSETMGMT_ASSET_HEADER_START,
							SiebelDriverConstants.ASSETMGMT_ASSET_HEADER_END));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.DETAILS, jsonObject.toString()));

			responseType.setResponseCode(SiebelResponse.SUCCES.getCode());
			responseType.setResponseDescription(SiebelResponse.SUCCES.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			responseType.setResponseCode(SiebelDriverConstants.CODE_FAIL);
			responseType.setResponseDescription(SiebelDriverConstants.MESSAGE_FAIL_AMQ);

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
		final StringBuilder xmlCommand = new StringBuilder(SiebelDriverConstants.AMQ_HEADER);
		xmlCommand.append(SiebelDriverConstants.AMQ_BODY);
		try {
			return String.format(xmlCommand.toString(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getAccountLocation(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getAccountName(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getAssetNumber(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getBillingAccount(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getIntegrationId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getOrganization(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getProductName(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getSearchspec(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getAssetId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getAssetNumber(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getBillingAccount(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getEffectiveEndDate(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getInstallDate(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getIntegrationId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getOrganization(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getParentAssetId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getProdPromId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getProductId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getProductName(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getRootAssetId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getSerialNumber(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getServiceAccount(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getStatus(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().gettGPromotionClass(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().gettGProductClass(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getId(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getDataType(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getDescription(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getDisplayName(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getHidden(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getName2(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getReadOnly(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getRequired(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getListOfAssetMgmtAssetXa().getValue(),
					request.getAssetManagementComplexQueryPage_Input().getListOfAsset().getAssetMgmtAssetHeader()
							.getListOfAssetMgmtAsset().getAssetMgmtAsset(),
					request.getAssetManagementComplexQueryPage_Input().getlOVLanguageMode());
		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, SiebelDriverConstants.CORRECT_JSON_STRUCTURE,
					e);
		}
	}

}
