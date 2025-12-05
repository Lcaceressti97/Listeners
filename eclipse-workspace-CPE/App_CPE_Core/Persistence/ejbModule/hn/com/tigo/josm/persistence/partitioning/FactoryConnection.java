/**
 * FactoryConnection.java
 * Persistence
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.persistence.partitioning;


import hn.com.tigo.josm.common.configuration.dto.Partition;
import hn.com.tigo.josm.common.configuration.dto.Partitioning;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.persistence.configuration.dto.ConstraintDetails;
import hn.com.tigo.josm.persistence.configuration.dto.ConstraintDetailsErrors;
import hn.com.tigo.josm.persistence.configuration.dto.DataBaseErrorMapping;
import hn.com.tigo.josm.persistence.configuration.dto.DatabaseErrors;
import hn.com.tigo.josm.persistence.util.PersistenceConstants;










import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.apache.log4j.Logger;

/**
 * Class that allow creating connections of the Master Status project.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 4/05/2015 8:56:32
 */
@Stateless
@LocalBean
public class FactoryConnection {

	/** This attribute will store an instance of log4j for FactoryConnection class. */
	private static final Logger LOGGER = Logger.getLogger(FactoryConnection.class);

	/** Attribute that determine the configuration josm remote instance. */
	@Inject
	private ConfigurationJosmRemote configurationJosmRemote;
	
	/** Attribute that determine the partitioning cache. */
	private PartitioningCache partitioningCache = PartitioningCache.getInstance();
	
	/** Attribute that determine databaseErrorCodesCache. */
	private DatabaseErrorCodesCache databaseErrorCodesCache = DatabaseErrorCodesCache.getInstance();
	
	/** Attribute that determine _errorCodeTimeout. */
	private int _errorCodeTimeout;

	/**
	 * Instantiates a new factory connection.
	 */
	public FactoryConnection(){
		
	}

	/**
	 * Gets the data source.
	 *
	 * @param id the id
	 * @param partitioningName the partitioning name
	 * @return the data source
	 */
	public String getDataSource(final long id, final String partitioningName) {

		String dataSource = null;
		
		final DetailPartitioningCache detailPartitioningCache = getDetailPartitioningCache(partitioningName);
		final Partitioning partitioning = detailPartitioningCache.getPartitioning();
		final long residue = id % partitioning.getMod();
		dataSource = detailPartitioningCache.getPartitionMap().get(residue);
		
		return dataSource;
	}
	
	/**
	 * Method responsible to gets the partitioning dataSource list.
	 *
	 * @param partitioningName the partitioning name
	 * @return the data source list
	 */
	public List<String> getDataSourceList(final String partitioningName){
		
		final List<String> dataSourceList = new ArrayList<String>();
		final DetailPartitioningCache detailPartitioningCache = getDetailPartitioningCache(partitioningName);
		
		Long i = 0L;
		while (detailPartitioningCache.getPartitionMap().containsKey(i)) {

			final String dataSource = detailPartitioningCache.getPartitionMap()
					.get(i);
			dataSourceList.add(dataSource);
			i++;

		}
		
		return dataSourceList;
	}
	
	
	
	/**
	 * Method responsible to gets the detail partitioning cache.
	 *
	 * @param partitioningName the partitioning name
	 * @return the detail partitioning cache
	 */
	private DetailPartitioningCache getDetailPartitioningCache(final String partitioningName){
		
		DetailPartitioningCache detailPartitioningCache = null;
		
		if (partitioningCache.getDetailPartitioningCacheMap().containsKey(partitioningName)) {
			detailPartitioningCache = partitioningCache.getDetailPartitioningCacheMap().get(partitioningName);
			final Partitioning partitioning = detailPartitioningCache.getPartitioning();
			final int timeOut = partitioning.getTimeOut();
			final Date dateInitCache = detailPartitioningCache.getDateInitCache();
			
			if (isExpireDate(dateInitCache, timeOut)) {
				this.initConfiguration(partitioningName);
				detailPartitioningCache = partitioningCache.getDetailPartitioningCacheMap().get(partitioningName);
			}
			
		} else {
			this.initConfiguration(partitioningName);
			detailPartitioningCache = partitioningCache.getDetailPartitioningCacheMap().get(partitioningName);
		}
		
		
		return detailPartitioningCache;
	}

