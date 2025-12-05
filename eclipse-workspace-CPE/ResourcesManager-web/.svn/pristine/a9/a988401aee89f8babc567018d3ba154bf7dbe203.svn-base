package com.millicom.rm.web.beans.handler;

import java.io.Serializable;
import java.util.Map;
import java.util.Map.Entry;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumActionForward;
import com.millicom.rm.api.enums.EnumPageActions;
import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * Componente para manejar los eventos de teclado. Es el encargado de determinar
 * que componente BackBean debe atender la solicitud.
 * 
 * @author gquinones
 *
 */
@ManagedBean(name = "handlerActionEvent")
@ViewScoped
public class HandlerActionEvent implements Serializable {

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(HandlerValidationFormFields.class);

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@ManagedProperty(value = "#{handlerPermissions}")
	private HandlerPermissions handlerPermissions;

	/**
	 * 
	 */
	private static final String CURRENT_MANAGED_BEAN = "currentManagedBean";

	/**
	 * The ACTION_TYPE constant
	 */
	private static final String ACTION_TYPE = "actionType";

	/**
	 * 
	 */
	private String messageConfirmation = "";
	
	/**
	 * Contiene el identificador de la seccion del formulario activa, si este
	 * tiene secciones
	 */
	private String activeFormSection = "";

	/**
	 * Contiene el identificador o Name del componente Seam que atendera los
	 * eventos
	 */
	private String managedBean = "";

	/**
	 * 
	 */
	@PostConstruct
	public void init() {
	}

