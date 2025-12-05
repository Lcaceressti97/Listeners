package hn.com.tigo.josm.drivers.as400.core;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.AS400DriverMessage;
import hn.com.tigo.josm.drivers.as400.entity.TCNTELEntity;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This operation queries V4STCD.V1SERHED table from AS400 system, getting all
 * subscribers from an specific client.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 9/05/2018 04:33:25 PM 2018
 */
public class GetSubscribersByClientOperation extends AbstractDriver {

	/** Attribute that determine a Constant of MSISDN_LIST. */
	private static final String MSISDN_LIST = "MSISDN_LIST";

	/** Attribute that determine a Constant of QUERY. */
	private static final String QUERY = "SELECT TCNTEL FROM V4STCD.V1SERHED WHERE TCCCLI = ?";

	/** Attribute that determine tcccli. */
	private String tcccli;

	/**
	 * Instantiates a new gets the subscribers by client operation.
	 *
	 * @param tcccli
	 *            the tcccli
	 */
	public GetSubscribersByClientOperation(String tcccli) {
		this.tcccli = tcccli;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.drivers.as400.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType response = null;

		try (final ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			final TCNTELEntity entity = new TCNTELEntity(sessionBase);
			final List<TCNTELEntity> tcntelList = entity.executeSelectStatement(QUERY, tcccli);
			if (tcntelList.isEmpty()) {
				throw new AdapterException(AdapterErrorCode.SUBCRIBER_NOT_FOUND,
						"The client id parameter didn't generate any result");
			}

			final ObjectMapper mapper = ObjectFactoryCache.getInstance().getObjectMapper();
			mapper.configure(MapperFeature.PROPAGATE_TRANSIENT_MARKER, true);
			mapper.writeValue(out, tcntelList.toArray());
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(getParameterType(MSISDN_LIST, out.toString()));
			response = super.getTaskResponseType(AS400DriverMessage.SUCCESS.getCode(),
					AS400DriverMessage.SUCCESS.getValue(), parameterArray);
		} catch (PersistenceException | IOException e) {
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, e.getMessage());
		} finally {
			try {
				if(sessionBase!= null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				throw new AdapterException(AdapterErrorCode.TASK_ERROR, e.getMessage());
			}
		}

		return response;
	}

}
