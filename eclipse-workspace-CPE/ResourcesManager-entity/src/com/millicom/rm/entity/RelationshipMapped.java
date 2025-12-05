package com.millicom.rm.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * @author gquinones
 *
 */
public final class RelationshipMapped {
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(RelationshipMapped.class);

	
	/**
	 * the instance
	 */
	private static RelationshipMapped instance = null;

	/**
	 * The ENTITIES_RELATIONSHIPS
	 */
	private static HashMap<Class<?>, List<RelationshipData>> ENTITIES_RELATIONSHIPS = new HashMap<Class<?>, List<RelationshipData>>();
	
	/**
	 * @param entitiesRelationship
	 * 
	 */
	private RelationshipMapped(List<RelationshipEntity> entitiesRelationship){
		
		if(entitiesRelationship != null && entitiesRelationship.size() > 0){
			
			for(RelationshipEntity relationshipEntity: entitiesRelationship){
				
				Class<?> entityClass;
				
				try {
					entityClass = Class.forName(relationshipEntity.getImplClass(),true,Thread.currentThread().getContextClassLoader());
				} catch (ClassNotFoundException e) {
					logger.error("Class not found "+relationshipEntity.getImplClass(), e);
					continue;
				}
				
				Class<?> relationshipClass;
				
				try {
					relationshipClass = Class.forName(relationshipEntity.getRelationship(),true,Thread.currentThread().getContextClassLoader());
				} catch (ClassNotFoundException e) {
					logger.error("Class not found "+relationshipEntity.getRelationship(), e);
					continue;
				}
				
				if(!RelationshipMapped.ENTITIES_RELATIONSHIPS.containsKey(entityClass)){
					RelationshipMapped.ENTITIES_RELATIONSHIPS.put(entityClass, new ArrayList<RelationshipData>());
				}
				
				RelationshipMapped.ENTITIES_RELATIONSHIPS.get(entityClass).add(new RelationshipData(relationshipClass, relationshipEntity.getField()));
			}
		}
	}
	
	/**
	 * @param entityRelationship
	 * @return
	 */
	public static RelationshipMapped getInstance(List<RelationshipEntity> entityRelationship){
		if(instance ==  null){
			instance = new RelationshipMapped(entityRelationship);
		}
		return instance;
	}
	
	/**
	 * @param entityClass
	 * @param atributoCount
	 * @return
	 */
	public String constructQueyCountAsociations(Class<?> entityClass, String attributeCount){
		String className = entityClass.getSimpleName();
		String classAlias = entityClass.getSimpleName().toLowerCase();
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT COUNT("+classAlias+"."+attributeCount+") ");
		query.append("FROM "+className+" "+classAlias+" ");
		
		List<String> subQueries = getSubQueries(entityClass);
		
		for(int i=0; i<subQueries.size(); i++){
			if(i==0){
				query.append("WHERE "+classAlias+" IN ( ");
				query.append(subQueries.get(i));
				query.append(") ");
			}else{
				query.append("OR "+classAlias+" IN ( ");
				query.append(subQueries.get(i));
				query.append(" ) ");
			}
		}
		
		return query.toString();
	}
	

	/**
	 * @return
	 */
	public HashMap<Class<?>, List<RelationshipData>> getEntitiesRelationships() {
		return ENTITIES_RELATIONSHIPS;
	}

	/**
	 * @param entityClass
	 * @return
	 */
	private List<String> getSubQueries(Class<?> entityClass) {
		
		List<String> subQuery = new ArrayList<String>();
		
		int consecutive=0;
		
		if(ENTITIES_RELATIONSHIPS.containsKey(entityClass)){
		
			for(RelationshipData content : ENTITIES_RELATIONSHIPS.get(entityClass)){
				String classRelationshipName = content.getClassRelationshipData().getSimpleName();
				String alias = classRelationshipName.toLowerCase()+"_"+consecutive;
				
				StringBuilder query = new StringBuilder();
				query.append("SELECT "+alias+"."+content.getRelationshipField()+" ");
				query.append("FROM "+classRelationshipName+" "+alias+" ");
				query.append("WHERE "+alias+"."+content.getRelationshipField()+" = :"+entityClass.getSimpleName().toUpperCase()+" ");
				query.append("AND "+alias+".status = :STATUS ");
				
				subQuery.add(query.toString());
				consecutive++;
			}
		}
		
		return subQuery;
	}
}
