package hn.com.tigo.josm.tigoapi.util;

import com.tigo.xmlns.responseheader.v3.ResponseHeader;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;

/**
 * The Class GetOnTheFlyBalanceUtil evaluate the response of the GetOnTheFlyBalance service.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 13/10/2018
 */
public class GetOnTheFlyBalanceUtil {

	/**
	 * Instantiates a new gets the on the fly balance util.
	 */
	private GetOnTheFlyBalanceUtil(){
	}

	/**
	 * Validate error platform.
	 *
	 * @param responseDriver the response driver
	 * @throws AdapterException the adapter exception
	 */
	public static void validateErrorPlatform(final TaskResponseType responseDriver)throws AdapterException {
		if(responseDriver.getResponseCode() != 0){
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, responseDriver.getResponseDescription(), String.valueOf(responseDriver.getResponseCode()), null);
		}
	}

	/**
	 * Evaluate on the fly.
	 * @param responseHeader the response header.
	 * @return true, if status is successful.
	 */
	public static boolean evaluateOnTheFly(final ResponseHeader responseHeader) {
		boolean hasOnTheFly = false;
		if(responseHeader != null && responseHeader.getGeneralResponse()!= null){
			if(responseHeader.getGeneralResponse().getStatus() != null){
				String status = responseHeader.getGeneralResponse().getStatus().getValue().toString();
				hasOnTheFly = ConstansOnTheFlyBalance.SUCCESS_STATUS.equals(status);
			}
		}
		return hasOnTheFly;
	}
}
