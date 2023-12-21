package itransport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

import itransport.dao.annotation.Column;
import itransport.dao.annotation.Table;
import itransport.dao.util.DBLogger;
import itransport.dao.DBQueryDetail.ColumnValueInfo;

/**
 * The generic DAO class to fasten development for relational database when
 * Hibernate (Required SLF4J) & JPA (min. Java 1.7) are not suitable. <br/>
 * <br/>
 * <b>IMPORTANT</b>: The generic type <b><i>T</i></b> need to be annotated with
 * Table & Column.
 * 
 * @author Tian He
 * @date Aug 1, 2016
 * @Company SopraSteria Asia Pte. Ltd.
 * 
 * @param <T>
 */
public abstract class DAO<T> {
	protected DBLogger log;

	protected static DBEntityHelper helper;

	protected static final String SELECT_ALL_FIELDS = null;
	protected static final String UPDATE_NON_PRIMARY_KEY_FIELDS = null;
	protected static final String WHERE_PRIMARY_KEY = null;
	protected static final String WHERE_EVERYTHING = "";
	protected static final int NOT_EXECUTION = Statement.EXECUTE_FAILED - 99;

	protected abstract Connection getConnection();
	
	@SuppressWarnings("static-access")
	public DAO(DBLogger log){
		this.log = log;
		this.helper = DBEntityHelper.getInstance(log);
	}

	// CRUD
	public boolean insert(T entity) throws SQLException, IllegalStateException,
			InstantiationException, IllegalAccessException {
		List<T> entityList = new LinkedList<T>();
		entityList.add(entity);
		@SuppressWarnings("unchecked")
		int[] insertionResult = create((T[]) entityList.toArray(),
				InsertionType.Replace);
		return insertionResult.length >= 1 && insertionResult[0] >= 0;
	}
	public int[] replace(T[] entity) throws SQLException,
			IllegalStateException, InstantiationException,
			IllegalAccessException {
		return create(entity, InsertionType.Replace);
	}
	public boolean replace(T entity) throws SQLException,
			IllegalStateException, InstantiationException,
			IllegalAccessException {
		List<T> entityList = new LinkedList<T>();
		entityList.add(entity);
		@SuppressWarnings("unchecked")
		int[] insertionResult = create((T[]) entityList.toArray(),
				InsertionType.Insert);
		return insertionResult.length >= 1 && insertionResult[0] >= 0;
	}
	public int[] insert(T[] entity) throws SQLException, IllegalStateException,
			InstantiationException, IllegalAccessException {
		return create(entity, InsertionType.Insert);
	}
	protected int[] create(T[] entities, InsertionType type) throws SQLException,
			IllegalStateException, InstantiationException,
			IllegalAccessException {
		List<DBQueryDetail> queryDetails = new LinkedList<DBQueryDetail>();
		int[] finalExecutionResults = getDefaultExecutionResult(entities);
		for (int i = 0; i < entities.length; i++) {
			T entity = entities[i];
			DBQueryDetail queryDetail;
			queryDetail = getInsertTypeQuery(entity, type);
			if (queryDetail == null) {
				log.warn("Insertion Query for [" + entity
						+ "] cannot be generated. No Insert for this.");
				finalExecutionResults[i] = Statement.EXECUTE_FAILED;
				continue;
			}
			queryDetails.add(queryDetail);
		}
		int[] executionResults = execute(queryDetails);
		mapExecutionResultToFinalResult(finalExecutionResults, executionResults);
		printInsertionSummary(type, finalExecutionResults);
		return finalExecutionResults;
	}

	private void printInsertionSummary(InsertionType type, int[] executionResult) {
		int successCount = 0;
		int failCount = 0;
		for (int executionStatus : executionResult) {
			boolean success = executionStatus >= 0;
			if (success) {
				successCount++;
			} else {
				failCount++;
			}
		}
		log.info(type.name() + " Status: Success[" + successCount
				+ "] - Failure[" + failCount + "]");
	}

