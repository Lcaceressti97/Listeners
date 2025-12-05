package hn.com.tigo.josm.drivers.as400.core;

import static hn.com.tigo.josm.drivers.as400.AS400DriverMessage.SUCCESS;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.ALTA;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.ANEX;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.BILLING_DAY;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.CODIGO_PDV;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.CREDIT_LIMIT;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.HORA_ACTIVACION;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.IMSI;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.MSISDN;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.PLAN_CODE;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.PLAN_VAS_CODE;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.PLAN_VAS_ENTITLEMENT;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.SEGMENTO_SUS;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.SIMCARD;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.STATE;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.SUBSCRIBER_TYPE;

import java.util.List;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.dto.SubscriberInfoDTO;
import hn.com.tigo.josm.drivers.as400.entity.L2SerHedEntity;
import hn.com.tigo.josm.drivers.as400.entity.V1GruFacEntity;
import hn.com.tigo.josm.drivers.as400.entity.V1PlaComEntity;
import hn.com.tigo.josm.drivers.as400.entity.V1PlanVASEntity;
import hn.com.tigo.josm.drivers.as400.entity.V1SerAdiEntity;
import hn.com.tigo.josm.drivers.as400.entity.V1SerHedEntity;
import hn.com.tigo.josm.drivers.as400.entity.V1TelexiEntity;
import hn.com.tigo.josm.drivers.as400.entity.ZipBL1Entity;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This operation queries V4STCD.V1SERHED table from AS400 system, getting all basic information from a subscriber.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 9/05/2018 04:26:06 PM 2018
 */
public class GetSubscriberBasicInfoOperation extends AbstractDriver {
	
	/** Attribute that determine subscriberId. */
	private String subscriberId;
	
	/** Attribute that determine fetchTime. */
	private boolean fetchTime;
	
	/**
	 * Instantiates a new gets the subscriber basic info operation.
	 */
	public GetSubscriberBasicInfoOperation() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.drivers.as400.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		
		final ParameterArray parameterArray = new ParameterArray();
		
