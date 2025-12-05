package hn.com.tigo.digital.supermarket.vendesconexion.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;
import hn.com.tigo.digital.supermarket.vendesconexion.dto.VenDesconexionDto;
import hn.com.tigo.digital.supermarket.aprointraway.dto.AproIntrawayDto;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;

public class VenDesconexionEntity {
	
	
	private EntityManager em;

	
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	
	public Integer selectDesconectionBase(String sql) {
		Integer total = null;
		Query query = null;

		try {
			query = em.createNativeQuery(sql);

			Object result = query.getSingleResult();
			total = Integer.parseInt(result.toString());


		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return total;

	}
	
	public Integer selectReconectionBase(String sql) {
		Integer total = null;
		Query query = null;

		try {
			query = em.createNativeQuery(sql);

			Object result = query.getSingleResult();
			if(result != null) {
				total = Integer.parseInt(result.toString());
			}


		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return total;

	}
	
	public int updateParameter(String sql) {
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
	
	public List<VenDesconexionDto> selectObtenerConexiones(String sql) throws Exception {
		List<VenDesconexionDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					VenDesconexionDto mapObject = new VenDesconexionDto();
					mapObject.setDesconexion(Long.parseLong(objects[0].toString()));
					mapObject.setCliente(Long.parseLong(objects[1].toString()));
					mapObject.setFechareg(UtilJpa.isNull(objects[2], "").toString());
					
					mapObject.setNumServicion(Long.parseLong(objects[3].toString()));
					mapObject.setServicio(UtilJpa.isNull(objects[4], "").toString());
					mapObject.setTipo(UtilJpa.isNull(objects[5], "").toString());
					mapObject.setFechaReal(UtilJpa.isNull(objects[6], "").toString());
					mapObject.setFechaReco(UtilJpa.isNull(objects[7], "").toString());
					mapObject.setOt(Long.parseLong(objects[8].toString()));
					mapObject.setUsuarioCrea(UtilJpa.isNull(objects[9], "").toString());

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
	
	public List<VenDesconexionDto> selectObtenerReconexiones(String sql) throws Exception {
		List<VenDesconexionDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					VenDesconexionDto mapObject = new VenDesconexionDto();
					mapObject.setDesconexion(Long.parseLong(objects[0].toString()));
					mapObject.setCliente(Long.parseLong(objects[1].toString()));
					mapObject.setFechareg(UtilJpa.isNull(objects[2], "").toString());
					
					mapObject.setNumServicion(Long.parseLong(objects[3].toString()));
					mapObject.setServicio(UtilJpa.isNull(objects[4], "").toString());
					mapObject.setTipo(UtilJpa.isNull(objects[5], "").toString());
					mapObject.setFechaReal(UtilJpa.isNull(objects[6], "").toString());
					mapObject.setFechaReco(UtilJpa.isNull(objects[7], "").toString());
					mapObject.setOt(Long.parseLong(objects[8].toString()));
					mapObject.setUsuarioCrea(UtilJpa.isNull(objects[9], "").toString());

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
