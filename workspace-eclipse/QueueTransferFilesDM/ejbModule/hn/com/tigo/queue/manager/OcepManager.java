package hn.com.tigo.queue.manager;

import java.util.HashMap;

import javax.sql.DataSource;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.queue.entity.ParametersEntity;

public class OcepManager extends SessionBase {

	public OcepManager(final DataSource dataSource) throws PersistenceException {
        super(dataSource);
	}
	
    public HashMap<String, String> listAllParam() throws PersistenceException {
        ParametersEntity entity = null;
        try {
            entity = new ParametersEntity(this);
            HashMap<String, String> response = entity.listAllParam();
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());
        }
    }
}