		try {
			final SubscriberInfoDTO subscriberInfoDTO = new SubscriberInfoDTO();
			final V1SerHedEntity serHed = new V1SerHedEntity(sessionBase);
			final List<V1SerHedEntity> v1SerhedList = serHed.selectRows(subscriberId);

			if (v1SerhedList.size() == 0) {
				throw new AdapterException(AdapterErrorCode.SUBCRIBER_NOT_FOUND, "AS400 Subscriber Not Found.");
			}
			
			for (V1SerHedEntity v1SerHedEntity : v1SerhedList) {
				subscriberInfoDTO.setAnnex(v1SerHedEntity.getAnnex());
				subscriberInfoDTO.setPlanCode(v1SerHedEntity.getPlanCode());
				subscriberInfoDTO.setBillingCycle(v1SerHedEntity.getBillingCycle());
				parameterArray.getParameter().add(getParameterType(MSISDN.name(), v1SerHedEntity.getMsisdn()));
				parameterArray.getParameter().add(getParameterType(ANEX.name(), v1SerHedEntity.getAnnex()));
				parameterArray.getParameter().add(getParameterType(PLAN_CODE.name(), v1SerHedEntity.getPlanCode()));
				parameterArray.getParameter().add(getParameterType(ALTA.name(), v1SerHedEntity.getAlta()));
				parameterArray.getParameter().add(getParameterType(CREDIT_LIMIT.name(), v1SerHedEntity.getCreditLimit()));
				parameterArray.getParameter().add(getParameterType(CODIGO_PDV.name(), v1SerHedEntity.getCodigoPvd()));
				parameterArray.getParameter().add(getParameterType(SEGMENTO_SUS.name(), v1SerHedEntity.getSegmentoSUS()));
				
			}

			final V1PlaComEntity plaCom = new V1PlaComEntity(sessionBase);
			final List<V1PlaComEntity> v1PlaComList = plaCom.selectRows(subscriberInfoDTO.getPlanCode());

			for (V1PlaComEntity v1PlaComEntity : v1PlaComList) {
				parameterArray.getParameter().add(getParameterType(SUBSCRIBER_TYPE.name(), v1PlaComEntity.getSubscriberType()));
			}

			final V1TelexiEntity telexi = new V1TelexiEntity(sessionBase);
			final List<V1TelexiEntity> v1TelexiList = telexi.selectRows(subscriberId);

			for (V1TelexiEntity v1TelexiEntity : v1TelexiList) {
				subscriberInfoDTO.setState(v1TelexiEntity.getState());
				parameterArray.getParameter().add(getParameterType(STATE.name(), subscriberInfoDTO.getState()));
			}
			
			final V1GruFacEntity v1GruFacEntity = new V1GruFacEntity(sessionBase);
			final List<V1GruFacEntity> v1GruFacList = v1GruFacEntity.selectRows(subscriberInfoDTO.getBillingCycle());
			
			for(V1GruFacEntity v1GrupfacEntityTmp : v1GruFacList){
				parameterArray.getParameter().add(getParameterType(BILLING_DAY.name(), v1GrupfacEntityTmp.getBillingDay()));
			}
			
			final V1SerAdiEntity v1SerAdiEntity = new V1SerAdiEntity(sessionBase);
			final List<V1SerAdiEntity> v1SerAdiEntitiList = v1SerAdiEntity.selectRows("SIMCARD", subscriberInfoDTO.getAnnex());
			
			for(V1SerAdiEntity v1SerAdiEntityTemp : v1SerAdiEntitiList){
				final String simcard = v1SerAdiEntityTemp.getFldDat().replaceAll("\\s+","");
				subscriberInfoDTO.setSimCard(simcard);
				parameterArray.getParameter().add(getParameterType(SIMCARD.name(), simcard));
			}
			
			final ZipBL1Entity zipBL1Entity = new ZipBL1Entity(sessionBase);
			final List<ZipBL1Entity> zipBL1List = zipBL1Entity.selectRows(subscriberInfoDTO.getSimCard());
			for(ZipBL1Entity zipBL1Tmp : zipBL1List){
				parameterArray.getParameter().add(getParameterType(IMSI.name(), zipBL1Tmp.getZimsi()));
			}
			
			final V1PlanVASEntity v1VasEntity = new V1PlanVASEntity(sessionBase);
			final List<V1PlanVASEntity> v1VasList = v1VasEntity.selectRows(subscriberInfoDTO.getAnnex());
			
			if(!v1VasList.isEmpty()){
				parameterArray.getParameter().add(getParameterType(PLAN_VAS_CODE.name(), v1VasList.get(0).getPlanVasCode()));
				parameterArray.getParameter().add(getParameterType(PLAN_VAS_ENTITLEMENT.name(), v1VasList.get(0).getPlanVasEntitlement()));
			}
			
			if(fetchTime){
				final L2SerHedEntity l2SerHedEntity = new L2SerHedEntity(sessionBase);
				final List<L2SerHedEntity> l2SerHedList = l2SerHedEntity.selectRows(subscriberInfoDTO.getAnnex());
				
				if(!l2SerHedList.isEmpty()){
					parameterArray.getParameter().add(getParameterType(HORA_ACTIVACION.name(), l2SerHedList.get(0).getHoraActivacion()));
				}
			}

		} catch (PersistenceException e) {
			throw new AdapterException(AdapterErrorCode.TASK_ERROR, e.getMessage());
		} finally {
			try {
				if(sessionBase!= null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				throw new AdapterException(AdapterErrorCode.TASK_ERROR, e.getMessage());
			}
		}

		return getTaskResponseType(SUCCESS.getCode(), SUCCESS.getValue(), parameterArray);
	}

	/**
	 * Sets the subscriber id.
	 *
	 * @param subscriberId the new subscriber id
	 */
	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

	/**
	 * Sets the fetch time.
	 *
	 * @param fetchTime the new fetch time
	 */
	public void setFetchTime(boolean fetchTime) {
		this.fetchTime = fetchTime;
	}

}
