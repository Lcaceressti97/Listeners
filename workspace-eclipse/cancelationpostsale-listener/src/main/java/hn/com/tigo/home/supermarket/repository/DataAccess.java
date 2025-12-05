package hn.com.tigo.home.supermarket.repository;


import java.sql.Date;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



import hn.com.tigo.digital.common.provider.AdapterLogProvider;
import hn.com.tigo.digital.supermarket.anulacionespremium.dto.AnulacionesPremiumDto;
import hn.com.tigo.digital.supermarket.anulacionespremium.entity.AnulacionesPremiumEntity;
import hn.com.tigo.digital.supermarket.aprointraway.dto.AproIntrawayDto;
import hn.com.tigo.digital.supermarket.aprointraway.entities.AproIntrawayEntity;
import hn.com.tigo.digital.supermarket.dual.dto.DualDto;
import hn.com.tigo.digital.supermarket.dual.entities.Dual;
import hn.com.tigo.digital.supermarket.otcerradaflujott.dto.OtCerradasFlujoTTDto;
import hn.com.tigo.digital.supermarket.otcerradaflujott.entity.OtCerradasFlujoTTEntity;
import hn.com.tigo.digital.supermarket.procedure.dto.ProcedureDto;
import hn.com.tigo.digital.supermarket.procedure.entities.ProcedureEntity;
import hn.com.tigo.digital.supermarket.servicetrans.entity.ServiceTransEntity;
import hn.com.tigo.digital.supermarket.venservicioactivo.dto.VenServicioClienteDto;
import hn.com.tigo.digital.supermarket.venservicioactivo.entities.VenServicioClienteEntity;
import hn.com.tigo.digital.supermarket.vmpremiumservices.dto.VmPremiumServicesDTo;
import hn.com.tigo.digital.supermarket.vmpremiumservices.entity.VmPremiumServicesEntity;
import hn.com.tigo.digital.util.ApiUtil;
import hn.com.tigo.home.supermarket.exceptions.GeneralException;





public class DataAccess {
	
	private static final Logger LOGGER = LogManager.getLogger(DataAccess.class.getName());

	private Map<String, String> params;
	private AdapterLogProvider log;

	public DataAccess() {

	}

	public DataAccess(Map<String, String> params, AdapterLogProvider log) {
		this.params = params;
		this.log = log;
	}
	
