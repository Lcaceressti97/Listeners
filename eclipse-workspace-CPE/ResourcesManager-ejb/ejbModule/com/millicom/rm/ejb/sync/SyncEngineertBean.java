package com.millicom.rm.ejb.sync;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.DistrictDTO;
import com.millicom.rm.api.dto.EngineerDTO;
import com.millicom.rm.api.dto.SkillDTO;
import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncEngineerRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName ="syncEngineertBean")
public class SyncEngineertBean extends Synchronizer<Engineer> implements ISyncEngineerRemote{


	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Engineer convertResponseCreate(Engineer entity, SyncResponseDTO syncResponse) {
		entity.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		entity.setRevision( Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))) );
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Engineer convertResponseEdit(Engineer entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Engineer convertResponseDelete(Engineer entity, SyncResponseDTO syncResponse) {		
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Engineer convertResponseGet(SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<Engineer> getManagerPersistence() {
		return HandlerLookupEjb.getEngineerManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(Engineer entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		EngineerDTO engineer = new EngineerDTO();
		engineer.setName(entity.getName());
		engineer.setId(entity.getTechnicalCode());
		engineer.setRegionKey(String.valueOf(entity.getRegion().getKey()));
		engineer.setRegionName(entity.getRegion().getName());
		engineer.setDistrictName(entity.getDistrict().getName());
		
		List<DistrictDTO> workingDistricts = new ArrayList<DistrictDTO>();
		
		for(District district : entity.getDistricts()){
			DistrictDTO dto = new DistrictDTO();
			dto.setName(district.getName());
			workingDistricts.add(dto);
		}
		
		engineer.setWorkingDistricts(workingDistricts);
		
		engineer.setPostCode(entity.getPostCode());
		engineer.setCalendarKey(String.valueOf(entity.getCalendar().getKey()));	
		engineer.setCalendarName(entity.getCalendar().getName());	
		engineer.setEngineerTypeKey(String.valueOf(entity.getEngineerType().getKey()));
		engineer.setEngineerTypeName(entity.getEngineerType().getName());
		engineer.setActive(entity.getActive()?"true":"false");
		
		List<SkillDTO> skills = new ArrayList<SkillDTO>();		
		for(Skill skill : entity.getSkills()){
			SkillDTO dto = new SkillDTO();
			dto.setKey(String.valueOf(skill.getKey()));
			dto.setName(skill.getName());
			skills.add(dto);
		}		
		engineer.setSkills(skills);
		
		engineer.setInternal(entity.getInternal() != null && entity.getInternal()?"true":"false");
		if(entity.getLatitudeLong() != null){
			engineer.setLatitude(String.valueOf(entity.getLatitudeLong()));
		}
		if(entity.getLongitudeLong() != null){
			engineer.setLongitude(String.valueOf(entity.getLongitudeLong()));
		}		
		
		engineer.setStreet(entity.getStreet());
		engineer.setCity(entity.getCity());
		engineer.setCountryName(entity.getCountry().getName());
		engineer.setCrew(entity.getCrew() != null && entity.getCrew()?"true":"false");
		engineer.setCrewForExternalUse(entity.getCrewForInternalUse()!= null && entity.getCrewForInternalUse()?"true":"false");
		engineer.setCitySubdivision(entity.getCitySubDivision());
		engineer.setsOLicenseInactive(entity.issOLicenseInactive()?"true":"false");
		engineer.setMobilePhone(entity.getPhoneContact1());
		engineer.setEmail(entity.getEmail());
		engineer.setLoginName(entity.getLoginName());
		engineer.setMobileKey(entity.getMobileKey());
		engineer.setAreaKey(String.valueOf(entity.getArea().getKey()));
		engineer.setAreaName(entity.getArea().getName());
		engineer.setProviderName(entity.getProvider().getName());	
		
		parameters.put(SyncParameterKey.ENGINEER_INFO, engineer);
		
		return parameters;		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(Engineer entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		EngineerDTO engineer = new EngineerDTO();
		engineer.setKey(String.valueOf(entity.getKey()));
		engineer.setName(entity.getName());
		engineer.setId(entity.getTechnicalCode());
		engineer.setRegionKey(String.valueOf(entity.getRegion().getKey()));
		engineer.setRegionName(entity.getRegion().getName());
		engineer.setDistrictName(entity.getDistrict().getName());
		
		List<DistrictDTO> workingDistricts = new ArrayList<DistrictDTO>();
		
		for(District district : entity.getDistricts()){
			DistrictDTO dto = new DistrictDTO();
			dto.setName(district.getName());
			workingDistricts.add(dto);
		}
		
		engineer.setWorkingDistricts(workingDistricts);
		
		engineer.setPostCode(entity.getPostCode());
		engineer.setCalendarKey(String.valueOf(entity.getCalendar().getKey()));
		engineer.setCalendarName(entity.getCalendar().getName());	
		engineer.setEngineerTypeKey(String.valueOf(entity.getEngineerType().getKey()));
		engineer.setEngineerTypeName(entity.getEngineerType().getName());
		engineer.setActive(entity.getActive()?"true":"false");
		
		List<SkillDTO> skills = new ArrayList<SkillDTO>();		
		for(Skill skill : entity.getSkills()){
			SkillDTO dto = new SkillDTO();
			dto.setKey(String.valueOf(skill.getKey()));;
			dto.setName(skill.getName());
			skills.add(dto);
		}		
		engineer.setSkills(skills);
		
		engineer.setInternal(entity.getInternal()?"true":"false");
		if(entity.getLatitudeLong() != null){
			engineer.setLatitude(String.valueOf(entity.getLatitudeLong()));
		}
		if(entity.getLongitudeLong() != null){
			engineer.setLongitude(String.valueOf(entity.getLongitudeLong()));
		}		
		engineer.setStreet(entity.getStreet());
		engineer.setCity(entity.getCity());
		engineer.setCountryName(entity.getCountry().getName());
		engineer.setCrew(entity.getCrew()?"true":"false");
		engineer.setCrewForExternalUse(entity.getCrewForInternalUse()?"true":"false");
		engineer.setCitySubdivision(entity.getCitySubDivision());
		engineer.setsOLicenseInactive(entity.issOLicenseInactive()?"true":"false");
		engineer.setMobilePhone(entity.getPhoneContact1());
		engineer.setEmail(entity.getEmail());
		engineer.setLoginName(entity.getLoginName());
		engineer.setMobileKey(entity.getMobileKey());
		engineer.setAreaKey(String.valueOf(entity.getArea().getKey()));
		engineer.setAreaName(entity.getArea().getName());
		engineer.setProviderName(entity.getProvider().getName());	
		
		parameters.put(SyncParameterKey.ENGINEER_INFO, engineer);
		
		
		
		return parameters;		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(Engineer entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		EngineerDTO engineer = new EngineerDTO();
		engineer.setId(entity.getTechnicalCode());
		engineer.setDistrictName(entity.getDistrict().getName());
		
		parameters.put(SyncParameterKey.ENGINEER_INFO, engineer);
		
		return parameters;		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsGet(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(Engineer entity) {		
		return new HashMap<String, Object>();
	}
}
