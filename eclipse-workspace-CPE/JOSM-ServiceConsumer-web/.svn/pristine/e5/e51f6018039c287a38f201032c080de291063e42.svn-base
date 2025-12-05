package hn.com.tigo.josm.service.consumer.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.xml.datatype.XMLGregorianCalendar;

import org.primefaces.context.RequestContext;

import hn.com.tigo.component.datatransfercheckresponse.v1.DataTransferCheckResponse;
import hn.com.tigo.component.datatransferresponse.v1.DataTransferDetail;
import hn.com.tigo.component.datatransferresponse.v1.DataTransferResponse;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.DataTransferEJB;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.model.DataTransferModel;
import hn.com.tigo.josm.service.consumer.utils.AuthorizationsNexus;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * Managed bean responsible of managing the data transfer xhtml page.
 *
 * @author Gary González
 * @version 1.0
 * @since 15/04/2016 15:41:50
 *
 */
@ManagedBean(name = "dataTransferBean")
@ViewScoped
public class DataTransferBean extends AbstractManagedBean implements Serializable {

	/**
	 * The default serial version.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The name of the tab.
	 */
	private static final String TAB_COMP_ID = "data_transfer";

	/**
	 * The open state constant.
	 */
	private static final String OPEN_STATE = "O";

	/**
	 * The imported state constant.
	 */
	private static final String IMPORT_STATE = "I";

	/**
	 * The checked state constant.
	 */
	private static final String CHECKED_STATE = "C";

	/**
	 * Attribute that gets the actual data transfer DataTransfer ID.
	 */
	private String id;

	/**
	 * The data transfer DataTransfer detail list.
	 */
	private List<DataTransferModel> list;

	/**
	 * The data transfer DataTransfer detail list.
	 */
	private List<DataTransferModel> listfiltered;

	/**
	 * The data transfer DataTransfer object.
	 */
	private DataTransferModel dataTransferModel;

	/**
	 * The order type.
	 */
	private Map<String, String> orderTypeMap;

	/**
	 * The Nexus service EJB.
	 */
	private NexusServiceEjb nexusServiceEjb;
	/**
	 * The data transfer BPM EJB.
	 */
	private DataTransferEJB dataTransferejb;

	/**
	 * New DataTransferBean instance.
	 */
	public DataTransferBean() {
		this.list = new ArrayList<>();
	}

	/**
	 * Starts the Data Transfer Bean.
	 */
	@PostConstruct
	public void init() {
		final ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
		if (this.getCurrentUser() == null) {
			final List<String> data = UtilServices.checkUser(context);
			this.setCurrentUser(data.get(WebConsumerConstants.CODE_CERO));
			this.setCurrentTransactionId(data.get(WebConsumerConstants.CODE_ONE));
			this.setCurrentIt(data.get(WebConsumerConstants.CODE_TWO));
		}

		if (this.getAuthorizations() == null) {
			this.setAuthorizations(UtilServices.checkPermissions(context, this.getCurrentUser(), this.getCurrentTransactionId(), DataTransferBean.TAB_COMP_ID,
					null, nexusServiceEjb));
		}
		this.evaluateRol();
		loadDataTranfer();
		loadOrderTypes();
	}