	private void mapExecutionResultToFinalResult(int[] finalExecutionResults,
			int[] executionResults) {
		int finalIndex = 0;
		for (int i = 0; i < executionResults.length; i++) {
			while (finalIndex < finalExecutionResults.length
					&& finalExecutionResults[finalIndex] != NOT_EXECUTION) {
				finalIndex++;
			}
			if (finalIndex < finalExecutionResults.length) {
				finalExecutionResults[finalIndex] = executionResults[i];
				finalIndex++;
			}
		}
	}

	public List<T> readAll(Class<T> clazz) throws IllegalArgumentException,
			IllegalStateException, SQLException, InstantiationException,
			IllegalAccessException {
		String selectFields = SELECT_ALL_FIELDS;
		String whereCondition = WHERE_EVERYTHING;
		DBQueryDetail queryDetail = getSelectTypeQuery(clazz, null,
				selectFields, whereCondition);

		DBResourcePack resource = query(queryDetail);
		ResultSet rs = resource.getResultSet();
		List<T> result = new LinkedList<T>();
		while (rs.next()) {
			Collection<Column> allColumns = helper.getAllColumns(clazz);
			T newEntity = clazz.newInstance();
			for (Column column : allColumns) {
				Object value = this.getValue(rs, column, clazz);
				helper.setValue(newEntity, column, value);
			}
			result.add(newEntity);
		}
		resource.release();
		log.info("Retrieved [" + result.size() + "] records of " + clazz + ".");

		return result;
	}
	public List<T> readByPrimaryKey(T entity) throws IllegalArgumentException,
			IllegalStateException, SQLException, InstantiationException,
			IllegalAccessException {
		Class<T> clazz = getEntityClass(entity);
		String selectFields = SELECT_ALL_FIELDS;
		String whereCondition = WHERE_PRIMARY_KEY;
		DBQueryDetail queryDetail = getSelectTypeQuery(clazz, entity,
				selectFields, whereCondition);
		DBResourcePack resource = query(queryDetail);
		ResultSet rs = resource.getResultSet();
		List<T> result = new LinkedList<T>();
		while (rs.next()) {
			Collection<Column> allColumns = helper.getAllColumns(clazz);
			T newEntity = clazz.newInstance();
			for (Column column : allColumns) {
				Object value = this.getValue(rs, column, clazz);
				helper.setValue(newEntity, column, value);
			}
			result.add(newEntity);
		}
		resource.release();
		log.info("Retrieved [" + result.size() + "] records of " + clazz + ".");

		return result;
	}
	public List<T> read(Class<T> clazz, String whereConditions)
			throws IllegalArgumentException, IllegalStateException,
			SQLException, InstantiationException, IllegalAccessException {
		String selectFields = SELECT_ALL_FIELDS;
		DBQueryDetail queryDetail = getSelectTypeQuery(clazz, null,
				selectFields, whereConditions);
		DBResourcePack resource = query(queryDetail);
		ResultSet rs = resource.getResultSet();
		List<T> result = new LinkedList<T>();
		while (rs.next()) {
			Collection<Column> allColumns = helper.getAllColumns(clazz);
			T newEntity = clazz.newInstance();
			for (Column column : allColumns) {
				Object value = this.getValue(rs, column, clazz);
				helper.setValue(newEntity, column, value);
			}
			result.add(newEntity);
		}
		resource.release();
		log.info("Retrieved [" + result.size() + "] records of " + clazz + ".");

		return result;
	}
	public int getCount(Class<T> clazz, String whereConditions)
			throws IllegalArgumentException, IllegalStateException,
			SQLException, InstantiationException, IllegalAccessException {
		if (whereConditions == null) {
			whereConditions = WHERE_EVERYTHING;
		}
		String selectFields = "COUNT(*)";
		DBQueryDetail queryDetail = getSelectTypeQuery(clazz, null,
				selectFields, whereConditions);
		DBResourcePack resource = query(queryDetail);
		ResultSet rs = resource.getResultSet();
		int count = 0;
		if (rs.next()) {
			count = rs.getInt(1);
		}
		log.info("The Count(*)=" + count + " of [" + clazz + "] where ["
				+ whereConditions == null ? "*PRIMARY_KEY*" : whereConditions
				+ "].");
		return count;
	}
	public Object getMax(Class<T> entityClass, String columnName,
			String whereConditions) throws IllegalArgumentException,
			IllegalStateException, SQLException, InstantiationException,
			IllegalAccessException {
		if (columnName == null) {
			throw new IllegalArgumentException(
					"Max(Column) cannot be done without giving the column name.");
		}
		if (entityClass == null) {
			throw new IllegalArgumentException(
					"Selecting Entity Class must be given for getMax() operation.");
		}
		if (whereConditions == null) {
			whereConditions = WHERE_EVERYTHING;
		}
		String selectFields = "MAX(" + columnName + ") AS " + columnName;
		Object obj = readOneFieldOneValue(entityClass, columnName,
				selectFields, whereConditions);
		log.info("The MAX(*)=[" + obj + "] of [" + entityClass + "] where ["
				+ whereConditions == null ? "*PRIMARY_KEY*" : whereConditions
				+ "]");
		return obj;
	}
	public Object getMin(Class<T> entityClass, String columnName,
			String whereConditions) throws IllegalArgumentException,
			IllegalStateException, SQLException, InstantiationException,
			IllegalAccessException {
		if (columnName == null) {
			throw new IllegalArgumentException(
					"Min(Column) cannot be done without giving the column name.");
		}
		if (entityClass == null) {
			throw new IllegalArgumentException(
					"Selecting Entity Class must be given for getMin() operation.");
		}
		if (whereConditions == null) {
			whereConditions = WHERE_EVERYTHING;
		}

		String selectFields = "MIN(" + columnName + ") AS " + columnName;
		Object obj = readOneFieldOneValue(entityClass, columnName,
				selectFields, whereConditions);
		log.info("The MAX(*)=[" + obj + "] of [" + entityClass + "] where ["
				+ whereConditions == null ? "*PRIMARY_KEY*" : whereConditions
				+ "]");
		return obj;
	}
	protected Object readOneFieldOneValue(Class<T> entityClass,
			String columnName, String oneFieldOneValueSelection,
			String whereConditions) throws IllegalArgumentException,
			IllegalStateException, SQLException, InstantiationException,
			IllegalAccessException {
		if (entityClass == null) {
			throw new IllegalArgumentException(
					"Selecting Entity Class must be given for readOneFieldOneValue() operation.");
		}
		if (columnName == null) {
			throw new IllegalArgumentException(
					"Selecting Column of the entityClass must be given for readOneFieldOneValue() operation.");
		}
		if (oneFieldOneValueSelection == null) {
			throw new IllegalArgumentException("Field Value selection ");
		}
		if (whereConditions == null) {
			whereConditions = WHERE_EVERYTHING;
		}
		Column column = helper.getColumnByColumnName(entityClass, columnName);
		if (column == null) {
			throw new IllegalArgumentException(
					"Column cannot be resolve by Column name [" + columnName
							+ "] in [" + entityClass + "].");
		}
		DBQueryDetail queryDetail = getSelectTypeQuery(entityClass, null,
				oneFieldOneValueSelection, whereConditions);
		DBResourcePack resource = query(queryDetail);
		ResultSet rs = resource.getResultSet();
		Object value = null;
		if (rs.next()) {
			value = getValue(rs, column, entityClass);
		}
		return value;
	}

