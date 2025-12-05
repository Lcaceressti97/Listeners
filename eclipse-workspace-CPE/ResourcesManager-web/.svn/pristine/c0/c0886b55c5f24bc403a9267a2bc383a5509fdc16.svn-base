package com.millicom.rm.web.beans.security.auth;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.security.auth.login.LoginContext;
import javax.security.auth.login.LoginException;

import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.DefaultSubMenu;
import org.primefaces.model.menu.MenuModel;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.security.Menu;
import com.millicom.rm.entity.security.ModuleSystem;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.auth.LoginCallbackHandler;
import com.millicom.rm.web.auth.LoginModuleConfig;
import com.millicom.rm.web.sort.SortSubMenu;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * @author gquinones
 *
 */
@ManagedBean(name = "loginView")
@SessionScoped
public class LoginView implements Serializable{

	private static final String TIME_ZONE_PARAM_NAME = "TIME_ZONE";

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(LoginView.class);

	/**
	 * 
	 */
	private static final String PROPERTY_LOGIN = "java.security.auth.login.config";

	/**
	 * 
	 */
	private static final String FILE_CONFIG_JAAS = "jaas.config";
	
	/**
	 * 
	 */
	private static final String OUTCOME_LOGGED_IN = "loggedIn";
	
	/**
	 * 
	 */
	private static final String OUTCOME_LOGOUT = "logout";

	/**
	 * 
	 */
	private String username;

	/**
	 * 
	 */
	private String pass;
	
	
	/**
	 * 
	 */
	private LoginContext lc;
	
	
	/**
	 * 
	 */
	private MenuModel menuModel;

	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	public String login() {

		System.setProperty(PROPERTY_LOGIN, FILE_CONFIG_JAAS);

		try {
			
			LoginModuleConfig loginConfig = new LoginModuleConfig();
			
			lc = new LoginContext("LoginModule", null,
					new LoginCallbackHandler(username, pass), loginConfig);
			lc.login();
			
			addTimeZoneToSession();
			
			Set<String> permissions = (Set<String>)FacesUtil.getSessionVariable(SessionVariable.USER_PERMISSIONS);
			
			if(permissions == null){
				FacesMessages.printMessage(null, KeyMessages.WARN_USER_WITHOUT_PERMISSION, FacesMessage.SEVERITY_ERROR);
				return null;
			}
			
			buildMenu(permissions);	
			
			return	OUTCOME_LOGGED_IN;
			
		} catch (LoginException e) {
			logger.error("Authentication failed login(actionEvent)", e);
			FacesMessages.printMessage(null, e.getMessage(), FacesMessage.SEVERITY_ERROR);
		} catch (Exception e) {
			logger.error("Error...", e);
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
		}
		
		return null;
	}

	private void addTimeZoneToSession() {
		String timeZone = HandlerLookupEjb.getSystemParameterManager().getSystemParameterStringValue(EnumSystemParameterName.TIME_ZONE, 
				TimeZone.getDefault().getDisplayName());
		
		FacesUtil.setVariableSesion(TIME_ZONE_PARAM_NAME, timeZone);
	}
	
	/**
	 * @param actionEvent
	 * @return
	 */
	public String logout() {

		try {
			if(lc != null){
				lc.logout();
			}		
		} catch (LoginException e) {
			logger.error("Logout failed logout(actionEvent)", e);
			FacesMessages.printMessage(null, e.getMessage(), FacesMessage.SEVERITY_ERROR);
		}
		
		return OUTCOME_LOGOUT;
	}
	
	/**
	 * @param actionEvent
	 * @return
	 */
	public String logoutSessionTimeOut() {
		logout();
		FacesUtil.redirect("login.xhtml");
		return OUTCOME_LOGOUT;
	}
	
	/**
	 * @param permissions
	 * @throws BasePersistenceException
	 */
	private void buildMenu(Set<String> permissions) throws BasePersistenceException{
		
		List<Menu> menus;
		
		try {
			menus = HandlerLookupEjb.getMenuManager().getMenus();
		} catch (BasePersistenceException e) {
			logger.error("Error getting the list of menus");
			throw e;
		}
		
		Map<ModuleSystem, DefaultSubMenu> mapModules = new HashMap<ModuleSystem, DefaultSubMenu>();
		
		for(Menu menu: menus){	
			
			DefaultSubMenu submenu = null;
			
			if(mapModules.get(menu.getModule()) == null){
				submenu = new DefaultSubMenu(MessagesProperties.getProperty(menu.getModule().getCodeMessage()));	
				mapModules.put(menu.getModule(), submenu);
			}else{
				submenu = mapModules.get(menu.getModule());
			}
			
			if(menu.getAction() != null && permissions.contains(menu.getAction().getName())){					
				DefaultMenuItem item = new DefaultMenuItem();
				item.setCommand(Constants.METHOD_EXPRESSSION_MENU);
				item.setAjax(Boolean.TRUE);
		        item.setIcon("default");
		        item.setUpdate("@all");
		        item.setValue(MessagesProperties.getProperty(menu.getAction().getCodeMessage()));
		        item.setOnstart("showBlockUI();");
		        item.setOncomplete("hideBlockUI();");
		        item.setParam(Constants.PARAM_CURRENT_ACTION, menu.getAction().getName());
		        submenu.addElement(item);
			}

		}			
		
		if(!mapModules.isEmpty()){
			
			menuModel = new DefaultMenuModel();
			
			List<DefaultSubMenu> listSubMenu = new ArrayList<DefaultSubMenu>(mapModules.values());
			
			Collections.sort(listSubMenu, new SortSubMenu());
			
			for(DefaultSubMenu submenu: listSubMenu){
				menuModel.addElement(submenu);
			}
		}
	}

	/**
	 * @return
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * @param username
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * @return
	 */
	public String getPass() {
		return pass;
	}

	/**
	 * @param pass
	 */
	public void setPass(String pass) {
		this.pass = pass;
	}

	/**
	 * @return
	 */
	public MenuModel getMenuModel() {
		return menuModel;
	}

	/**
	 * @param menuModel
	 */
	public void setMenuModel(MenuModel menuModel) {
		this.menuModel = menuModel;
	}
}
