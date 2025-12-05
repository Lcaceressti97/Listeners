package hn.com.tigo.josm.cbs.test;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import org.apache.log4j.Logger;

import com.huawei.bme.cbsinterface.cbscommon.OperatorInfo;
import com.huawei.bme.cbsinterface.cbscommon.OwnershipInfo;
import com.huawei.bme.cbsinterface.cbscommon.RequestHeader;
import com.huawei.bme.cbsinterface.cbscommon.RequestHeader.TimeFormat;
import com.huawei.bme.cbsinterface.cbscommon.SecurityInfo;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public abstract class AbstractTest {

	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	protected static final transient Logger LOGGER = Logger.getLogger(AbstractTest.class);

	protected static CbsDriver driver;

	protected static String messageSeq;

	protected final String endpointBc = "http://192.168.189.15:4384/services/BcServices";

	protected final String endPointBb = "http://192.168.189.15:4384/services/BbServices";

	protected final String endpointAr = "http://192.168.189.15:4384/services/ArServices";

	public AbstractTest() throws AdapterException {
		AbstractTest.driver = new CbsDriver(endpointBc, endPointBb, endpointAr);
	}

	protected ParameterType createParameter(final String name, final String value) {
		final ParameterType pt = new ParameterType();
		pt.setName(name);
		pt.setValue(value);
		return pt;
	}

	protected static RequestHeader createRequestHeader() throws AdapterException, UnknownHostException {

		final SecurityInfo securiy = new SecurityInfo();
		securiy.setLoginSystemCode("102");
		securiy.setPassword("xyYSFeOUi5DagegPuCQmUQ==");
		securiy.setRemoteIP(InetAddress.getLocalHost().getHostAddress());

		final OperatorInfo operationInfo = new OperatorInfo();
		operationInfo.setOperatorID("101");
		operationInfo.setChannelID("1");

		final OwnershipInfo ownershipInfo = new OwnershipInfo();
		ownershipInfo.setBEID("101");
		ownershipInfo.setBRID("101");

		final TimeFormat timeFormat = new TimeFormat();
		timeFormat.setTimeType("1");
		timeFormat.setTimeZoneID("1");

		final RequestHeader header = new RequestHeader();
		header.setVersion("1");
		header.setBusinessCode("1");
		header.setMessageSeq(AbstractTest.messageSeq);
		header.setAccessSecurity(securiy);
		header.setOperatorInfo(operationInfo);
		header.setTimeFormat(timeFormat);
		header.setOwnershipInfo(ownershipInfo);

		return header;
	}

	protected ParameterType getParameterType(final String name, final String value) {
		final ParameterType pt = new ParameterType();
		pt.setName(name);
		pt.setValue(value);
		return pt;
	}

	protected static void generateMessageSeq() {
		final SimpleDateFormat format = new SimpleDateFormat("HHmmssS", new Locale("es", "HN"));
		AbstractTest.messageSeq = format.format(Calendar.getInstance().getTime());
	}

}
