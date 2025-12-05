package hn.com.tigo.amsys.manager;

import java.util.List;

import hn.com.tigo.amsys.manager.dto.DataDTO;
import hn.com.tigo.amsys.manager.dto.TagDTO;
import hn.com.tigo.amsys.manager.entity.DataEntity;
import hn.com.tigo.amsys.manager.entity.TagEntity;
import hn.com.tigo.amsys.util.AmsysLogRequest;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class makes use of the DTO call that comes from the database.
 *
 * @author -Yuny Rene Rodriguez Perez <mailto: yrperez@latam.stefanini.com />
 * @version 1.0
 * @see 
 * @since 05-22-2018 04:33:45 PM 2018
 */
public class AmsysManager {

	/** The session base. */
	private SessionBase sessionBase;

	/**
	 * Instantiates a new schedule manager.
	 * 
	 * @param sessionBase
	 *            the session base
	 */
	public AmsysManager(final SessionBase sessionBase) {
		this.sessionBase = sessionBase;
	}

	/**
	 * Gets the data.
	 *
	 * @param servicio
	 *            the servicio
	 * @param idProducto
	 *            the id producto
	 * @param cliente
	 *            the cliente
	 * @param withSchema
	 *            the with schema
	 * @return the data
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public List<DataDTO> getData(final String servicio, final String idProducto, final long cliente,
			final String withSchema) throws PersistenceException {
		final DataEntity entity = new DataEntity(sessionBase);
		final List<DataDTO> lstDto = entity.getData(servicio, idProducto, cliente, withSchema);
		return lstDto;
	}

	/**
	 * Gets the tag.
	 *
	 * @param pais
	 *            the pais
	 * @param cliente
	 *            the cliente
	 * @return the tag
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public TagDTO getTag(String pais, String cliente) throws PersistenceException {
		final TagEntity entity = new TagEntity(sessionBase);
		return entity.getTag(pais, cliente);
	}

	/**
	 * Insert log.
	 *
	 * @param data
	 *            the data
	 * @return true, if successful
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public boolean insertLog(AmsysLogRequest data) throws AdapterException {
		TagEntity entity = null;
		try {
			entity = new TagEntity(sessionBase);
			entity.insertlog(data);
			entity.commit();
			return true;
		} catch (PersistenceException e) {
			if (entity != null) {
				try {
					entity.rollback();
				} catch (PersistenceException e1) {
					throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e1.getMessage());
				}
			}
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());

		}
	}

}
