package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.annotation.Bundle;

/**
 * The persistent class for the RM_PROVIDER database table.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 23-jun-2016 12:30:25 2016
 */
@Entity
@Table(name = "RM_PROVIDER", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME", "LEGAL_NAME" }))
public class Provider extends EntityBase implements Serializable {

	/** Serialization number. */
	private static final long serialVersionUID = 1L;

	/** Id. */
	@Id
	@SequenceGenerator(name = "PROVIDER_ID", sequenceName = "SEQ_PROVIDER", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PROVIDER_ID")
	@Bundle(label = "bundle.provider.id")
	private Long id;

	/** Contact name. */
	@Column(name = "CONTACT_NAME", nullable = false, length = 64)
	@Bundle(label = "bundle.provider.contactName")
	private String contactName;

	/** Contact phone 1. */
	@Column(name = "CONTACT_PHONE_1", nullable = false, length = 64)
	@Bundle(label = "bundle.provider.contactPhone1")
	private String contactPhone1;

	/** Contact phone 2. */
	@Column(name = "CONTACT_PHONE_2", length = 64)
	@Bundle(label = "bundle.provider.contactPhone2")
	private String contactPhone2;

	/** Contract type. */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "CONTRACT_TYPE")
	@Bundle(label = "bundle.provider.contractType", field = "name")
	private MCContractType contractType;

	/** Country. */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "COUNTRY", nullable = false)
	@Bundle(label = "bundle.provider.country", field = "name")
	private Country country;

	/** Email. */
	@Column(name = "EMAIL", nullable = false, length = 250)
	@Bundle(label = "bundle.provider.email")
	private String email;

	/** Legal name. */
	@Column(name = "LEGAL_NAME", nullable = false, length = 64)
	@Bundle(label = "bundle.provider.legalName")
	private String legalName;

	/** Name. */
	@Column(name = "NAME", nullable = false, length = 64)
	@Bundle(label = "bundle.provider.name")
	private String name;

	/** Attribute that determine supervisor. */
	@Column(name = "SUPERVISOR", nullable = true)
	@Bundle(label = "bundle.provider.supervisor")
	private Boolean supervisor;
	
	/**Provider Address**/
	@Column(name="ADDRESS", nullable=true)
	@Bundle(label="bundle.provider.address")
	private String address;
	
	/**Provider Longitude**/
	@Column(name="LONGITUDE", nullable=true)
	@Bundle(label="bundle.provider.longitude")
	private BigDecimal longitude;
	
	/**Provider Longitude**/
	@Column(name="LATITUDE", nullable=true)
	@Bundle(label="bundle.provider.latitude")
	private BigDecimal latitude;
	
	/**
	 * @return the address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @param address the address to set
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return the longitude
	 */
	public BigDecimal getLongitude() {
		return longitude;
	}

	/**
	 * @param longitude the longitude to set
	 */
	public void setLongitude(BigDecimal longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return the latitude
	 */
	public BigDecimal getLatitude() {
		return latitude;
	}

	/**
	 * @param latitude the latitude to set
	 */
	public void setLatitude(BigDecimal latitude) {
		this.latitude = latitude;
	}

	@Transient
	private List<Provider> providers;
	
	@Transient
	private Provider supervisorProvider;

	/**
	 * Default constructor.
	 */
	public Provider() {
	}
	
	public Provider(Long id){
		this.id = id;
	}
	
	public Provider(Long id, String name){
		this.id = id;
		this.name = name;
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id
	 *            the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Gets the contact name.
	 *
	 * @return the contactName
	 */
	public String getContactName() {
		return contactName;
	}

	/**
	 * Sets the contact name.
	 *
	 * @param contactName
	 *            the contactName to set
	 */
	public void setContactName(String contactName) {
		this.contactName = contactName;
	}

	/**
	 * Gets the contact phone1.
	 *
	 * @return the contactPhone1
	 */
	public String getContactPhone1() {
		return contactPhone1;
	}

	/**
	 * Sets the contact phone1.
	 *
	 * @param contactPhone1
	 *            the contactPhone1 to set
	 */
	public void setContactPhone1(String contactPhone1) {
		this.contactPhone1 = contactPhone1;
	}

	/**
	 * Gets the contact phone2.
	 *
	 * @return the contactPhone2
	 */
	public String getContactPhone2() {
		return contactPhone2;
	}

	/**
	 * Sets the contact phone2.
	 *
	 * @param contactPhone2
	 *            the contactPhone2 to set
	 */
	public void setContactPhone2(String contactPhone2) {
		this.contactPhone2 = contactPhone2;
	}

	/**
	 * Gets the contract type.
	 *
	 * @return the contractType
	 */
	public MCContractType getContractType() {
		return contractType;
	}

	/**
	 * Sets the contract type.
	 *
	 * @param contractType
	 *            the contractType to set
	 */
	public void setContractType(MCContractType contractType) {
		this.contractType = contractType;
	}

	/**
	 * Gets the country.
	 *
	 * @return the country
	 */
	public Country getCountry() {
		return country;
	}

	/**
	 * Sets the country.
	 *
	 * @param country
	 *            the country to set
	 */
	public void setCountry(Country country) {
		this.country = country;
	}

	/**
	 * Gets the email.
	 *
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Sets the email.
	 *
	 * @param email
	 *            the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Gets the legal name.
	 *
	 * @return the legalName
	 */
	public String getLegalName() {
		return legalName;
	}

	/**
	 * Sets the legal name.
	 *
	 * @param legalName
	 *            the legalName to set
	 */
	public void setLegalName(String legalName) {
		this.legalName = legalName;
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name
	 *            the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Gets the supervisor.
	 *
	 * @return the supervisor
	 */
	public Boolean getSupervisor() {
		return supervisor;
	}

	/**
	 * Sets the supervisor.
	 *
	 * @param supervisor the new supervisor
	 */
	public void setSupervisor(Boolean supervisor) {
		this.supervisor = supervisor;
	}
	
	/**
	 * Gets providers for supervisor
	 * 
	 * @return
	 */
	public List<Provider> getProviders() {
		return providers;
	}
	
	/**
	 * Sets providers for supervisor
	 * 
	 * @param providers
	 */
	public void setProviders(List<Provider> providers) {
		this.providers = providers;
	}
	
	/**
	 * Gets the supervisor of provider
	 * 
	 * @return
	 */
	public Provider getSupervisorProvider() {
		return supervisorProvider;
	}
	
	/**
	 * Sets the supervisor of provider
	 * 
	 * @param supervisorProvider
	 */
	public void setSupervisorProvider(Provider supervisorProvider) {
		this.supervisorProvider = supervisorProvider;
	}

	@Override
	public String toString() {
		return "Provider [id=" + id + ", contactName=" + contactName + ", contactPhone1=" + contactPhone1
				+ ", contactPhone2=" + contactPhone2 + ", contractType=" + contractType + ", country="
				+ country + ", email=" + email + ", legalName=" + legalName + ", name=" + name
				+ ", supervisor=" + supervisor + "]";
	}
}