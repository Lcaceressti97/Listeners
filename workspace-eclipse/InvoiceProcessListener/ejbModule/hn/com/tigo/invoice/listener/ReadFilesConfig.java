package hn.com.tigo.invoice.listener;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

import com.google.gson.Gson;

import hn.com.tigo.core.invoice.model.ConfigDistFilesModel;
import hn.com.tigo.core.invoice.model.DistModel;

public class ReadFilesConfig {
	/** Attribute that determine a Constant of PATH_CONFIG_DIST. */
	private static final String PATH_CONFIG_DIST = "./properties/ConfigInvoice/ConfigDist.json";
	
	
	private final Gson json = new Gson();
	
	public ReadFilesConfig() {
	}
	
	public HashMap<String, String> readConfigDist() throws IOException {
		FileReader fileReader = null;
		BufferedReader bufferedReader = null;
		try {
			File file = new File(PATH_CONFIG_DIST);
			fileReader = new FileReader(file);
			bufferedReader = new BufferedReader(fileReader);
			ConfigDistFilesModel obj = json.fromJson(bufferedReader, ConfigDistFilesModel.class);
			HashMap<String, String> mapDist = new HashMap<String, String>();
			for (DistModel list : obj.getConfigDistFiles()) {
				mapDist.put(String.valueOf(list.getThread()), list.getFolders());
			}
			return mapDist;
		} finally {
			if (fileReader != null) {
				fileReader.close();
			}
			if (bufferedReader != null) {
				bufferedReader.close();
			}
		}
	}
	
}
