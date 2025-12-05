package hn.com.tigo.josm.cbs.driver.util;

/**
 * CbsDriverUtil.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 11/04/2018 09:27:35 AM 2018
 */
public final class CbsDriverUtil {

	/**
	 * Instantiates a new cbs driver util.
	 */
	private CbsDriverUtil() {
	}

	/**
	 * Convertir monto al esperado por el Adaptador.
	 *
	 * @param montoOriginal
	 *            the monto original (numérido en formato (d*)(f[6]) )
	 * @return El monto en decimal.
	 */
	public final static String toAdapterAmount(final long montoOriginal) {
		StringBuffer nuevoMonto = new StringBuffer();
		String montoServicio = String.valueOf(montoOriginal);
		if (montoServicio.length() <= CbsDriverConstants.DECIMAL_POSITIONS) {
			// MONTO ES SOLO DECIMALES
			nuevoMonto.append(CbsDriverConstants.CHARACTHER_TO_APPEND_AMOUNT)
					.append(CbsDriverConstants.DECIMAL_SEPARATOR);
			for (int i = 0; i < (CbsDriverConstants.DECIMAL_POSITIONS - montoServicio.length()); i++) {
				nuevoMonto.append(CbsDriverConstants.CHARACTHER_TO_APPEND_AMOUNT);
			}
			nuevoMonto.append(montoServicio);
		} else {
			// MONTO CONTIENE ENTEROS
			String decimales = montoServicio.substring(montoServicio.length() - CbsDriverConstants.DECIMAL_POSITIONS,
					montoServicio.length());
			String enteros = montoServicio.substring(0, montoServicio.length() - CbsDriverConstants.DECIMAL_POSITIONS);
			nuevoMonto.append(enteros).append(CbsDriverConstants.DECIMAL_SEPARATOR).append(decimales);
		}
		return nuevoMonto.toString();
	}

}
