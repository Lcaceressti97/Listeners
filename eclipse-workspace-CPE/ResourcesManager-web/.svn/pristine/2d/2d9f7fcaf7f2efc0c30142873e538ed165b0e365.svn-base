package com.millicom.rm.web.beans.handler;


import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.millicom.rm.api.util.Constants;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;



/**
 * Clase que contiene metodos utilitarios para validar permisos sobre recursos de la aplicacion
 * 
 * @author gquinones
 *
 */
@ManagedBean(name = "handlerPermissions")
@SessionScoped
public class HandlerPermissions implements Serializable{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private String currentActionMenu;
	
	/**
	 * 
	 */
	private Set<String> userPermissions;
	
	/**
	 * 
	 */
	private static List<String> exceptions = Arrays.asList("CHANGE_PASSWORD");
		
	
	/**
	 * Metodo que valida si la pagina actual permite realizar la operacion guardar.
	 * 
	 * @return True-> Si la accion es permitida, False si la accion no es permitida
	 */
	@SuppressWarnings("unchecked")
	public Boolean allowSave(){
		
		currentActionMenu = (String)FacesUtil.getSessionVariable(SessionVariable.CURRENT_ACTION_MENU);
		userPermissions = (Set<String>)FacesUtil.getSessionVariable(SessionVariable.USER_PERMISSIONS);
		
		//Si es una excepcion de seguridad, se retorna verdadero
		if(isException(currentActionMenu)){
			return Boolean.TRUE;
		}else{
			return userPermissions.contains(currentActionMenu + Constants.SUFFIX_INSERT);
		}
	}	

	/**
	 * Metodo que valida si la pagina actual permite realizar la operacion editar.
	 * 
	 * @return True-> Si la accion es permitida, False si la accion no es permitida
	 */
	@SuppressWarnings("unchecked")
	public Boolean allowEdit(){
		
		currentActionMenu = (String)FacesUtil.getSessionVariable(SessionVariable.CURRENT_ACTION_MENU);
		userPermissions = (Set<String>)FacesUtil.getSessionVariable(SessionVariable.USER_PERMISSIONS);
		
		//Si es una excepcion de seguridad, se retorna verdadero
		if(isException(currentActionMenu)){
			return Boolean.TRUE;
		}else{
			return userPermissions.contains(currentActionMenu + Constants.SUFFIX_MODIFY);
		}
	}
	
	/**
	 * Metodo que valida si la pagina actual permite realizar la operacion eliminar.
	 * 
	 * @return True-> Si la accion es permitida, False si la accion no es permitida
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public Boolean allowDelete(){
		
		currentActionMenu = (String)FacesUtil.getSessionVariable(SessionVariable.CURRENT_ACTION_MENU);
		userPermissions = (Set<String>)FacesUtil.getSessionVariable(SessionVariable.USER_PERMISSIONS);
		
		//Si es una excepcion de seguridad, se retorna verdadero
		if(isException(currentActionMenu)){
			return Boolean.TRUE;
		}else{
			return userPermissions.contains(currentActionMenu + Constants.SUFFIX_DELETE);
		}
	}
	
	/**
	 * Metodo que valida si la pagina actual permite realizar consultas.
	 * 
	 * @return True-> Si la accion es permitida, False si la accion no es permitida
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public Boolean allowSearch(){
		
		currentActionMenu = (String)FacesUtil.getSessionVariable(SessionVariable.CURRENT_ACTION_MENU);
		userPermissions = (Set<String>)FacesUtil.getSessionVariable(SessionVariable.USER_PERMISSIONS);
		
		//Si es una excepcion de seguridad, se retorna verdadero
		if(isException(currentActionMenu)){
			return Boolean.TRUE;
		}else{
			return userPermissions.contains(currentActionMenu + Constants.SUFFIX_SEARCH);
		}
	}
	
	/**
	 * Metodo que valida si la pagina actual permite realizar la operacion enviada como parametro.
	 * 
	 * @return True-> Si la accion es permitida, False si la accion no es permitida
	 * 
	 * @param operacion
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public Boolean allowOperation(String operacion){
		
		currentActionMenu = (String)FacesUtil.getSessionVariable(SessionVariable.CURRENT_ACTION_MENU);
		userPermissions = (Set<String>)FacesUtil.getSessionVariable(SessionVariable.USER_PERMISSIONS);
		
		//Si es una excepcion de seguridad, se retorna verdadero
		if(isException(operacion)){
			return Boolean.TRUE;
		}else{
			return userPermissions.contains(operacion);
		}
	}
	
	/**
	 * @return
	 */
	public String getCurrentActionMenu() {
		return currentActionMenu;
	}
	
	/**
	 * Metodo que valida si una accion, debe ser considerada como una excepcion de validacion de seguridad.
	 * 
	 * @param accion
	 * @return
	 */
	private Boolean isException(String action){
		return exceptions.contains(action);
	}

}
