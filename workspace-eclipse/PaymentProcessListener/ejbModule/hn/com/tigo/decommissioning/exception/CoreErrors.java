package hn.com.tigo.decommissioning.exception;

public enum CoreErrors {

	CREATETHREAD(1, "Error al instanciar los Hilos: "), CLOSETHREAD(2, "Error al cerrar los Hilos: "),
	CONTROL(3, "Error Controlado: "), IO(4, "Error en proceso SFTP: "),
	SQL(5, "Ha ocurrido un error de acceso a la base de datos cuando se ejecutaba la sentencia SQL.");

	private final int _errorCode;
	private final String _message;

	private CoreErrors(int errorCode, String message) {
		_errorCode = errorCode;
		_message = message;
	}

	public String toString() {
		return String.format("I-%d: %s", _errorCode, _message);

	}

	public int getErrorCode() {
		return _errorCode;
	}

}
