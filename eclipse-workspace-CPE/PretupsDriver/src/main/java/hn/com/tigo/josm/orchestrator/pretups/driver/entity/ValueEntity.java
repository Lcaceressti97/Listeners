package hn.com.tigo.josm.orchestrator.pretups.driver.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.orchestrator.pretups.driver.dto.ValueDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * The class ValueEntity contains the <Usage of this class> for PretupsDriver
 * project.
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Sep 19, 2016
 */
public class ValueEntity extends EntityBase<ValueDTO> {
	
	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(ValueEntity.class);

	/** The _core select. */
	private String _coreSelect;

	/**
	 * Instantiates a new value entity.
	 *
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public ValueEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "Select <SEQUENCE>.nextval as value from dual ";
	}

	/**
	 * Fill the ValueDTO list from database query including sequences result set.
	 * 
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected final ArrayList<ValueDTO> fillList(ResultSet result) throws PersistenceException {

		final ArrayList<ValueDTO> lista = new ArrayList<ValueDTO>();
		try {
			while (result.next()) {
				final ValueDTO dto = new ValueDTO();
				dto.setValue(result.getLong("value"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	/**
	 * Select a sequence generic value.
	 *
	 * @param name
	 *            the name of the sequence.
	 * @return the value dto with the sequence value returned from database.
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public final ValueDTO selectByValue(final String name) throws PersistenceException {
		String sql = _coreSelect;
		sql = sql.replace("<SEQUENCE>", name);
		final List<ValueDTO> tempDTO = executeSelectStatement(sql);
		return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}
}