	public boolean updateByPrimaryKey(T entity) throws SQLException,
			InstantiationException, IllegalAccessException {
		Class<T> clazz = getEntityClass(entity);
		String updateField = UPDATE_NON_PRIMARY_KEY_FIELDS;
		String whereCondition = WHERE_PRIMARY_KEY;
		DBQueryDetail queryDetail = getUpdateQuery(clazz, entity, updateField,
				whereCondition);
		Boolean executionStatus = execute(queryDetail);
		log.info("Executing Update Query : " + queryDetail.getSQLQuery());
		return executionStatus;
	}
	public boolean update(Class<T> entityClass, String setQuery,
			String whereQuery) throws SQLException, InstantiationException,
			IllegalAccessException {
		Class<T> clazz = entityClass;
		String updateField = setQuery;
		String whereCondition = whereQuery;
		DBQueryDetail queryDetail = getUpdateQuery(clazz, null, updateField,
				whereCondition);
		Boolean executionStatus = execute(queryDetail);
		log.info("Executing Update Query : " + queryDetail.getSQLQuery());
		return executionStatus;
	}

	public boolean deleteByPrimaryKey(T entity) throws SQLException,
			InstantiationException, IllegalAccessException {
		Class<T> clazz = getEntityClass(entity);
		String whereCondition = WHERE_PRIMARY_KEY;
		DBQueryDetail queryDetail = getDeleteQuery(clazz, entity,
				whereCondition);
		log.info("Executing Delete Query : " + queryDetail.getSQLQuery());
		return execute(queryDetail);
	}
	public boolean delete(Class<T> entityClass, String whereCondition)
			throws SQLException, InstantiationException, IllegalAccessException {
		DBQueryDetail queryDetail = getDeleteQuery(entityClass, null,
				whereCondition);
		log.info("Executing Delete Query : " + queryDetail.getSQLQuery());
		return execute(queryDetail);
	}
	public boolean deleteAll(Class<T> entityClass) throws SQLException,
			InstantiationException, IllegalAccessException {
		String whereCondition = WHERE_EVERYTHING;
		DBQueryDetail queryDetail = getDeleteQuery(entityClass, null,
				whereCondition);
		log.info("Executing Delete Query : " + queryDetail.getSQLQuery());
		return execute(queryDetail);
	}

