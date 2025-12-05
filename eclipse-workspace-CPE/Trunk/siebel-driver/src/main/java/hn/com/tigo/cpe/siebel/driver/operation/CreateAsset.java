/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.siebel.driver.operation;

import java.nio.charset.StandardCharsets;

import com.tigo.bpel.process.siebel.activation.schema.v1.ClientListType;
import com.tigo.bpel.process.siebel.activation.schema.v1.ParameterListType;
import com.tigo.bpel.process.siebel.activation.schema.v1.RequestType;
import com.tigo.common.parameter.v1.ParameterType;
import com.tigo.entity.client.v1.ClientType;

import hn.com.tigo.cpe.siebel.driver.common.CreateAssetEntity;
import hn.com.tigo.cpe.siebel.driver.common.Parameter;
import hn.com.tigo.cpe.siebel.driver.core.AbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The Class CreateAsset, is used to activate the services of client.
 *
 * @author David Diaz
 * @version 1.0
 * @since 11/05/2018 2:37 P.M.
 */
public class CreateAsset extends AbstractDriver<RequestType> {

	/**
	 * Instantiates a new CreateAsset.
	 *
	 * @param createAssetEntity            The entity with the information necessary to the operation.
	 * @throws AdapterException the adapter exception
	 */
	public CreateAsset(CreateAssetEntity createAssetEntity) throws AdapterException {
		super();
		this.activationType = createAssetEntity.getActivationType();
		this.platform = createAssetEntity.getPlatform();
		this.asset = createAssetEntity.getAsset();
		this.simcardId = createAssetEntity.getSimcardId();
		this.msisdn = createAssetEntity.getMsisdn();
		this.billing = createAssetEntity.getBilling();
		this.docType = createAssetEntity.getDocType();
		this.docCountry = createAssetEntity.getDocCountry();
		this.clientType = createAssetEntity.getClientType();
		this.lastName = createAssetEntity.getLastName();
		this.firstName = createAssetEntity.getFirstName();
		this.typeClient = createAssetEntity.getTypeClient();
		this.valueClient = createAssetEntity.getValueClient();
		this.transactionId = createAssetEntity.getTransactionId();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.siebel.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		ParameterListType parameterListType = new ParameterListType();
		ClientListType clientListType = new ClientListType();
		RequestType requestType = new RequestType();

		ClientType clientTypeObject = new ClientType();
		clientTypeObject.setType(typeClient);
		clientTypeObject.setValue(valueClient);
		clientListType.getClient().add(clientTypeObject);

		ParameterType parameterType = new ParameterType();
		parameterType.setName(Parameter.ACTIVATION_TYPE.name());
		parameterType.setValue(activationType);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.PLATFORM.name());
		parameterType.setValue(platform);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.ASSET.name());
		parameterType.setValue(asset);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.SIMCARD_ID.name());
		parameterType.setValue(simcardId);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.MSISDN.name());
		parameterType.setValue(msisdn);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.BILLING.name());
		parameterType.setValue(billing);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.DOC_TYPE.name());
		parameterType.setValue(docType);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.DOC_COUNTRY.name());
		parameterType.setValue(docCountry);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.CLIENT_TYPE.name());
		parameterType.setValue(clientType);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.LAST_NAME.name());
		parameterType.setValue(lastName);
		parameterListType.getParameter().add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName(Parameter.FIRST_NAME.name());
		parameterType.setValue(firstName);
		parameterListType.getParameter().add(parameterType);

		requestType.setClientList(clientListType);
		requestType.setParameterList(parameterListType);

		final String request = getRequest(requestType, RequestType.class, transactionId);
		final String response = httpConnector.invoke(request, StandardCharsets.UTF_8);

		return generateResponse(response, "v1:ActivationResponse");

	}

}
