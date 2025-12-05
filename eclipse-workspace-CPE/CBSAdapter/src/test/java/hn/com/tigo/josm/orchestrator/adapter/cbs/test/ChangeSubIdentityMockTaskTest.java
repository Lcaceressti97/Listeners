package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import static org.junit.Assert.fail;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequest.AddSubIdentity;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequest.DelSubIdentity;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubIdentityRequest.ModifySubIdentity;

import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeSubIdentityMockTaskTest extends AbstractTest {

	public ChangeSubIdentityMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/ChangeSubIdentityMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws JAXBException {
		try {
			task.executeTask(getTaskRequestType(this.generateAddRequest()));
			task.executeTask(getTaskRequestType(this.generateModifyRequest()));
			task.executeTask(getTaskRequestType(this.generateDeleteRequest()));
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private String generateAddRequest() throws JAXBException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final AddSubIdentity addSubIdentity = new AddSubIdentity();
		addSubIdentity.setSubIdentity(AdapterTest.subIdentity);
		addSubIdentity.setSubIdentityType(AdapterTest.subIdentityType);
		
		final ChangeSubIdentityRequest changeSubIdentityRequest = new ChangeSubIdentityRequest();
		changeSubIdentityRequest.setSubAccessCode(subAccessCode);
		changeSubIdentityRequest.getAddSubIdentity().add(addSubIdentity);

		return super.marshall(changeSubIdentityRequest);
	}

	private String generateModifyRequest() throws JAXBException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final ModifySubIdentity modifySubIdentity = new ModifySubIdentity();
		modifySubIdentity.setNewSubIdentity(AdapterTest.newSubIdentity);
		modifySubIdentity.setOldSubIdentity(AdapterTest.subIdentity);
		modifySubIdentity.setOldSubIdentityType(AdapterTest.subIdentityType);

		final ChangeSubIdentityRequest changeSubIdentityRequest = new ChangeSubIdentityRequest();
		changeSubIdentityRequest.setSubAccessCode(subAccessCode);
		changeSubIdentityRequest.getModifySubIdentity().add(modifySubIdentity);

		return super.marshall(changeSubIdentityRequest);
	}

	private String generateDeleteRequest() throws JAXBException {

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(AdapterTest.subscriber);

		final DelSubIdentity delSubIdentity = new DelSubIdentity();
		delSubIdentity.setSubIdentity(AdapterTest.newSubIdentity);
		delSubIdentity.setSubIdentityType(AdapterTest.subIdentityType);
		
		final ChangeSubIdentityRequest changeSubIdentityRequest = new ChangeSubIdentityRequest();
		changeSubIdentityRequest.setSubAccessCode(subAccessCode);
		changeSubIdentityRequest.getDelSubIdentity().add(delSubIdentity);

		return super.marshall(changeSubIdentityRequest);
	}

}
