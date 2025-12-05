package hn.com.tigo.ocep.common.util;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;

public interface Building {
	CloseableHttpClient getHttpclient();

	RequestConfig getRequestConfig();
}
