package hn.com.tigo.digital.supermarket.eventnotification.entities;


import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.eventnotification.dto.TbServerDto;

public class TbServerEntity {

	private EntityManager em;

	/**
	 * 
	 */
	public TbServerEntity() {
		// No lleva logica
	}

	/**
	 * Conexion a base de datos
	 * 
	 * @param persistenceUnitName
	 */
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}

	public List<TbServerDto> selectServerMap(String sql, String enviroment, String serverName, String port) {
		List<TbServerDto> dtosReturn = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			query.setParameter(1, enviroment);
			query.setParameter(2, serverName);
			query.setParameter(3, port);
			@SuppressWarnings("unchecked")
			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					TbServerDto dtoReturn = new TbServerDto();
					dtoReturn.setId(objects[0].toString());
					dtoReturn.setEnviroment(objects[1].toString());
					dtoReturn.setServer((objects[2].toString()));
					dtoReturn.setPort((objects[3].toString()));
					dtosReturn.add(dtoReturn);
				}
			}
		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return dtosReturn;
	}

}
