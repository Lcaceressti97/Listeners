package hn.com.tigo.digital.supermarket.servicetrans.dto;

public class ServiceTransDto {
	
   private Long offerId;
   
   private String RegistrationDate;
   
   private String sku;
   
   private String name;
   
   

	public String getSku() {
		return sku;
	}
	
	public void setSku(String sku) {
		this.sku = sku;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	public Long getOfferId() {
		return offerId;
	}
	
	public void setOfferId(Long offerId) {
		this.offerId = offerId;
	}
	
	public String getRegistrationDate() {
		return RegistrationDate;
	}
	
	public void setRegistrationDate(String registrationDate) {
		RegistrationDate = registrationDate;
	}
	   
	   

}
