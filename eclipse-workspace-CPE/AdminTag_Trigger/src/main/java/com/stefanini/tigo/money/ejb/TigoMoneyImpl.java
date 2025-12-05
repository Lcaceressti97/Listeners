package com.stefanini.tigo.money.ejb;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import com.stefanini.tigo.money.entities.Event;
import com.stefanini.tigo.money.entities.Product;
import com.stefanini.tigo.money.entities.Rule;
import com.stefanini.tigo.money.entities.RulesConfiguration;
import com.stefanini.tigo.money.entities.TagTriggerConfiguration;
import com.stefanini.tigo.money.util.JPA;

@Stateless(name = "TigoMoneyImpl", mappedName = "TigoMoneyImpl")
public class TigoMoneyImpl implements TigoMoneyLocal, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@PersistenceContext(unitName = "TigoMoney")
	private EntityManager em;

	// EntityManager em = null;

	public TigoMoneyImpl() {

	}

	public List<Product> obtenerProductos() {
		
		em = JPA.getEntityManager();
		TypedQuery<Product> query = em.createNamedQuery("Product.findAll",
				Product.class);
		JPA.closeEntityManager(em);

	
		return query.getResultList();
	}

	public List<Event> obtenerEvento() {
		
		em = JPA.getEntityManager();
		TypedQuery<Event> query = em.createNamedQuery("Event.findAll",
				Event.class);
		JPA.closeEntityManager(em);

		
		return query.getResultList();
	}

	public List<TagTriggerConfiguration> obtenerListaTTConfiguration(
			String nombreEvento) {

	
		em = JPA.getEntityManager();
		TypedQuery<TagTriggerConfiguration> query = em.createNamedQuery(
				"TagTriggerConfiguration.findAll",
				TagTriggerConfiguration.class);

		List<TagTriggerConfiguration> ttListAll;
		List<TagTriggerConfiguration> ttList = new ArrayList<TagTriggerConfiguration>();

		try {
			ttListAll = query.getResultList();
			// if (!ttListAll.isEmpty()){

			for (TagTriggerConfiguration tt : ttListAll) {
				if (tt.getConfigurationName().equals(nombreEvento.trim())) {
					ttList.add(tt);
				}

			}
			// } else{

			// }

		} catch (Exception e) {
			ttList = new ArrayList<TagTriggerConfiguration>();
		} finally {
			JPA.getEntityManager().close();
		}

		return ttList;

	}

	public boolean addConfiguration(TagTriggerConfiguration configuration) {
		
		boolean respuesta = false;
		try {
			if (configuration != null) {
				EntityManager emC = null;
			
				emC = JPA.getEntityManager();
				emC.getTransaction().begin();
				javax.persistence.Query qry = emC
						.createNativeQuery("Insert into TAG_TRIGGER_CONFIGURATION (CONFIGURATION_ID, CONFIGURATION_NAME, PREVIOUS_MESSAGE, ACTIVE, FINAL_MESSAGE, AMOUNT, MSISDN_PDV, MSISDN_SENDER, PIN, EXPIRATION_DAYS, CONFIGURATION_TYPE, PRODUCT_ID, ERROR_MESSAGE)"
								+ " VALUES(TIGO_MONEY.SEQ_TTCONFIGURATION.nextval,?,?,?,?,?,?,?,?,?,?,?,?)");
				qry.setParameter(1, configuration.getConfigurationName());
				qry.setParameter(2, configuration.getPreviousMessage());
				qry.setParameter(3, configuration.getActive());
				qry.setParameter(4, configuration.getFinalMessage());
				qry.setParameter(5, configuration.getAmount());
				qry.setParameter(6, configuration.getMsisdnPdv());
				qry.setParameter(7, configuration.getMsisdnSender());
				qry.setParameter(8, configuration.getPin());
				qry.setParameter(9, configuration.getExpirationDays());
				qry.setParameter(10, configuration.getConfigurationType());
				qry.setParameter(11, configuration.getProductId());
				qry.setParameter(12, configuration.getErrorMessage());
				qry.executeUpdate();
			
				emC.getTransaction().commit();
				
				JPA.closeEntityManager(emC);
				respuesta = true;
			} else {
				respuesta = false;
			}

		} catch (Exception e) {
		
			respuesta = false;
		}
		return respuesta;

	}

	public boolean updateConfig(TagTriggerConfiguration configuration) {
		boolean respuesta = false;
	
		try {
			if (configuration != null) {
				em.getTransaction().begin();
				em.merge(configuration);
				em.getTransaction().commit();
				em.close();
				respuesta = true;
			} else {
				respuesta = false;
			}

		} catch (Exception e) {
			respuesta = false;
		}

		return respuesta;
	}

	public List<Rule> obtenerListaReglas(String nombreRegla) {

		em = JPA.getEntityManager();
		TypedQuery<Rule> query = em
				.createNamedQuery("Rule.findAll", Rule.class);

		List<Rule> ruleListAll;
		List<Rule> ruleList = new ArrayList<Rule>();

		try {
			ruleListAll = query.getResultList();
			// if (!ttListAll.isEmpty()){

			for (Rule rule : ruleListAll) {
				if (rule.getDescription().equals(nombreRegla.trim())) {
					ruleList.add(rule);
				}

			}
			// } else{

			// }

		} catch (Exception e) {
			ruleList = new ArrayList<Rule>();
		} finally {
			JPA.getEntityManager().close();
		}

		return ruleList;

	}

	public boolean addRule(Rule rule) {
		boolean respuesta = false;
		try {
			

			if (rule != null) {
				EntityManager emC = null;				
				emC = JPA.getEntityManager();
				emC.getTransaction().begin();
				javax.persistence.Query qry = emC
						.createNativeQuery("Insert into RULES (RULE_ID,DESCRIPTION,TYPE,ACTIVE,VALIDATION_QUERY,QUERY_RESULT,DATASOURCE)"
								+ " VALUES(TIGO_MONEY.SEQ_RULE.nextval,?,?,?,?,?,?)");
				qry.setParameter(1, rule.getDescription());
				qry.setParameter(2, rule.getType());
				qry.setParameter(3, rule.getActive());
				qry.setParameter(4, rule.getValidationQuery());
				qry.setParameter(5, rule.getQueryResult());
				qry.setParameter(6, rule.getDatasource());

				qry.executeUpdate();			
				emC.getTransaction().commit();				
				JPA.closeEntityManager(emC);
				respuesta = true;
			} else {
				respuesta = false;
			}

		} catch (Exception e) {			
			respuesta = false;
		}
		return respuesta;
	}

	public boolean updateRule(Rule rule) {
		boolean respuesta = false;		
		try {
			if (rule != null) {
				em.getTransaction().begin();
				em.merge(rule);
				em.getTransaction().commit();
				em.close();
				respuesta = true;
			} else {
				respuesta = false;
			}

		} catch (Exception e) {
			respuesta = false;
		}

		return respuesta;
	}

	public List<TagTriggerConfiguration> obtenerListaAsociarEventos() {
		
		
		TypedQuery<TagTriggerConfiguration> query = em.createNamedQuery(
				"TagTriggerConfiguration.findAll",
				TagTriggerConfiguration.class);
		return query.getResultList();
	}

	public List<Rule> obtenerListaAsociarRegla() {
		TypedQuery<Rule> query = em.createNamedQuery("Rule.findAll",
				Rule.class);

		return query.getResultList();
	}
	
	
	public List<RulesConfiguration> obtenerListaRulesConfig(int configId, int reglaId) {
		
			
		TypedQuery<RulesConfiguration> query = em.createNamedQuery("RulesConfiguration.findAll",RulesConfiguration.class);
		query.setParameter("configurationId", configId);
		query.setParameter("ruleId", reglaId);
		return query.getResultList();
	}

	public boolean asociaEventoRegla(int configId, int reglaId) {
		boolean respuesta = false;
		try {
			if (configId > 0 && reglaId>0 ) {
				EntityManager emC = null;				
				emC = JPA.getEntityManager();
				emC.getTransaction().begin();
				javax.persistence.Query qry = emC
						.createNativeQuery("Insert into RULES_CONFIGURATION (CONFIGURATION_ID, RULE_ID)"
								+ " VALUES(?,?)");
				qry.setParameter(1, configId);
				qry.setParameter(2, reglaId);			
				qry.executeUpdate();			
				emC.getTransaction().commit();				
				JPA.closeEntityManager(emC);
				respuesta = true;
			} else {
				respuesta = false;
			}

		} catch (Exception e) {			
			respuesta = false;
		}
		return respuesta;

	}

	public List<Event> obtenerListaEventos() {
		TypedQuery<Event> query = em.createNamedQuery("Event.findAll",
				Event.class);
		return query.getResultList();
	}

	public List<Product> obtenerListaProductos() {
		TypedQuery<Product> query = em.createNamedQuery("Product.findAll",
				Product.class);
		return query.getResultList();
	}

	public List<TagTriggerConfiguration> obtenerListaCompletaTTConfiguration() {
		em = JPA.getEntityManager();
		TypedQuery<TagTriggerConfiguration> query = em.createNamedQuery(
				"TagTriggerConfiguration.findAll",
				TagTriggerConfiguration.class);

		List<TagTriggerConfiguration> ttListAll;

		try {
			ttListAll = query.getResultList();	
		} catch (Exception e) {
			ttListAll = new ArrayList<TagTriggerConfiguration>();
		} finally {
			JPA.getEntityManager().close();
		}

		return ttListAll;
	}
}
