package hn.com.tigo.josm.drivers.as400.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.drivers.as400.dto.GetDealerInfoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * V1PlanVASEntity.
 *
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @since 08/12/2019 12:01:58 PM 2016
 */
public class V1DDMVASEntity extends EntityBase<GetDealerInfoDTO>{

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(V1DDMVASEntity.class);
	
	/** Attribute that determine selectByMsisdn. */
	private String selectByMsisdn = "SELECT * FROM V4STCD.V1VENDMS INNER JOIN V4STCD.V1DDMVAS ON V4STCD.V1VENDMS.DMCDIS=V4STCD.V1DDMVAS.DMCDIS INNER JOIN V4STCD.V1MAEDIS ON V4STCD.V1DDMVAS.TCDIST=V4STCD.V1MAEDIS.DISCOD WHERE DMMACT= ?";
	
	/** Attribute that determine planVasEntitlement. */
	private String selectByCodePdv = "SELECT * FROM V4STCD.V1VENDMS INNER JOIN V4STCD.V1DDMVAS ON V4STCD.V1VENDMS.DMCDIS=V4STCD.V1DDMVAS.DMCDIS INNER JOIN V4STCD.V1MAEDIS ON V4STCD.V1DDMVAS.TCDIST=V4STCD.V1MAEDIS.DISCOD WHERE DMCVEN= ?";
	
	/**
	 * Instantiates a new v1 plan vas entity.
	 */
	public V1DDMVASEntity(){
		super();
	}
	
	/**
	 * Instantiates a new v1 plan vas entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public V1DDMVASEntity(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<GetDealerInfoDTO> fillList(ResultSet resultSet) throws PersistenceException {
		
		final List<GetDealerInfoDTO> result = new ArrayList<GetDealerInfoDTO>();
		
		try {
			while(resultSet.next()){
				final GetDealerInfoDTO dto = new GetDealerInfoDTO();
				dto.setDMCVEN(resultSet.getString("DMCVEN").replaceAll(" +", " ").trim());
				dto.setDMNVEN(resultSet.getString("DMNVEN").replaceAll(" +", " ").trim());
				dto.setDMNUID(resultSet.getString("DMNUID").replaceAll(" +", " ").trim());
				dto.setDMCDIS(resultSet.getString("DMCDIS").replaceAll(" +", " ").trim());
				dto.setDMTFIJ(resultSet.getString("DMTFIJ").replaceAll(" +", " ").trim());
				dto.setDMTCEL(resultSet.getString("DMTCEL").replaceAll(" +", " ").trim());
				dto.setDMCPOS(resultSet.getString("DMCPOS").replaceAll(" +", " ").trim());
				dto.setDMCPRE(resultSet.getString("DMCPRE").replaceAll(" +", " ").trim());
				dto.setDMVOTA(resultSet.getString("DMVOTA").replaceAll(" +", " ").trim());
				dto.setDMCPIN(resultSet.getString("DMCPIN").replaceAll(" +", " ").trim());
				dto.setDMLNEG(resultSet.getString("DMLNEG").replaceAll(" +", " ").trim());
				dto.setDMLACT(resultSet.getString("DMLACT").replaceAll(" +", " ").trim());
				dto.setDMESTA(resultSet.getString("DMESTA").replaceAll(" +", " ").trim());
				dto.setDMUSRA(resultSet.getString("DMUSRA").replaceAll(" +", " ").trim());
				dto.setDMCSUC(resultSet.getString("DMCSUC").replaceAll(" +", " ").trim());
				dto.setDMMACT(resultSet.getString("DMMACT").replaceAll(" +", " ").trim());
				dto.setDMDSP1(resultSet.getString("DMDSP1").replaceAll(" +", " ").trim());
				dto.setDMDSP2(resultSet.getString("DMDSP2").replaceAll(" +", " ").trim());
				dto.setDMDSP3(resultSet.getString("DMDSP3").replaceAll(" +", " ").trim());
				dto.setTCDIST(resultSet.getString("TCDIST").replaceAll(" +", " ").trim());
				dto.setDISCOD(resultSet.getString("DISCOD").replaceAll(" +", " ").trim());
				dto.setDISDES(resultSet.getString("DISDES").replaceAll(" +", " ").trim());
				dto.setDISTIP(resultSet.getString("DISTIP").replaceAll(" +", " ").trim());
				dto.setDISREM(resultSet.getString("DISREM").replaceAll(" +", " ").trim());
				dto.setDISANC(resultSet.getString("DISANC").replaceAll(" +", " ").trim());
				dto.setDISANP(resultSet.getString("DISANP").replaceAll(" +", " ").trim());
				dto.setLOCALI(resultSet.getString("LOCALI").replaceAll(" +", " ").trim());
				dto.setSULALI(resultSet.getString("SULALI").replaceAll(" +", " ").trim());
				dto.setCODVEN(resultSet.getString("CODVEN").replaceAll(" +", " ").trim());
				dto.setSUCUR(resultSet.getString("SUCUR").replaceAll(" +", " ").trim());
				result.add(dto);
			}
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		
		return result;
	}
	
	/**
	 * Select rows.
	 *
	 * @param msisdn the msisdn
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<GetDealerInfoDTO> selectRows(final String msisdn) throws PersistenceException{
		List<GetDealerInfoDTO> result = null;
		result = super.executeSelectStatement(selectByMsisdn, msisdn);
		return result;
	}
	
	/**
	 * Select rows.
	 *
	 * @param msisdn the codePdv
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<GetDealerInfoDTO> selectRowsCodePdv(final String codePdv) throws PersistenceException{
		List<GetDealerInfoDTO> result = null;
		result = super.executeSelectStatement(selectByCodePdv, codePdv);
		return result;
	}
	
}
