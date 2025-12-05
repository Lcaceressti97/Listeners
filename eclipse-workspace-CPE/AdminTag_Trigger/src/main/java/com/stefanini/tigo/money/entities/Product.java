package com.stefanini.tigo.money.entities;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;


/**
 * The persistent class for the PRODUCT database table.
 * 
 */
@Entity
@NamedQuery(name="Product.findAll", query="SELECT p FROM Product p")
public class Product implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long productid;

	private String productname;

	private String token;

	//bi-directional many-to-one association to Configuration
	@OneToMany(mappedBy="product")
	private List<Configuration> configurations;

	//bi-directional many-to-one association to Whitelist
	@OneToMany(mappedBy="product")
	private List<Whitelist> whitelists;

	public Product() {
	}

	public long getProductid() {
		return this.productid;
	}

	public void setProductid(long productid) {
		this.productid = productid;
	}

	public String getProductname() {
		return this.productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public String getToken() {
		return this.token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public List<Configuration> getConfigurations() {
		return this.configurations;
	}

	public void setConfigurations(List<Configuration> configurations) {
		this.configurations = configurations;
	}

	public Configuration addConfiguration(Configuration configuration) {
		getConfigurations().add(configuration);
		configuration.setProduct(this);

		return configuration;
	}

	public Configuration removeConfiguration(Configuration configuration) {
		getConfigurations().remove(configuration);
		configuration.setProduct(null);

		return configuration;
	}

	public List<Whitelist> getWhitelists() {
		return this.whitelists;
	}

	public void setWhitelists(List<Whitelist> whitelists) {
		this.whitelists = whitelists;
	}

	public Whitelist addWhitelist(Whitelist whitelist) {
		getWhitelists().add(whitelist);
		whitelist.setProduct(this);

		return whitelist;
	}

	public Whitelist removeWhitelist(Whitelist whitelist) {
		getWhitelists().remove(whitelist);
		whitelist.setProduct(null);

		return whitelist;
	}

	@Override
	public String toString() {
		return "Product [productid=" + productid + ", productname="
				+ productname + ", token=" + token + "]";
	}

}