package com.millicom.rm.web.beans.handler;

import java.io.Serializable;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.event.ActionEvent;

import org.primefaces.event.MenuActionEvent;
import org.primefaces.model.menu.MenuItem;

import com.millicom.rm.api.util.Constants;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * @author gquinones
 *
 */
@ManagedBean(name = "handlerActionMenu")
@SessionScoped
public class HandlerActionMenu implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */
	private String currentActionMenu;

	
	/**
	 * @param event
	 */
	public String execute(ActionEvent event){	
		
		if(event instanceof MenuActionEvent){
			MenuItem menuItem = ((MenuActionEvent) event).getMenuItem();
			currentActionMenu = menuItem.getParams().get(Constants.PARAM_CURRENT_ACTION).get(0);
			FacesUtil.setVariableSesion(SessionVariable.CURRENT_ACTION_MENU, currentActionMenu);
		}		
		
		String currentManagedBean = (String)FacesUtil.getSessionVariable(SessionVariable.CURRENT_MANAGED_BEAN);
		
		if(currentManagedBean != null){
			FacesUtil.removeBean(currentManagedBean);			
		}
		
		return currentActionMenu;
	}

	/**
	 * @return
	 */
	public String getCurrentActionMenu() {
		return currentActionMenu;
	}

	/**
	 * @param currentActionMenu
	 */
	public void setCurrentActionMenu(String currentActionMenu) {
		this.currentActionMenu = currentActionMenu;
	}

}
