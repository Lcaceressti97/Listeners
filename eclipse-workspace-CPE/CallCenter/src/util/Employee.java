package util;

public class Employee {

	private int id;
	private String firstName;
	private String secondName;
	private String phonenumber;
	private String typeEmployee;
	private boolean disponibilty;

	public Employee(int id, String firstName, String secondName, String phonenumber, String typeEmployee,
			boolean disponibilty) {
		
		this.id = id;
		this.firstName = firstName;
		this.secondName = secondName;
		this.phonenumber = phonenumber;
		this.typeEmployee = typeEmployee;
		this.disponibilty = disponibilty;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getSecondName() {
		return secondName;
	}
	public void setSecondName(String secondName) {
		this.secondName = secondName;
	}
	public String getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}
	public String getTypeEmployee() {
		return typeEmployee;
	}
	public void setTypeEmployee(String typeEmployee) {
		this.typeEmployee = typeEmployee;
	}
	public boolean isDisponibilty() {
		return disponibilty;
	}
	public void setDisponibilty(boolean disponibilty) {
		this.disponibilty = disponibilty;
	}
	
	
	
	
}
