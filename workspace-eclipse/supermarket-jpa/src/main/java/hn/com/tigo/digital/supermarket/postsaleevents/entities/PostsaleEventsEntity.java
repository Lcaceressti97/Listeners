package hn.com.tigo.digital.supermarket.postsaleevents.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;


import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.postsaleevents.dto.PostsaleEventsDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;

public class PostsaleEventsEntity {
	
	private EntityManager em;
	
	
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	
	public List<PostsaleEventsDto> selectProductPostSale(String sql) throws Exception {
		List<PostsaleEventsDto> list = new ArrayList<>();
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					
					PostsaleEventsDto mapObject = new PostsaleEventsDto();
					
					mapObject.setId(Long.parseLong(objects[0].toString()));
					mapObject.setTipo(UtilJpa.isNull(objects[1], "").toString());
					mapObject.setMotivo(UtilJpa.isNull(objects[2], "").toString());
					mapObject.setCliente(Long.parseLong(objects[3].toString()));
					mapObject.setServicio(UtilJpa.isNull(objects[4], "").toString());
					mapObject.setUti(UtilJpa.isNull(objects[5], "").toString());
					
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
	
	
	public int updatePostSalesEvent(String sql) {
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
