package hn.com.tigo.digital.supermarket.venservicioactivo.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.eventnotification.dto.TransactionTypeDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;
import hn.com.tigo.digital.supermarket.venservicioactivo.dto.VenServicioClienteDto;

public class VenServicioClienteEntity {


	private EntityManager em;

	
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}

	
	public List<VenServicioClienteDto> selectActive(String sql) throws Exception {
		List<VenServicioClienteDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					VenServicioClienteDto mapObject = new VenServicioClienteDto();
					mapObject.setActivo(Integer.parseInt(objects[0].toString()));
					mapObject.setPaqueteCod(UtilJpa.isNull(objects[1], "").toString());
					list.add(mapObject);

				}

			}

		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return list;
	}
}
