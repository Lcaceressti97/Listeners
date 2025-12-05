package hn.com.tigo.digital.supermarket.vmpremiumservices.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.anulacionespremium.dto.AnulacionesPremiumDto;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;

import hn.com.tigo.digital.supermarket.utils.UtilJpa;
import hn.com.tigo.digital.supermarket.vmpremiumservices.dto.VmPremiumServicesDTo;

public class VmPremiumServicesEntity {

	private EntityManager em;

	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}

	public VmPremiumServicesDTo selectOfferId(String sql) throws Exception {

		VmPremiumServicesDTo mapObject = new VmPremiumServicesDTo();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {

					mapObject.setId(Long.parseLong(objects[0].toString()));
					mapObject.setName(UtilJpa.isNull(objects[1], "").toString());

				}

			}

		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return mapObject;
	}

	

}
