package hn.com.tigo.josm.drivers.as400.core;

import static hn.com.tigo.josm.drivers.as400.AS400DriverMessage.SUCCESS;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.DEPOSIT;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.PLAN_CODE;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.entity.TCVADGEntity;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This operation queries V4STCD.V1DEPGAP table from AS400 system getting
 * information of deposits from clients.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 9/05/2018 04:24:27 PM 2018
 */
public class GetDepositOperation extends AbstractDriver {

	/** Attribute that determine codePlan. */
	private final String codePlan;

	/**
	 * Instantiates a new gets the deposit operation.
	 *
	 * @param codePlan
	 *            the code plan
	 */
	public GetDepositOperation(final String codePlan) {
		super();
		this.codePlan = codePlan;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.drivers.as400.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final ParameterArray parameterArray = new ParameterArray();

		try {
			final TCVADGEntity deposit = new TCVADGEntity(sessionBase);
			final TCVADGEntity depositDTO = deposit.selectRows(codePlan);

			if (depositDTO == null) {
				throw new AdapterException(AdapterErrorCode.SERVICE_NOT_FOUND, "AS400 Plan Not Found.");
			} else {
				parameterArray.getParameter().add(getParameterType(PLAN_CODE.name(), codePlan));
				parameterArray.getParameter()
						.add(getParameterType(DEPOSIT.name(), String.valueOf(depositDTO.getDeposit())));
			}
		} catch (PersistenceException e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} finally {
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
			}
		}

		return getTaskResponseType(SUCCESS.getCode(), SUCCESS.getValue(), parameterArray);
	}

}
