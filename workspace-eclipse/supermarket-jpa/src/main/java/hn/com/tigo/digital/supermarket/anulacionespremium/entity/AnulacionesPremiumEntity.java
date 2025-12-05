package hn.com.tigo.digital.supermarket.anulacionespremium.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.anulacionespremium.dto.AnulacionesPremiumDto;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;

public class AnulacionesPremiumEntity {
	
	private EntityManager em;

	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}

	
	public List<AnulacionesPremiumDto> selectAnulacionesPremium(String sql) throws Exception {

		List<AnulacionesPremiumDto> result = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					AnulacionesPremiumDto mapObject = new AnulacionesPremiumDto();
					
					mapObject.setId(Integer.parseInt(objects[0].toString()));
					mapObject.setCliente(Integer.parseInt(objects[1].toString()));
					mapObject.setServicio(UtilJpa.isNull(objects[2], "").toString());
					mapObject.setPromocion(UtilJpa.isNull(objects[3], "").toString());
					mapObject.setFechaAnulacion(UtilJpa.isNull(objects[4], "").toString());
					mapObject.setHilo(Integer.parseInt(objects[5].toString()));
					mapObject.setEstado(UtilJpa.isNull(objects[6], "").toString());
					mapObject.setOfferId(Integer.parseInt(objects[7].toString()));
					mapObject.setName(UtilJpa.isNull(objects[8], "").toString());
					
					result.add(mapObject);

				}

			}

		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return result;
	}
	
	public int updateAnulacionesPremium(String sql) {
		int rows = 0;
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			if (!em.getTransaction().isActive())
				em.getTransaction().begin();
			rows = query.executeUpdate();
			em.getTransaction().commit();

		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}

		return rows;
	}
}