	public boolean execute(DBQueryDetail detail) throws SQLException {
		List<DBQueryDetail> executionList = new LinkedList<DBQueryDetail>();
		executionList.add(detail);
		int[] affectRows = execute(executionList);
		Boolean executionResult = (affectRows.length == 1 && affectRows[0] >= 0);
		if (executionResult) {
			log.info("Execution Success and affected " + affectRows[0]
					+ " Rows.");
		} else {
			log.info("Execution Failed.");
		}
		return executionResult;
	}

	public int[] execute(List<DBQueryDetail> details) throws SQLException {
		if (details == null || details.isEmpty()) {
			throw new IllegalArgumentException(
					"DBQueryDetail[] must be given for batch execution.");
		}
		boolean onlyOneSQLQuery = containOnlyOneQuery(details);
		if (!onlyOneSQLQuery) {
			throw new SQLException(
					"Batch Execution can only be done with Single Type of Query.");
		}
		String SQLQuery = details.get(0).getSQLQuery();
		log.debug("Executing Query : " + SQLQuery);

		DBResourcePack dbResource = new DBResourcePack(getConnection(), log);
		PreparedStatement ps = dbResource.initPrepareStatement(SQLQuery);
		for (DBQueryDetail detail : details) {
			ps.clearParameters();
			int index = 1;
			for (ColumnValueInfo value : detail.getValueInSequence()) {
				setParameter(dbResource.getConnection(), ps, index, value);
				index++;
			}
			ps.addBatch();
		}
		int[] executionResult = ps.executeBatch();
		dbResource.release();
		return executionResult;
	}

	public DBResourcePack query(DBQueryDetail detail) throws SQLException {
		if (detail == null) {
			throw new IllegalArgumentException(
					"DBQueryDetail must be given for Select Query execution.");
		}
		String SQLQuery = detail.getSQLQuery();
		log.debug("Selecting Query : " + SQLQuery);

		DBResourcePack dbResource = new DBResourcePack(getConnection(), log);
		PreparedStatement ps = dbResource.initPrepareStatement(SQLQuery);
		int index = 1;
		for (ColumnValueInfo value : detail.getValueInSequence()) {
			setParameter(dbResource.getConnection(), ps, index, value);
			index++;
		}
		dbResource.queryPrepareStatement();
		return dbResource;
	}

	protected enum InsertionType {
		Insert("INSERT"), Replace("REPLACE");

		private String SQLKeyWord;
		private InsertionType(String keyword) {
			this.SQLKeyWord = keyword;
		}
		public String getSqlKeyWord() {
			return this.SQLKeyWord;
		}
	};

