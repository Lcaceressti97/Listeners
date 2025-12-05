/**
 * Broker.java
 * Broker
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.broker.business;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.UnsupportedEncodingException;
import java.text.MessageFormat;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.broker.cache.BrokerCache;
import hn.com.tigo.josm.broker.cache.CacheBpm;
import hn.com.tigo.josm.broker.cache.ParameterCache;
import hn.com.tigo.josm.broker.cache.ProductCache;
import hn.com.tigo.josm.broker.compiler.ExecutionBlockGenerator;
import hn.com.tigo.josm.broker.interceptor.BrokerInterceptorBinding;
import hn.com.tigo.josm.common.broker.compiler.task.BrokerConstants;
import hn.com.tigo.josm.common.broker.compiler.task.ExecutionBlock;
import hn.com.tigo.josm.common.cache.CacheData;
import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.dto.OrderExecutionRequest;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;
import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.exceptions.OrchestratorException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.interfaces.BrokerLocal;
import hn.com.tigo.josm.common.interfaces.BrokerRemote;
import hn.com.tigo.josm.common.interfaces.OrderBootstrapperLocal;
import hn.com.tigo.josm.common.order.AdditionalParameters;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.Parameter;
import hn.com.tigo.josm.common.util.JOSMConstants;
import hn.com.tigo.josm.component.dto.JOSMResponse;
import hn.com.tigo.josm.jdbc.entities.AdapterBpmFileVersion;
import hn.com.tigo.josm.jdbc.entities.Product;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Broker.
 * 
 * The Broker is the responsible of receive Order requests, execute the task of
 * compile bpm's and delivery this compilation to the Orchestrator.
 * 
 * @author Juan Pablo Gomez - Harold Castillo
 * @version 1.0
 * @since 17/10/2014 03:28:34 PM 2014
 */

@Stateless
@TransactionAttribute(value = TransactionAttributeType.REQUIRES_NEW)
public class Broker implements BrokerLocal, BrokerRemote {

	/** This attribute will store an instance of log4j for Broker class. */
	private static final Logger LOGGER = Logger.getLogger(Broker.class);

	/** Attribute that determine _orchestrator. */
	@EJB
	private OrderBootstrapperLocal _orchestrator;

	/**
	 * Attribute that manages the parameter cache.
	 */
	@EJB
	private ParameterCache _parameterCache;

	/** The _product cache. */
	@EJB
	private ProductCache _productCache;

	/** Attribute that determine _brokerCache. */
	@EJB
	private BrokerCache _brokerCache;