	/**
	 * Delega la logica necesaria para manejar el evento de esta tecla. <br/>
	 * Tipicamente se interpreta como una order de almacenar/edit el registro
	 * actual.
	 */
	public void handleEventSave(ActionEvent actionEvent) {
		String beanName = (String) actionEvent.getComponent().getAttributes().get(CURRENT_MANAGED_BEAN);
		FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

		if (beanName != null) {

			try {

				ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);

				logger.debug("The event save/edit was thrown. The class " + beanName + " handle the event.");

				String currentSection = activeFormSection == null || "".equals(activeFormSection) ? managedBean
						.getFirstActiveSection() : activeFormSection;

				if (managedBean.getFormSections().containsKey(currentSection)) {

					managedBean.setCurrentSection(currentSection);

					int amountForms = 0;

					for (Entry<String, DataSection> datos : managedBean.getFormSections().entrySet()) {
						if (EnumSectionType.FORM.equals(datos.getValue().getTypeSection())
								|| EnumSectionType.TABLE_READ_ONLY.equals(datos.getValue().getTypeSection())) {
							amountForms++;
						}
					}
					// Si la unica seccion que tiene la pantalla es formulario
					// se revisa el modo insercion
					if (managedBean.getFormSections().size() == amountForms
							&& EnumSectionType.FORM.equals(managedBean.getFormSections().get(currentSection)
									.getTypeSection())) {
						if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.SAVE)
								&& Boolean.TRUE.equals(managedBean.getFormSections().get(currentSection)
										.getIsModeActiveInsert())) {

							// Se valida los permisos sobre la pantalla
							if (handlerPermissions.allowSave()) {
								managedBean.save();
							} else {
								managedBean.init();
								FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
										FacesMessage.SEVERITY_ERROR, Constants.ACTION_SAVE);
							}

						} else if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.EDIT)
								&& Boolean.FALSE.equals(managedBean.getFormSections().get(currentSection)
										.getIsModeActiveInsert())) {
							// Se valida los permisos sobre la pantalla
							if (handlerPermissions.allowEdit()) {
								managedBean.edit();
							} else {
								managedBean.init();
								FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
										FacesMessage.SEVERITY_ERROR, Constants.ACTION_EDIT);
							}
						} else {
							logger.warn("Esta forma no soporta las acciones de Guardar/Editar");
							FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
									FacesMessage.SEVERITY_WARN, Constants.ACTION_SAVE_EDIT);
						}
					}
					// Si la pantalla tiene mas secciones, siempre se llama al
					// guardar y edit
					else {
						if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.SAVE_EDIT)) {
							// Se valida los permisos sobre la pantalla
							if (handlerPermissions.allowSave() && handlerPermissions.allowEdit()) {
								managedBean.saveEdit();
								
							} else if (handlerPermissions.allowSave()) {
								managedBean.save();
								FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
										FacesMessage.SEVERITY_ERROR, Constants.ACTION_EDIT);
								
							} else if (handlerPermissions.allowEdit()) {
								managedBean.edit();
								FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
										FacesMessage.SEVERITY_ERROR, Constants.ACTION_SAVE);
								
							} else {
								managedBean.init();
								FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
										FacesMessage.SEVERITY_ERROR, Constants.ACTION_SAVE_EDIT);
							}
						} else if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.SAVE)
								&& Boolean.TRUE.equals(managedBean.getFormSections().get(currentSection)
										.getIsModeActiveInsert())) {
							
							if (handlerPermissions.allowSave()) {
								managedBean.save();
								
							} else {
								managedBean.init();
								FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
										FacesMessage.SEVERITY_ERROR, Constants.ACTION_SAVE);
							}
							
						} else if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.EDIT)) {
							
							if (handlerPermissions.allowEdit()) {
								managedBean.edit();
							} else {
								managedBean.init();
								FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
										FacesMessage.SEVERITY_ERROR, Constants.ACTION_SAVE_EDIT);
							}
						} else {
							FacesMessages.printMessage(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
									FacesMessage.SEVERITY_WARN);
						}
					}
				} else {
					logger.warn("No se encontro informacion de la seccion '" + currentSection
							+ "' en el metodo obtenerSeccionesPantalla(). \n"
							+ "Se asume que s�lo hay una secci�n y es una tabla");
				}
			} catch (Exception ebr) {
				logger.error("Ha ocurrido un error invocando el metodo guardar/edit del componente " + beanName, ebr);
			}
		} else {
			logger.warn("No ha sido posible determinar el componente actual.");
		}
	}

	/**
	 * Delega la logica necesaria para manejar el evento de esta tecla. <br/>
	 * Tipicamente se interpreta como una consulta con los parametros ingresados
	 * por el user para el caso de uso actual.
	 */
	public void handleEventSearch(ActionEvent actionEvent) {

		String beanName = (String) actionEvent.getComponent().getAttributes().get(CURRENT_MANAGED_BEAN);
		FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

		if (beanName != null) {
			try {
				ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);
				// Update form sections because they can change
				managedBean.updateFormSections();

				if (handlerPermissions.allowSearch()) {

					String currentSection = activeFormSection == null || "".equals(activeFormSection) ? managedBean
							.getFirstActiveSection() : activeFormSection;

					if (currentSection == null) {
						logger.error("No ha sido posible determinar la seccion activa de la pantalla");
					}

					if (currentSection != null
							&& managedBean.getFormSections().get(currentSection).getPageActions()
									.contains(EnumPageActions.SEARCH)) {
						managedBean.setCurrentSection(currentSection);
						managedBean.search();
					} 

				} else {
					managedBean.init();
					FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
							FacesMessage.SEVERITY_ERROR, Constants.ACTION_SEARCH);
				}
			} catch (Exception ebr) {
				logger.error("Ha ocurrido un error invocando el metodo consultar() del componente " + beanName + ". \n"
						+ "Posiblemente la clase no implemente la clase abstracta " + ManagedBeanBase.class.getName(),
						ebr);
			}
		} else {
			logger.warn("No ha sido posible determinar el componente actual");
		}
	}

	/**
	 * @param actionEvent
	 */
	public void handleEventDelete(ActionEvent actionEvent) {

		String beanName = (String) actionEvent.getComponent().getAttributes().get(CURRENT_MANAGED_BEAN);
		FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

		if (beanName != null) {
			try {
				ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);

				if (handlerPermissions.allowDelete()) {

					String currentSection = activeFormSection == null || "".equals(activeFormSection) ? managedBean
							.getFirstActiveSection() : activeFormSection;

					if (currentSection == null) {
						logger.error("No ha sido posible determinar la seccion activa de la pantalla");
					}

					if (currentSection != null
							&& managedBean.getFormSections().get(currentSection).getPageActions()
									.contains(EnumPageActions.DELETE)) {
						managedBean.setCurrentSection(currentSection);
						managedBean.delete();
					}else{
						FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
								FacesMessage.SEVERITY_ERROR, Constants.ACTION_DELETE);
					}

				} else {
					managedBean.init();
					FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
							FacesMessage.SEVERITY_ERROR, Constants.ACTION_SEARCH);
				}
			} catch (Exception ebr) {
				logger.error("Ha ocurrido un error invocando el metodo consultar() del componente " + beanName + ". \n"
						+ "Posiblemente la clase no implemente la clase abstracta " + ManagedBeanBase.class.getName(),
						ebr);
			}
		} else {
			logger.warn("No ha sido posible determinar el componente actual");
		}
	}

	/**
	 * Delega la logica necesaria para manejar el evento de esta tecla. <br/>
	 * Tipicamente se interpreta como una nueva insercion para el caso de uso
	 * actual.
	 */
	public void handleEventClear(ActionEvent actionEvent) {
		String beanName = (String) actionEvent.getComponent().getAttributes().get(CURRENT_MANAGED_BEAN);
		FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

		if (beanName != null) {

			try {
				ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);
				FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

				String currentSection = activeFormSection == null || "".equals(activeFormSection) ? managedBean
						.getFirstActiveSection() : activeFormSection;

				if (currentSection == null) {
					logger.error("No ha sido posible determinar la seccion activa de la pantalla");
				}

				if (currentSection != null
						&& managedBean.getFormSections().get(currentSection).getPageActions()
								.contains(EnumPageActions.CLEAR)) {
					managedBean.setCurrentSection(currentSection);
					managedBean.clear();
				} else {
					FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
							FacesMessage.SEVERITY_ERROR, Constants.ACTION_CLEAR);
				}
			} catch (Exception ebr) {
				logger.error("Ha ocurrido un error invocando el metodo clear() del componente " + beanName, ebr);
			}
		} else {
			logger.warn("No ha sido posible determinar el componente actual");

		}
	}

	/**
	 * @param actionEvent
	 */
	public void handleEventCancel(ActionEvent actionEvent) {
		String beanName = (String) actionEvent.getComponent().getAttributes().get(CURRENT_MANAGED_BEAN);
		FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

		if (beanName != null) {

			try {
				ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);
				FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

				managedBean.cancel();

			} catch (Exception ebr) {
				logger.error("Ha ocurrido un error invocando el metodo clear() del componente " + beanName, ebr);
			}
		} else {
			logger.warn("No ha sido posible determinar el componente actual");

		}
	}

	/**
	 * Delegates the needed logic to manage the forward event
	 * 
	 */
	public String handleEventForward() {

		Map<String, String> params = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
		String beanName = (String) params.get(CURRENT_MANAGED_BEAN);

		EnumActionForward actionForward = EnumActionForward.valueOf(params.get(ACTION_TYPE));

		logger.debug("The parameters are: ManagedBean: " + beanName + " ,action= " + actionForward.getLabel());

		FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

		if (beanName != null) {
			try {
				ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);
				if (EnumActionForward.CREATE.equals(actionForward)) {
					if (handlerPermissions.allowSave()) {
						return managedBean.forward(actionForward);
					} else {
						logger.warn("This form don't support the Create action");
						FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
								FacesMessage.SEVERITY_ERROR, Constants.ACTION_SAVE);
					}
				} else if (EnumActionForward.EDIT.equals(actionForward)) {
					
					if (handlerPermissions.allowEdit()) {
						return managedBean.forward(actionForward);
					} else {
						logger.warn("This form don't support the Update action");
						FacesMessages.printMessageBundle(null, KeyMessages.WARN_UNAUTHORIZED_ACTION,
								FacesMessage.SEVERITY_ERROR, Constants.ACTION_EDIT);
					}
				} else if (EnumActionForward.BACK.equals(actionForward)) {
					return managedBean.forward(actionForward);
				}

			} catch (Exception ebr) {
				logger.error("An error happened when the method handleEventForward() has been invoked in the component " + beanName + ". \n", ebr);
			}

		} else {
			logger.warn("Indeterminate current component ");
		}

		return null;
	}

	/**
	 * @param actionEvent
	 */
	public void preConfirmationSave(ActionEvent actionEvent) {

		String beanName = (String) actionEvent.getComponent().getAttributes().get(CURRENT_MANAGED_BEAN);
		FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

		StringBuilder confirmationActions = new StringBuilder();

		if (beanName != null) {

			try {

				ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);

				logger.debug("The event preConfirmation Save/Edit was thrown. The class " + beanName
						+ " handle the event.");

				String currentSection = activeFormSection == null || "".equals(activeFormSection) ? managedBean
						.getFirstActiveSection() : activeFormSection;

				if (managedBean.getFormSections().containsKey(currentSection)) {

					managedBean.setCurrentSection(currentSection);

					int amountForms = 0;

					for (Entry<String, DataSection> datos : managedBean.getFormSections().entrySet()) {
						if (EnumSectionType.FORM.equals(datos.getValue().getTypeSection())
								|| EnumSectionType.TABLE_READ_ONLY.equals(datos.getValue().getTypeSection())) {
							amountForms++;
						}
					}
					// Si la unica seccion que tiene la pantalla es formulario
					// se revisa el modo insercion
					if (managedBean.getFormSections().size() == amountForms
							&& EnumSectionType.FORM.equals(managedBean.getFormSections().get(currentSection)
									.getTypeSection())) {

						if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.SAVE)
								&& Boolean.TRUE.equals(managedBean.getFormSections().get(currentSection)
										.getIsModeActiveInsert())) {

							confirmationActions.append(managedBean.preConfirmationSave());

						} else if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.EDIT)
								&& Boolean.FALSE.equals(managedBean.getFormSections().get(currentSection)
										.getIsModeActiveInsert())) {

							confirmationActions.append(managedBean.preConfirmationEdit());

						} else {
							logger.warn("Esta forma no soporta las acciones de Guardar/Editar");
							FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
									FacesMessage.SEVERITY_WARN, Constants.ACTION_SAVE_EDIT);
						}
					}
					// Si la pantalla tiene mas secciones, siempre se llamar� al
					// guardar y edit
					else {
						if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.SAVE_EDIT)) {

							confirmationActions.append(managedBean.preConfirmationSave());
							confirmationActions.append(managedBean.preConfirmationEdit());

						} else if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.SAVE)
								&& Boolean.TRUE.equals(managedBean.getFormSections().get(currentSection)
										.getIsModeActiveInsert())) {

							confirmationActions.append(managedBean.preConfirmationSave());

						} else if (currentSection != null
								&& managedBean.getFormSections().get(currentSection).getPageActions()
										.contains(EnumPageActions.EDIT)) {

							confirmationActions.append(managedBean.preConfirmationEdit());

						} else {
							logger.warn("Esta forma no soporta las acciones de Guardar/Editar");
							FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
									FacesMessage.SEVERITY_WARN, Constants.ACTION_SAVE_EDIT);
						}
					}
				} else {
					logger.warn("No se encontro informacion de la seccion '" + currentSection
							+ "' en el metodo obtenerSeccionesPantalla(). \n"
							+ "Se asume que s�lo hay una secci�n y es una tabla");
				}
			} catch (Exception ebr) {
				logger.error("Ha ocurrido un error invocando el metodo guardar/edit del componente " + beanName, ebr);
			}
		} else {
			logger.warn("No ha sido posible determinar el componente actual.");
		}

		this.messageConfirmation = confirmationActions.toString();

	}

	/**
	 * @param actionEvent
	 */
	public void preConfirmationDelete(ActionEvent actionEvent) {

		String beanName = (String) actionEvent.getComponent().getAttributes().get(CURRENT_MANAGED_BEAN);
		FacesUtil.setVariableSesion(SessionVariable.CURRENT_MANAGED_BEAN, beanName);

		StringBuilder confirmationActions = new StringBuilder();

		if (beanName != null) {
			try {
				ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);

				String currentSection = activeFormSection == null || "".equals(activeFormSection) ? managedBean
						.getFirstActiveSection() : activeFormSection;

				if (currentSection == null) {
					logger.error("No ha sido posible determinar la seccion activa de la pantalla");
				}

				managedBean.setCurrentSection(currentSection);

				if (currentSection != null
						&& managedBean.getFormSections().get(currentSection).getPageActions()
								.contains(EnumPageActions.DELETE)) {

					confirmationActions.append(managedBean.preConfirmationDelete());

				} else {
					FacesMessages.printMessageBundle(null, KeyMessages.WARN_ACTION_NOT_SUPPORTED,
							FacesMessage.SEVERITY_WARN, Constants.ACTION_DELETE);
				}
			} catch (Exception ebr) {
				logger.error("Ha ocurrido un error invocando el metodo consultar() del componente " + beanName + ". \n"
						+ "Posiblemente la clase no implemente la clase abstracta " + ManagedBeanBase.class.getName(),
						ebr);
			}
		} else {
			logger.warn("No ha sido posible determinar el componente actual");
		}

		this.messageConfirmation = confirmationActions.toString();
	}

	/**
	 * @return
	 */
	public HandlerPermissions getHandlerPermissions() {
		return handlerPermissions;
	}

	/**
	 * @param handlerPermissions
	 */
	public void setHandlerPermissions(HandlerPermissions handlerPermissions) {
		this.handlerPermissions = handlerPermissions;
	}

	/**
	 * @return
	 */
	public String getMessageConfirmation() {
		return messageConfirmation;
	}

	/**
	 * @param messageConfirmation
	 */
	public void setMessageConfirmation(String messageConfirmation) {
		this.messageConfirmation = messageConfirmation;
	}
	
	/**
	 * @return
	 */
	public String getActiveFormSection() {
		return activeFormSection;
	}

	/**
	 * @param activeFormSection
	 */
	public void setActiveFormSection(String activeFormSection) {
		this.activeFormSection = activeFormSection;
		logger.debug("The active form section is " + activeFormSection);
	}

	/**
	 * @return
	 */
	public String getManagedBean() {
		return managedBean;
	}

	/**
	 * @param componenteActual
	 */
	public void setManagedBean(String managedBean) {
		this.managedBean = managedBean;
		logger.debug("Current Managed Bean " + managedBean);
	}
}
