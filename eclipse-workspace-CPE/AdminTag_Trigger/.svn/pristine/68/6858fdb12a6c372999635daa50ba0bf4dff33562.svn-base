package com.stefanini.tigo.money.ejb;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;


import javax.persistence.Query;

import com.stefanini.tigo.money.entities.Usuario;

@Stateless
public class UsuarioEJB {
	@PersistenceContext (unitName="TigoMoney")
	private EntityManager em;
	
	@SuppressWarnings("unchecked")
	public List<Usuario> findUsuarios(){
		Query query = em.createNamedQuery("findAllUsers", Usuario.class);
		return query.getResultList();
	}
	
	public Usuario addNewUsuario(Usuario usu){
		em.persist(usu);
		return usu;
	}
}