	public List<AnulacionesPremiumDto> getAnulacionesPremium(String sql, int idServer, String persistenceUnitName)
			throws Exception {
		
		
		AnulacionesPremiumEntity entity = new AnulacionesPremiumEntity();
		Calendar initialDate = Calendar.getInstance();
		try {
			
			entity.connect(persistenceUnitName);
			
			

			List<AnulacionesPremiumDto> resultado = entity.selectAnulacionesPremium(sql);
			
			LOGGER.info("SE CONSUMIO SENTENCIA DE OBTENER REGISTROS "+ sql);


			return resultado;

		} catch (Exception e) {
			
			LOGGER.error(e.getMessage(), e);
			LOGGER.error(e.getLocalizedMessage(), e);
			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_TYPE_EXCEPTION"),
					params.get("MSG_LOG_TRASACTION_PEN"), "Exception: " + e.getCause(), e);

		}
	}
	
	
	public VmPremiumServicesDTo getOfferId(String sql, Long id) throws GeneralException {

		VmPremiumServicesEntity entity = new VmPremiumServicesEntity();

		Calendar initialDate = Calendar.getInstance();

		VmPremiumServicesDTo result = null;

		try {

			entity.connect(params.get("PERSISTENCE_NAME_DIGITAL"));

			result = entity.selectOfferId(sql);

		} catch (Exception e) {

			
			LOGGER.info(e.getCause());
				

			log.createDetail(params.get("LOG_SELECT_OFFER_ID"), initialDate,
					sql, "Exception: " + e.getCause(),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));
			
			updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"), params.get("PARAM_UPDATE_ESTADO_FALLIDA"),id));

			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_TYPE_EXCEPTION"),
					params.get("MSG_LOG_SELECT_OFFER_ID"), "Exception: " + e.getCause(), e);
		}

		if (result == null ) {

			log.createDetail(params.get("LOG_SELECT_OFFER_ID"), initialDate,
					sql, ApiUtil.toJson(result),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));
			
			
			updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"), params.get("PARAM_UPDATE_ESTADO_FALLIDA"),id));


			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_NO_TYPE_EXCEPTION"),
					params.get("MSG_LOG_SELECT_OFFER_ID"), params.get("ENDPOINT_DIGITAL"));

		} else {
			
			log.createDetail(params.get("LOG_SELECT_OFFER_ID"), initialDate,
					sql, ApiUtil.toJson(result),
					params.get("STATUS_OK"), params.get("ENDPOINT_DIGITAL"));
		}

		return result;
	}
	
	public String getSkusymp(String sql, Long id ) throws GeneralException {

		ServiceTransEntity entity = new ServiceTransEntity();

		Calendar initialDate = Calendar.getInstance();

		String result = null;

		try {

			entity.connect(params.get("PERSISTENCE_NAME_DIGITAL"));

			result = entity.selectSkus(sql);

		} catch (Exception e) {

			
			LOGGER.info(e.getCause());
				

			log.createDetail(params.get("LOG_SELECT_SKUSYMPH"), initialDate,
					sql, "Exception: " + e.getCause(),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));
			
			updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"), params.get("PARAM_UPDATE_ESTADO_FALLIDA"),id));
			

			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_TYPE_EXCEPTION"),
					params.get("MSG_LOG_SELECT_SKUSYMPH"), "Exception: " + e.getCause(), e);
		}

		if (result == null ) {

			log.createDetail(params.get("LOG_SELECT_SKUSYMPH"), initialDate,
					sql, ApiUtil.toJson(result),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));
			

			updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"), params.get("PARAM_UPDATE_ESTADO_FALLIDA"),id));


			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_NO_TYPE_EXCEPTION"),
					params.get("MSG_LOG_SELECT_SKUSYMPH"), params.get("ENDPOINT_DIGITAL"));

		} else {
			
			log.createDetail(params.get("LOG_SELECT_SKUSYMPH"), initialDate,
					sql, ApiUtil.toJson(result),
					params.get("STATUS_OK"), params.get("ENDPOINT_DIGITAL"));
		}

		return result;
	}
	
	public void updateTransaction(String sql, Long id)
			throws GeneralException {

		ServiceTransEntity entity = new ServiceTransEntity();
		
		Calendar initialDate = Calendar.getInstance();
		
		int row = 0;
		try {

			entity.connect(params.get("PERSISTENCE_NAME_DIGITAL"));

			row = entity.updateServiceTrans(sql);

			

		} catch (Exception e) {

			LOGGER.info(e.getCause());

			log.createDetail(params.get("LOG_UPDATE_SERVICE_TRANS"), initialDate,
					sql, "Exception: " + e.getCause(),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));
			
			updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"), params.get("PARAM_UPDATE_ESTADO_FALLIDA"),id));

			
			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_TYPE_EXCEPTION"),
					params.get("MSG_LOG_UPDATE_SERVICE_TRANS"), "Exception: " + e.getCause(), e);
		}
		
		if (row == 0 ) {

			log.createDetail(params.get("LOG_UPDATE_SERVICE_TRANS"), initialDate,
					sql, ApiUtil.toJson(row),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));
			
			
			updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"), params.get("PARAM_UPDATE_ESTADO_FALLIDA"),id));


			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_NO_TYPE_EXCEPTION"),
					params.get("MSG_LOG_UPDATE_SERVICE_TRANS"), params.get("ENDPOINT_DIGITAL"));

		} else {
			
			log.createDetail(params.get("LOG_UPDATE_SERVICE_TRANS"), initialDate,
					sql, ApiUtil.toJson(row),
					params.get("STATUS_OK"), params.get("ENDPOINT_DIGITAL"));
		}


	}
	
	public void updateServiceTrans(String sql, Integer id)
			throws GeneralException {

		ServiceTransEntity entity = new ServiceTransEntity();
		
		Calendar initialDate = Calendar.getInstance();
		
		int row = 0;
		try {

			entity.connect(params.get("PERSISTENCE_NAME_DIGITAL"));

			row = entity.insertTrasaction(sql);

			

		} catch (Exception e) {

			LOGGER.info(e.getCause());

			log.createDetail(params.get("LOG_INSERT_SERVICE_TRANS"), initialDate,
					sql, "Exception: " + e.getCause(),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));
			
			
			updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"), params.get("PARAM_UPDATE_ESTADO_FALLIDA"),id));

			
			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_TYPE_EXCEPTION"),
					params.get("MSG_LOG_INSERT_SERVICE_TRANS"), "Exception: " + e.getCause(), e);
		}
		
		if (row == 0 ) {

			log.createDetail(params.get("LOG_INSERT_SERVICE_TRANS"), initialDate,
					sql, ApiUtil.toJson(row),
					params.get("STATUS_ERROR"), params.get("ENDPOINT_DIGITAL"));
			
			
			updateActualizaEstado(String.format(params.get("UPDATE_ACTUALIZA_ESTADO"), params.get("PARAM_UPDATE_ESTADO_FALLIDA"),id));


			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_NO_TYPE_EXCEPTION"),
					params.get("MSG_LOG_INSERT_SERVICE_TRANS"), params.get("ENDPOINT_DIGITAL"));

		} else {
			
			log.createDetail(params.get("LOG_INSERT_SERVICE_TRANS"), initialDate,
					sql, ApiUtil.toJson(row),
					params.get("STATUS_OK"), params.get("ENDPOINT_DIGITAL"));
		}


	}
	
	
	public void updateActualizaEstado(String sql)
			throws GeneralException {

		AnulacionesPremiumEntity entity = new AnulacionesPremiumEntity();
		
		Calendar initialDate = Calendar.getInstance();
		
		int row = 0;
		try {

			entity.connect(params.get("PERSISTENCE_AMSYS"));

			row = entity.updateAnulacionesPremium(sql);

			

		} catch (Exception e) {

			LOGGER.info(e.getCause());

			log.createDetail(params.get("LOG_UPDATE_ESTADO"), initialDate,
					sql, "Exception: " + e.getCause(),
					params.get("STATUS_ERROR"), params.get("ENPOINT_AMSYS"));

			
			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_TYPE_EXCEPTION"),
					params.get("MSG_LOG_UPDATE_ESTADO"), "Exception: " + e.getCause(), e);
		}
		
		if (row == 0 ) {

			log.createDetail(params.get("LOG_UPDATE_ESTADO"), initialDate,
					sql, ApiUtil.toJson(row),
					params.get("STATUS_ERROR"), params.get("ENPOINT_AMSYS"));


			throw new GeneralException(params.get("STATUS_ERROR"), params.get("STATUS_NO_TYPE_EXCEPTION"),
					params.get("MSG_LOG_UPDATE_ESTADO"), params.get("ENDPOINT_DIGITAL"));

		} else {
			
			log.createDetail(params.get("LOG_UPDATE_ESTADO"), initialDate,
					sql, ApiUtil.toJson(row),
					params.get("STATUS_OK"), params.get("ENPOINT_AMSYS"));
		}


	}
	
	



}
