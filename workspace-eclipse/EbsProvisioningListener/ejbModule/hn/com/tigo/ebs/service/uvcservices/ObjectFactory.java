package hn.com.tigo.ebs.service.uvcservices;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

import hn.com.tigo.ebs.service.uvccommon.FailListType;
import hn.com.tigo.ebs.service.uvccommon.SuccessListType;

/**
 * This object contains factory methods for each Java content interface and Java
 * element interface generated in the com.huawei.bme.cbsinterface.uvcservices
 * package.
 * <p>
 * An ObjectFactory allows you to programatically construct new instances of the
 * Java representation for XML content. The Java representation of XML content
 * can consist of schema derived interfaces and classes representing the binding
 * of schema type definitions, element declarations and model groups. Factory
 * methods for each of these are provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

	private final static QName _ModifyVoucherActResultFailList_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "FailList");
	private final static QName _ModifyVoucherActResultSuccessList_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "SuccessList");
	private final static QName _ModifyVoucherActResultTotal_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "Total");
	private final static QName _ModifyVoucherLockRequestOperationReason_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "OperationReason");
	private final static QName _QueryRechargeLogRequestEndDate_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "EndDate");
	private final static QName _QueryRechargeLogRequestCardBEID_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "CardBEID");
	private final static QName _QueryRechargeLogRequestSerialNo_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "SerialNo");
	private final static QName _QueryRechargeLogRequestRechargeNumber_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "RechargeNumber");
	private final static QName _QueryRechargeLogRequestStartDate_QNAME = new QName(
			"http://www.huawei.com/bme/cbsinterface/uvcservices", "StartDate");

	/**
	 * Create a new ObjectFactory that can be used to create new instances of schema
	 * derived classes for package: com.huawei.bme.cbsinterface.uvcservices
	 * 
	 */
	public ObjectFactory() {
	}

	/**
	 * Create an instance of {@link QueryRechargeLogResult }
	 * 
	 */
	public QueryRechargeLogResult createQueryRechargeLogResult() {
		return new QueryRechargeLogResult();
	}

	/**
	 * Create an instance of {@link ModifyVoucherLockbyRangeResultMsg }
	 * 
	 */
	public ModifyVoucherLockbyRangeResultMsg createModifyVoucherLockbyRangeResultMsg() {
		return new ModifyVoucherLockbyRangeResultMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherLockbyRangeResult }
	 * 
	 */
	public ModifyVoucherLockbyRangeResult createModifyVoucherLockbyRangeResult() {
		return new ModifyVoucherLockbyRangeResult();
	}

	/**
	 * Create an instance of {@link QueryVoucherResultMsg }
	 * 
	 */
	public QueryVoucherResultMsg createQueryVoucherResultMsg() {
		return new QueryVoucherResultMsg();
	}

	/**
	 * Create an instance of {@link QueryVoucherResult }
	 * 
	 */
	public QueryVoucherResult createQueryVoucherResult() {
		return new QueryVoucherResult();
	}

	/**
	 * Create an instance of {@link QueryVoucherRequestMsg }
	 * 
	 */
	public QueryVoucherRequestMsg createQueryVoucherRequestMsg() {
		return new QueryVoucherRequestMsg();
	}

	/**
	 * Create an instance of {@link QueryVoucherRequest }
	 * 
	 */
	public QueryVoucherRequest createQueryVoucherRequest() {
		return new QueryVoucherRequest();
	}

	/**
	 * Create an instance of {@link ModifyVoucherValidityPeriodRequestMsg }
	 * 
	 */
	public ModifyVoucherValidityPeriodRequestMsg createModifyVoucherValidityPeriodRequestMsg() {
		return new ModifyVoucherValidityPeriodRequestMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherValidityPeriodRequest }
	 * 
	 */
	public ModifyVoucherValidityPeriodRequest createModifyVoucherValidityPeriodRequest() {
		return new ModifyVoucherValidityPeriodRequest();
	}

	/**
	 * Create an instance of {@link ModifyVoucherActbyRangeResultMsg }
	 * 
	 */
	public ModifyVoucherActbyRangeResultMsg createModifyVoucherActbyRangeResultMsg() {
		return new ModifyVoucherActbyRangeResultMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherActbyRangeResult }
	 * 
	 */
	public ModifyVoucherActbyRangeResult createModifyVoucherActbyRangeResult() {
		return new ModifyVoucherActbyRangeResult();
	}

	/**
	 * Create an instance of {@link QueryRechargeLogResultMsg }
	 * 
	 */
	public QueryRechargeLogResultMsg createQueryRechargeLogResultMsg() {
		return new QueryRechargeLogResultMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherActResultMsg }
	 * 
	 */
	public ModifyVoucherActResultMsg createModifyVoucherActResultMsg() {
		return new ModifyVoucherActResultMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherActResult }
	 * 
	 */
	public ModifyVoucherActResult createModifyVoucherActResult() {
		return new ModifyVoucherActResult();
	}

	/**
	 * Create an instance of {@link ModifyVoucherLockResultMsg }
	 * 
	 */
	public ModifyVoucherLockResultMsg createModifyVoucherLockResultMsg() {
		return new ModifyVoucherLockResultMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherLockResult }
	 * 
	 */
	public ModifyVoucherLockResult createModifyVoucherLockResult() {
		return new ModifyVoucherLockResult();
	}

	/**
	 * Create an instance of {@link QueryRechargeLogRequestMsg }
	 * 
	 */
	public QueryRechargeLogRequestMsg createQueryRechargeLogRequestMsg() {
		return new QueryRechargeLogRequestMsg();
	}

	/**
	 * Create an instance of {@link QueryRechargeLogRequest }
	 * 
	 */
	public QueryRechargeLogRequest createQueryRechargeLogRequest() {
		return new QueryRechargeLogRequest();
	}

	/**
	 * Create an instance of {@link ModifyVoucherLockbyRangeRequestMsg }
	 * 
	 */
	public ModifyVoucherLockbyRangeRequestMsg createModifyVoucherLockbyRangeRequestMsg() {
		return new ModifyVoucherLockbyRangeRequestMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherLockbyRangeRequest }
	 * 
	 */
	public ModifyVoucherLockbyRangeRequest createModifyVoucherLockbyRangeRequest() {
		return new ModifyVoucherLockbyRangeRequest();
	}

	/**
	 * Create an instance of {@link ModifyVoucherActRequestMsg }
	 * 
	 */
	public ModifyVoucherActRequestMsg createModifyVoucherActRequestMsg() {
		return new ModifyVoucherActRequestMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherActRequest }
	 * 
	 */
	public ModifyVoucherActRequest createModifyVoucherActRequest() {
		return new ModifyVoucherActRequest();
	}

	/**
	 * Create an instance of {@link ModifyVoucherLockRequestMsg }
	 * 
	 */
	public ModifyVoucherLockRequestMsg createModifyVoucherLockRequestMsg() {
		return new ModifyVoucherLockRequestMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherLockRequest }
	 * 
	 */
	public ModifyVoucherLockRequest createModifyVoucherLockRequest() {
		return new ModifyVoucherLockRequest();
	}

	/**
	 * Create an instance of {@link ModifyVoucherValidityPeriodResultMsg }
	 * 
	 */
	public ModifyVoucherValidityPeriodResultMsg createModifyVoucherValidityPeriodResultMsg() {
		return new ModifyVoucherValidityPeriodResultMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherValidityPeriodResult }
	 * 
	 */
	public ModifyVoucherValidityPeriodResult createModifyVoucherValidityPeriodResult() {
		return new ModifyVoucherValidityPeriodResult();
	}

	/**
	 * Create an instance of {@link ModifyVoucherActbyRangeRequestMsg }
	 * 
	 */
	public ModifyVoucherActbyRangeRequestMsg createModifyVoucherActbyRangeRequestMsg() {
		return new ModifyVoucherActbyRangeRequestMsg();
	}

	/**
	 * Create an instance of {@link ModifyVoucherActbyRangeRequest }
	 * 
	 */
	public ModifyVoucherActbyRangeRequest createModifyVoucherActbyRangeRequest() {
		return new ModifyVoucherActbyRangeRequest();
	}

	/**
	 * Create an instance of {@link QueryRechargeLogResult.RecordItemGroup }
	 * 
	 */
	public QueryRechargeLogResult.RecordItemGroup createQueryRechargeLogResultRecordItemGroup() {
		return new QueryRechargeLogResult.RecordItemGroup();
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link FailListType
	 * }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "FailList", scope = ModifyVoucherActResult.class)
	public JAXBElement<FailListType> createModifyVoucherActResultFailList(FailListType value) {
		return new JAXBElement<FailListType>(_ModifyVoucherActResultFailList_QNAME, FailListType.class,
				ModifyVoucherActResult.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link SuccessListType
	 * }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "SuccessList", scope = ModifyVoucherActResult.class)
	public JAXBElement<SuccessListType> createModifyVoucherActResultSuccessList(SuccessListType value) {
		return new JAXBElement<SuccessListType>(_ModifyVoucherActResultSuccessList_QNAME, SuccessListType.class,
				ModifyVoucherActResult.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "Total", scope = ModifyVoucherActResult.class)
	public JAXBElement<Integer> createModifyVoucherActResultTotal(Integer value) {
		return new JAXBElement<Integer>(_ModifyVoucherActResultTotal_QNAME, Integer.class, ModifyVoucherActResult.class,
				value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link FailListType
	 * }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "FailList", scope = ModifyVoucherActbyRangeResult.class)
	public JAXBElement<FailListType> createModifyVoucherActbyRangeResultFailList(FailListType value) {
		return new JAXBElement<FailListType>(_ModifyVoucherActResultFailList_QNAME, FailListType.class,
				ModifyVoucherActbyRangeResult.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link SuccessListType
	 * }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "SuccessList", scope = ModifyVoucherActbyRangeResult.class)
	public JAXBElement<SuccessListType> createModifyVoucherActbyRangeResultSuccessList(SuccessListType value) {
		return new JAXBElement<SuccessListType>(_ModifyVoucherActResultSuccessList_QNAME, SuccessListType.class,
				ModifyVoucherActbyRangeResult.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "Total", scope = ModifyVoucherActbyRangeResult.class)
	public JAXBElement<Integer> createModifyVoucherActbyRangeResultTotal(Integer value) {
		return new JAXBElement<Integer>(_ModifyVoucherActResultTotal_QNAME, Integer.class,
				ModifyVoucherActbyRangeResult.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "OperationReason", scope = ModifyVoucherLockRequest.class)
	public JAXBElement<String> createModifyVoucherLockRequestOperationReason(String value) {
		return new JAXBElement<String>(_ModifyVoucherLockRequestOperationReason_QNAME, String.class,
				ModifyVoucherLockRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "OperationReason", scope = ModifyVoucherLockbyRangeRequest.class)
	public JAXBElement<String> createModifyVoucherLockbyRangeRequestOperationReason(String value) {
		return new JAXBElement<String>(_ModifyVoucherLockRequestOperationReason_QNAME, String.class,
				ModifyVoucherLockbyRangeRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "OperationReason", scope = ModifyVoucherActRequest.class)
	public JAXBElement<String> createModifyVoucherActRequestOperationReason(String value) {
		return new JAXBElement<String>(_ModifyVoucherLockRequestOperationReason_QNAME, String.class,
				ModifyVoucherActRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "Total", scope = ModifyVoucherLockbyRangeResult.class)
	public JAXBElement<Integer> createModifyVoucherLockbyRangeResultTotal(Integer value) {
		return new JAXBElement<Integer>(_ModifyVoucherActResultTotal_QNAME, Integer.class,
				ModifyVoucherLockbyRangeResult.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "Total", scope = ModifyVoucherValidityPeriodResult.class)
	public JAXBElement<Integer> createModifyVoucherValidityPeriodResultTotal(Integer value) {
		return new JAXBElement<Integer>(_ModifyVoucherActResultTotal_QNAME, Integer.class,
				ModifyVoucherValidityPeriodResult.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "OperationReason", scope = ModifyVoucherActbyRangeRequest.class)
	public JAXBElement<String> createModifyVoucherActbyRangeRequestOperationReason(String value) {
		return new JAXBElement<String>(_ModifyVoucherLockRequestOperationReason_QNAME, String.class,
				ModifyVoucherActbyRangeRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "EndDate", scope = QueryRechargeLogRequest.class)
	public JAXBElement<String> createQueryRechargeLogRequestEndDate(String value) {
		return new JAXBElement<String>(_QueryRechargeLogRequestEndDate_QNAME, String.class,
				QueryRechargeLogRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "CardBEID", scope = QueryRechargeLogRequest.class)
	public JAXBElement<Integer> createQueryRechargeLogRequestCardBEID(Integer value) {
		return new JAXBElement<Integer>(_QueryRechargeLogRequestCardBEID_QNAME, Integer.class,
				QueryRechargeLogRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "SerialNo", scope = QueryRechargeLogRequest.class)
	public JAXBElement<String> createQueryRechargeLogRequestSerialNo(String value) {
		return new JAXBElement<String>(_QueryRechargeLogRequestSerialNo_QNAME, String.class,
				QueryRechargeLogRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "RechargeNumber", scope = QueryRechargeLogRequest.class)
	public JAXBElement<String> createQueryRechargeLogRequestRechargeNumber(String value) {
		return new JAXBElement<String>(_QueryRechargeLogRequestRechargeNumber_QNAME, String.class,
				QueryRechargeLogRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "StartDate", scope = QueryRechargeLogRequest.class)
	public JAXBElement<String> createQueryRechargeLogRequestStartDate(String value) {
		return new JAXBElement<String>(_QueryRechargeLogRequestStartDate_QNAME, String.class,
				QueryRechargeLogRequest.class, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}}
	 * 
	 */
	@XmlElementDecl(namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", name = "Total", scope = ModifyVoucherLockResult.class)
	public JAXBElement<Integer> createModifyVoucherLockResultTotal(Integer value) {
		return new JAXBElement<Integer>(_ModifyVoucherActResultTotal_QNAME, Integer.class,
				ModifyVoucherLockResult.class, value);
	}

}
