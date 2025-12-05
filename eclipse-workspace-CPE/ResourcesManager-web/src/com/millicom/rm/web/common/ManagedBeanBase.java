package com.millicom.rm.web.common;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map.Entry;

import javax.faces.application.FacesMessage;
import javax.faces.application.FacesMessage.Severity;
import javax.faces.bean.ManagedProperty;

import com.millicom.rm.api.enums.EnumActionForward;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumPageActions;
import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.validations.DataResultMessage;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.web.beans.handler.HandlerPermissions;
import com.millicom.rm.web.util.FacesMessages;

/**
 * Abstract class that defines the methods that must implement all components
 * that handle events in the web interfaces. Also defines the basic methods by
 * the CRUD operations.
 * 
 * <br/>
 * <br/>
 * 
 * 
 * @author gquinones
 *
 */
public abstract class ManagedBeanBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagedBeanBase.class);

	/**
	 * The hasMessageForm.
	 */
	private Boolean hasMessageForm = Boolean.FALSE;

	/**
	 * The hasMessageError.
	 */
	protected Boolean hasMessageError = Boolean.FALSE;

	/**
	 * The formSections.
	 */
	private HashMap<String, DataSection> formSections;

	/**
	 * The handlerPermissions.
	 */
	@ManagedProperty(value = "#{handlerPermissions}")
	private HandlerPermissions handlerPermissions;

	/**
	 * The SEPARATOR_SECTIONS.
	 */
	private static final String SEPARATOR_SECTIONS = "__";

	/**
	 * The SUFFIX_MESSAGE_WARN.
	 */
	private static final String SUFFIX_MESSAGE_WARN = "message.warn";

	/**
	 * The SUFFIX_MESSAGE_ERROR.
	 */
	private static final String SUFFIX_MESSAGE_ERROR = "message.error";

	/**
	 * The SUFFIX_MESSAGE_INFO
	 */
	private static final String SUFFIX_MESSAGE_INFO = "message.info";

	/**
	 * 
	 */
	private String currentSection = "";

	/**
	 * 
	 */
	private EnumActionForward actionForward;

	/**
	 * Contains the logic to initialize an object of handled type
	 * 
	 */
	public void init() {
		try {

			executeSynchronize();
			getImpl().init();
			formSections = getDefinedFormSections();

			hasMessageForm = Boolean.FALSE;
			hasMessageError = Boolean.FALSE;

			// Initializes all sections on Insert mode
			setModeInsertSections(Boolean.TRUE);

		} catch (BaseException exba) {
			FacesMessages.printMessage(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
	}

	/**
	 * Persists the data of the current register
	 * 
	 */
	public void save() {
		try {
			// Get the current section in the screen
			String currentSection = getCurrentSection();

			if (currentSection != null
					&& (formSections.get(currentSection).getPageActions().contains(EnumPageActions.SAVE) || formSections
							.get(currentSection).getPageActions().contains(EnumPageActions.SAVE_EDIT))) {

				hasMessageForm = Boolean.FALSE;
				hasMessageError = Boolean.FALSE;

				if (!(getImpl() instanceof BehaviorSave)) {
					logger.warn("The class " + getImpl().getClass().getName() + " not implements the interface "
							+ BehaviorSave.class.getName());
				} else {
					BehaviorSave bean = (BehaviorSave) getImpl();
					executeActionSave(bean);
				}
			} else {
				logger.warn("This form does not support the Save action");
				FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
						FacesMessage.SEVERITY_WARN, Constants.ACTION_SAVE_EDIT);
			}
		} catch (ValidationException eval) {
			showMessageError(eval);
			hasMessageError = Boolean.TRUE;

			// If the exception only contains warnings, the action is executed
			if (exceptionOnlyContainsWarnings(eval)) {
				BehaviorSave bean = (BehaviorSave) getImpl();
				try {
					executeActionSave(bean);
				} catch (BaseException exba) {
					FacesMessages.printMessage(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);

					logger.error(exba.getMessage(), exba);
				}
			}

			hasMessageForm = true;
		} catch (BaseException exba) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
	}

	/**
	 * Contains the actions to execute the Save operations in the bean and the
	 * treatment to be given to the response
	 * 
	 * @param bean
	 * @throws BaseException
	 */
	private void executeActionSave(BehaviorSave bean) throws BaseException {
		ResultMessage resultMessage = bean.save();

		// Reviews the section type that throws the event
		analizeModeInsertion(EnumPageActions.SAVE);

		if (resultMessage != null) {
			hasMessageForm = true;
			showResultMessage(resultMessage, "save");
		} else {
			hasMessageForm = false;
			logger.warn("The Save method has not returned any messages.");
		}
	}

	/**
	 * Updates the data of the current register
	 * 
	 */
	public void edit() {
		try {
			// Gets the current screen section
			String currentSection = getCurrentSection();

			if (currentSection != null
					&& (formSections.get(currentSection).getPageActions().contains(EnumPageActions.EDIT) || formSections
							.get(currentSection).getPageActions().contains(EnumPageActions.SAVE_EDIT))) {

				hasMessageError = Boolean.FALSE;

				if (!(getImpl() instanceof BehaviorEdit)) {
					logger.warn("The component " + getImpl().getClass().getName()
							+ " does not implement the interface " + BehaviorEdit.class.getName());
				} else {

					BehaviorEdit bean = (BehaviorEdit) getImpl();

					executeActionEdit(bean);
				}
			} else {
				logger.warn("This form does not support the Edit action");
				FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
						FacesMessage.SEVERITY_WARN, Constants.ACTION_EDIT);
			}
		} catch (ValidationException eval) {
			showMessageError(eval);

			hasMessageError = Boolean.TRUE;

			// If the exception only contains warnings, the action is executed
			if (exceptionOnlyContainsWarnings(eval)) {
				BehaviorEdit bean = (BehaviorEdit) getImpl();
				try {
					executeActionEdit(bean);
				} catch (BaseException exba) {
					FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
					logger.error(exba.getMessage(), exba);
				}
			}

		} catch (BaseException exba) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
	}

	/**
	 * Contains the actions for execute the Edit operation in the bean and the
	 * management of the response
	 * 
	 * @param bean
	 * @throws BaseException
	 */
	private void executeActionEdit(BehaviorEdit bean) throws BaseException {
		ResultMessage resultMessage = bean.edit();

		// Reviews the section type that triggers the event
		analizeModeInsertion(EnumPageActions.EDIT);

		if (resultMessage != null) {
			hasMessageForm = true;
			showResultMessage(resultMessage, "edit");
		} else {
			logger.warn("The edit method does not return any message.");
		}

		// If there is not an action in the screen, shows the general message.
		if (!hasMessageForm) {
			FacesMessages.printMessageBundle(null, KeyMessages.WARN_WITHOUT_CHANGES, FacesMessage.SEVERITY_WARN);
		}

		hasMessageForm = false;
	}

	/**
	 * Persists and edits the data of the current page
	 * 
	 */
	public void saveEdit() {
		try {
			// Gets the screen current section
			String currentSection = getCurrentSection();

			if (currentSection != null
					&& formSections.get(currentSection).getPageActions().contains(EnumPageActions.SAVE_EDIT)) {

				hasMessageForm = Boolean.FALSE;
				hasMessageError = Boolean.FALSE;

				if (!(getImpl() instanceof BehaviorSave)) {
					logger.warn("The component " + getImpl().getClass().getName()
							+ " does not implements the interface " + BehaviorSave.class.getName());
				} else if (!(getImpl() instanceof BehaviorEdit)) {
					logger.warn("The component " + getImpl().getClass().getName()
							+ " does not implements the interface " + BehaviorEdit.class.getName());
				} else {
					BehaviorSave beanSave = (BehaviorSave) getImpl();
					BehaviorEdit beanEdit = (BehaviorEdit) getImpl();

					// Throws the two actions for save and edit
					ResultMessage resultMessageSave = beanSave.save();
					ResultMessage resultMessageEdit = beanEdit.edit();

					// Reviews the section type that throws the event
					analizeModeInsertion(EnumPageActions.SAVE_EDIT);

					if (resultMessageSave != null) {
						hasMessageForm = true;
						showResultMessage(resultMessageSave, "save");
					} else {
						logger.warn("The Save method doesn't return any message.");
					}

					if (resultMessageEdit != null) {
						hasMessageForm = true;
						showResultMessage(resultMessageEdit, "editr");
					} else {
						logger.warn("The Edit method doesn't return any message.");
					}

					// If there is not an screen action, shows the general
					// message
					if (!hasMessageForm) {
						FacesMessages.printMessageBundle(null, KeyMessages.WARN_WITHOUT_CHANGES,
								FacesMessage.SEVERITY_WARN);
					}
				}
			} else {
				logger.warn("This form does not support the Save/Edit action");
				FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
						FacesMessage.SEVERITY_WARN, Constants.ACTION_SAVE_EDIT);
			}
		} catch (ValidationException eval) {
			showMessageError(eval);
			hasMessageError = Boolean.TRUE;
		} catch (BaseException exba) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
	}

	/**
	 * Deletes the data of the loaded register.
	 * 
	 */
	public void delete() {

		try {
			// Gets the current section of the screen
			String currentSection = getCurrentSection();

			hasMessageError = Boolean.FALSE;

			if (currentSection != null
					&& formSections.get(currentSection).getPageActions().contains(EnumPageActions.DELETE)) {

				if (!(getImpl() instanceof BehaviorDelete)) {
					logger.warn("The component " + getImpl().getClass().getName()
							+ " does not implements the interface " + BehaviorDelete.class.getName());
				} else {

					BehaviorDelete backBean = (BehaviorDelete) getImpl();

					ResultMessage resultMessage = backBean.delete();

					// Reviews the section type that throws the event
					analizeModeInsertion(EnumPageActions.DELETE);

					if (resultMessage != null) {
						showResultMessage(resultMessage, "delete");
					} else {
						logger.warn("The Delete method does not returns any message.");
					}
				}
			} else {
				logger.warn("This form does not supports the Delete action");
				FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
						FacesMessage.SEVERITY_WARN, Constants.ACTION_SAVE);
			}
		} catch (ValidationException eval) {
			showMessageError(eval);
			hasMessageError = Boolean.TRUE;
		} catch (BaseException exba) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
	}

	/**
	 * Forward to the form to create the entity
	 * 
	 */
	public String forward(EnumActionForward action) {
		logger.debug("In forward method params[action: " + action.name() + "]");
		;
		try {
			hasMessageError = Boolean.FALSE;
			if (!(getImpl() instanceof BehaviorForward)) {
				logger.warn("The component " + getImpl().getClass().getName() + " does not implements the interface "
						+ BehaviorForward.class.getName());
			} else {
				BehaviorForward backBean = (BehaviorForward) getImpl();

				if (EnumActionForward.CREATE.equals(action)) {
					setActionForward(action);
					return backBean.forwardCreate();
				} else if (EnumActionForward.EDIT.equals(action)) {
					setActionForward(action);
					return backBean.forwardEdit();
				} else if (EnumActionForward.BACK.equals(action)) {
					setActionForward(action);
					return backBean.forwardBack();
				}
			}

		} catch (ValidationException eval) {
			showMessageError(eval);
			hasMessageError = Boolean.TRUE;
		} catch (BaseException exba) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
		return null;
	}

	/**
	 * Clears the screen according to the logic defined in the use case
	 */
	public void clear() {
		try {
			// Gets the current section
			String currentSection = getCurrentSection();

			if (currentSection != null
					&& formSections.get(currentSection).getPageActions().contains(EnumPageActions.CLEAR)) {

				if (!(getImpl() instanceof BehaviorClear)) {
					logger.warn("The component " + getImpl().getClass().getName()
							+ " does not implements the inteface " + BehaviorClear.class.getName());
				} else {

					BehaviorClear backBean = (BehaviorClear) getImpl();

					backBean.clear();

					// Reviews the section type that throws the event
					analizeModeInsertion(EnumPageActions.CLEAR);
				}
			} else {
				logger.warn("This form does not support the Clear action");
				FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
						FacesMessage.SEVERITY_WARN, Constants.ACTION_DELETE);
			}
		} catch (BaseException exba) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
	}

	/**
	 * Cancel action according to the logic defined in the use case
	 */
	public void cancel() {
		try {

			BehaviorGlobal backBean = getImpl();
			backBean.cancel();
			
		} catch (BaseException exba) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
	}

	/**
	 * Query and gets the registers that fulfills with the selected criteria
	 * 
	 */
	public void search() {
		try {
			// Gets the current section of the screen
			String currentSection = getCurrentSection();

			if (currentSection != null
					&& formSections.get(currentSection).getPageActions().contains(EnumPageActions.SEARCH)) {

				if (!(getImpl() instanceof BehaviorSearch)) {
					logger.warn("The component " + getImpl().getClass().getName()
							+ " does not implements the interface " + BehaviorSearch.class.getName());
				} else {

					BehaviorSearch backBean = (BehaviorSearch) getImpl();

					Boolean foundRegisters = backBean.search();

					logger.debug("The Search method in the component " + getImpl().getClass().getName() + ", "
							+ (foundRegisters ? "has" : "has no") + " returns results.");

					if (Boolean.TRUE.equals(foundRegisters)) {
						// Reviews the section type that throws the event
						analizeModeInsertion(EnumPageActions.SEARCH);
					}
				}
			} else {
				logger.warn("This form does not supports the Search action");
				FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
						FacesMessage.SEVERITY_WARN);
			}
		} catch (ValidationException eval) {
			showMessageError(eval);
		} catch (BaseException exba) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(exba.getMessage(), exba);
		}
	}

	/**
	 * @return
	 */
	public String preConfirmationSave() {

		try {

			// Gets the current section
			String currentSection = getCurrentSection();

			if (currentSection != null
					&& formSections.get(currentSection).getPageActions().contains(EnumPageActions.SAVE)) {

				if (!(getImpl() instanceof BehaviorSave)) {
					logger.warn("The component " + getImpl().getClass().getName()
							+ " does not implements the inteface " + BehaviorSave.class.getName());
				} else {

					BehaviorSave backBean = (BehaviorSave) getImpl();

					backBean.validateSave();
					return backBean.preConfirmationSave();
				}
			} else {
				logger.warn("This form does not support the save action");
				FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
						FacesMessage.SEVERITY_WARN, Constants.ACTION_SAVE);
			}

		} catch (ValidationException eval) {
			showMessageError(eval);
			hasMessageError = Boolean.TRUE;

			// If the exception only contains warnings, the action is executed
			if (exceptionOnlyContainsWarnings(eval)) {
				BehaviorSave bean = (BehaviorSave) getImpl();
				try {
					executeActionSave(bean);
				} catch (BaseException exba) {
					FacesMessages.printMessage(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);

					logger.error(exba.getMessage(), exba);
				}
			}
		}

		hasMessageForm = true;

		return "";

	}

	/**
	 * @return
	 */
	public String preConfirmationEdit() {

		try {
			// Gets the current section
			String currentSection = getCurrentSection();

			if (currentSection != null
					&& formSections.get(currentSection).getPageActions().contains(EnumPageActions.EDIT)) {

				if (!(getImpl() instanceof BehaviorEdit)) {
					logger.warn("The component " + getImpl().getClass().getName()
							+ " does not implements the inteface " + BehaviorEdit.class.getName());
				} else {

					BehaviorEdit backBean = (BehaviorEdit) getImpl();

					backBean.validateEdit();
					return backBean.preConfirmationEdit();
				}
			} else {
				logger.warn("This form does not support the edit action");
				FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
						FacesMessage.SEVERITY_WARN, Constants.ACTION_EDIT);
			}

		} catch (ValidationException eval) {
			showMessageError(eval);

			hasMessageError = Boolean.TRUE;

			// If the exception only contains warnings, the action is executed
			if (exceptionOnlyContainsWarnings(eval)) {
				BehaviorEdit bean = (BehaviorEdit) getImpl();
				try {
					executeActionEdit(bean);
				} catch (BaseException exba) {
					FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
					logger.error(exba.getMessage(), exba);
				}
			}
		}

		return "";

	}

	/**
	 * 
	 */
	public void synchronize() {
		// Gets the current section
		String currentSection = getCurrentSection();

		if (currentSection != null && formSections.get(currentSection).getPageActions().contains(EnumPageActions.SYNC)) {
			executeSynchronize();
		} else {
			logger.warn("This form does not support the delete action");
			FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED, FacesMessage.SEVERITY_WARN,
					Constants.ACTION_DELETE);
		}
	}

	/**
	 * @return
	 */
	public String preConfirmationDelete() {

		// Gets the current section
		String currentSection = getCurrentSection();

		if (currentSection != null
				&& formSections.get(currentSection).getPageActions().contains(EnumPageActions.DELETE)) {

			if (!(getImpl() instanceof BehaviorClear)) {
				logger.warn("The component " + getImpl().getClass().getName() + " does not implements the inteface "
						+ BehaviorClear.class.getName());
			} else {

				BehaviorDelete backBean = (BehaviorDelete) getImpl();

				return backBean.preConfirmationDelete();
			}
		} else {
			logger.warn("This form does not support the delete action");
			FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED, FacesMessage.SEVERITY_WARN,
					Constants.ACTION_DELETE);
		}

		return "";

	}

	/**
	 * Given an action type, evaluates the screen sections and evaluates if
	 * stablish or not the insertion mode(Avoiding navigation)
	 * 
	 * @param actionType
	 */
	private void analizeModeInsertion(EnumPageActions actionType) {
		// Gets the current session in the screen
		String currentSession = getCurrentSection();

		if (formSections.containsKey(currentSession)) {

			if (EnumSectionType.FORM.equals(formSections.get(currentSession).getTypeSection())) {
				// Sets the variables to Insert mode
				DataSection ds = formSections.get(currentSession);

				for (Entry<String, DataSection> data : formSections.entrySet()) {
					if (EnumPageActions.SEARCH.equals(actionType)) {
						data.getValue().setIsModeActiveInsert(Boolean.FALSE);
					} else {
						if ((EnumPageActions.SAVE.equals(actionType) && Boolean.TRUE.equals(data.getValue()
								.getSaveGlobalChange()))
								|| (EnumPageActions.EDIT.equals(actionType) && Boolean.TRUE.equals(data.getValue()
										.getEditGlobalChange()))
								|| (EnumPageActions.SAVE_EDIT.equals(actionType) && (Boolean.TRUE.equals(data
										.getValue().getSaveGlobalChange()) || Boolean.TRUE.equals(data.getValue()
										.getEditGlobalChange())))
								|| (EnumPageActions.DELETE.equals(actionType) && Boolean.TRUE.equals(data.getValue()
										.getDeleteGlobalChange()))
								|| (EnumPageActions.CLEAR.equals(actionType) && Boolean.TRUE.equals(data.getValue()
										.getClearGlobalChange()))) {

							data.getValue().setIsModeActiveInsert(Boolean.TRUE);
						} else if (data.getValue().getOrderSection() >= ds.getOrderSection()) {
							data.getValue().setIsModeActiveInsert(Boolean.TRUE);
						}
					}
				}
			}
		} else {
			logger.warn("Was not found the information of the section  " + currentSession
					+ " in the method getScreenSections(). \n"
					+ "It is assumed that there is an only one section and it is a table");
		}
	}

	/**
	 * Takes an information message and according to its severity, shows the
	 * information in the screen
	 * 
	 * @param resultMessage
	 * @param methodName
	 */
	protected void showResultMessage(ResultMessage resultMessage, String methodName) {
		if (resultMessage.getResultMessage().isEmpty()) {
			logger.warn("The method " + methodName + " of the component " + this.getClass().getName()
					+ " ends successfully but does not returns any message.");
		}

		// Shows all information messages
		for (DataResultMessage messageData : resultMessage.getResultMessage()) {
			if (messageData.getInternationalizationCode().contains(SUFFIX_MESSAGE_ERROR)) {
				FacesMessages.printMessageBundle(null, messageData.getInternationalizationCode(),
						FacesMessage.SEVERITY_WARN, messageData.getMessageParameters());
			} else {
				FacesMessages.printMessageBundle(null, messageData.getInternationalizationCode(),
						FacesMessage.SEVERITY_INFO, messageData.getMessageParameters());
			}
		}
	}

	/**
	 * Gets the current session in the screen
	 * 
	 * @return
	 */
	public String getCurrentSection() {

		// If the map does not contain the section, prints the message in the
		// log
		if (currentSection == null) {
			logger.error("Unable to determine the active section of the screen");
		}
		// Checks if contains the sections separator
		else if(currentSection.contains(SEPARATOR_SECTIONS)) {
			currentSection = currentSection.substring(0, currentSection.indexOf("__"));
		}

		return currentSection;
	}

	/**
	 * @param eval
	 */
	protected void showMessageError(ValidationException eval) {
		// If the exception contains errors, reviews the details
		if (eval.getListErrors().size() > 0) {
			boolean existGlobalMessages = false;

			for (DetailError detail : eval.getListErrors()) {
				Severity severity = FacesMessage.SEVERITY_ERROR;

				if (detail.getErrorType() == null || detail.getErrorType().equals(EnumErrorType.CUSTOM)) {
					if (detail.getCustomCodeError() != null
							&& detail.getCustomCodeError().contains(SUFFIX_MESSAGE_WARN)) {
						severity = FacesMessage.SEVERITY_WARN;
					}
					if (detail.getCustomCodeError() != null
							&& detail.getCustomCodeError().contains(SUFFIX_MESSAGE_INFO)) {
						severity = FacesMessage.SEVERITY_INFO;
					}

					if (detail.getIdFieldError() != null && !detail.getIdFieldError().equals("")) {
						FacesMessages.printMessageBundle(detail.getIdFieldError(), detail.getCustomCodeError(),
								severity, detail.getParamsCodeError());
						existGlobalMessages = detail.getHiddenGlobalMessage();
					} else {
						FacesMessages.printMessageBundle(null, detail.getCustomCodeError(), severity,
								detail.getParamsCodeError());
						existGlobalMessages = true;
					}
				} else {
					if (detail.getErrorType().getLabel().contains(SUFFIX_MESSAGE_WARN)) {
						severity = FacesMessage.SEVERITY_WARN;
					}

					if (detail.getCustomCodeError() != null
							&& detail.getCustomCodeError().contains(SUFFIX_MESSAGE_INFO)) {
						severity = FacesMessage.SEVERITY_INFO;
					}

					if (detail.getIdFieldError() != null && !detail.getIdFieldError().equals("")) {
						FacesMessages.printMessageBundle(detail.getIdFieldError(), detail.getErrorType().getLabel(),
								severity, detail.getParamsCodeError());
						existGlobalMessages = detail.getHiddenGlobalMessage();

					} else {
						FacesMessages.printMessageBundle(null, detail.getErrorType().getLabel(), severity,
								detail.getParamsCodeError());
						existGlobalMessages = true;
					}
				}

				if (detail.getDescriptionError() != null && !detail.getDescriptionError().equals("")) {
					logger.debug(detail.getDescriptionError());
				}
			}

			if (!existGlobalMessages) {
				FacesMessages.printMessageBundle(null, KeyMessages.ERROR_VERIFY_FORM, FacesMessage.SEVERITY_ERROR);
			}
		}
	}

	/**
	 * Validates if a ValidationException only contain warnings.
	 * 
	 * @param exval
	 * @return
	 */
	protected Boolean exceptionOnlyContainsWarnings(ValidationException exval) {
		// If the exception contains errors, the details are reviewed
		if (exval.getListErrors().size() > 0) {
			// All errors will be reviewed looking for the priority of each one
			for (DetailError detail : exval.getListErrors()) {
				if (detail.getCustomCodeError() == null || !detail.getCustomCodeError().contains(SUFFIX_MESSAGE_WARN)) {
					return false;
				}
			}
			return true;
		}

		return false;
	}

	/**
	 * Sets the insert mode in all sections according to the argument.
	 * 
	 * @param isActiveInsertion
	 */
	protected void setModeInsertSections(Boolean isActiveInsertion) {
		// Se inicializan todas las secciones en modo insercion
		for (Entry<String, DataSection> data : formSections.entrySet()) {
			data.getValue().setIsModeActiveInsert(isActiveInsertion);
		}
	}

	/**
	 * 
	 */
	private void executeSynchronize() {

		if (!(getImpl() instanceof BehaviorSync)) {
			logger.warn("The component " + getImpl().getClass().getName() + " does not implements the interface "
					+ BehaviorSync.class.getName());

		} else {
			BehaviorSync bean = (BehaviorSync) getImpl();
			try {
				bean.synchronize();
			} catch (SynchronizationException e) {
				logger.error("Error running the synchronization",e);
			}
		}
	}
	
	public void updateFormSections(){
		formSections = getDefinedFormSections();
	}

	/**
	 * @param currentSection
	 */
	public void setCurrentSection(String currentSection) {
		this.currentSection = currentSection;
	}

	/**
	 * @return
	 */
	public HashMap<String, DataSection> getFormSections() {
		return formSections;
	}

	/**
	 * @return
	 */
	public HandlerPermissions getHandlerPermissions() {
		return handlerPermissions;
	}

	/**
	 * 
	 * @param handlerPermissions
	 */
	public void setHandlerPermissions(HandlerPermissions handlerPermissions) {
		this.handlerPermissions = handlerPermissions;
	}

	/**
	 * Returns the business component related with this backing bean
	 * 
	 * @return
	 */
	public abstract BehaviorGlobal getImpl();

	/**
	 * Sets the first section which is to be taken as active when the page is
	 * loading the first time
	 * 
	 * @return
	 */
	public abstract String getFirstActiveSection();

	/**
	 * Defines the sections of the screen and its configuration
	 * 
	 * @return
	 */
	public abstract HashMap<String, DataSection> getDefinedFormSections();

	/**
	 * @return
	 */
	public EnumActionForward getActionForward() {
		return actionForward;
	}

	/**
	 * @param actionForward
	 */
	public void setActionForward(EnumActionForward actionForward) {
		this.actionForward = actionForward;
	}
}
