package com.stefanini.tigo.money.entities;

import java.io.Serializable;

import javax.persistence.*;

import java.math.BigDecimal;


/**
 * The persistent class for the "EVENTS" database table.
 * 
 */
@Entity
@Table(name="\"EVENTS\"")
@NamedQuery(name="Event.findAll", query="SELECT e FROM Event e")
public class Event implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="EVENT_ID")
	private BigDecimal eventId;

	@Column(name="ADD_REGISTER")
	private BigDecimal addRegister;

	private String description;



	private String name;

	@Column(name="VALIDATE_SUBSCRIBER")
	private BigDecimal validateSubscriber;

	public Event() {
	}

	public BigDecimal getAddRegister() {
		return this.addRegister;
	}

	public void setAddRegister(BigDecimal addRegister) {
		this.addRegister = addRegister;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getEventId() {
		return this.eventId;
	}

	public void setEventId(BigDecimal eventId) {
		this.eventId = eventId;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getValidateSubscriber() {
		return this.validateSubscriber;
	}

	public void setValidateSubscriber(BigDecimal validateSubscriber) {
		this.validateSubscriber = validateSubscriber;
	}

	@Override
	public String toString() {
		return "Event [eventId=" + eventId + ", addRegister=" + addRegister
				+ ", description=" + description + ", name=" + name
				+ ", validateSubscriber=" + validateSubscriber + "]";
	}

}