package hn.com.tigo.josm.service.consumer.ejb.test;

import javax.ejb.embeddable.EJBContainer;
import javax.xml.datatype.DatatypeFactory;

import hn.com.tigo.josm.service.consumer.ejb.BpmEjb;
import hn.com.tigo.josm.service.consumer.ejb.DataTransferEJB;
import hn.com.tigo.josm.service.consumer.ejb.MessageBundleEjb;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ParamEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyInstanceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductBpmVersionEJB;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductFamilyEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductMessageEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductParamEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductPolicyInstanceEjb;
import hn.com.tigo.josm.service.consumer.ejb.RolEjb;
import hn.com.tigo.josm.service.consumer.ejb.jmx.JosmServiceConsumerManagerMXBean;

/**
 * The class AbstractTest contains the <Usage of this class> for PromotionEngine
 * project.
 *
 * @author Gary Gonzalez Zepeda <ggzepeda@latam.stefanini.com/>
 * @version 1.0.0
 * @since Feb 11, 2017
 */
public abstract class AbstractTest {

	/** The container. */
	private static EJBContainer container;

	/** The i product family. */
	protected static ProductFamilyEjb iProductFamily;

	/** The i product. */
	protected static ProductEjb iProduct;

	/** The i message bundle. */
	protected static MessageBundleEjb iMessageBundle;

	/** The i product message. */
	protected static ProductMessageEjb iProductMessage;

	/** The i param. */
	protected static ParamEjb iParam;

	/** The i product param. */
	protected static ProductParamEjb iProductParam;

	/** The i policy. */
	protected static PolicyEjb iPolicy;

	/** The i policy instance. */
	protected static PolicyInstanceEjb iPolicyInstance;

	/** The i product policy instance. */
	protected static ProductPolicyInstanceEjb iProductPolicyInstance;

	/** The i bpm version. */
	protected static BpmEjb iBpmVersion;

	/** The i product BPM version. */
	protected static ProductBpmVersionEJB iProductBPMVersion;

	/** The i rol mock. */
	protected static RolEjb iRolEjb;

	/** The josm service consumer manager MX bean. */
	protected static JosmServiceConsumerManagerMXBean josmServiceConsumerManagerMXBean;

	/** The nexus service ejb. */
	protected static NexusServiceEjb nexusServiceEjb;

	/** The i data transfer. */
	protected static DataTransferEJB iDataTransfer;
	
	/**
	 * The data type factory.
	 */
	protected static DatatypeFactory datatypeFactoryHolder;

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest() throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		iProductFamily = (ProductFamilyEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/ProductFamilyEjb");
		iProduct = (ProductEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/ProductEjb");
		iMessageBundle = (MessageBundleEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/MessageBundleEjb");
		iProductMessage = (ProductMessageEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/ProductMessageEjb");
		iParam = (ParamEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/ParamEjb");
		iProductParam = (ProductParamEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/ProductParamEjb");
		iPolicy = (PolicyEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/PolicyEjb");
		iPolicyInstance = (PolicyInstanceEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/PolicyInstanceEjb");
		iProductPolicyInstance = (ProductPolicyInstanceEjb) AbstractTest.getContainer().getContext()
				.lookup("java:global/JOSM-ServiceConsumer-ejb/ProductPolicyInstanceEjb");
		iBpmVersion = (BpmEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/BpmEjb");
		iProductBPMVersion = (ProductBpmVersionEJB) AbstractTest.getContainer().getContext()
				.lookup("java:global/JOSM-ServiceConsumer-ejb/ProductBpmVersionEJB");
		iRolEjb = (RolEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/RolEjb");
		josmServiceConsumerManagerMXBean = (JosmServiceConsumerManagerMXBean) AbstractTest.getContainer().getContext()
				.lookup("java:global/JOSM-ServiceConsumer-ejb/JosmServiceConsumerManagerMXBean");
		nexusServiceEjb = (NexusServiceEjb) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/NexusServiceEjb");
		iDataTransfer = (DataTransferEJB) AbstractTest.getContainer().getContext().lookup("java:global/JOSM-ServiceConsumer-ejb/DataTransferEJB");
		
	}

	/**
	 * Method responsible to gets the container.
	 *
	 * @return the container
	 */
	public static EJBContainer getContainer() {
		return container;
	}

}
