package com.stefanini.tigo.money.managedbeans;

import java.awt.event.ActionEvent;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.stefanini.tigo.money.ejb.TigoMoneyLocal;
import com.stefanini.tigo.money.entities.Event;
import com.stefanini.tigo.money.entities.Product;
import com.stefanini.tigo.money.entities.Rule;
import com.stefanini.tigo.money.entities.RulesConfiguration;
import com.stefanini.tigo.money.entities.TagTriggerConfiguration;
import com.stefanini.tigo.money.util.EstadosConfiguracion;

@ManagedBean(name = "mbTigoMoney")
@ViewScoped

public class ManagedbeansTigoMoney implements Serializable {
	/**
	 * 
	 */	
	
	
	private static final long serialVersionUID = 1L;
	@EJB(name = "ejb/tigomoney")
	private TigoMoneyLocal tigoMoneyImpl;
	
	private String nombreEvento;
	private String nombreRegla;	
	private Rule rule = new Rule();
	private Event event = new Event();
	private TagTriggerConfiguration config = new TagTriggerConfiguration();
	private TagTriggerConfiguration eventConfig = new TagTriggerConfiguration();	

	private List<TagTriggerConfiguration> listaAsociarEventos = new ArrayList<TagTriggerConfiguration>();
	private List<TagTriggerConfiguration> listaTT = new ArrayList<TagTriggerConfiguration>();
	private List<RulesConfiguration> listaRulesConfig = new ArrayList<RulesConfiguration>();
	private List<Product> listaMostrarProductos = new ArrayList<Product>();
	private List<Event> listaMostrarEventos = new ArrayList<Event>();
	private List<Rule> listaAsociarReglas = new ArrayList<Rule>();	
	private List<Rule> listaReglas = new ArrayList<Rule>();	
	private List<Event> listaEventos;
	private EstadosConfiguracion[] estadosConfigList;
	
	
	private int reglaId;
	private int eventoId;
	private int configId;
	private boolean desactivarRegla;
	private String rConfigId;
	private String rRuleId;
	private String rProductId;
	private int productId;
	public int tempProdutId;
	public int tempEventoId;	


	public ManagedbeansTigoMoney() {		
	}

	public EstadosConfiguracion[] getEstadosConfigList() {
		estadosConfigList = new EstadosConfiguracion[2];
 		estadosConfigList[0] = new EstadosConfiguracion(new BigDecimal(0), "Desactivado");
 		estadosConfigList[1] = new EstadosConfiguracion(new BigDecimal(1), "Activado");
 		
 		return estadosConfigList;
	}

	public void setEstadosConfigList(EstadosConfiguracion[] estadosConfigList) {
		this.estadosConfigList = estadosConfigList;
	}
	
	public boolean isDesactivarRegla() {
		return desactivarRegla;
	}

	public void setDesactivarRegla(boolean desactivarRegla) {
		this.desactivarRegla = desactivarRegla;
	}

	public String getrProductId() {
		
		return rProductId;
	}

	public void setrProductId(String rProductId) {
		
		this.rProductId = rProductId;
	}

	public int getProductId() {
	
		return productId;
	}

	public void setProductId(int productId) {
		
		this.productId = productId;
		tempProdutId = productId;
		
	}

	public List<Product> getListaMostrarProductos() {
		listaMostrarProductos = tigoMoneyImpl.obtenerListaProductos();
		return listaMostrarProductos;
	}

	public void setListaMostrarProductos(List<Product> listaMostrarProductos) {
		this.listaMostrarProductos = listaMostrarProductos;
	}

	public List<Event> getListaMostrarEventos() {
		listaMostrarEventos = tigoMoneyImpl.obtenerListaEventos();
		return listaMostrarEventos;
	}

	public void setListaMostrarEventos(List<Event> listaMostrarEventos) {
		this.listaMostrarEventos = listaMostrarEventos;
	}

	public String getrRuleId() {
		return rRuleId;
	}

	public void setrRuleId(String rRuleId) {
		this.rRuleId = rRuleId;
	}

	public String getrConfigId() {
		return rConfigId;
	}

	public void setrConfigId(String rConfigId) {
		this.rConfigId = rConfigId;
	}

	public int getConfigId() {
		return configId;
	}

	public void setConfigId(int configId) {
		this.configId = configId;
	}

	public TagTriggerConfiguration getEventConfig() {
		return eventConfig;
	}

	public void setEventConfig(TagTriggerConfiguration eventConfig) {
		this.eventConfig = eventConfig;
	}

	public List<RulesConfiguration> getListaRulesConfig() {		
		return listaRulesConfig;
	}

