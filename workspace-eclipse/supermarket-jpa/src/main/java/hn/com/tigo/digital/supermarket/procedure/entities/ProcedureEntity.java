package hn.com.tigo.digital.supermarket.procedure.entities;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureQuery;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.procedure.dto.ProcedureDto;

public class ProcedureEntity {

	private EntityManager em;
	
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	public ProcedureDto procedureWithReturn(String NameProcedure,String cliente , Integer activo,String paquetCode) {
		
		StoredProcedureQuery query = null;
		
		ProcedureDto procedureDto = null;
		  
	    try {
	    	query = this.em.createStoredProcedureQuery(NameProcedure);
	        query.registerStoredProcedureParameter("pCliente", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("PActivo", Integer.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("pPaqueteCod", String.class, ParameterMode.IN);
	        query.registerStoredProcedureParameter("respuesta", String.class, ParameterMode.OUT);
	        query.registerStoredProcedureParameter("detallerespuesta", String.class, ParameterMode.OUT);
	        
	        query.setParameter("pCliente", cliente);
	        query.setParameter("PActivo", activo);
	        query.setParameter("pPaqueteCod", paquetCode);
	        
	        
	        query.execute();
	        
	        procedureDto = new ProcedureDto();
	        
	        procedureDto.setRespuesta(query.getOutputParameterValue("respuesta").toString().trim());
	        procedureDto.setDetalleRespuesta(query.getOutputParameterValue("detallerespuesta").toString().trim());
	        
	       
	        
	    } catch(Exception ex){
	        throw ex;
	    } finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
	    
	    return  procedureDto;
	}

}
