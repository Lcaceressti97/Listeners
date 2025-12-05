package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.fail;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import javax.xml.soap.SOAPException;

import org.junit.Test;

import hn.com.tigo.josm.cbs.driver.common.HttpCBS;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;

public class HttpCBSTesting extends AbstractTest {

	private final Map<String, String> httpProperties;

	public HttpCBSTesting() throws AdapterException {
		super();
		httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "text/xml; charset=utf-8");
		httpProperties.put("Connection", "Keep-Alive");
	}

	@Test(expected=HttpClientException.class)
	public void bcFail() throws HttpClientException {
		try {
			final HttpCBS cbsBc = new HttpCBS(endpointBc, httpProperties);
			final String request = this.getRequest("ChangeSubStatusRequestMsgFailed");
			cbsBc.invoke(request, StandardCharsets.UTF_8);
			fail("This test had to generate an exception");
		} catch (SOAPException | IOException e) {
			fail(e.getMessage());
		}
	}

	private String getRequest(final String file) throws IOException {
		final byte[] encoded = Files
				.readAllBytes(Paths.get(String.format("./src/test/resources/request/%s.xml", file)));
		return new String(encoded, StandardCharsets.UTF_8);
	}

}
