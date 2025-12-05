package hn.com.tigo.digital.supermarket.dual.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.dual.dto.DualDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;
import hn.com.tigo.digital.supermarket.venservicioactivo.dto.VenServicioClienteDto;

public class Dual {

	

	private EntityManager em;

	/**
	 * Conexion a base de datos
	 * 
	 * @param persistenceUnitName
	 */
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}

	
	public String selectIsVerimatrix(String sql) throws Exception {
		String dual = null;
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			Object result = query.getSingleResult();
			dual = UtilJpa.isNull(result, "").toString();

		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return dual;
	}
}
