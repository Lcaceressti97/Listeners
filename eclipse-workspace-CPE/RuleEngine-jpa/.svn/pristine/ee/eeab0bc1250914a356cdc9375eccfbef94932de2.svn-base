package hn.com.tigo.josm.rule.jpa;

import hn.com.tigo.josm.common.data.AbstractCrudService;
import hn.com.tigo.josm.common.interfaces.CrudServiceLocal;
import hn.com.tigo.josm.common.interfaces.CrudServiceRemote;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class RuleEngineCrudService extends AbstractCrudService implements CrudServiceLocal, CrudServiceRemote {

	@PersistenceContext(name = "RuleEngine-jpa")
	private EntityManager entityManager;
	
	@Override
	public EntityManager getEntityManager() {
		return entityManager;
	}

}