	/** The service session. */
	@EJB
	private ServiceSession serviceSession;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.tigo.com.josm.broker.business.BrokerLocal#executeOrder(hn.tigo.com
	 * .josm.common.dto.OrderRequest)
	 */
	@Override
	@BrokerInterceptorBinding
	public OrderResponse executeOrder(final MetaOrderRequest orderRequest) throws BrokerException {

		LOGGER.info("Broker execute ".concat(orderRequest.toString()));

		final ComplexOrderRequest complexProductOrderRequest = orderRequest.getComplexOrderRequest();
		final List<OrderRequestDetail> simpleProductRequestList = complexProductOrderRequest.getOrderRequestDetail();

		final OrderExecutionRequest orderExecutionRequest = new OrderExecutionRequest();
		orderExecutionRequest.setMetaOrderRequest(orderRequest);

		int orderIndex = 0;

		for (final OrderRequestDetail orderRequestDetail : simpleProductRequestList) {
			try {
				final CacheData<Product> productCache = _productCache.getCacheProduct(orderRequestDetail.getProductId(), orderRequestDetail.getOrderType(),
						orderIndex);
				final Product product = productCache.getData();
				setProductInformation(orderRequestDetail, product);

				_parameterCache.enrichParameters(orderRequestDetail);

				final Long productfamily = product.getProductFamilyId();

				final CacheBpm cacheBpm = _brokerCache.getCacheBpm(productfamily, orderRequestDetail.getOrderType());
				orderExecutionRequest.getOrderExecutionBlock().add(cacheBpm.getData());

			} catch (BrokerException e) {
				LOGGER.error(e);
				throw new BrokerException(orderIndex, e.getErrorCode(), e.getMessage(), e);
			}
			orderIndex++;
		}

		try {
			return _orchestrator.executeOrder(orderExecutionRequest);
		} catch (OrchestratorException e) {
			throw new BrokerException(e.getErrorCode(), e.getMessage(), e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.interfaces.BrokerLocal#changeStatusProduct(java.
	 * lang.Long, java.lang.String, java.lang.Boolean)
	 */
	@Override
	public JOSMResponse changeStatusProduct(final Long productId, final EnumOrderType orderType, final Boolean enable) throws BrokerException {
		_productCache.getCacheProduct(productId, orderType, 1).getData().setProductState(enable);
		final JOSMResponse response = new JOSMResponse();
		response.setResponseCode("0");
		response.setResponseDescription(String.format(BrokerConstants.CHANGE_STATUS_PRO_SUCCESS, productId, orderType, enable ? "enable" : "disable"));

		return response;
	}

	/**
	 * Method responsible to adds the product information into additional
	 * parameters.
	 *
	 * @param requestDetail
	 *            the request detail
	 * @param product
	 *            the product
	 */
	private void setProductInformation(final OrderRequestDetail requestDetail, final Product product) {
		if (requestDetail.getAdditionalParameters() == null) {
			requestDetail.setAdditionalParameters(new AdditionalParameters());
		}
		final AdditionalParameters params = requestDetail.getAdditionalParameters();
		params.getParameter().add(createParameter(BrokerConstants.PRODUCT_NAME_PARAM, product.getName()));
		params.getParameter().add(createParameter(BrokerConstants.PRODUCT_DESC_PARAM, product.getDescription()));
	}

	/**
	 * Method responsible to creates the parameter object.
	 *
	 * @param key
	 *            the key
	 * @param value
	 *            the value
	 * @return the parameter
	 */
	private Parameter createParameter(final String key, final String value) {
		final Parameter param = new Parameter();
		param.setKey(key);
		param.setValue(value);
		return param;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.interfaces.BrokerLocal#compileBpmn(java.lang.
	 * String)
	 */
	@Override
	public JOSMResponse compileBpmn(final Long productFamilyId, final String orderType) throws BrokerException {

		List<SessionBase> sessionBaseList = null;
		JOSMResponse response = null;

		try {
			sessionBaseList = serviceSession.getSessionBaseList(JOSMConstants.PARTITION_FILE);

			for (SessionBase sessionBase : sessionBaseList) {
				final AdapterBpmFileVersion currentBPM = new AdapterBpmFileVersion(sessionBase);

				final List<AdapterBpmFileVersion> currentBPMList = currentBPM.executeSelectStatement(AdapterBpmFileVersion.SELECT_STATEMENT, productFamilyId,
						orderType);

				if (currentBPMList.isEmpty()) {
					final String errorMessage = MessageFormat.format(EnumValidateResponse.CONFIGURATION_ERROR.getMessage(), "BPMN not found");
					LOGGER.error(errorMessage);
					throw new BrokerException(EnumValidateResponse.CONFIGURATION_ERROR.getCode(), errorMessage);
				}

				final AdapterBpmFileVersion adapterBpmFileVersion = currentBPMList.get(0);
				if(adapterBpmFileVersion.getValue() == null || adapterBpmFileVersion.getValue().isEmpty()){					
					LOGGER.error(EnumValidateResponse.INVALID_XML.getMessage());
					throw new BrokerException(EnumValidateResponse.INVALID_XML.getCode(), EnumValidateResponse.INVALID_XML.getMessage());
				}
				
				final InputStream xmlBpmInputStream = new ByteArrayInputStream(adapterBpmFileVersion.getValue().getBytes("utf-8"));

				final ExecutionBlockGenerator generator = _brokerCache.compileBpmn(xmlBpmInputStream);
				final ExecutionBlock executionBlock = generator.generate();

				final byte[] objectCompiled = objectToArrayBytes(executionBlock);

				currentBPM.executeUpdateStatement(AdapterBpmFileVersion.UPDATE_BPMN_COMPILED, objectCompiled, adapterBpmFileVersion.getKey());
			}

			response = new JOSMResponse();
			response.setResponseCode(BrokerConstants.COMPILATION_SUCCESS_CODE);
			response.setResponseDescription(BrokerConstants.COMPILATION_SUCCESS_MESSAGE);

		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BrokerException(e.getErrorCode(), e.getMessage(), e);
		} catch (BPMNCompilerException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BrokerException(e.getErrorCode(), e.getMessage(), e);
		} catch (UnsupportedEncodingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BrokerException(e.getMessage(), e);
		} finally {
			if (sessionBaseList != null) {
				closeSessionList(sessionBaseList);
			}
		}

		return response;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.interfaces.BrokerLocal#compileXml(java.lang.
	 * String)
	 */
	@Override
	public byte[] compileXml(final String xml) throws BrokerException {
		InputStream xmlBpmInputStream = null;
		byte[] objectCompiled = null;
		try {
			xmlBpmInputStream = new ByteArrayInputStream(xml.getBytes("utf-8"));
			final ExecutionBlockGenerator generator = _brokerCache.compileBpmn(xmlBpmInputStream);
			final ExecutionBlock executionBlock = generator.generate();
			objectCompiled = objectToArrayBytes(executionBlock);
		} catch (UnsupportedEncodingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BrokerException(e.getMessage(), e);
		} catch (BPMNCompilerException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BrokerException(e.getErrorCode(), e.getMessage(), e);
		}

		return objectCompiled;
	}

	/**
	 * Method responsible to close the session base list.
	 *
	 * @param sessionBaseList
	 *            the session base list
	 */
	private void closeSessionList(final List<SessionBase> sessionBaseList) {
		for (SessionBase sessionBase : sessionBaseList) {
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}
	}

	/**
	 * Method responsible to convert object to array bytes.
	 *
	 * @param object
	 *            the object
	 * @return the byte[]
	 * @throws BrokerException
	 *             the broker exception
	 */
	private byte[] objectToArrayBytes(final Object object) throws BrokerException {
		ByteArrayOutputStream outStream = null;
		ObjectOutput objectOut = null;
		byte[] result = null;

		try {
			outStream = new ByteArrayOutputStream();
			objectOut = new ObjectOutputStream(outStream);
			objectOut.writeObject(object);
			result = outStream.toByteArray();
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BrokerException(EnumValidateResponse.UNHANDLED_ERROR.getCode(), e.getMessage(), e);
		} finally {
			try {
				if (outStream != null) {
					outStream.close();
				}
			} catch (IOException e) {
				LOGGER.warn("Could dont close OutputStream" + e.getMessage());
			}

			try {
				if (objectOut != null) {
					objectOut.close();
				}
			} catch (IOException e) {
				LOGGER.warn("Could dont close ObjectOutput" + e.getMessage());
			}
		}

		return result;

	}

}
