package com.millicom.rm.files;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.FileUtil;
import com.millicom.rm.api.util.RMUtil;

/**
 * Utility class to generate error files
 * 
 * @author gquinones
 * 
 */
public class ErrorFileGenerator implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ErrorFileGenerator.class);

	/**
	 * Storage file url
	 */
	private String storageFileURL;

	/**
	 * List of errors
	 */
	private List<String> errorsList;

	/**
	 * Name of the file configuration
	 */
	private String fileConfigurationName;

	/**
	 * Build the component for the generation of error files
	 * 
	 * @param fileConfigurationName
	 */
	public ErrorFileGenerator(String fileConfigurationName) {
		this.fileConfigurationName = fileConfigurationName;
		errorsList = new ArrayList<String>();
	}

	/**
	 * Make the error data field described in the error file
	 * 
	 * @param message
	 * @param parameters
	 */
	public void addError(String message, Object... parameters) {
		errorsList.add(MessagesProperties.getProperty(message, parameters));
	}

	/**
	 * Genera el archivo de error con los errores que contiene la clase
	 * 
	 * @return
	 */
	public File generateFile() {

		// Si no se especifico una ruta donde almacenar los archivos de error, se toma la carpeta temporal del sistema

		storageFileURL = FileUtil.getInstance().getTemporalFolder();

		// Se crea la ruta completa del archivo, al nombre se le concatenan los milisegundos actuales para hacer el
		// nombre unico
		storageFileURL = FileUtil.getInstance().normalizePath(storageFileURL) + fileConfigurationName + "_ERRORES_"
				+ new Date().getTime() + ".txt";

		try {
			// Se crea el archivo
			File archivo = new File(storageFileURL);
			FileWriter fw = new FileWriter(archivo);
			BufferedWriter bw = new BufferedWriter(fw);
			PrintWriter salida = new PrintWriter(bw);

			// Se anexa el encabezado del archivo
			salida.println("DETAIL ERRORS - FILE "+ fileConfigurationName);
			salida.println("DATE "+ RMUtil.getInstance().dateHourFormat(new Date()));

			salida.println();
			salida.println();

			// Se anexan todos los archivos de error
			for (String cadena : errorsList) {
				salida.println(cadena);
			}
			

			salida.println();
			salida.println("---------------------------------------------------------------------------------");
			salida.println("TOTAL ERRORS "+ errorsList.size());
			
			errorsList.clear();

			salida.close();
			bw.close();
			fw.close();

			
			
			return archivo;
			
		} catch (IOException ioex) {
			logger.error("Ha ocurrido un error generando el archivo de error " + storageFileURL, ioex);
			return null;
		}
	}

	/**
	 * Method that validates whether the file contains any errors
	 * 
	 * @return
	 */
	public Boolean errors() {
		return !errorsList.isEmpty();
	}
}
