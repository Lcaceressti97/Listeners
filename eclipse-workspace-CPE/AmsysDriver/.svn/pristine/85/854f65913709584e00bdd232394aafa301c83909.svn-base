package hn.com.tigo.amsys.operations;

import java.sql.Clob;
import java.sql.SQLException;
import java.util.List;

import hn.com.tigo.amsys.core.AbstractDBDriver;
import hn.com.tigo.amsys.manager.entity.NotificationEntity;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.amsys.util.AmsysNotificationRequest;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * AmsysNotificationOperation.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 11/05/2018 08:29:23 AM 2018
 */
public class AmsysNotificationOperation extends AbstractDBDriver {

	/** Attribute that determine request. */
	private final AmsysNotificationRequest request;

	/**
	 * Instantiates a new amsys notification operation.
	 *
	 * @param request
	 *            the request
	 */
	public AmsysNotificationOperation(final AmsysNotificationRequest request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.amsys.core.AbstractDBDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		try {

			final NotificationEntity entity = new NotificationEntity(sessionBase);
			final Clob clob = entity.getConnection().createClob();
			clob.setString(1, this.request.getDescription());
			final Object[] params = { this.request.getTransaction(), this.request.getCode(), clob,
					this.request.getEvent() };
			final List<NotificationEntity> result = entity
					.executeSelectStatement(AmsysConstantsDriver.NOTIFICATION_QUERY, params);

			if (result.isEmpty()) {
				LOGGER.error(AmsysConstantsDriver.NOTIFICATION_METHOD + AmsysConstantsDriver.ERROR_TOKEN
						+ AmsysConstantsDriver.RESPONSE_NULL);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, AmsysConstantsDriver.RESPONSE_NULL);
			} else if (!result.get(0).getResponse().equals(AmsysConstantsDriver.CODE_SUCCESSFUL)) {
				LOGGER.error(AmsysConstantsDriver.NOTIFICATION_METHOD + AmsysConstantsDriver.ERROR_TOKEN
						+ AmsysConstantsDriver.RESPONSE_ERROR);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, AmsysConstantsDriver.RESPONSE_ERROR);
			}

			return createResponse(AmsysConstantsDriver.CODE_SUCCESSFUL, AmsysConstantsDriver.TITLE_SUCCESSFUL, null);

		} catch (PersistenceException | SQLException e) {
			LOGGER.error(AmsysConstantsDriver.NOTIFICATION_METHOD + AmsysConstantsDriver.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} finally {
			closeSessionBase(sessionBase);
		}
	}

}
