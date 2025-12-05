package util;

import java.util.Date;

public class Call {

	private int id;
	private Date duration;
	private String phoneNumber;
	
	
	public Call(int id, Date duration, String phoneNumber) {
		
		this.id = id;
		this.duration = duration;
		this.phoneNumber = phoneNumber;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Date getDuration() {
		return duration;
	}
	public void setDuration(Date duration) {
		this.duration = duration;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	@Override
	public String toString() {
		return "CallLost [id=" + id + ", duration=" + duration + ", phoneNumber=" + phoneNumber + "]";
	}
		
	
}
