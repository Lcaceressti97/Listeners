package com.stefanini.tigo.money.entities;

import java.io.Serializable;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;


/**
 * The persistent class for the CONFIGURATION database table.
 * 
 */
@Entity
@NamedQuery(name="Configuration.findAll", query="SELECT c FROM Configuration c")
public class Configuration implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long configurationid;

	@Column(name="\"MESSAGE\"")
	private String message;

	private BigDecimal params;

	//bi-directional many-to-one association to Product
	@ManyToOne
	@JoinColumn(name="PRODUCTID")
	private Product product;

	//bi-directional many-to-one association to Query
	@OneToMany(mappedBy="configuration")
	private List<Query> queries;

	public Configuration() {
	}

	public long getConfigurationid() {
		return this.configurationid;
	}

	public void setConfigurationid(long configurationid) {
		this.configurationid = configurationid;
	}

	public String getMessage() {
		return this.message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public BigDecimal getParams() {
		return this.params;
	}

	public void setParams(BigDecimal params) {
		this.params = params;
	}

	public Product getProduct() {
		return this.product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public List<Query> getQueries() {
		return this.queries;
	}

	public void setQueries(List<Query> queries) {
		this.queries = queries;
	}

	public Query addQuery(Query query) {
		getQueries().add(query);
		query.setConfiguration(this);

		return query;
	}

	public Query removeQuery(Query query) {
		getQueries().remove(query);
		query.setConfiguration(null);

		return query;
	}

}