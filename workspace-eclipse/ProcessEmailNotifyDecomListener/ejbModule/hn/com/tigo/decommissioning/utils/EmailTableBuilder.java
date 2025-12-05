package hn.com.tigo.decommissioning.utils;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmailTableBuilder {

	private static final Map<String, String> COLUMN_NAMES_MAP = initializeColumnNamesMap();

	private static Map<String, String> initializeColumnNamesMap() {
		Map<String, String> columnNamesMap = new HashMap<>();
		columnNamesMap.put("created", "FECHA");
		columnNamesMap.put("message", "DESCRIPCIÓN");
		columnNamesMap.put("reference", "REFERENCIA");
		columnNamesMap.put("srt", "SRT");
		columnNamesMap.put("url", "URL");
		return columnNamesMap;
	}

	public static <T> String buildHTMLTable(List<T> objects, String title) {
		if (objects == null || objects.isEmpty()) {
			return "";
		}

		T firstObject = objects.get(0);
		StringBuilder html = new StringBuilder();

		int errorCount = objects.size();
		String message = "Servicios con error";

		html.append("<h2 style=\"text-align:center;\">").append(encodeHTML(title)).append("</h2>");
		html.append("<p style=\"text-left; font-size: 20px;\"><b>").append(encodeHTML(message))
				.append(": <span style=\"color: red;\">").append(errorCount).append("</span></b></p>");

		html.append("<table style=\"border-collapse: collapse; width: 100%;\">");

		html.append("<thead style=\"background-color: #001F3F; color: white;\">");
		html.append("<tr>");

		Field[] fields = firstObject.getClass().getDeclaredFields();
		for (Field field : fields) {
			String columnName = COLUMN_NAMES_MAP.get(field.getName().toLowerCase());
			if (columnName != null) {
				if (field.getName().equalsIgnoreCase("created")) {
					// Agregar un estilo específico para la columna de fecha para hacerla más ancha
					html.append(
							"<th style=\"border: 1px solid #dddddd; text-align: center; padding: 8px; width: 8%;\">")
							.append(encodeHTML(columnName)).append("</th>");
				} else {
					html.append("<th style=\"border: 1px solid #dddddd; text-align: center; padding: 8px;\">")
							.append(encodeHTML(columnName)).append("</th>");
				}
			}
		}

		html.append("</tr>");
		html.append("</thead>");

		html.append("<tbody>");
		for (T object : objects) {
			html.append("<tr>");
			for (Field field : fields) {
				String columnName = COLUMN_NAMES_MAP.get(field.getName().toLowerCase());
				if (columnName != null) {
					try {
						field.setAccessible(true);
						Object value = field.get(object);

						// Codificar el valor de la celda usando UTF-8 para asegurar una visualización
						// correcta
						String stringValue = value != null ? value.toString() : "";
						stringValue = encodeHTML(stringValue);

						// Reemplazar caracteres especiales para evitar errores de visualización
						stringValue = stringValue.replace("á", "&aacute;").replace("é", "&eacute;")
								.replace("í", "&iacute;").replace("ó", "&oacute;").replace("ú", "&uacute;")
								.replace("ñ", "&ntilde;");

						if (field.getName().equalsIgnoreCase("created")) {
							// Agregar un estilo específico para la columna de fecha para hacerla más ancha
							html.append(
									"<td style=\"border: 1px solid #dddddd; text-align: left; padding: 8px; width: 8%;\">")
									.append(stringValue).append("</td>");
						} else {
							html.append("<td style=\"border: 1px solid #dddddd; text-align: left; padding: 8px;\">")
									.append(stringValue).append("</td>");
						}
					} catch (IllegalAccessException e) {
						e.printStackTrace();
					}
				}
			}
			html.append("</tr>");
		}

		html.append("</tbody></table>");
		html.append("<br/>");
		html.append("<br/>");

		return html.toString();
	}

	private static String encodeHTML(String input) {
		StringBuilder encoded = new StringBuilder();
		for (char c : input.toCharArray()) {
			if (c > 127 || c == '"' || c == '<' || c == '>' || c == '&') {
				encoded.append("&#").append((int) c).append(";");
			} else {
				encoded.append(c);
			}
		}
		return encoded.toString();
	}
}