	public void setListaRulesConfig(List<RulesConfiguration> listaRulesConfig) {
		this.listaRulesConfig = listaRulesConfig;
	}

	public List<Rule> getListaAsociarReglas() {
		listaAsociarReglas = tigoMoneyImpl.obtenerListaAsociarRegla();		
		return listaAsociarReglas;
	}

	public void setListaAsociarReglas(List<Rule> listaAsociarReglas) {
	
		this.listaAsociarReglas = listaAsociarReglas;
	}

	public List<TagTriggerConfiguration> getListaAsociarEventos() {
		listaAsociarEventos =tigoMoneyImpl.obtenerListaAsociarEventos();
		return listaAsociarEventos;
	}

	public void setListaAsociarEventos(List<TagTriggerConfiguration> listaAsociarEventos) {
		this.listaAsociarEventos = listaAsociarEventos;
	}

	public int getEventoId() {
		return eventoId;
	}

	public void setEventoId(int eventoId) {
		this.eventoId = eventoId;
		tempEventoId = eventoId;
	}

	public int getReglaId() {
		return reglaId;
	}

	public void setReglaId(int reglaId) {
		this.reglaId = reglaId;
	}

	public Rule getRule() {
		return rule;
	}

	public void setRule(Rule rule) {
		this.rule = rule;
	}

	public List<Rule> getListaReglas() {		
		if (nombreRegla != null) {
			listaReglas = tigoMoneyImpl.obtenerListaReglas(nombreRegla);

			BigDecimal configActiva = new BigDecimal("1");
			BigDecimal configDesactiva = new BigDecimal("0");

			for (Rule iRule : listaReglas) {
				if (iRule.getActive().equals(configActiva)) {
					desactivarRegla = false;
				}
				if (iRule.getActive().equals(configDesactiva)) {
					desactivarRegla = true;
				}

				if (iRule.getDescription().equals(nombreRegla)) {

					for (Event iEvent : listaMostrarEventos) {
						if (iRule.getType().equals(iEvent.getName())) {
							eventoId = iEvent.getEventId().intValue();
						}
					}

				}
			}

		}
		return listaReglas;
	}

	public void setListaReglas(List<Rule> listaReglas) {
		this.listaReglas = listaReglas;
	}

	public String getNombreRegla() {		
		return nombreRegla;
	}

	public void setNombreRegla(String nombreRegla) {
		this.nombreRegla = nombreRegla;
	}


	public TagTriggerConfiguration getConfig() {		
		
		if (listaTT != null) {	
			
			for (TagTriggerConfiguration iTTConfig : listaTT) {
				if (iTTConfig.getConfigurationName().equals(config.getConfigurationName())) {										
					
					for (Event iEvent : listaMostrarEventos) {
						if (iTTConfig.getConfigurationType().equals(
								iEvent.getName())) {
							eventoId = iEvent.getEventId().intValue();
						}
					}	
						
					for (Product iProducto : listaMostrarProductos) {
						Number evtId = iProducto.getProductid();
						BigDecimal dEventId = new BigDecimal(evtId.toString());	
						productId = iTTConfig.getProductId().intValue();
						if (iTTConfig.getProductId().equals(dEventId)) {							
							rProductId = iProducto.getProductname();							
							dEventId = null;
						}
					}
				}
			}
		}
		
		return config;
	}
	
	public void setConfig(TagTriggerConfiguration config) {
		this.config = config;
	}

	public String getNombreEvento() {
		return nombreEvento;
	}

	public void setNombreEvento(String nombreEvento) {
		this.nombreEvento = nombreEvento;
	}

	public Event getEvent() {
		return event;
	}
	

	public void setEvent(Event event) {
		this.event = event;
	}

	
	public List<Event> getListaEventos() {
	
		listaEventos = tigoMoneyImpl.obtenerEvento();
		return listaEventos;
	}

	public List<TagTriggerConfiguration> getListaTT() {
		
		
		if (nombreEvento != null || nombreEvento =="") {
			listaTT = tigoMoneyImpl.obtenerListaTTConfiguration(nombreEvento);


			if (listaTT != null) {
				for (TagTriggerConfiguration iTTConfig : listaTT) {
					if (iTTConfig.getConfigurationName().equals(nombreEvento)) {
						
						
						for (Event iEvent : listaMostrarEventos) {
							if (iTTConfig.getConfigurationType().equals(
									iEvent.getName())) {
								eventoId = iEvent.getEventId().intValue();
							}
						}	
							
						for (Product iProducto : listaMostrarProductos) {
							Number evtId = iProducto.getProductid();
							BigDecimal dEventId = new BigDecimal(evtId.toString());	
							productId = iTTConfig.getProductId().intValue();
							if (iTTConfig.getProductId().equals(dEventId)) {							
								rProductId = iProducto.getProductname();							
								dEventId = null;
							}
						}
					}
				}
			}
		}else{
			
			listaTT = tigoMoneyImpl.obtenerListaCompletaTTConfiguration();	
			
		}
		
		return listaTT;

	}

