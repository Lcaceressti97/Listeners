/**
 * Class s.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

public class Roaming {
	
	private String no;
	private String date;
	private String hour;
	private String duration;
	private String numero;
	private String destination;
	private String operador;
	private String value;

	public Roaming(final String no, final String date, final String hour, final String duration, final String numero, final String destination, final String operador, final String value) {
		this.no = no;
		this.date = date;
		this.hour = hour;
		this.duration = duration;
		this.numero = numero;
		this.destination = destination;
		this.operador = operador;
		this.value = value;
	}

	/**
	 * @return the no
	 */
	public final String getNo() {
		return no;
	}

	/**
	 * @param no the no to set
	 */
	public final void setNo(String no) {
		this.no = no;
	}

	/**
	 * @return the date
	 */
	public final String getDate() {
		return date;
	}

	/**
	 * @param date the date to set
	 */
	public final void setDate(String date) {
		this.date = date;
	}

	/**
	 * @return the hour
	 */
	public final String getHour() {
		return hour;
	}

	/**
	 * @param hour the hour to set
	 */
	public final void setHour(String hour) {
		this.hour = hour;
	}

	/**
	 * @return the duration
	 */
	public final String getDuration() {
		return duration;
	}

	/**
	 * @param duration the duration to set
	 */
	public final void setDuration(String duration) {
		this.duration = duration;
	}

	/**
	 * @return the numero
	 */
	public final String getNumero() {
		return numero;
	}

	/**
	 * @param numero the numero to set
	 */
	public final void setNumero(String numero) {
		this.numero = numero;
	}

	/**
	 * @return the destination
	 */
	public final String getDestination() {
		return destination;
	}

	/**
	 * @param destination the destination to set
	 */
	public final void setDestination(String destination) {
		this.destination = destination;
	}

	/**
	 * @return the operador
	 */
	public final String getOperador() {
		return operador;
	}

	/**
	 * @param operador the operador to set
	 */
	public final void setOperador(String operador) {
		this.operador = operador;
	}

	/**
	 * @return the value
	 */
	public final String getValue() {
		return value;
	}

	/**
	 * @param value the value to set
	 */
	public final void setValue(String value) {
		this.value = value;
	}


}
