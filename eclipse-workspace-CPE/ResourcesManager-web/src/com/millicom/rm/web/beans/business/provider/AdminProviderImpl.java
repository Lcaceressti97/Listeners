package com.millicom.rm.web.beans.business.provider;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.BooleanUtils;
import org.primefaces.model.DualListModel;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileConfiguration;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.Country;
import com.millicom.rm.entity.business.MCContractType;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.SupervisorProvider;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.ProviderMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerProviderRemote;
import com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorForward;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * AdminProviderImpl.
 *
 * @author stefanini
 */
public class AdminProviderImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete,
		BehaviorEdit, BehaviorSave, BehaviorForward, BehaviorImport, Serializable {

	/** The serialVersionUID attribute. */
	private static final long serialVersionUID = 1L;

	/** The provider attribute. */
	private Provider provider;

	/** The providerList attribute. */
	private ProviderList providerList;
	
	/** The listValidations attribute. */
	private List<DetailError> listValidations;

	/** The ID_FIELD_LEGAL_NAME constant. */
	private static final String ID_FIELD_LEGAL_NAME = "formProviderActions:legalName";

	/** The ID_FIELD_NAME constant. */
	private static final String ID_FIELD_NAME = "formProviderActions:name";
	
	/** The ID_FIELD_CONTACT_NAME constant. */
	private static final String ID_FIELD_CONTACT_NAME = "formProviderActions:contactName";

	/** The ID_FIELD_PHONE_NUMBER_CONTACT_1 constant. */
	private static final String ID_FIELD_PHONE_NUMBER_CONTACT_1 = "formProviderActions:phoneNumberContact1";

	/** The ID_FIELD_EMAIL constant. */
	private static final String ID_FIELD_EMAIL = "formProviderActions:email";

	/** The ID_FIELD_EMAIL constant. */
	private static final String ID_FIELD_CONTRACT_TYPE = "formProviderActions:contractType";
	
	/** The ID_FIELD_ADDRESS constant. */
	private static final String ID_FIELD_ADDRESS = "formProviderActions:address";
	
	/** The ID_FIELD_LONGITUDE constant. */
	private static final String ID_FIELD_LONGITUDE = "formProviderActions:longitude";
	
	/** The ID_FIELD_LATITUDE constant. */
	private static final String ID_FIELD_LATITUDE = "formProviderActions:latitude";

	/** Attribute that determine logger. */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminProviderImpl.class);

	/** Attribute that determine a Constant of PAGE_PROVIDER_FORM. */
	private static final String PAGE_PROVIDER_FORM = "providerForm.xhtml";

	/** Attribute that determine a Constant of PAGE_ADMIN_PROVIDER. */
	private static final String PAGE_ADMIN_PROVIDER = "adminProvider.xhtml";

	/** The countryParameter. */
	private SystemParameter countryParameter;



	/** Attribute that determine isSupervisor. */
	private String email1;
	
	/** Attribute that determine email2. */
	private String email2;
	
	/** Attribute that determine email3. */
	private String email3;
	
	/** Attribute that determine email4. */
	private String email4;
	
	/** Attribute that determine email5. */
	private String email5;
	
	/** Attribute that determine emailCount. */
	private Integer emailCount;
	
	/** Attribute that determine listo of providers by supervisor */
	private DualListModel<Provider> providerDualList = new DualListModel<Provider>();
	
	/** Gets an instance of the ManagerProviderBean for operations over Provider */
	private IManagerProviderRemote providerManager;
	
	private Map<Provider, List<Provider>> providersSupervisors;
	
	private Provider globalSupervisor;
	
	private static final Long ID_NO_SUPERVISOR = -1L;

	/** The listRequiredFields attribute. */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_LEGAL_NAME, "legalName"),
			new DetailValidationRequiredField(ID_FIELD_NAME, "name"), new DetailValidationRequiredField(
					ID_FIELD_CONTACT_NAME, "contactName"), new DetailValidationRequiredField(
					ID_FIELD_PHONE_NUMBER_CONTACT_1, "contactPhone1"), new DetailValidationRequiredField(
					ID_FIELD_EMAIL+1, "email"), new DetailValidationRequiredField(ID_FIELD_CONTRACT_TYPE,
					"contractType"),new DetailValidationRequiredField( ID_FIELD_LONGITUDE,"provlongitude"),
					new DetailValidationRequiredField(ID_FIELD_LATITUDE,"provlatitude"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		if(providerManager == null)
			providerManager = HandlerLookupEjb.getProviderManager();
		
		globalSupervisor = providerManager.getSupervisor();
		
		// validate that shows providers pick list to global supervisor
		fillProvidersSupervisorMap();
		
		provider = new Provider();
		provider.setStatus(EnumStatus.ACTIVE);
		providerList = new ProviderList();
		providerList.populateQueryParams(provider);
		provider.setContractType(new MCContractType());
		
		emailCount = 1;
		email1 = "";
		email2 = "";
		email3 = "";
		email4 = "";
		email5 = "";
		
		listValidations = new ArrayList<DetailError>();
		countryParameter = HandlerLookupEjb.getSystemParameterManager().getSystemParameter(
				EnumSystemParameterName.CODE_COUNTRY);
	}
	
	/**
	 * Fill map providersSupervisors with actual active supervisors and providers in DB.
	 * Puts providers without supervisor in map with key = new Provider(-1)
	 * 
	 * @throws BasePersistenceException 
	 */
	private void fillProvidersSupervisorMap() throws BasePersistenceException {
		providersSupervisors = new HashMap<Provider, List<Provider>>();
		IManagerSupervisorProviderRemote supervisorProviderManager = HandlerLookupEjb.getSupervisorProviderManager();
		List<SupervisorProvider> providersSupervisorsList = supervisorProviderManager.getAllProviders();
		
		// Convert list of actives supervisors to map
		Iterator<SupervisorProvider> i = providersSupervisorsList.iterator();
		SupervisorProvider sp;
		
		while(i.hasNext() && (sp = i.next()) != null){
			if(!providersSupervisors.containsKey(sp.getSupervisor()))
				providersSupervisors.put(sp.getSupervisor(), new ArrayList<Provider>());
			
			providersSupervisors.get(sp.getSupervisor()).add(sp.getProvider());
		}
	}

	/**
	 * Init dual list of providers with active providers without supervisor and not supervisors
	 */
	private void initDuallistProviders(){
		providerDualList = new DualListModel<Provider>();
		
		// Sets as source all providers that haven't supervisor
		CollectionUtil.addAllIfNotNull(providerDualList.getSource(), providersSupervisors.get(new Provider(ID_NO_SUPERVISOR)));
		providerDualList.getSource().remove(provider);
		// Sets as target all providers that belong to selected provider
		if(provider != null && provider.getId() != null)
			CollectionUtil.addAllIfNotNull(providerDualList.getTarget(), providersSupervisors.get(provider));
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		providerList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		provider = (Provider) providerList.getObjNewRow().clone();
		provider.setStatus(EnumStatus.ACTIVE);
		providerList = new ProviderList();
		providerList.populateQueryParams(provider);
		return !providerList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<Provider> selectedProviderList = providerList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (selectedProviderList == null || selectedProviderList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (Provider selected : selectedProviderList) {

			String prividerName = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_PROVIDER_INACTIVE, prividerName);
			}

			try {
				SupervisorProvider supervisor = HandlerLookupEjb.getSupervisorProviderManager().getSupervisor(selected);
				
				if(supervisor != null)
					resultMessage.addResultMessage(
							KeyMessages.ERROR_PROVIDER_RELATION_SUPERVISOR_DELETE,
							selected.getName(), supervisor.getSupervisor().getName()
					);
				else
					providerManager.markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {
				logger.debug("The provider can not be deleted, it has related information ", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_PROVIDER_INFO_ASSOCIATED, prividerName);
			}

			init();

			if(resultMessage.getResultMessage() != null && resultMessage.getResultMessage().isEmpty())
				resultMessage.addResultMessage(KeyMessages.INFO_PROVIDER_SUCCESS_DELETE, prividerName);
		}

		return resultMessage;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty() && provider.getId() != null) {
			
			// validate uncheck in supervisor for delete previous relationships with providers
			if(provider.getSupervisor() != null && !provider.getSupervisor()){
				provider.setProviders(new ArrayList<Provider>());
			} else {
				provider.setProviders(providerDualList.getTarget());
			}
			
			providerManager.update(provider);
			String providerName = provider.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_PROVIDER_SUCCESS_UPDATE, new Object[] { providerName });
		}
		
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
	 */
	@Override
	public void validateEdit() throws ValidationException {
		listValidations = new ArrayList<DetailError>();

		if (provider != null && provider.getId() != null) {
			provider.setEmail(buildEmaillList());
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(provider,
					listRequiredFields));

			if (provider.getSupervisor() != null && provider.getSupervisor()) {

				List<DetailValidationRequiredField> listRequiredFields2 = new ArrayList<DetailValidationRequiredField>();

				listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(
						provider, listRequiredFields2));
			}
			
			validateEmail();
			
			Boolean existItem = Boolean.FALSE;
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}


			try {
				existItem = providerManager.existProviderEmail(provider,
						email1);
			} catch (BasePersistenceException e) {
				logger.error("Error validating the provider's email", e);
				throw new ValidationException("Error validating action edit");
			}
			
			if (existItem) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_PROVIDER_EMAIL_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_EMAIL+1));
				listValidations.add(de);
			}

			try {
				existItem = providerManager.existProviderItem(provider, "legalName",
						provider.getLegalName());
			} catch (BasePersistenceException e) {
				logger.error("Error validating the provider's legal name", e);
				throw new ValidationException("Error validating action edit");
			}

			if (existItem) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_PROVIDER_LEGAL_NAME_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_LEGAL_NAME));
				listValidations.add(de);
			}

			try {
				existItem = providerManager.existProviderItem(provider, "name",
						provider.getName());
			} catch (BasePersistenceException e) {
				logger.error("Error validating the provider's name", e);
				throw new ValidationException("Error validating action edit");
			}

			if (existItem) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_PROVIDER_NAME_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_NAME));
				listValidations.add(de);
			}
			
			if(BooleanUtils.isTrue(provider.getSupervisor()) && !validateCreateGlobalSupervisor()){
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_PROVIDER_GLOBAL_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				listValidations.add(de);
			}
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}
	
	/**
	 * Validate if exists supervisors when try to create a global supervisor
	 * 
	 * @return true if can, false if not
	 */
	private boolean validateCreateGlobalSupervisor(){
		if(providerDualList.getTarget() == null || providerDualList.getTarget().isEmpty()){
			if(existGlobalSupervisor() && !globalSupervisor.equals(provider)){
				return false;
			} else {
				for(Provider supervisor : providersSupervisors.keySet()){
					if(!supervisor.getId().equals(ID_NO_SUPERVISOR) && !supervisor.getId().equals(provider.getId()))
						return false;
				}
			}
		}
		
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		if (listValidations.isEmpty() && provider.getId() == null) {
			provider.setCountry(new Country(Long.parseLong(countryParameter.getValue())));
			
			// validate uncheck in supervisor for delete previous relationships with providers
			if(provider.getSupervisor() != null && !provider.getSupervisor()){
				provider.setProviders(new ArrayList<Provider>());
			} else {
				provider.setProviders(providerDualList.getTarget());
			}
			
			provider = providerManager.persist(provider);
			String legalName = provider.getLegalName();
			init();
			return new ResultMessage(KeyMessages.INFO_PROVIDER_SUCCESS_PERSIST, legalName);
		}
		
		return null;
	}
	
	/**
	 * Builds the emaill list.
	 *
	 * @return the string
	 */
	private String buildEmaillList(){
		
		StringBuilder email = new StringBuilder("");
		
		if(email1 != null && !email1.isEmpty()){
			email.append(email1);
		}
		
		if(email2 != null && !email2.isEmpty()){
			email.append(",");
			email.append(email2);
		}
		
		if(email3 != null && !email3.isEmpty()){
			email.append(",");
			email.append(email3);
		}
		
		if(email4 != null && !email4.isEmpty()){
			email.append(",");
			email.append(email4);
		}
		
		if(email5 != null && !email5.isEmpty()){
			email.append(",");
			email.append(email5);
		}
		
		return email.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {

		listValidations = new ArrayList<DetailError>();
		if (provider != null && provider.getId() == null) {
			provider.setEmail(buildEmaillList());
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(provider,
					listRequiredFields));

			if(provider.getSupervisor() != null && provider.getSupervisor()){
				
				List<DetailValidationRequiredField> listRequiredFields2 = new ArrayList<DetailValidationRequiredField>();
				
				listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(provider,
					listRequiredFields2));
			}
			
			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			validateEmail();
			
			Boolean existItem = Boolean.FALSE;

			try {
				
				existItem = providerManager.existProviderEmail(provider,
						email1);
			} catch (BasePersistenceException e) {
				logger.error("Error validating the provider's email", e);
				throw new ValidationException("Error validating action save");
			}
			
			
			if (existItem) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_PROVIDER_EMAIL_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_EMAIL+1));
				listValidations.add(de);
			}

			try {
				existItem = providerManager.existProviderItem(provider, "legalName",
						provider.getLegalName());
			} catch (BasePersistenceException e) {
				logger.error("Error validating the provider's legal name", e);
				throw new ValidationException("Error validating action save");
			}

			if (existItem) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_PROVIDER_LEGAL_NAME_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_LEGAL_NAME));
				listValidations.add(de);
			}

			try {
				existItem = providerManager.existProviderItem(provider, "name",
						provider.getName());
			} catch (BasePersistenceException e) {
				logger.error("Error validating the provider's name", e);
				throw new ValidationException("Error validating action save");
			}

			if (existItem) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_PROVIDER_NAME_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_NAME));
				listValidations.add(de);
			}
			
			if(BooleanUtils.isTrue(provider.getSupervisor()) && !validateCreateGlobalSupervisor()){
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_PROVIDER_GLOBAL_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				listValidations.add(de);
			}
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardCreate()
	 */
	@Override
	public String forwardCreate() throws BaseException {
		provider = new Provider();
		provider.setStatus(EnumStatus.ACTIVE);
		provider.setContractType(new MCContractType());
		
		// Init providers list if necessary
		if(!isDisableSupervisor())
			initDuallistProviders();

		return PAGE_PROVIDER_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardEdit()
	 */
	@Override
	public String forwardEdit() throws BaseException {
		provider = providerList.getSelectedRows().get(0);
		
		// Sets the actual supervisor to provider
		if(!existGlobalSupervisor())
			provider.setSupervisorProvider(providerManager.getSupervisor(provider));
		
		String [] emailList = provider.getEmail().split(",");
		email1 = emailList[0];
		
		if(emailList.length >= 2){
			email2 = emailList[1];
			emailCount++;
		}
		if(emailList.length >= 3){
			email3 = emailList[2];
			emailCount++;
		}
		if(emailList.length >= 4){
			email4 = emailList[3];
			emailCount++;
		}
		if(emailList.length >= 5){
			email5 = emailList[4];
			emailCount++;
		}
		
		// Init providers list if necessary
		if(!isDisableSupervisor())
			initDuallistProviders();
		
		return PAGE_PROVIDER_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardCancel()
	 */
	@Override
	public String forwardBack() throws BaseException {
		init();
		return PAGE_ADMIN_PROVIDER;
	}

	
	/**
	 * Validate email.
	 *
	 * @return the boolean
	 */
	private Boolean validateEmail() {
		Boolean isValid = Boolean.TRUE;
		if (email1 != null && !email1.trim().isEmpty() && !RMUtil.getInstance().isValidEmail(email1)) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_EMAIL_MALFORMED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_EMAIL + 1));
			isValid = Boolean.FALSE;
			listValidations.add(de);
		}

		if (email2 != null && !email2.trim().isEmpty() && !RMUtil.getInstance().isValidEmail(email2)) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_EMAIL_MALFORMED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_EMAIL + 2));
			isValid = Boolean.FALSE;
			listValidations.add(de);
		}

		if (email3 != null && !email3.trim().isEmpty() && !RMUtil.getInstance().isValidEmail(email3)) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_EMAIL_MALFORMED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_EMAIL + 3));
			isValid = Boolean.FALSE;
			listValidations.add(de);
		}

		if (email4 != null &&!email4.trim().isEmpty() && !RMUtil.getInstance().isValidEmail(email4)) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_EMAIL_MALFORMED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_EMAIL + 4));
			isValid = Boolean.FALSE;
			listValidations.add(de);
		}

		if (email5 != null && !email5.trim().isEmpty() && !RMUtil.getInstance().isValidEmail(email5)) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_EMAIL_MALFORMED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(provider, ID_FIELD_EMAIL + 5));
			isValid = Boolean.FALSE;
			listValidations.add(de);
		}

		return isValid;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (provider != null && provider.getId() == null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_PROVIDER,
					provider.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (provider != null && provider.getId() != null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_PROVIDER,
					provider.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {

		StringBuilder messageConfirmation = new StringBuilder();

		List<Provider> listSelectedProvider = providerList.getSelectedRows();

		if (listSelectedProvider != null && !listSelectedProvider.isEmpty()) {

			for (Provider provider : listSelectedProvider) {
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_PROVIDER,
						provider.getName());
				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}
		return messageConfirmation.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {

		List<ProviderMappedClass> loadedDataProvider = (List<ProviderMappedClass>) loadedData;

		List<Provider> listProvider = new ArrayList<Provider>();

		for (ProviderMappedClass providerMapped : loadedDataProvider) {
			Provider provider = new Provider();
			provider.setContactName(providerMapped.getContactName());
			provider.setContactPhone1(providerMapped.getContactPhone1());
			provider.setContactPhone2(providerMapped.getContactPhone2());
			provider.setEmail(providerMapped.getEmail());
			provider.setLegalName(providerMapped.getLegalName());
			provider.setName(providerMapped.getName());

			MCContractType contractType = HandlerLookupEjb.getMCContractTypeManager()
					.getMCContractTypeByName(providerMapped.getContractType());
			Country country = HandlerLookupEjb.getCountryManager().getCountryByName(
					providerMapped.getCountry());

			provider.setContractType(contractType);
			provider.setCountry(country);

			listProvider.add(provider);
		}

		providerManager.persist(listProvider);
		init();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {

		List<ProviderMappedClass> loadedDataProvider = (List<ProviderMappedClass>) loadedData;

		for (ProviderMappedClass providerMapped : loadedDataProvider) {

			Provider provider = new Provider();
			provider.setEmail(providerMapped.getEmail());
			provider.setLegalName(providerMapped.getLegalName());
			provider.setName(providerMapped.getName());

			Boolean existItem = Boolean.FALSE;

			try {
				existItem = providerManager.existProviderItem(provider, "email",
						provider.getEmail());

				if (!RMUtil.getInstance().isValidEmail(provider.getEmail())) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_EMAIL_MALFORMED);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(providerMapped.getRowNumber());
					listValidations.add(de);

				} else if (existItem) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_PROVIDER_EMAIL_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(providerMapped.getRowNumber());
					listValidations.add(de);
				}

				existItem = providerManager.existProviderItem(provider, "legalName",
						provider.getLegalName());

				if (existItem) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_PROVIDER_LEGALNAME_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(providerMapped.getRowNumber());
					listValidations.add(de);
				}

				existItem = providerManager.existProviderItem(provider, "name",
						provider.getName());

				if (existItem) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_PROVIDER_NAME_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(providerMapped.getRowNumber());
					listValidations.add(de);
				}

			} catch (BasePersistenceException e) {
				logger.error("Error ", e);
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_QUERY_PROVIDER);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(providerMapped.getRowNumber(), providerMapped.getName());
				listValidations.add(de);
			}

			Boolean existContractType = Boolean.TRUE;

			try {
				MCContractType contractType = new MCContractType(providerMapped.getContractType());
				existContractType = HandlerLookupEjb.getMCContractTypeManager().existMCContractType(
						contractType);

				if (!existContractType) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_CONTRACT_TYPE_NO_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(providerMapped.getRowNumber(), providerMapped.getContractType());
					listValidations.add(de);
				}

			} catch (BasePersistenceException e) {
				logger.error("Error query contract type", e);
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_QUERY_CONTRACT_TYPE);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(providerMapped.getRowNumber(), providerMapped.getContractType());
				listValidations.add(de);
			}

			Boolean existCountry = Boolean.TRUE;

			try {
				Country country = new Country(providerMapped.getCountry());
				existCountry = HandlerLookupEjb.getCountryManager().existCountry(country);

				if (!existCountry) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_COUNTRY_NO_EXISTS);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(providerMapped.getRowNumber(), providerMapped.getCountry());
					listValidations.add(de);
				}

			} catch (BasePersistenceException e) {
				logger.error("Error query country", e);
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_QUERY_COUNTRY);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setParamsCodeError(providerMapped.getRowNumber(), providerMapped.getCountry());
				listValidations.add(de);

			}
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorImport#getFileConfiguration()
	 */
	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.PROVIDER_FILE_CONFIG.getNameFileConfig();
	}
	
	/**
	 * Adds the email.
	 */
	public void addEmail(){
		emailCount++;
	}

	/**
	 * Removes the email.
	 */
	public void removeEmail(){
		emailCount--;
		if (emailCount == 1) {
			email2 = "";
		}
		if (emailCount == 2) {
			email3 = "";
		}
		if (emailCount == 3) {
			email4 = "";
		}
		if (emailCount == 4) {
			email5 = "";
		}
	}
	
	private boolean existGlobalSupervisor(){
		return globalSupervisor != null && globalSupervisor.getId() != null;
	}
	
	public boolean isDisableSupervisor(){
		return existGlobalSupervisor() && !globalSupervisor.equals(provider) 
					|| (provider.getSupervisorProvider() != null && provider.getSupervisorProvider().getId() != null);
	}
	
	public String getNameSupervisor(){
		return existGlobalSupervisor() ? globalSupervisor.getName() : providerManager.getProviderName(provider.getSupervisorProvider().getId());
	}

	/**
	 * @return the provider
	 */
	public Provider getProvider() {
		return provider;
	}

	/**
	 * Sets the provider.
	 *
	 * @param provider            the provider to set
	 */
	public void setProvider(Provider provider) {
		this.provider = provider;
	}

	/**
	 * Gets the provider list.
	 *
	 * @return the providerList
	 */
	public ProviderList getProviderList() {
		return providerList;
	}

	/**
	 * Sets the provider list.
	 *
	 * @param providerList            the providerList to set
	 */
	public void setProviderList(ProviderList providerList) {
		this.providerList = providerList;
	}

	/**
	 * Gets the list validations.
	 *
	 * @return the listValidations
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}

	/**
	 * Sets the list validations.
	 *
	 * @param listValidations            the listValidations to set
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
	}
	
	/**
	 * Gets the email1.
	 *
	 * @return the email1
	 */
	public String getEmail1() {
		return email1;
	}

	/**
	 * Sets the email1.
	 *
	 * @param email1 the new email1
	 */
	public void setEmail1(String email1) {
		this.email1 = email1;
	}

	/**
	 * Gets the email2.
	 *
	 * @return the email2
	 */
	public String getEmail2() {
		return email2;
	}

	/**
	 * Sets the email2.
	 *
	 * @param email2 the new email2
	 */
	public void setEmail2(String email2) {
		this.email2 = email2;
	}

	/**
	 * Gets the email3.
	 *
	 * @return the email3
	 */
	public String getEmail3() {
		return email3;
	}

	/**
	 * Sets the email3.
	 *
	 * @param email3 the new email3
	 */
	public void setEmail3(String email3) {
		this.email3 = email3;
	}

	/**
	 * Gets the email4.
	 *
	 * @return the email4
	 */
	public String getEmail4() {
		return email4;
	}

	/**
	 * Sets the email4.
	 *
	 * @param email4 the new email4
	 */
	public void setEmail4(String email4) {
		this.email4 = email4;
	}

	/**
	 * Gets the email5.
	 *
	 * @return the email5
	 */
	public String getEmail5() {
		return email5;
	}

	/**
	 * Sets the email5.
	 *
	 * @param email5 the new email5
	 */
	public void setEmail5(String email5) {
		this.email5 = email5;
	}

	/**
	 * Gets the email count.
	 *
	 * @return the email count
	 */
	public Integer getEmailCount() {
		return emailCount;
	}

	/**
	 * Sets the email count.
	 *
	 * @param emailCount the new email count
	 */
	public void setEmailCount(Integer emailCount) {
		this.emailCount = emailCount;
	}

	/**
	 * Gets providers by supervisor
	 * 
	 * @return providerDualList
	 */
	public DualListModel<Provider> getProviderDualList() {
		return providerDualList;
	}
	
	/**
	 * Sets providers by supervisor
	 * 
	 * @param providerDualList
	 */
	public void setProviderDualList(DualListModel<Provider> providerDualList) {
		this.providerDualList = providerDualList;
	}

	
	
}
