package hn.com.tigo.josm.drivers.as400;

public enum AS400DriverMessage {

	
	SUCCESS("0", "Operation successfully"),
	
	NOT_FOUND("209", "Data not found");
	
	private String code;
	
	private String value;

	private AS400DriverMessage(final String code, final String value) {
		this.code = code;
		this.value = value;		
	}

	public String getValue() {
		return value;
	}

	public String getCode() {
		return code;
	}
	
}