	/**
	 * Refresh the table and panel and saves NEXUS log.
	 */
	public void refresh() {
		try {
			nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.CLEAR.getCode(),
					"Limpieza y carga de informaci\u00F3n de DataTransfer", String.valueOf((random).nextInt()), null);
			loadDataTranfer();
			loadOrderTypes();
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Load order types into the map.
	 */
	private void loadOrderTypes() {
		final Map<String, String> orderTypeMapVar = new HashMap<>();
		for (EnumOrderType enumItem : EnumOrderType.values()) {
			orderTypeMapVar.put(enumItem.value(), enumItem.value());
		}
		setOrderTypeMap(orderTypeMapVar);
	}

	/**
	 * Load data transfers from the service to the bean.
	 */
	public void loadDataTranfer() {
		DataTransferResponse dataTransferService;
		try {
			dataTransferService = (DataTransferResponse) dataTransferejb.getDataTransfers(null, null, null, rollManager.getOriginPartition());
			final List<DataTransferDetail> dataList = dataTransferService.getDataTransfers().getDataTransferDetails();
			if (this.list != null) {
				this.list.clear();
			}
			for (DataTransferDetail element : dataList) {
				final DataTransferModel dtm = new DataTransferModel();
				dtm.setIdDataTransfer(element.getIdDataTransfer());
				dtm.setIdProduct(element.getIdProduct());
				dtm.setJasonValue(element.getJasonValue());
				dtm.setJasonValueBackUp(element.getJasonValueBackUp());
				dtm.setMaxValidRestoreDate(element.getMaxValidRestoreDate());
				dtm.setOrderType(element.getOrderType());
				dtm.setState(element.getState());
				dtm.setActionButton(getButtonName(element));
				dtm.setIcon(getButtonIcon(element));
				dtm.setActionButtonTooltip(getButtonTooltip(element));
				this.list.add(dtm);
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Gets the name of the icon depending the state of the record.
	 *
	 * @param dataTransferDetail
	 *            the dto of the data transfer
	 * @return the name of the icon
	 */
	private String getButtonIcon(final DataTransferDetail dataTransferDetail) {
		String icon = null;

		switch (dataTransferDetail.getState()) {
		case OPEN_STATE:
			icon = "ui-icon-check";
			break;
		case CHECKED_STATE:
			icon = "ui-icon-locked";
			break;
		case IMPORT_STATE:
			icon = "ui-icon-arrowrefresh-1-n\n";
			break;
		default:
			break;
		}

		return icon;
	}

	/**
	 * Gets the button name by record.
	 *
	 * @param dataTransferDetail
	 *            the dto of the data transfer.
	 * @return the button name.
	 */
	private String getButtonName(final DataTransferDetail dataTransferDetail) {
		String name = null;
		switch (dataTransferDetail.getState()) {
		case OPEN_STATE:
			name = "Check";
			break;
		case CHECKED_STATE:
			name = "Pass";
			break;
		case IMPORT_STATE:
			name = "Rollback";
			break;
		default:
			break;
		}

		return name;
	}

	/**
	 * Gets the button tooltip by record.
	 *
	 * @param dataTransferDetail
	 *            the dto of the data transfer.
	 * @return the button tooltip.
	 */
	private String getButtonTooltip(final DataTransferDetail dataTransferDetail) {
		String tooltip = null;
		switch (dataTransferDetail.getState()) {
		case OPEN_STATE:
			tooltip = "tooltip.check";
			break;
		case CHECKED_STATE:
			tooltip = "tooltip.pass";
			break;
		case IMPORT_STATE:
			tooltip = "tooltip.rollback";
			break;
		default:
			break;
		}

		return tooltip;
	}

	/**
	 * Method that gets the current JSON value.
	 *
	 * @param dataTransferModel
	 *            the dto of the data transfer
	 * @return the JSON values
	 */
	public void getJSONValues(final DataTransferModel dataTransferModel) {
		DataTransferResponse dataTransferService;
		try {
			dataTransferService = (DataTransferResponse) dataTransferejb.getDataTransferById(String.valueOf(dataTransferModel.getIdDataTransfer()),
					rollManager.getOriginPartition());
			final List<DataTransferDetail> dataList = dataTransferService.getDataTransfers().getDataTransferDetails();
			for (DataTransferDetail element : dataList) {
				dataTransferModel.setJasonValue(element.getJasonValue());
				dataTransferModel.setJasonValueBackUp(element.getJasonValueBackUp());
			}
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Executes the action when the user press the action button.
	 *
	 * @param dataTransferModel
	 *            The dto of the data transfer.
	 */
	public void processAction(final DataTransferModel dataTransferModel) {
		final RequestContext requestContext = RequestContext.getCurrentInstance();
		this.id = String.valueOf(dataTransferModel.getIdDataTransfer());
		switch (dataTransferModel.getState()) {
		case CHECKED_STATE:
			requestContext.execute("PF('_ConfirmPassWidget').show()");
			break;
		case OPEN_STATE:
			processCheck();
			break;
		case IMPORT_STATE:
			requestContext.execute("PF('_ConfirmRollbackWidget').show()");
			break;
		default:
			break;
		}
	}

	/**
	 * This method will change the state of the record to C.
	 */
	public void processCheck() {
		DataTransferCheckResponse response;
		try {
			response = (DataTransferCheckResponse) dataTransferejb.checkData(this.id, rollManager.getOriginPartition());
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				response.setResponseCode(WebConsumerConstants.DATATRANSFER_CHECK);

				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EXECUTE.getCode(),
						"Se ejecuto la operaci\u00F3n CHECK en Datatransfer", String.valueOf((random).nextInt()), null);

				response.setResponseCode(WebConsumerConstants.DATATRANSFER_CHECK);
				init();
			}
			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * This method will change the state of the record to I.
	 */
	public void processPass() {
		try {
			dataTransferejb.checkData(this.id, rollManager.getOriginPartition());
			final JOSMResponse response = dataTransferejb.importData(this.id, rollManager.getOriginPartition());
			final RequestContext requestContext = RequestContext.getCurrentInstance();
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				response.setResponseCode(WebConsumerConstants.DATATRANSFER_IMPORT);
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EXECUTE.getCode(),
						"Se ejecuto la operaci\u00F3n IMPORT en Datatransfer", String.valueOf((random).nextInt()), null);
				requestContext.execute("PF('_ConfirmPassWidget').hide()");
				response.setResponseCode(WebConsumerConstants.DATATRANSFER_IMPORT);
				init();
			}
			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Makes a rollback from production to development environment. Change the
	 * state of the record to C.
	 */
	public void processRollback() {
		JOSMResponse response;
		try {
			response = dataTransferejb.restoreBackUp(this.id, rollManager.getOriginPartition());
			final RequestContext requestContext = RequestContext.getCurrentInstance();
			if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
				response.setResponseCode(WebConsumerConstants.DATATRANSFER_ROLLBACK);
				nexusServiceEjb.persistLog(this.getCurrentTransactionId(), getCurrentIt(), null, AuthorizationsNexus.EXECUTE.getCode(),
						"Se ejecuto la operaci\u00F3n ROLLBACK en Datatransfer", String.valueOf((random).nextInt()), null);
				requestContext.execute("PF('_ConfirmRollbackWidget').hide()");
				response.setResponseCode(WebConsumerConstants.DATATRANSFER_ROLLBACK);
				init();
			}
			UtilServices.addMessage(FacesContext.getCurrentInstance(), response.getResponseCode(), response.getResponseMessage(),
					response.getResponseDescription(), null, TAB_COMP_ID);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

	}

	/**
	 * Method that removes the editor div.
	 */
	public void handleClose() {
		final RequestContext requestContext = RequestContext.getCurrentInstance();
		requestContext.execute("$('#editor').remove()");
	}

	/**
	 * Converts a gregorian type to its representation in string type to be
	 * shown on the table for each record.
	 *
	 * @param dateToConvert
	 *            the date to convert
	 * @return the converted date as string
	 */
	public String convertGregorianToString(final XMLGregorianCalendar dateToConvert) {

		return UtilServices.convertGregorianToString(dateToConvert);

	}

	/**
	 * Gets the list of the data transfer model.
	 *
	 * @return the list of the Data transfer model.
	 */
	public List<DataTransferModel> getList() {
		return list;
	}

	/**
	 * Sets the list of the Data transfer model.
	 *
	 * @param list
	 *            the list to set to the bean.
	 */
	public void setList(final List<DataTransferModel> list) {
		this.list = list;
	}

	/**
	 * Gets the current dat transfer model from the bean.
	 *
	 * @return the current Data transfer model object.
	 */
	public DataTransferModel getDataTransferModel() {
		return dataTransferModel;
	}

	/**
	 * Sets the current Data transfer model object.
	 *
	 * @param dataTransferModel
	 *            the dto of the data transfer detail.
	 */
	public void setDataTransferModel(final DataTransferModel dataTransferModel) {
		this.dataTransferModel = dataTransferModel;
	}

	/**
	 * Gets injected the nexus service ejb used to consume the nexus services.
	 *
	 * @return the Nexus Service Ejb.
	 */
	public NexusServiceEjb getNexusServiceEjb() {
		return nexusServiceEjb;
	}

	/**
	 * Injects the nexus service ejb used to consume the nexus services.
	 *
	 * @param nexusServiceEjb
	 *            the nexus service to use.
	 */
	@EJB
	public void setNexusServiceEjb(final NexusServiceEjb nexusServiceEjb) {
		this.nexusServiceEjb = nexusServiceEjb;
	}

	/**
	 * Gets the order type map used to show the order types from the bean to the
	 * xhtml.
	 *
	 * @return the order type map
	 */
	public Map<String, String> getOrderTypeMap() {
		return orderTypeMap;
	}

	/**
	 * Sets the order type map to be used to fill the list in the xtml.
	 *
	 * @param orderTypeMap
	 *            the order type map
	 */
	public void setOrderTypeMap(final Map<String, String> orderTypeMap) {
		this.orderTypeMap = orderTypeMap;
	}

	/**
	 * Gets the currend data transfer id from the bean.
	 *
	 * @return the current DataTransfer record ID.
	 */
	public String getId() {
		return id;
	}

	/**
	 * Sets the current data transfer id from the xhtml to the bean.
	 *
	 * @param id
	 *            sets the current DataTransfer record ID.
	 */
	public void setId(final String id) {
		this.id = id;
	}

	/**
	 * Gets the injected data transfer ejb used to consume the data transfer
	 * services.
	 *
	 * @return the DataTransferEJB.
	 */
	public DataTransferEJB getDataTransferejb() {
		return dataTransferejb;
	}

	/**
	 * Injects the data transfer ejb used to consume the data transfer services.
	 *
	 * @param dataTransferejb
	 *            sets the DataTransferEJB.
	 */
	@EJB
	public void setDataTransferejb(final DataTransferEJB dataTransferejb) {
		this.dataTransferejb = dataTransferejb;
	}

	/**
	 * Gets the data transfer model list that represents the current data
	 * filtered from the xhtml data table.
	 *
	 * @return the data transfer model list.
	 */
	public List<DataTransferModel> getListfiltered() {
		return listfiltered;
	}

	/**
	 * Sets the data transfer model list that represents the current data
	 * filtered from the xhtml.
	 *
	 * @param listfiltered
	 *            the filtered data.
	 */
	public void setListfiltered(final List<DataTransferModel> listfiltered) {
		this.listfiltered = listfiltered;
	}

}
