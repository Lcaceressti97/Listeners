package hn.com.tigo.josm.drivers.as400.core;

import static hn.com.tigo.josm.drivers.as400.AS400DriverMessage.SUCCESS;

import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.dto.GetDealerInfoDTO;
import hn.com.tigo.josm.drivers.as400.entity.V1DDMVASEntity;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This operation queries V4STCD.V1DDMVAS table from AS400 system getting
 * information of dealer.
 *
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 8/12/2019 04:24:27 PM 2019
 */
public class GetDealerInfoOperation extends AbstractDriver {

	/** Attribute that determine msisdn. */
	private final String msisdn;
	
	/** Attribute that determine codePdv. */
	private final String codePdv;

	/**
	 * Instantiates a new gets the Dealer Info operation.
	 *
	 * @param codePlan
	 *            the code plan
	 */
	public GetDealerInfoOperation(final String msisdn, final String codePdv) {
		super();
		this.msisdn = msisdn;
		this.codePdv = codePdv;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.drivers.as400.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final ParameterArray parameterArray = new ParameterArray();
		List<GetDealerInfoDTO> response;
		try {
			final V1DDMVASEntity deposit = new V1DDMVASEntity(sessionBase);
			if(msisdn != null){
				response = deposit.selectRows(msisdn);
			}else{
				response = deposit.selectRowsCodePdv(codePdv);
			}

			if (response.size() == 0) {
				throw new AdapterException(AdapterErrorCode.SERVICE_NOT_FOUND, "AS400 Get Dealer Not Found.");
			} else {
				ObjectMapper objCache = ObjectFactoryCache.getInstance().getObjectMapper();
				parameterArray.getParameter().add(getParameterType("JSON", objCache.writeValueAsString(response)));
			}
		} catch (PersistenceException e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} catch (JsonProcessingException e) {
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
