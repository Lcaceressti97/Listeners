package hn.com.tigo.ne.eir.test;

import java.util.UUID;

import org.junit.Test;

import hn.com.tigo.ne.as400.exceptions.AS400ServiceException;
import hn.com.tigo.ne.bean.As400Driver;
import hn.com.tigo.ne.bean.EirPipeConverter;
import hn.com.tigo.ne.common.nevents.EirEvent;

public class As400BeanTest {

	@Test
	public void test() throws AS400ServiceException {
		final EirEvent eirEvent = new EirEvent();
		eirEvent.setImei("12");
		eirEvent.setImsi("12");
		eirEvent.setMsisdn("12");
		eirEvent.setTransactionId(UUID.randomUUID().toString());
		
		final String data = new EirPipeConverter().getEirPipe(eirEvent);
		System.out.println(data);
		
		new As400Driver().writeQueue(data);
	}
	
}
