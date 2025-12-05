package hn.com.tigo.bsim.utils;

import java.util.HashSet;
import java.util.Set;

public class ExtractDataFromFile {

	// Método para extraer valores de encabezado
	public static String extractValueFromHeader(String simcardFile, String key) {
		String[] lines = simcardFile.split("\\n");

		for (String line : lines) {
			if (line.startsWith(key)) {
				return line.substring(key.length()).trim();
			}
		}
		return null;
	}

	// Método para extraer valores de INPUT VARIABLES DESCRIPTION
	public static String extractValueFromInputVariables(String simcardFile, String key) {
		String[] lines = simcardFile.split("\\n");

		for (String line : lines) {
			if (line.contains(key)) {
				String[] parts = line.split(":");
				if (parts.length > 1) {
					return parts[1].trim();
				}
			}
		}
		return null;
	}

	// Método para extraer el detalle
	public static String[] extractVarOutDetails1(String simcardFile) {
		Set<String> varOutDetails = new HashSet<>();

		int varOutIndex = simcardFile.indexOf("Var out: ICC/IMSI/IMSIb/KI/PIN1/PUK1/PIN2/PUK2/ADM1/ADM2/ADM3/ACC");
		if (varOutIndex != -1) {

			String varOutSection = simcardFile.substring(varOutIndex);

			String[] lines = varOutSection.split("\\r?\\n");

			boolean varOutStarted = false;
			for (String line : lines) {
				if (varOutStarted) {

					if (!line.trim().isEmpty()) {
						varOutDetails.add(line.trim());

						String[] values = line.trim().split(" ");
						for (String value : values) {
							System.out.println("VarOut Value: " + value);
						}
					}
				} else if (line.trim().equals("Var out: ICC/IMSI/IMSIb/KI/PIN1/PUK1/PIN2/PUK2/ADM1/ADM2/ADM3/ACC")) {

					varOutStarted = true;
				}
			}
		}

		return varOutDetails.toArray(new String[0]);
	}

	public static String[] extractVarOutDetails(String simcardFile) {
		Set<String> varOutDetails = new HashSet<>();
		int varOutIndex = simcardFile.indexOf("Var out: ICC/IMSI/IMSIb/KI/PIN1/PUK1/PIN2/PUK2/ADM1/ADM2/ADM3/ACC");

		if (varOutIndex != -1) {
			String varOutSection = simcardFile.substring(varOutIndex);
			String[] lines = varOutSection.split("\\r?\\n");
			boolean varOutStarted = false;

			for (String line : lines) {
				if (varOutStarted) {
					if (!line.trim().isEmpty()) {
						varOutDetails.add(line.trim());
					}
				} else if (line.trim().equals("Var out: ICC/IMSI/IMSIb/KI/PIN1/PUK1/PIN2/PUK2/ADM1/ADM2/ADM3/ACC")) {
					varOutStarted = true;
				}
			}
		}
		return varOutDetails.toArray(new String[0]);
	}

}
