package itransport.dao;

import itransport.dao.annotation.Column;
import itransport.dao.annotation.Table;
import itransport.dao.annotation.Column.ConstraintType;
import itransport.dao.util.DBLogger;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class DBEntityHelper {
	private DBLogger log;
	private static final DBEntityHelper instance = new DBEntityHelper();
	public static DBEntityHelper getInstance(DBLogger log) {
		instance.log = log;
		return instance;
	}

	private static final HashMap<Class<?>, Table> masterTableInfo = new HashMap<Class<?>, Table>();;
	private static final HashMap<Class<?>, HashMap<String, Field>> masterColumnNameFieldMapping = new HashMap<Class<?>, HashMap<String, Field>>();
	private static final HashMap<Class<?>, HashMap<String, Column>> masterColumnNameColumnMapping = new HashMap<Class<?>, HashMap<String, Column>>();
	private static final HashMap<Class<?>, HashMap<Field, Column>> masterFieldColumnMapping = new HashMap<Class<?>, HashMap<Field, Column>>();
	private static final HashMap<Class<?>, HashMap<Column, Field>> masterColumnFieldMapping = new HashMap<Class<?>, HashMap<Column, Field>>();

	protected boolean isRegisteredTableClass(Class<?> testingClass) {
		return masterTableInfo.containsKey(testingClass);
	}

	protected boolean registerDBEntityClass(Class<?> registeringClass) {
		if (isRegisteredTableClass(registeringClass)) {
			return true;
		}

		// Retrieve and Check Table information.
		Table tableDetails = getTableAnnotation(registeringClass);
		if (tableDetails == null) {
			log.warn("Class [" + registeringClass + "] is not anotated by ["
					+ Table.class + "].");
			log.warn("It cannot be registered.");
			return false;
		}

		// Retrieve and Check Column Information
		List<Field> columnAnnotatedFields = getColumnAnnotatedFields(registeringClass);
		if (columnAnnotatedFields == null || columnAnnotatedFields.isEmpty()) {
			log.warn("No Field in [" + registeringClass
					+ "] is annotated with [" + Column.class + "]. ");
			log.warn("It cannot be registered.");
		}

		log.info("Registering Class [" + registeringClass
				+ "] as DataBase Entity.");
		HashMap<String, Field> columnNameFieldMapping = new HashMap<String, Field>();
		HashMap<String, Column> columnNameColumnMapping = new HashMap<String, Column>();
		HashMap<Field, Column> fieldColumnMapping = new HashMap<Field, Column>();
		HashMap<Column, Field> columnFieldMapping = new HashMap<Column, Field>();
		for (Field field : columnAnnotatedFields) {
			Column column = field.getAnnotation(Column.class);
			if (column == null) {
				log.error("This portion should never be reached.");
				log.error("Field [" + field + "] is expected to be ["
						+ Column.class + "] annotated but it is not.");
				continue;
			}
			columnNameFieldMapping.put(column.ColumnName(), field);
			columnNameColumnMapping.put(column.ColumnName(), column);
			fieldColumnMapping.put(field, column);
			columnFieldMapping.put(column, field);
		}

		// Mark it in master map for fast access in the future.
		synchronized (this) {
			masterTableInfo.put(registeringClass, tableDetails);
			masterColumnNameFieldMapping.put(registeringClass,
					columnNameFieldMapping);
			masterColumnNameColumnMapping.put(registeringClass,
					columnNameColumnMapping);
			masterFieldColumnMapping.put(registeringClass, fieldColumnMapping);
			masterColumnFieldMapping.put(registeringClass, columnFieldMapping);
		}

		log.info("Registered Class [" + registeringClass
				+ "] as DataBase Entity.");
		log.info("Table Name = [" + tableDetails.TableName() + "]");
		log.info("Columns = "
				+ new LinkedList<String>(columnNameFieldMapping.keySet()));
		return true;
	}
	protected Table getTableAnnotation(Class<?> checkClass) {
		for (Class<?> c = checkClass; c != null; c = c.getSuperclass()) {
			if (c.isAnnotationPresent(Table.class)) {
				return c.getAnnotation(Table.class);
			}
		}
		return null;
	}

	protected List<Field> getColumnAnnotatedFields(Class<?> checkClass) {
		List<Field> columnAnnotatedFields = new LinkedList<Field>();
		for (Class<?> c = checkClass; c != null; c = c.getSuperclass()) {
			for (Field field : c.getDeclaredFields()) {
				if (field.isAnnotationPresent(Column.class)) {
					columnAnnotatedFields.add(field);
				}
			}
		}
		return columnAnnotatedFields;
	}

	protected Field getFieldByColumn(Class<?> clazz, Column targetColumn) {
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}
		Collection<Column> allColumns = this.getAllColumns(clazz);
		if (allColumns == null) {
			return null;
		}
		for (Column column : allColumns) {
			if (column.ColumnName().equals(targetColumn.ColumnName())) {
				HashMap<Column, Field> columnFieldMapping = masterColumnFieldMapping
						.get(clazz);
				if (columnFieldMapping == null) {
					return null;
				}
				return columnFieldMapping.get(column);
			}
		}
		return null;
	}

	protected Method getGetterMethod(Class<?> clazz, Field field) {
		final String getterFunctionPrefix = "get";
		return getFieldAccessMethod(clazz, field, getterFunctionPrefix, "",
				null);
	}

	protected Method getSetterMethod(Class<?> clazz, Field field,
			Class<?> settingClass) {
		final String setterFunctionPrefix = "set";
		return getFieldAccessMethod(clazz, field, setterFunctionPrefix, "",
				settingClass);
	}

	protected Method getFieldAccessMethod(Class<?> clazz, Field field,
			String methodPrefix, String methodPostFix, Class<?> parameterType) {
		boolean invalidArgument = clazz == null || field == null;
		if (invalidArgument) {
			return null;
		}

		String expectedMethodName = "";
		if (methodPrefix != null) {
			expectedMethodName += methodPrefix.toLowerCase();
		}
		if (field != null) {
			expectedMethodName += field.getName().toLowerCase();
		}
		if (methodPostFix != null) {
			expectedMethodName += methodPostFix.toLowerCase();
		}

		for (Class<?> c = clazz; c != null; c = c.getSuperclass()) {
			// Find the correct method
			for (Method method : c.getDeclaredMethods()) {
				if (expectedMethodName.equals(method.getName().toLowerCase())
						&& method.getModifiers() == Modifier.PUBLIC) {
					Class<?>[] methodParameterTypes = method
							.getParameterTypes();
					boolean noParameter = (methodParameterTypes == null || method
							.getParameterTypes().length == 0);
					if (parameterType == null && noParameter) {
						// Found
						return method;
					} else if (methodParameterTypes.length == 1
							&& parameterType.equals(methodParameterTypes[0])) {
						// Found
						return method;
					}
				}
			}
		}
		log.debug("Cannot find Field Accessing Method [" + invalidArgument
				+ "] for Field [" + field.getName() + "] of Class [" + clazz
				+ "]");
		return null;
	}

	public String getTableName(Class<?> clazz) {
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}
		return masterTableInfo.get(clazz).TableName();
	}

	public Table getTableDetail(Class<?> clazz) {
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}
		return masterTableInfo.get(clazz);
	}

	public Collection<Column> getAllColumns(Class<?> clazz) {
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}
		return masterColumnNameColumnMapping.get(clazz).values();
	}

	public Collection<Column> getPrimaryKeyColumn(Class<?> clazz) {
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}
		Collection<Column> allColumns = getAllColumns(clazz);
		if (allColumns == null) {
			return null;
		}
		List<Column> primaryKeyColumn = new LinkedList<Column>();
		for (Column column : allColumns) {
			if (column.PrimaryKey()) {
				primaryKeyColumn.add(column);
			}
		}
		return primaryKeyColumn;
	}
	
	public Collection<Column> getConstraintColumns(Class<?> clazz) {
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}
		Collection<Column> allColumns = getAllColumns(clazz);
		if (allColumns == null) {
			return null;
		}
		List<Column> constraintColumns = new LinkedList<Column>();
		for (Column column : allColumns) {
			if (column.Constraint() != ConstraintType.NONE) {
				constraintColumns.add(column);
			}
		}
		return constraintColumns;
	}

	public Collection<Column> getColumnsWIthContent(Object entity) {
		Class<?> clazz = entity.getClass();
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}
		Collection<Column> allColumns = getAllColumns(clazz);
		if (allColumns == null) {
			return null;
		}
		List<Column> columnsWithContent = new LinkedList<Column>();
		for (Column column : allColumns) {
			if (getValue(entity, column) != null) {
				columnsWithContent.add(column);
			}
		}
		return columnsWithContent;
	}

	public Column getColumnByColumnName(Class<?> clazz, String columnName) {
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}
		Collection<Column> allColumns = getAllColumns(clazz);
		if (allColumns == null) {
			return null;
		}
		for (Column column : allColumns) {
			if (column.ColumnName().equals(columnName)) {
				return column;
			}
		}
		log.debug("Cannot find column name [" + columnName + "] in [" + clazz
				+ "]");
		return null;
	}

	public Object getValue(Object entityObject, String columnName) {
		if (entityObject == null || columnName == null) {
			return null;
		}
		Class<?> clazz = entityObject.getClass();
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}

		Column column = getColumnByColumnName(clazz, columnName);
		if (column == null) {
			return null;
		}
		return getValue(entityObject, column);
	}

	public Class<?> getJavaObjectTypeByColumnName(Class<?> clazz,
			String columnName) {
		if (columnName == null) {
			log.warn("columnName cannot be null");
			return null;
		}
		Column column = getColumnByColumnName(clazz, columnName);
		if (column == null) {
			log.warn("Failed to retrieve Column with name [" + columnName
					+ "].");
			return null;
		}
		Field field = getFieldByColumn(clazz, column);
		if (field == null) {
			log.warn("Failed to retrieve Field with Column ["
					+ column.ColumnName() + "].");
			return null;
		}
		return field.getType();
	}

	public Object getValue(Object entityObject, Column getColumn) {
		if (entityObject == null || getColumn == null) {
			return null;
		}
		Class<?> clazz = entityObject.getClass();
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return null;
		}

		Field field = getFieldByColumn(clazz, getColumn);
		if (field == null) {
			return null;
		}

		Method getterMethod = getGetterMethod(clazz, field);
		if (getterMethod != null) {
			try {
				return getterMethod.invoke(entityObject);
			} catch (Exception e) {
				log.warn(
						"Failed to access getter Method ["
								+ getterMethod.getName() + "].", e);
			}
		}

		// If getter function cannot be found, try to get it from the field.
		try {
			return field.get(entityObject);
		} catch (Exception e) {
			log.warn("Failed to access (get) variable [" + field.getName()
					+ "].", e);
		}

		return null;
	}

	public boolean setValue(Object entityObject, String columnName,
			Object newValue) {
		if (entityObject == null || columnName == null || newValue == null) {
			return false;
		}
		Class<?> clazz = entityObject.getClass();
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return false;
		}

		Column column = getColumnByColumnName(clazz, columnName);
		if (column == null) {
			return false;
		}
		return setValue(entityObject, column, newValue);
	}

	public boolean setValue(Object entityObject, Column getColumn,
			Object newValue) {
		if (entityObject == null || getColumn == null || newValue == null) {
			return false;
		}

		Class<?> clazz = entityObject.getClass();
		Class<?> valueClass = newValue.getClass();
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return false;
		}

		Field field = getFieldByColumn(clazz, getColumn);
		if (field == null) {
			// Cannot find the respective Field, cannot update
			return false;
		}

		Method setterMethod = getSetterMethod(clazz, field, valueClass);
		if (setterMethod != null) {
			try {
				setterMethod.invoke(entityObject, newValue);
				return true;
			} catch (Exception e) {
				log.warn(
						"Failed to access getter Method ["
								+ setterMethod.getName() + "].", e);
			}
		}

		// If setter function cannot be found, try to set it from the field.
		try {
			field.set(entityObject, newValue);
			return true;
		} catch (Exception e) {
			log.warn("Failed to access (set) variable [" + field.getName()
					+ "].", e);
		}

		return false;
	}

	public boolean fulfilledNotNullConstraints(Object entity) {
		Class<?> clazz = entity.getClass();
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return false;
		}
		Collection<Column> allColumns = getAllColumns(clazz);
		for (Column column : allColumns) {
			Object value = getValue(entity, column);
			boolean cannotNull = (column.PrimaryKey() || column.Constraint() == Column.ConstraintType.NOT_NULL);
			if (cannotNull && value == null) {
				return false;
			}
		}
		return true;
	}

	public boolean fulfilledPrimaryKeyConstraints(Object entity) {
		if (entity == null) {
			log.error("Null object cannot be check with primary key constraints.");
			throw new IllegalArgumentException(
					"Entity Object cannot be null to check Primary Key Constraints.");
		}
		Class<?> clazz = entity.getClass();
		if (!registerDBEntityClass(clazz)) {
			log.warn("[" + clazz + "] cannot be recognized as Database Entity");
			return false;
		}
		Collection<Column> allColumns = getAllColumns(clazz);
		for (Column column : allColumns) {
			Object value = getValue(entity, column);
			if (column.PrimaryKey() && value == null) {
				return false;
			}
		}
		return true;
	}
}