	/**
	 * Inits the configuration.
	 *
	 * @param partitioningName the partitioning name
	 */
	private void initConfiguration(final String partitioningName) {

		final ResponseJOSM responseConfig = loadConfiguration(PersistenceConstants.URI_CONFIGURATION.concat(partitioningName));

		final Date dateInitCache = new Date();
		final DetailPartitioningCache detailPartitioningCache = new DetailPartitioningCache();
		detailPartitioningCache.setDateInitCache(dateInitCache);
		detailPartitioningCache.setPartitioning(responseConfig.getConfigurations().getPartitioningType());

		final List<Partition> listPartitions = detailPartitioningCache.getPartitioning().getComplexPartitioning()
				.getPartition();
		for (Partition partition : listPartitions) {
			detailPartitioningCache.getPartitionMap().put(partition.getPosition(), partition.getName());
		}

		partitioningCache.getDetailPartitioningCacheMap().put(partitioningName, detailPartitioningCache);
	}
	
	
	/**
	 * Gets the database error codes.
	 *
	 * @param partitionName the name of the partition used to search the 
	 * @return the database error codes
	 */
	public Map<String, Map<String,ConstraintDetailsErrors>> getDatabaseErrorCodes(final String partitionName){
		
		DataBaseErrorMapping databaseErrorMap = null;
		final String path = createVendorPath(partitionName);
		Map<String, Map<String,ConstraintDetailsErrors>> errorCodesMap = null;
		
		if(!databaseErrorCodesCache.getDatabaseErrorMap().isEmpty()){
			final int timeOut = _errorCodeTimeout;
			final Date dateInitCache = databaseErrorCodesCache.getDateInitCache();
			LOGGER.info("Trying to get the Error Mapping cache:  ".concat(partitionName));
			if(isExpireDate(dateInitCache, timeOut)){
				LOGGER.info("Error Mapping cache:  ".concat(partitionName).concat(" expired, getting a new one from path."));
				databaseErrorMap = loadErrorMapping(path);
			}
		} else {
			databaseErrorMap = loadErrorMapping(path);
		}
		
		if(databaseErrorMap != null){			
			errorCodesMap = createErrorCodesMap(databaseErrorMap);
			databaseErrorCodesCache.setDatabaseErrorMap(errorCodesMap);
			databaseErrorCodesCache.setDateInitCache(new Date());
			_errorCodeTimeout = databaseErrorMap.getTimeout();
		}
		
		return errorCodesMap;
		
	}
	
	/**
	 * Creates the error codes map.
	 *
	 * @param errorMap the error map
	 * @return the map
	 */
	private Map<String, Map<String,ConstraintDetailsErrors>> createErrorCodesMap(final DataBaseErrorMapping errorMap){
		final Map<String, Map<String,ConstraintDetailsErrors>> errorCodeMap = new HashMap<String, Map<String,ConstraintDetailsErrors>>();
		
		for(DatabaseErrors error : errorMap.getDatabaseErrorNode()){
			final Map<String, ConstraintDetailsErrors> internalMap = new HashMap<String,ConstraintDetailsErrors>();
			for(ConstraintDetails contraint : error.getConstraints()){
				internalMap.put(contraint.getConstraintName(), contraint.getErrorMessage());
			}
			
			errorCodeMap.put(error.getErrorCode(), internalMap);
		}
		
		return errorCodeMap;
	}
	
	
	/**
	 * Load configuration.
	 *
	 * @param pathConfiguration the path configuration
	 * @return the response josm
	 */
	private ResponseJOSM loadConfiguration(final String pathConfiguration){
		ResponseJOSM response = null;
		
		try {
			response = configurationJosmRemote.getConfiguration(pathConfiguration);
			LOGGER.info("The  file:  ".concat(pathConfiguration).concat(" has been loaded."));
		} catch (JAXBException | IOException e) {
			LOGGER.info(e.getMessage(), e);
		}
		
		return response;
	}
	
	/**
	 * Loads the error mapping file.
	 * @param path
	 * 		the path of the file
	 * @return
	 * 		the DataBaseErrorMapping object
	 */
	private DataBaseErrorMapping loadErrorMapping(final String path){
		final byte[] errorMappingFile = configurationJosmRemote.getFileFromSystem(path);
		
		 final InputStream is = new ByteArrayInputStream(errorMappingFile);
		 final BufferedReader bfReader = new BufferedReader(new InputStreamReader(is));
         
		 DataBaseErrorMapping dto = null;
		try {
			dto = getDtoDatabaseErrorMapping(bfReader);
			LOGGER.info("The  file:  ".concat(path).concat(" has been loaded."));
		} catch (JAXBException e) {
			LOGGER.warn("The file dont has loaded: " + path);
		}
         
        return dto;
         
	}

	/**
	 * Creates the DataBaseErrorMapping dto object based on the xml file.
	 * @param file
	 * 		the Reader representing the xml file.
	 * @return
	 * 		the dto object
	 * @throws JAXBException
	 * 		the exception in case the conversion fails.
	 */
	private DataBaseErrorMapping getDtoDatabaseErrorMapping(final Reader  file) throws JAXBException {

		
		final JAXBContext jaxbContext = JAXBContext.newInstance(DataBaseErrorMapping.class);
		final Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
		
		
		return DataBaseErrorMapping.class.cast(jaxbUnmarshaller.unmarshal(file));
	}
	
	/**
	 * Checks if is expire date.
	 *
	 * @param dateInitCache the date init cache
	 * @param timeOut the time out
	 * @return true, if is expire date
	 */
	private boolean isExpireDate(final Date dateInitCache, final int timeOut) {

		boolean state = Boolean.FALSE;

		final Calendar expirationDate = Calendar.getInstance();
		expirationDate.setTime(dateInitCache);
		expirationDate.add(Calendar.MILLISECOND, timeOut);

		if (expirationDate.before(Calendar.getInstance())) {
			state = Boolean.TRUE;
		}

		return state;
	}
	
	/**
	 * Creates the vendor path.
	 *
	 * @param partitionName the name of the partition file.
	 * @return the string
	 */
	private String createVendorPath(final String partitionName){
		final StringBuilder builder = new StringBuilder();
		builder.append(PersistenceConstants.ERROR_CODES_CONFIG_PATH);
		builder.append(partitionName);	
		builder.append(PersistenceConstants.ERROR_CODES_CONFIG_EXTENSION);
		return builder.toString();
	}

}
