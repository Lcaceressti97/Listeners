/**
 * Class Calls.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

public class Calls {

	private String dateCall;
	private String hourCall;
	private String destinationCall;
	private String durationCall;
	private String valeCall;

	public Calls(final String dateCall, final String hourCall, final String destinationCall, final String durationCall, final String valeCall) {
		this.dateCall = dateCall;
		this.hourCall = hourCall;
		this.destinationCall = destinationCall;
		this.durationCall = durationCall;
		this.valeCall = valeCall;
	}

	public String getDateCall() {
		return dateCall;
	}

	public void setDateCall(String dateCall) {
		this.dateCall = dateCall;
	}

	public String getHourCall() {
		return hourCall;
	}

	public void setHourCall(String hourCall) {
		this.hourCall = hourCall;
	}

	public String getDestinationCall() {
		return destinationCall;
	}

	public void setDestinationCall(String destinationCall) {
		this.destinationCall = destinationCall;
	}

	public String getDurationCall() {
		return durationCall;
	}

	public void setDurationCall(String durationCall) {
		this.durationCall = durationCall;
	}

	public String getValeCall() {
		return valeCall;
	}

	public void setValeCall(String valeCall) {
		this.valeCall = valeCall;
	}

}
