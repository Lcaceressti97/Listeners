package hn.com.tigo.digital.supermarket.aprointraway.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.Query;
import javax.persistence.StoredProcedureQuery;

import hn.com.tigo.digital.supermarket.aprointraway.dto.AproIntrawayDto;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;
import hn.com.tigo.digital.supermarket.venservicioactivo.dto.VenServicioClienteDto;


public class AproIntrawayEntity {

private EntityManager em;

	
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	public int insertAprovIntraway(String sql) {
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
	
	public int updateAprovIntraway(String sql) {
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
	public List<AproIntrawayDto> selectProductIntraway(String sql) throws Exception {
		List<AproIntrawayDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					AproIntrawayDto mapObject = new AproIntrawayDto();
					mapObject.setId(Integer.parseInt(objects[0].toString()));
					mapObject.setHilo(Integer.parseInt(objects[1].toString()));
					mapObject.setTransactionId(UtilJpa.isNull(objects[2], "").toString());
					mapObject.setCliente(Integer.parseInt(objects[3].toString()));
					mapObject.setActivo(Integer.parseInt(objects[4].toString()));
					mapObject.setAccion(UtilJpa.isNull(objects[5], "").toString());
					mapObject.setPaqueteCod(UtilJpa.isNull(objects[6], "").toString());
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