	public String viewUser() {
		return "userList.xhtml";
	}
	
	public void obtenerEventoNuevaConfiguracion(){
		
		Number evtId = eventoId;		
		BigDecimal dEventId = new BigDecimal(evtId.toString());		
		
		for (Event  iEventNC : listaMostrarEventos) {
			if(iEventNC.getEventId().equals(dEventId)){			
				config.setConfigurationType(iEventNC.getName());
				
			}
		}
	}
	
	public void obtenerProductoNuevaConfiguracion(){	
		BigDecimal valorProducId = new BigDecimal(productId);
		config.setProductId(valorProducId);
	}
	public void addNewConfiguration(ActionEvent actionEvent) {		
		
		String msg;
		BigDecimal numero = null;
		BigDecimal valueNuevo = new BigDecimal("1");
		config.setConfigurationId(numero);
		config.setActive(valueNuevo);
		obtenerEventoNuevaConfiguracion();
		obtenerProductoNuevaConfiguracion();
		
			if (tigoMoneyImpl.addConfiguration(config)) {
				msg = "Se creo correctamente La Configuracion";
				FacesMessage message = new FacesMessage(
						FacesMessage.SEVERITY_INFO, msg, null);
				FacesContext.getCurrentInstance().addMessage(null, message);
			} else {
				msg = "Error al crear La Configuracion";
				FacesMessage message = new FacesMessage(
						FacesMessage.SEVERITY_ERROR, msg, null);
				FacesContext.getCurrentInstance().addMessage(null, message);
			}
			config = new TagTriggerConfiguration();
		

	}

	
	public void addNewRule(ActionEvent actionEvent) {

		String msg;

		BigDecimal valueNuevo = new BigDecimal("1");
		rule.setRuleId(2);
		rule.setActive(valueNuevo);
		obtenerEventoNuevaRegla();
	
		if (tigoMoneyImpl.addRule(rule)) {
			msg = "Se creo correctamente La regla";
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO,
					msg, null);
			FacesContext.getCurrentInstance().addMessage(null, message);
		} else {
			msg = "Error al crear La regla";
			FacesMessage message = new FacesMessage(
					FacesMessage.SEVERITY_ERROR, msg, null);
			FacesContext.getCurrentInstance().addMessage(null, message);
		}
		config = new TagTriggerConfiguration();
	}
	
	public void obtenerEventoActualizarConfiguracion() {

		if (nombreEvento != null) {

			 obtenerEventoNuevaConfiguracion();
			 eventoActualizarConfiguracionNombreEvento();

		} else {
			Number evtId = tempEventoId;
			BigDecimal dEventId = new BigDecimal(evtId.toString());

			for (Event iEventNC : listaMostrarEventos) {
				if (iEventNC.getEventId().equals(dEventId)) {

					if (!config.getConfigurationType().equals(
							iEventNC.getName())) {

						config.setConfigurationType(iEventNC.getName());
					}

				}
			}
		}

	}
	
	public void eventoActualizarConfiguracionNombreEvento(){		
		Number evtId = tempEventoId;		
		BigDecimal dEventId = new BigDecimal(evtId.toString());		
		
		for (Event  iEventNC : listaMostrarEventos) {
			if(iEventNC.getEventId().equals(dEventId)){				
				config.setConfigurationType(iEventNC.getName());
			}
		}
	}

	public void obtenerProductoActualizarConfiguracion() {
		obtenerProductoNuevaConfiguracion();
		BigDecimal compararProdId = new BigDecimal(productId);
		if (config.getProductId().equals(compararProdId)) {
			if (tempProdutId!=0){
			BigDecimal prodId = new BigDecimal(tempProdutId);
			config.setProductId(prodId);
			}
		}
	}
	public void updateConfig(ActionEvent actionEvent) {
		String msg;
		
		
		if (config != null) {
			obtenerEventoActualizarConfiguracion();
			obtenerProductoActualizarConfiguracion();			
					
			if (tigoMoneyImpl.updateConfig(config)) {
				msg = "Se Actualizo correctamente la configuracion";
				FacesMessage message = new FacesMessage(
						FacesMessage.SEVERITY_INFO, msg, null);
				FacesContext.getCurrentInstance().addMessage(null, message);

			} else {
				msg = "Error al Actualizar la configuracion";
				FacesMessage message = new FacesMessage(
						FacesMessage.SEVERITY_ERROR, msg, null);
				FacesContext.getCurrentInstance().addMessage(null, message);
			}
		}

	}
	
	
	public void obtenerEventoNuevaRegla(){
		Number evtId = eventoId;
		BigDecimal dEventId = new BigDecimal(evtId.toString());		
		
		for (Event  iEventNR : listaMostrarEventos) {
			if(iEventNR.getEventId().equals(dEventId)){
				rule.setType(iEventNR.getName());								
			}
		}
	}
	
	public void obtenerEventoActualizarRegla(){
		obtenerEventoNuevaRegla();
	}
	
	public void updateRule(ActionEvent actionEvent) {
		String msg;		
		obtenerEventoActualizarRegla();

		if (rule != null) {
			if (tigoMoneyImpl.updateRule(rule)) {
				msg = "Se Actualizo correctamente la regla";
				FacesMessage message = new FacesMessage(
						FacesMessage.SEVERITY_INFO, msg, null);
				FacesContext.getCurrentInstance().addMessage(null, message);

			} else {
				msg = "Error al Actualizar la regla";
				FacesMessage message = new FacesMessage(
						FacesMessage.SEVERITY_ERROR, msg, null);
				FacesContext.getCurrentInstance().addMessage(null, message);
			}
		}

	}
	
	

	public void buscarConfiguracion() {
		getListaTT();
	}
	
	public void mostrarConfiguraciones(){		
		
		nombreEvento = "";		
		getListaTT();	
		try {
			FacesContext.getCurrentInstance().getExternalContext().redirect("Configuracion.xhtml");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public void buscarAsociacion(){
		
		listaRulesConfig =tigoMoneyImpl.obtenerListaRulesConfig(configId,reglaId);
		if(listaRulesConfig != null){		
		
	
			Number number = configId;
			BigDecimal big = new BigDecimal(number.toString());		
			
			for (TagTriggerConfiguration iConfig : listaAsociarEventos) {
				if (iConfig.getConfigurationId().equals(big)){					
					rConfigId = iConfig.getConfigurationName();
				}				
			}
			
			for (Rule iRule : listaAsociarReglas) {
				if (iRule.getRuleId() == reglaId){				
					rRuleId = iRule.getDescription();
				}
			}				
		}
	}
	
	
	public void asociaEventoRegla(){
		String msg;		
		
		if (tigoMoneyImpl.asociaEventoRegla(configId, reglaId)) {
			buscarAsociacion();
			msg = "Asociación exitosa";
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO,
					msg, null);
			FacesContext.getCurrentInstance().addMessage(null, message);
		} else {
			msg = "Error al crear Asociación";
			FacesMessage message = new FacesMessage(
					FacesMessage.SEVERITY_ERROR, msg, null);
			FacesContext.getCurrentInstance().addMessage(null, message);
		}
		
	}
	
	public void crearNuevaConfiguracion(ValueChangeEvent e){
	 config = new TagTriggerConfiguration();
	}
	
	public void eventoChangedListener(ValueChangeEvent e) {
		
		eventoId = (Integer) e.getNewValue();
			

		//obtenerConfiguracionEvento(eventoId);
	}

	

	
	public void editarListaRegla(){
		System.out.println("Valor EDITAR: " + desactivarRegla);
		String msg;

		Rule ruleUpdate = new Rule();

		for (Rule iRules : listaReglas) {
			if (iRules.getDescription().equals(nombreRegla)) {
				ruleUpdate = iRules;
			}
		}

		if (desactivarRegla) {
			BigDecimal valueNuevo = new BigDecimal("1");
			ruleUpdate.setActive(valueNuevo);

			if (tigoMoneyImpl.updateRule(ruleUpdate)) {
				
				msg = "Se Activo correctamente la regla.";
				FacesMessage message = new FacesMessage(
						FacesMessage.SEVERITY_INFO, msg, null);
				FacesContext.getCurrentInstance().addMessage(null, message);
			}

		} else {		
			
			BigDecimal valueNuevo = new BigDecimal("0");
			ruleUpdate.setActive(valueNuevo);
			if (tigoMoneyImpl.updateRule(ruleUpdate)) {				
				msg = "Se Desactivo correctamente la regla.";
				FacesMessage message = new FacesMessage(
						FacesMessage.SEVERITY_INFO, msg, null);
				FacesContext.getCurrentInstance().addMessage(null, message);
			}

		}

	}
	
	}