	protected DBQueryDetail getReplaceQuery(T entity) throws SQLException,
			IllegalStateException, InstantiationException,
			IllegalAccessException {
		return getInsertTypeQuery(entity, InsertionType.Replace);
	}

	protected DBQueryDetail getInsertTypeQuery(T entity,
			InsertionType insertionType) throws SQLException,
			IllegalStateException, InstantiationException,
			IllegalAccessException {
		boolean invalidArgument = entity == null || insertionType == null;
		if (invalidArgument) {
			log.error("Argument must not be null.");
			log.warn("NO insertion to be done.");
			throw new IllegalArgumentException(
					"Invalid Argument for insertion.");
		}
		DBQueryDetail queryDetail = new DBQueryDetail();
		Class<T> entityClass = getEntityClass(entity);
		Table table = helper.getTableDetail(entityClass);
		Collection<Column> allColumns = helper.getAllColumns(entityClass);

		checkClassTableStructure(entityClass);
		checkEditableTableType(entityClass);
		checkPrimaryKeyConstraint(entity);

		StringBuilder sbSqlQuery = new StringBuilder();
		StringBuilder sbFieldPortion = new StringBuilder();
		StringBuilder sbValuePortion = new StringBuilder();

		sbSqlQuery.append(insertionType.getSqlKeyWord()).append(" ");
		sbSqlQuery.append("INTO").append(" ");
		sbSqlQuery.append(table.TableName()).append(" ");

		sbFieldPortion.append("(").append(" ");
		sbValuePortion.append("(").append(" ");
		boolean isFirst = true;
		for (Column column : allColumns) {
			if (isFirst) {
				isFirst = false;
			} else {
				sbFieldPortion.append(",").append(" ");
				sbValuePortion.append(",").append(" ");
			}
			sbFieldPortion.append(column.ColumnName()).append(" ");
			sbValuePortion.append("?").append(" ");

			Class<?> entityType = helper.getJavaObjectTypeByColumnName(
					entityClass, column.ColumnName());
			Object value = helper.getValue(entity, column);
			SQLTypeMapper mapper = column.MapperClass().newInstance();
			queryDetail.addValue(value, entityType, mapper);
		}
		sbFieldPortion.append(")").append(" ");
		sbValuePortion.append(")").append(" ");

		sbSqlQuery.append(sbFieldPortion.toString()).append(" ");
		sbSqlQuery.append("VALUES").append(" ");
		sbSqlQuery.append(sbValuePortion.toString()).append(" ");
		queryDetail.setSQLQuery(sbSqlQuery.toString());

		return queryDetail;
	}

	protected DBQueryDetail getSelectTypeQuery(Class<T> entityClass, T entity,
			String selectedField, String whereCondition) throws SQLException,
			IllegalArgumentException, IllegalStateException,
			InstantiationException, IllegalAccessException {
		if (entityClass == null) {
			log.error("Class<T> must not be null.");
			log.warn("NO selection to be done.");
			throw new IllegalArgumentException(
					"Invalid Argument for insertion.");
		}
		DBQueryDetail queryDetail = new DBQueryDetail();

		checkClassTableStructure(entityClass);

		StringBuilder sbSqlQuery = new StringBuilder();
		sbSqlQuery.append("SELECT").append(" ");
		if (selectedField == null) {
			boolean isFirst = true;
			for (Column column : helper.getAllColumns(entityClass)) {
				if (isFirst) {
					isFirst = false;
				} else {
					sbSqlQuery.append(",").append(" ");
				}
				sbSqlQuery.append(column.ColumnName()).append(" ");
			}
		} else {
			sbSqlQuery.append(selectedField).append(" ");
		}
		sbSqlQuery.append("FROM").append(" ");
		sbSqlQuery.append(helper.getTableName(entityClass)).append(" ");

		String completeWhereCondition = getCompleteWhereCondition(entityClass,
				entity, whereCondition, queryDetail);
		sbSqlQuery.append(completeWhereCondition);
		queryDetail.setSQLQuery(sbSqlQuery.toString());
		return queryDetail;
	}

