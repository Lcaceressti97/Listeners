package com.stefanini.tigo.money.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPA {

	/**
	  * @return The entityManager associated to the Persistence Unit TigoMoney
	  */
	 public static EntityManager getEntityManager() {
		
	  EntityManagerFactory emf = Persistence
	    .createEntityManagerFactory("TigoMoney");

	  EntityManager em = emf.createEntityManager();
	  return em;
	 }
	 
	 /**
	  * @param name
	  *            of the persistence unit who wants to retrieve a EntityManager
	  * @return The entityManager associated to the Persistence Unit TigoMoney
	  */
	 public static EntityManager getEntityManager(final String name) {
	  EntityManagerFactory emf = Persistence.createEntityManagerFactory(name);
	  EntityManager em = emf.createEntityManager();
	  return em;
	 }
	 
	 /**
	  * @param em
	  *            the EM to close
	  */
	 public static void closeEntityManager(final EntityManager em) {
	  if (em != null && em.isOpen()) {
	   if (!em.getTransaction().isActive() || em.getTransaction() == null) {
	    em.clear();
	   } else {
	    em.getTransaction().commit();
	    em.close();
	   }
	  }
	 }
	 
}
