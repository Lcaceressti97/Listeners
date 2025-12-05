package com.stefanini.tigo.money.managedbeans;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

import com.stefanini.tigo.money.ejb.UsuarioEJB;
import com.stefanini.tigo.money.entities.Usuario;

@ManagedBean(name = "login")
public class LoginBean {
	
	@EJB
	private UsuarioEJB userEJB = new UsuarioEJB();
	private Usuario user = new Usuario();
	private List<Usuario> listaUsuarios= new ArrayList<Usuario>();
	
	public UsuarioEJB getUserEJB() {
		return userEJB;
	}

	public void setUserEJB(UsuarioEJB userEJB) {
		this.userEJB = userEJB;
	}

	public Usuario getUser() {
		return user;
	}

	public void setUser(Usuario user) {
		this.user = user;
	}

	public List<Usuario> getListaUsuarios() {
		return listaUsuarios;
	}

	public void setListaUsuarios(List<Usuario> listaUsuarios) {
		this.listaUsuarios = listaUsuarios;
	}
	
	public List<Usuario> getListUsuarios(){
		listaUsuarios = userEJB.findUsuarios();
		return listaUsuarios;
	}
	
	public String viewUser(){
		return "userList.xhtml";
	}
	
	public String addNewUsuario(){
		user = userEJB.addNewUsuario(user);
		listaUsuarios = userEJB.findUsuarios();
		return "listaUsuarios.xhtml";
		
	}
}