	protected DBQueryDetail getUpdateQuery(Class<T> entityClass, T entity,
			String updateField, String whereCondition) throws SQLException,
			InstantiationException, IllegalAccessException {
		checkClassTableStructure(entityClass);
		checkEditableTableType(entityClass);

		DBQueryDetail queryDetail = new DBQueryDetail();
		StringBuilder sbSqlQuery = new StringBuilder();

		sbSqlQuery.append("UPDATE").append(" ");
		sbSqlQuery.append(helper.getTableName(entityClass)).append(" ");
		sbSqlQuery.append("SET").append(" ");
		if (updateField == null) {
			checkPrimaryKeyConstraint(entity);
			boolean isFirst = true;
			for (Column column : helper.getAllColumns(entityClass)) {
				if (!column.PrimaryKey()) {
					Object value = helper.getValue(entity, column);
					Class<?> valueType = helper.getJavaObjectTypeByColumnName(
							entityClass, column.ColumnName());
					SQLTypeMapper mapper = column.MapperClass().newInstance();
					if (isFirst) {
						isFirst = false;
					} else {
						sbSqlQuery.append(",").append(" ");
					}
					sbSqlQuery.append(column.ColumnName()).append(" ");
					sbSqlQuery.append("=?").append(" ");
					queryDetail.addValue(value, valueType, mapper);
				}
			}
		} else {
			sbSqlQuery.append(updateField).append(" ");
		}

		String completeWhereCondition = getCompleteWhereCondition(entityClass,
				entity, whereCondition, queryDetail);
		sbSqlQuery.append(completeWhereCondition);

		queryDetail.setSQLQuery(sbSqlQuery.toString());
		return queryDetail;
	}

	protected DBQueryDetail getDeleteQuery(Class<T> entityClass, T entity,
			String whereCondition) throws SQLException, InstantiationException,
			IllegalAccessException {
		checkClassTableStructure(entityClass);
		checkEditableTableType(entityClass);

		DBQueryDetail queryDetail = new DBQueryDetail();
		StringBuilder sbSqlQuery = new StringBuilder();

		sbSqlQuery.append("DELETE FROM").append(" ");
		sbSqlQuery.append(helper.getTableName(entityClass)).append(" ");
		String completeWhereCondition = getCompleteWhereCondition(entityClass,
				entity, whereCondition, queryDetail);
		sbSqlQuery.append(completeWhereCondition);

		queryDetail.setSQLQuery(sbSqlQuery.toString());
		return queryDetail;
	}

	protected void setParameter(Connection con, PreparedStatement ps,
			int index, ColumnValueInfo valueInfo) throws SQLException {
		if (ps == null) {
			throw new IllegalArgumentException(
					"PreparedStatement cannot be null.");
		}
		if (index <= 0) {
			throw new IllegalArgumentException(
					"index value for PreparedStatement must be bigger than 0.");
		}
		if (valueInfo == null) {
			throw new IllegalArgumentException(
					"ColumnValueInfo cannot be null.");
		}

		SQLTypeMapper mapper = valueInfo.getMapper();
		mapper.setParameter(con, ps, index, valueInfo.getValue(),
				valueInfo.getValueType());
	}

	protected Object getValue(ResultSet rs, Column column, Class<T> entityClass)
			throws InstantiationException, IllegalAccessException, SQLException {
		if (rs == null || column == null) {
			throw new IllegalArgumentException(
					"Cannot retrieve value from NULL objects.");
		}
		String columnName = column.ColumnName();
		SQLTypeMapper mapper = column.MapperClass().newInstance();
		Class<?> targetValueType = helper.getJavaObjectTypeByColumnName(
				entityClass, columnName);
		return mapper.getValue(rs, columnName, targetValueType);
	}

	protected Class<T> getEntityClass(T entity) {
		@SuppressWarnings("unchecked")
		Class<T> entityClass = (Class<T>) entity.getClass();
		return entityClass;
	}

