package hn.com.tigo.josm.service.consumer.ejb.cache;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * The class CacheLoader contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 23, 2017
 */
public class CacheLoader extends Properties {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new cache loader.
	 */
	public CacheLoader() {
	}

	/**
	 * Load.
	 *
	 * @param resource
	 *            the resource
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public void load(final String resource) throws IOException {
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
