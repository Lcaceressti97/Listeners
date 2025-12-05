package com.millicom.rm.ejb.manager.business;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.sql.DataSource;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.ejb.manager.util.AsyncReportUtil;
import com.millicom.rm.entity.business.Labor;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.interfaces.manager.business.IManagerLaborRemote;


/**
 * ManagerLaborBean.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-sep-2016 19:12:26 2016
 */
@Stateless(mappedName = "managerLaborBean")
public class ManagerLaborBean extends ManagerPersistence<Labor> implements IManagerLaborRemote {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The em attribute. */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	/** Attribute that determine ds. */
	@Resource(name = "RM_DS")
	private DataSource ds;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#getDataPage(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer,
	 * java.lang.Boolean)
	 */
	@Override
	public DataQueryPage<Labor> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize, Boolean fullRecords) {
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("id");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<Labor> registers = super.loadDataPage(queryParams, restrictions, sortFields,
				firstResult, pageSize, fullRecords);
		return registers;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.IManagerLaborRemote#
	 * searchWorkOrderLabors(com.millicom.rm.entity.business.Task)
	 */
	@SuppressWarnings("unchecked")
	public List<Labor> searchWorkOrderLabors(Task task) {

		List<Labor> laborList = new ArrayList<Labor>();

		laborList = (List<Labor>) em
				.createQuery(
						"SELECT labor FROM Labor labor "
								+ "WHERE labor.laborType.id IN "
								+ "(SELECT lttc.laborType.id FROM LaborTypeTaskTypeCat lttc WHERE lttc.taskTypeCategory.id =:TASK_TYPE_CATEGORY_ID) "
								+ "AND labor.task.callId =:TASK_CALL_ID "
								+ "AND labor.status = :STATUS ORDER BY labor.id")
				.setParameter("TASK_TYPE_CATEGORY_ID", task.getTaskTypeCategory().getId())
				.setParameter("TASK_CALL_ID", task.getCallId())
				.setParameter("STATUS", EnumStatus.ACTIVE).getResultList();

		return laborList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.IManagerLaborRemote#
	 * searchLaborTypeByTaskTypeCategory(com.millicom.rm.entity.business.Task)
	 */
	@SuppressWarnings("unchecked")
	public List<LaborType> searchLaborTypeByTaskTypeCategory(Task task) {

		List<LaborType> laborList = new ArrayList<LaborType>();

		laborList = (List<LaborType>) em
				.createQuery(
						"SELECT lttc.laborType FROM LaborTypeTaskTypeCat lttc WHERE lttc.taskTypeCategory.id =:TASK_TYPE_CATEGORY_ID "
								+ "AND lttc.laborType.status = :STATUS ORDER BY lttc.laborType.name")
				.setParameter("TASK_TYPE_CATEGORY_ID", task.getTaskTypeCategory().getId())
				.setParameter("STATUS", EnumStatus.ACTIVE).getResultList();

		return laborList;
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerTaskRemote#getTaskCount
	 * (java.util.Map, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Integer getLaborCount(Map<String, Object> params, Long limit) throws SQLException {

		Integer count = 0;
		// Validate data source
		if (ds == null)
			throw new SQLException("Can't get data source");

		// get database connection
		Connection con = ds.getConnection();

		// Validate database connection
		if (con == null)
			throw new SQLException("Can't get database connection");

		// Base query
		String baseQuery = "SELECT DISTINCT LABOR.ID FROM RM_LABOR LABOR "
				+ "LEFT JOIN RM_LABOR_TYPE LT ON LABOR.LABOR_TYPE_ID = LT.ID "
				+ "LEFT JOIN RM_TASK TASK ON LABOR.TASK_ID = TASK.ID "
				+ "WHERE LABOR.STATUS  = ? ";

		StringBuilder query = new StringBuilder(baseQuery);

		// Parameter Map to relate query filters
		// with prepare statement query parameter position
		Map<Integer, Object> parametersPosition = new HashMap<Integer, Object>();
		
		if(params.containsKey(Constants.ASYNC_LABOR_REPORT_STATUS)){
			parametersPosition.put(1,params.get(Constants.ASYNC_LABOR_REPORT_STATUS));
		}else{			
			parametersPosition.put(1, EnumStatus.ACTIVE.name());
		}
		
		Integer paramterPosition = 2;

		// Query filters
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_WO_NUMBER)) {
			query.append(" AND ");
			query.append(" LOWER(LABOR.WO_NUMBER) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_WO_NUMBER));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_LABOR_TYPE_CODE)) {
			query.append(" AND ");
			query.append(" LOWER(LT.CODE) = LOWER(?) ");
			parametersPosition
					.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_LABOR_TYPE_CODE));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_CUSTOMER)) {
			query.append(" AND ");
			query.append(" LOWER(TASK.CUSTOMER) = LOWER(?) ");
			parametersPosition
					.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_CUSTOMER));
			paramterPosition++;
		}
		
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_CUSTOMER_CODE)) {
			query.append(" AND ");
			query.append(" LOWER(TASK.MC_CUSTOMER_CODE) = LOWER(?) ");
			parametersPosition
					.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_CUSTOMER_CODE));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_REGION)) {

			query.append(" AND ");
			query.append(" TASK.REGION = ? ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_REGION));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_DISTRICT)) {

			query.append(" AND ");
			query.append(" TASK.DISTRICT = ? ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_DISTRICT));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_TASK_TYPE_LIST)) {
			List<Long> taskTypeIdList = (List<Long>) params.get(Constants.ASYNC_LABOR_REPORT_TASK_TYPE_LIST);
			if (!taskTypeIdList.isEmpty()) {

				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskTypeId : taskTypeIdList) {
					inClauseParameters.append("?");
					if (countAux < taskTypeIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(paramterPosition, taskTypeId);
					paramterPosition++;
				}
				inClauseParameters.append(")");

				query.append(" TASK.TASK_TYPE IN ");
				query.append(inClauseParameters);

			}
		} else if (params.containsKey(Constants.ASYNC_LABOR_REPORT_CATEGORY)) {

			query.append(" AND ");
			query.append(" TASK.TASK_TYPE_CATEGORY = ? ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_LABOR_REPORT_CATEGORY));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_ENGINEER_LIST)) {
			List<Long> engineerIdList = (List<Long>) params
					.get(Constants.ASYNC_LABOR_REPORT_ENGINEER_LIST);
			if (!engineerIdList.isEmpty()) {
				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskId : engineerIdList) {
					inClauseParameters.append("?");
					if (countAux < engineerIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(paramterPosition, taskId);
					paramterPosition++;
				}
				inClauseParameters.append(")");

				query.append(" LABOR.ENGINEER_ID IN ");
				query.append(inClauseParameters);

			}
		} else if (params.containsKey(Constants.ASYNC_LABOR_REPORT_PROVIDER_ID)) {
			query.append(" AND ");
			query.append(" LABOR.PROVIDER_ID = ? ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_LABOR_REPORT_PROVIDER_ID));
			paramterPosition++;
		}

		

		// Date filters
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_INITIAL_CLOSING_DATE) && 
				params.containsKey(Constants.ASYNC_LABOR_REPORT_FINAL_CLOSING_DATE)) {
			query.append(" AND ");
			query.append(" LABOR.TASK.ID IN (SELECT T.ID "
					+ "FROM RM_ASSIGNMENT A "
					+ "JOIN RM_TASK T ON A.TASK_ID = T.ID "
					+ "GROUP BY T.ID HAVING MAX(A.FINISH_DATE) BETWEEN ? AND ? ) ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_LABOR_REPORT_INITIAL_CLOSING_DATE));
			paramterPosition++;
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_LABOR_REPORT_FINAL_CLOSING_DATE));
			paramterPosition++;
		}
		
		paramterPosition = addLaborDatesFilters(params.get(Constants.ASYNC_LABOR_REPORT_INITIAL_OPEN_DATE),
				params.get(Constants.ASYNC_LABOR_REPORT_FINAL_OPEN_DATE), "TASK.OPEN_DATE",null, query,
				parametersPosition, paramterPosition);
		
		paramterPosition = addLaborDatesFilters(params.get(Constants.ASYNC_LABOR_REPORT_INITIAL_LABOR_DATE),
				params.get(Constants.ASYNC_LABOR_REPORT_FINAL_LABOR_DATE), "LABOR.CREATION_DATE",null, query,
				parametersPosition, paramterPosition);

		// Count
		StringBuilder finalQuery = new StringBuilder("SELECT COUNT(ID) FROM (");
		finalQuery.append(query);
		finalQuery.append(") WHERE ROWNUM <= ?");
		// Prepare statement instance
		PreparedStatement ps = con.prepareStatement(finalQuery.toString());
		parametersPosition.put(paramterPosition, limit + 1);
		// Add prepare statement query parameters
		AsyncReportUtil.setQueryParams(ps, parametersPosition);

		// execute query
		ResultSet result = ps.executeQuery();

		while (result.next()) {
			count = result.getInt(1);
		}

		// close connections
		ps.close();
		con.close();

		return count;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerTaskRemote#searchTaskData
	 * (java.util.Map)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<Labor> searchLaborData(Map<String, Object> params) throws SQLException {

		List<Labor> taskList = new ArrayList<Labor>();
		//Validate data source
		if (ds == null) {
			throw new SQLException("Can't get data source");
		}

		//Get database connection
		Connection con = ds.getConnection();

		//Validate connection
		if (con == null) {
			throw new SQLException("Can't get database connection");
		}

		//Base query
		String baseQuery = "SELECT DISTINCT LABOR.ID,TASK.CALL_ID,TASK.CUSTOMER,TT.NAME as TT_NAME,PO.NAME as PO_NAME,"
				+ "LT.CODE as LT_CODE,LT.DESCRIPTION as LT_DES,LABOR.QUANTITY "
				+ "FROM RM_LABOR LABOR "
				+ "LEFT JOIN RM_LABOR_TYPE LT ON LABOR.LABOR_TYPE_ID = LT.ID "
				+ "LEFT JOIN RM_TASK TASK ON LABOR.TASK_ID = TASK.ID "
				+ "LEFT JOIN RM_TASK_TYPE TT ON TASK.TASK_TYPE = TT.ID "
				+ "LEFT JOIN RM_PROVIDER PO ON LABOR.PROVIDER_ID = PO.ID "
				+ "WHERE LABOR.STATUS =  ? ";

		StringBuilder query = new StringBuilder(baseQuery);

		Map<Integer, Object> parametersPosition = new HashMap<Integer, Object>();
		if(params.containsKey(Constants.ASYNC_LABOR_REPORT_STATUS)){
			parametersPosition.put(1,params.get(Constants.ASYNC_LABOR_REPORT_STATUS));
		}else{			
			parametersPosition.put(1, EnumStatus.ACTIVE.name());
		}
		
		Integer paramterPosition = 2;

		// Query filters
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_WO_NUMBER)) {
			query.append(" AND ");
			query.append(" LOWER(LABOR.WO_NUMBER) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_WO_NUMBER));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_LABOR_TYPE_CODE)) {
			query.append(" AND ");
			query.append(" LOWER(LT.CODE) = LOWER(?) ");
			parametersPosition
					.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_LABOR_TYPE_CODE));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_CUSTOMER)) {
			query.append(" AND ");
			query.append(" LOWER(TASK.CUSTOMER) = LOWER(?) ");
			parametersPosition
					.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_CUSTOMER));
			paramterPosition++;
		}
		
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_CUSTOMER_CODE)) {
			query.append(" AND ");
			query.append(" LOWER(TASK.MC_CUSTOMER_CODE) = LOWER(?) ");
			parametersPosition
					.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_CUSTOMER_CODE));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_REGION)) {

			query.append(" AND ");
			query.append(" TASK.REGION = ? ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_REGION));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_DISTRICT)) {

			query.append(" AND ");
			query.append(" TASK.DISTRICT = ? ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_LABOR_REPORT_DISTRICT));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_TASK_TYPE_LIST)) {
			List<Long> taskTypeIdList = (List<Long>) params.get(Constants.ASYNC_LABOR_REPORT_TASK_TYPE_LIST);
			if (!taskTypeIdList.isEmpty()) {

				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskTypeId : taskTypeIdList) {
					inClauseParameters.append("?");
					if (countAux < taskTypeIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(paramterPosition, taskTypeId);
					paramterPosition++;
				}
				inClauseParameters.append(")");

				query.append(" TASK.TASK_TYPE IN ");
				query.append(inClauseParameters);

			}
		} else if (params.containsKey(Constants.ASYNC_LABOR_REPORT_CATEGORY)) {

			query.append(" AND ");
			query.append(" TASK.TASK_TYPE_CATEGORY = ? ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_LABOR_REPORT_CATEGORY));
			paramterPosition++;
		}
		
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_ENGINEER_LIST)) {
			List<Long> engineerIdList = (List<Long>) params
					.get(Constants.ASYNC_LABOR_REPORT_ENGINEER_LIST);
			if (!engineerIdList.isEmpty()) {
				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskId : engineerIdList) {
					inClauseParameters.append("?");
					if (countAux < engineerIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(paramterPosition, taskId);
					paramterPosition++;
				}
				inClauseParameters.append(")");

				query.append(" LABOR.ENGINEER_ID IN ");
				query.append(inClauseParameters);

			}
		} else if (params.containsKey(Constants.ASYNC_LABOR_REPORT_PROVIDER_ID)) {
			query.append(" AND ");
			query.append(" LABOR.PROVIDER_ID = ? ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_LABOR_REPORT_PROVIDER_ID));
			paramterPosition++;
		}

		

		// Date filters
		if (params.containsKey(Constants.ASYNC_LABOR_REPORT_INITIAL_CLOSING_DATE) && 
				params.containsKey(Constants.ASYNC_LABOR_REPORT_FINAL_CLOSING_DATE)) {
			query.append(" AND ");
			query.append(" LABOR.TASK.ID IN (SELECT T.ID "
					+ "FROM RM_ASSIGNMENT A "
					+ "JOIN RM_TASK T ON A.TASK_ID = T.ID "
					+ "GROUP BY T.ID HAVING MAX(A.FINISH_DATE) BETWEEN ? AND ? ) ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_LABOR_REPORT_INITIAL_CLOSING_DATE));
			paramterPosition++;
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_LABOR_REPORT_FINAL_CLOSING_DATE));
			paramterPosition++;
		}
		
		paramterPosition = addLaborDatesFilters(params.get(Constants.ASYNC_LABOR_REPORT_INITIAL_OPEN_DATE),
				params.get(Constants.ASYNC_LABOR_REPORT_FINAL_OPEN_DATE), "TASK.OPEN_DATE",null, query,
				parametersPosition, paramterPosition);
		
		paramterPosition = addLaborDatesFilters(params.get(Constants.ASYNC_LABOR_REPORT_INITIAL_LABOR_DATE),
				params.get(Constants.ASYNC_LABOR_REPORT_FINAL_LABOR_DATE), "LABOR.CREATION_DATE",null, query,
				parametersPosition, paramterPosition);

		//ORDE BY
		query.append(" ORDER BY ID ASC ");
		PreparedStatement ps = con.prepareStatement(query.toString());
		//Set query parameters by position
		AsyncReportUtil.setQueryParams(ps, parametersPosition);

		//Execute query
		ResultSet result = ps.executeQuery();
		//Build entity list from resultSet result
		buildLaborList(result, taskList);

		//Close connections
		ps.close();
		con.close();
		return taskList;

	}

	
	/**
	 * Builds the labor list.
	 *
	 * @param result the result
	 * @param laborList the labor list
	 * @throws SQLException the SQL exception
	 */
	private void buildLaborList(ResultSet result, List<Labor> laborList) throws SQLException {
		while (result.next()) {

			Labor labor = new Labor();

			// Task data
			Task task = new Task();
			task.setCallId(result.getString("CALL_ID"));
			task.setCustomer(result.getString("CUSTOMER"));

			TaskType taskType = new TaskType();
			taskType.setName(result.getString("TT_NAME"));
			task.setTaskType(taskType);

			labor.setTask(task);

			// warehouseMaterila data
			labor.setId(result.getLong("ID"));
			labor.setQuantity(result.getLong("QUANTITY"));
			

			// provider
			Provider provider = new Provider();
			provider.setName(result.getString("PO_NAME"));
			labor.setProvider(provider);
			
			//LaborType
			LaborType laborType = new LaborType();
			laborType.setCode(result.getString("LT_CODE"));
			laborType.setDescription(result.getString("LT_DES"));
			labor.setLaborType(laborType);

			laborList.add(labor);
		}
	}
	
	/**
	 * Adds the labor dates filters.
	 *
	 * @param startDate the start date
	 * @param endDate the end date
	 * @param attribute the attribute
	 * @param orAttribute the or attribute
	 * @param query the query
	 * @param parametersPosition the parameters position
	 * @param parameteCount the paramete count
	 * @return the integer
	 */
	private Integer addLaborDatesFilters(Object startDate, Object endDate, String attribute,
			String orAttribute, StringBuilder query, Map<Integer, Object> parametersPosition,
			Integer parameteCount) {

		Integer count = parameteCount;

		if (startDate != null && endDate != null) {
			query.append(" AND ");
			if (orAttribute != null) {
				query.append(" (" + attribute + " BETWEEN ? AND ? ");
				parametersPosition.put(count, (Date) startDate);
				count += 1;
				parametersPosition.put(count, (Date) endDate);
				count += 1;
				query.append(" OR ");
				query.append(orAttribute + " BETWEEN ? AND ?) ");
				parametersPosition.put(count, (Date) startDate);
				count += 1;
				parametersPosition.put(count, (Date) endDate);
				count += 1;
			} else {
				query.append(" (" + attribute + " BETWEEN ? AND ?) ");
				parametersPosition.put(count, (Date) startDate);
				count += 1;
				parametersPosition.put(count, (Date) endDate);
				count += 1;
			}
		}
		return count;

	}
}
