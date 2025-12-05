package hn.com.tigo.ocep.cache;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileConfigurationLoader extends Properties {

	private static final long serialVersionUID = 1L;

	public void load(final String resource) throws IOException{
		 FileInputStream fileInputStream = null;
	        try {
	            fileInputStream = new FileInputStream(resource);
	            super.load(fileInputStream);
	        } finally {
				if (fileInputStream != null) {
					fileInputStream.close();
				}
		}
	}
	
	
}
