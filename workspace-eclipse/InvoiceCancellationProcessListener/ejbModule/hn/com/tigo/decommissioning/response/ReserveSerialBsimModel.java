package hn.com.tigo.decommissioning.response;

import java.util.List;

public class ReserveSerialBsimModel {

	private String result_message;
	private String result_code;
	private int count;
	private List<ReservationResult> reservation_result_list;

	public String getResult_message() {
		return result_message;
	}

	public void setResult_message(String result_message) {
		this.result_message = result_message;
	}

	public String getResult_code() {
		return result_code;
	}

	public void setResult_code(String result_code) {
		this.result_code = result_code;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public List<ReservationResult> getReservation_result_list() {
		return reservation_result_list;
	}

	public void setReservation_result_list(List<ReservationResult> reservation_result_list) {
		this.reservation_result_list = reservation_result_list;
	}

}
