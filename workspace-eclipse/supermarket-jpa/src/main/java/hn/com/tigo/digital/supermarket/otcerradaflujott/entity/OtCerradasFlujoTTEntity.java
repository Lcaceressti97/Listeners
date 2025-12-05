package hn.com.tigo.digital.supermarket.otcerradaflujott.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.otcerradaflujott.dto.OtCerradasFlujoTTDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;

public class OtCerradasFlujoTTEntity {

	
	private EntityManager em;
	
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	
	public List<OtCerradasFlujoTTDto> selectTransactionPendig(String sql) throws Exception {
		List<OtCerradasFlujoTTDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					OtCerradasFlujoTTDto mapObject = new OtCerradasFlujoTTDto();
					mapObject.setId(Long.parseLong(objects[0].toString()));
					mapObject.setHilo(Integer.parseInt(objects[1].toString()));
					mapObject.setOt(UtilJpa.isNull(objects[2], "").toString());
					mapObject.setCliente(Long.parseLong(objects[3].toString()));
					mapObject.setServicio(UtilJpa.isNull(objects[4], "").toString());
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
