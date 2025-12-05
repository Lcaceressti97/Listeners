package com.stefanini.tigo.money.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;


/**
 * The persistent class for the QUERY database table.
 * 
 */
@Entity
@NamedQuery(name="Query.findAll", query="SELECT q FROM Query q")
public class Query implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long queryid;

	private String datasource;

	private String query;

	//bi-directional many-to-one association to Configuration
	@ManyToOne
	@JoinColumn(name="CONFIGURATIONID")
	private Configuration configuration;
	
	@ManyToMany
	@JoinTable(name="RULES_CONFIGURATION", 
	joinColumns = @JoinColumn(name = "queryid"),
	inverseJoinColumns = @JoinColumn(name = "configurationId"))
	private List<TagTriggerConfiguration> listOfConfiguration = new ArrayList<TagTriggerConfiguration>();

	public Query() {
	}

	public List<TagTriggerConfiguration> getListOfQuery() {
		return listOfConfiguration;
	}

	public void setListOfQuery(List<TagTriggerConfiguration> listOfQuery) {
		this.listOfConfiguration = listOfQuery;
	}

	public long getQueryid() {
		return this.queryid;
	}

	public void setQueryid(long queryid) {
		this.queryid = queryid;
	}

	public String getDatasource() {
		return this.datasource;
	}

	public void setDatasource(String datasource) {
		this.datasource = datasource;
	}

	public String getQuery() {
		return this.query;
	}

	public void setQuery(String query) {
		this.query = query;
	}

	public Configuration getConfiguration() {
		return this.configuration;
	}

	public void setConfiguration(Configuration configuration) {
		this.configuration = configuration;
	}

}