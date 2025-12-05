package com.stefanini.tigo.money.ejb;

import java.util.List;

import javax.ejb.Local;

import com.stefanini.tigo.money.entities.*;

@Local
public interface TigoMoneyLocal  {
	
	public List<TagTriggerConfiguration> obtenerListaTTConfiguration(String nombreEvento);
	public List<TagTriggerConfiguration> obtenerListaCompletaTTConfiguration();
	public List<RulesConfiguration> obtenerListaRulesConfig(int configId, int reglaId);	
	public List<TagTriggerConfiguration> obtenerListaAsociarEventos();
	public List<Rule> obtenerListaReglas(String nombreRegla);
	public List<Rule> obtenerListaAsociarRegla();
	public List<Event> obtenerListaEventos();	
	public List<Product> obtenerListaProductos();	
	public List<Event> obtenerEvento();		
	
		
	public boolean addConfiguration(TagTriggerConfiguration configuration);	
	public boolean updateConfig(TagTriggerConfiguration configuration);
	public boolean asociaEventoRegla(int configId, int reglaId);
	public boolean updateRule(Rule rule);
	public boolean addRule(Rule rule);
	
}
