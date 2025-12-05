package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.UUID;

import hn.com.tigo.josm.cbs.driver.common.AccountAdjustmentType;
import hn.com.tigo.josm.cbs.driver.common.AcctType;
import hn.com.tigo.josm.cbs.driver.common.ActiveMode;
import hn.com.tigo.josm.cbs.driver.common.BalanceType;
import hn.com.tigo.josm.cbs.driver.common.BundleFlag;
import hn.com.tigo.josm.cbs.driver.common.CbsClass;
import hn.com.tigo.josm.cbs.driver.common.CustLevel;
import hn.com.tigo.josm.cbs.driver.common.CustNodeType;
import hn.com.tigo.josm.cbs.driver.common.CustType;
import hn.com.tigo.josm.cbs.driver.common.EffectMode;
import hn.com.tigo.josm.cbs.driver.common.Gender;
import hn.com.tigo.josm.cbs.driver.common.IDType;
import hn.com.tigo.josm.cbs.driver.common.NetworkType;
import hn.com.tigo.josm.cbs.driver.common.OfferingClass;
import hn.com.tigo.josm.cbs.driver.common.OfferingExpireMode;
import hn.com.tigo.josm.cbs.driver.common.OfferingInstanceStatus;
import hn.com.tigo.josm.cbs.driver.common.PackageFlag;
import hn.com.tigo.josm.cbs.driver.common.PayMethod;
import hn.com.tigo.josm.cbs.driver.common.PaymentType;
import hn.com.tigo.josm.cbs.driver.common.PrimaryFlag;
import hn.com.tigo.josm.cbs.driver.common.ProductType;
import hn.com.tigo.josm.cbs.driver.common.PropType;
import hn.com.tigo.josm.cbs.driver.common.SegmentClient;
import hn.com.tigo.josm.cbs.driver.common.Status;
import hn.com.tigo.josm.cbs.driver.common.SubIdentityType;
import hn.com.tigo.josm.cbs.driver.common.Title;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;

public class AdapterTest {
	public static AdapterTest adapterTest = new AdapterTest();
	public static final String Currency = "1061";
	public static final String Language = "2047";
	public static final String nationality = "HONDURE�O";
	public static final String birthday = "19991012000000";
	public static final String country = "HONDURAS";
	public static final String department = "FRANCISCO MORAZAN";
	public static final String city = "TEGUCIGALPA";
	public static final String addressKey = "Ad-1";
	public static final String addressValue = "Edificio Santa Esmeralda";
	public static final String firstName = "cpe";
	public static final String middleName = "cbs";
	public static final String lastName = "junit";
	public static final String idNumber = "08011987458962";
	public static final String idValidity = "20301212000000";
	public static final String dftPwd = "password";
	public static final String custSegment = SegmentClient.GOV.name();
	public static final String languageCode = Language;
	public static final String dftCurrencyID = Currency;
	public static final String custLevel = CustLevel.STANDARD.getValue();
	public static final String custLoyalty = CustLevel.STANDARD.getValue();
	public static final String custType = CustType.INDIVIDUAL_CUSTOMER.getValue();
	public static final String custNodeType = CustNodeType.INDIVIDUAL.getValue();
	public static final String custClass = CbsClass.TEST.getValue();
	public static final String idType = IDType.PERSONAL_IDENTIFICATION_CARD.getValue();
	public static final String title = Title.MR.getValue();
	public static final String gender = Gender.MALE.getValue();
	public static final String billCycleType = "25";
	public static final String acctType = AcctType.PAYMENT_ACCOUNT.getValue();
	public static final String paymentType = PaymentType.PREPAID.getValue();
	public static final String acctClass = CbsClass.FORMAL.getValue();
	public static final String initBalance = "10000000000";
	public static final String acctPayMethod = PayMethod.ACTIVE_PAYMENT.getValue();
	public static final String limitType = "C_DEFAULT_INIT_CREDIT_LMT_POS";
	public static final String limitValue = "0";
	public static final String customerId = customerCode();
	public static final String acctKey = getCode();
	public static final String networkType = NetworkType.GSM.getValue();
	public static final String status = Status.ACTIVE.getValue();
	public static final String bundleFlag = BundleFlag.SIMPLE.getValue();
	public static final String brand = "1966632237";
	public static final String primaryFlagSubIdentity = PrimaryFlag.SubIdentity.PRIMARY_IDENTIFIER.getValue();
	public static final String primaryFlagProductInst = PrimaryFlag.ProductInst.MAIN_PRODUCT.getValue();
	public static final String subscriber = "90909196";
	public static final String activeTimeLimit = "20191212120000";
	public static final String packageFlag = PackageFlag.ATOMIC.getValue();
	public static final String productType = ProductType.NETWORK_SERVICE.getValue();
	public static final String productId = "1053";
	public static final String offeringID = "771471051";
	public static final String offeringClass = OfferingClass.INDIVIDUAL_OFFERING.getValue();
	public static final String subIdentityType = SubIdentityType.MSISDN.getValue();
	public static final String subLevel = "1";
	public static final String simplePropertyCode = "C_HANDSET_TYPE";
	public static final String simplePropertyValue = "L";
	public static final String subscriberSubClass = CbsClass.TEST.getValue();
	public static final String offeringPurchase = "test-regrasiones";
	public static final String effectiveMode = EffectMode.IMMEDIATELY.getValue();
	public static final String effectiveTime = "20180519114500";
	public static final String expireTime = "20181103000000";
	public static final String activationMode = ActiveMode.AUTOMATIC_ACTIVATION.getValue();
	public static final String propCode = CbsDriverConstants.C_REMARCKS_PARAM;
	public static final String propType = PropType.SIMPLE.getValue();
	public static final String propValue = "CPE;1;prueba;0;";
	public static final String offeringInstanceStatus = OfferingInstanceStatus.ACTIVE.getValue();
	public static final String expirationTime = "20180512101000";
	public static final String offeringExpireMode = OfferingExpireMode.NEXT_BILL_CYCLE.getValue();
	public static final String suplementaryOfferingId = "569728761";
	public static final String balanceType = BalanceType.PREPAID_MAIN.getValue();
	public static final String adjustmentType = AccountAdjustmentType.CR.getValue();
	public static final String adjustmentAmt = "1000000000";
	public static final String adjustmentSerialNo = getCode();
	public static final String adjustmentTypePropCode = "C_ADJUST_TYPE";
	public static final String adjustmentTypePropValue = "2";
	public static final String deductionSerialNo = getCode();
	public static final String deductionChargeCode = "C_FEE_DEDUCTION_CHARGE_CODE";
	public static final String deductionChargeAtm = "10.";
	public static final String effectiveModeActtBillCycle = EffectMode.NEXT_BILL_CYCLE.getValue();
	public static final String subIdentity = subscriber + "_MSISDN";
	public static final String newSubIdentity = subscriber + "2_MSISDN";
	public static final String subGroupKey = UUID.randomUUID().toString();

	private AdapterTest() {
	}

	private static String customerCode() {
		return "UT".concat(getCode());
	}

	private static String getCode() {
		final SimpleDateFormat simpleDate = new SimpleDateFormat("YYYYMMDDHHmmSS");
		return simpleDate.format(Calendar.getInstance().getTime());
	}
}