	protected boolean containOnlyOneQuery(List<DBQueryDetail> details) {
		boolean onlyOneSQLQuery = true;
		String sqlStatement = null;
		for (DBQueryDetail detail : details) {
			if (sqlStatement != null) {
				if (!sqlStatement.equalsIgnoreCase(detail.getSQLQuery())) {
					onlyOneSQLQuery = false;
					break;
				}
			} else {
				sqlStatement = detail.getSQLQuery();
			}
		}
		return onlyOneSQLQuery;
	}

	protected void checkEditableTableType(Class<T> entityClass) {
		if (entityClass == null) {
			log.error("Cannot check Editable Table Type with NULL entity Class");
			throw new IllegalStateException("[" + entityClass + "] is a ["
					+ Table.TableType.Normal.toString()
					+ "] table. It is not mean for insertion.");
		}
		Table table = helper.getTableDetail(entityClass);
		if (table.TableType() != Table.TableType.Normal) {
			log.error("Entity with [" + table.TableType().toString()
					+ "] is not editable.");
			throw new IllegalStateException("[" + entityClass + "] is a ["
					+ Table.TableType.Normal.toString()
					+ "] table. It is not mean for insertion.");
		}
	}

	protected void checkPrimaryKeyConstraint(T entity) throws SQLException {
		if (!helper.fulfilledPrimaryKeyConstraints(entity)) {
			log.warn("Some Primary Key is not given content :: "
					+ entity.toString());
			throw new SQLException("Primary Key cannot be null. Entity = "
					+ entity.toString());
		}
	}

	protected void checkClassTableStructure(Class<T> entityClass) {
		Table table = helper.getTableAnnotation(entityClass);
		Collection<Column> allColumns = helper.getAllColumns(entityClass);
		if (table == null) {
			log.error("Entity must be annotated with [" + Table.class + "].");
			throw new IllegalStateException("[" + Table.class
					+ "] Annotation for [" + entityClass
					+ "] cannot be resolved.");
		}
		if (allColumns.isEmpty()) {
			log.warn("No Column [" + Column.class
					+ "] annotation detected for class :: " + entityClass);
			throw new IllegalStateException("[" + Column.class
					+ "] Annotation for [" + entityClass
					+ "] cannot be resolved.");
		}
	}

	protected int[] getDefaultExecutionResult(T[] entities) {
		int[] executionResults = new int[entities.length];
		for (int i = 0; i < executionResults.length; i++) {
			executionResults[i] = NOT_EXECUTION;
		}
		return executionResults;
	}

	protected String getCompleteWhereCondition(Class<T> entityClass, T entity,
			String whereCondition, DBQueryDetail queryDetail)
			throws SQLException, InstantiationException, IllegalAccessException {
		StringBuilder sbWhereCondition = new StringBuilder();
		sbWhereCondition.append("WHERE").append(" ").append("1=1").append(" ");
		if (whereCondition == WHERE_PRIMARY_KEY) {
			whereCondition = getWhereConditionByPrimaryKey(entityClass, entity,
					queryDetail);
			sbWhereCondition.append(whereCondition);
		} else {
			sbWhereCondition.append(whereCondition).append(" ");
		}
		String completeWhereCondition = sbWhereCondition.toString();
		return completeWhereCondition;
	}

	protected String getWhereConditionByPrimaryKey(Class<T> entityClass,
			T entity, DBQueryDetail queryDetail) throws SQLException,
			InstantiationException, IllegalAccessException {
		String whereCondition;
		checkPrimaryKeyConstraint(entity);
		StringBuilder sbWhereConditions = new StringBuilder();
		for (Column column : helper.getPrimaryKeyColumn(entityClass)) {
			Object value = helper.getValue(entity, column);
			Class<?> valueType = helper.getJavaObjectTypeByColumnName(
					entityClass, column.ColumnName());
			SQLTypeMapper mapper = column.MapperClass().newInstance();

			sbWhereConditions.append("AND").append(" ");
			sbWhereConditions.append(column.ColumnName()).append(" ");
			sbWhereConditions.append("=?").append(" ");
			queryDetail.addValue(value, valueType, mapper);
		}
		whereCondition = sbWhereConditions.toString();
		return whereCondition;
	}
}
