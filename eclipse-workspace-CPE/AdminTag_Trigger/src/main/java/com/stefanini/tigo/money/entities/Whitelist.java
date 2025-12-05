package com.stefanini.tigo.money.entities;

import java.io.Serializable;
import javax.persistence.*;
import java.math.BigDecimal;


/**
 * The persistent class for the WHITELIST database table.
 * 
 */
@Entity
@NamedQuery(name="Whitelist.findAll", query="SELECT w FROM Whitelist w")
public class Whitelist implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long idwhitelist;

	private BigDecimal subscriber;

	//bi-directional many-to-one association to Product
	@ManyToOne
	@JoinColumn(name="PRODUCTID")
	private Product product;

	public Whitelist() {
	}

	public long getIdwhitelist() {
		return this.idwhitelist;
	}

	public void setIdwhitelist(long idwhitelist) {
		this.idwhitelist = idwhitelist;
	}

	public BigDecimal getSubscriber() {
		return this.subscriber;
	}

	public void setSubscriber(BigDecimal subscriber) {
		this.subscriber = subscriber;
	}

	public Product getProduct() {
		return this.product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

}