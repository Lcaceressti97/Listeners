package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;

/**
 * 
 * This class has the response types that the zeroBalance operations generate.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 28/05/2018 
 */
public final class ResponseFactory {

	/**
	 * Instantiates a new response factory.
	 */
	private ResponseFactory() {
	}

	/**
	 * Gets the task response type.
	 *
	 * @param attributes the attributes
	 * @param response the response
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public static TaskResponseType getTaskResponseType(final Attribute attributes, final String response)
			throws AdapterException {
		TaskResponseType responseType = null;

		switch (attributes) {
		case CHANGE_NUMBER:
			responseType = new ChangeNumberResponse(response).generate();
			break;
		case CHECK_DEFAULT:
			responseType = new CheckDefaultResponse(response).generate();
			break;
		case GET_ACTIVE_LOAN_BY_CLIENT:
			responseType = new GetActiveLoansResponse(response).generate();
			break;
		case GET_ACTIVE_LOAN_DETAILS_BY_CLIENT:
			responseType = new GetActiveLoanChargesResponse(response).generate();
			break;
		case GET_PAID_LOAN_BY_CLIENT:
			responseType = new GetPaidLoansResponse(response).generate();
			break;
		case GET_PAID_LOAN_DETAILS_BY_CLIENT:
			responseType = new GetPaidLoansChargesResponse(response).generate();
			break;
		case GET_SCORING:
			responseType = new GetAllScoringResponse(response).generate();
			break;
		case GET_TOTAL_DEBT:
			responseType = new GetTotalDebtResponse(response).generate();
			break;
		case REGISTER_LOAN:
			responseType = new RegisterLoanResponse(response).generate();
			break;
		case REGISTER_LOAN_RECOVERY:
			responseType = new RegisterLoanRecoveryResponse(response).generate();
			break;
		case GET_FAMILIES:
			responseType = new GetFamiliesResponse(response).generate();
			break;
		case CANCEL_LOAN:
			responseType = new CancelLoanResponse(response).generate();
			break;
		case CANCEL_LOAN_RECOVERY:
			responseType = new CancelLoanRecoveryResponse(response).generate();
			break;
		case RECYCLE_SUBSCRIBER:
			responseType = new RecycleSubscriberResponse(response).generate();
			break;
		case REGISTER_DEFAULT_SCORING:
			responseType = new RegisterDefaultScoringResponse(response).generate();
			break;
		case CHANGE_STATUS:
			responseType = new ChangeStatusResponse(response).generate();
			break;
		default:
			break;
		}

		return responseType;
	}

}
