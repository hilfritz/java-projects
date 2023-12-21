package itransport.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class SQLDefaultTypeMapper extends SQLTypeMapper {
	public Object convertToSQLType(Object value){
		if(value instanceof java.util.Date){
			return new java.sql.Date(((java.util.Date) value).getTime());
		}
		return value;
	}
	
	public Object ensureTargetType(Object value, Class<?> targetClass){
		if(value instanceof java.sql.Date && targetClass.equals(java.util.Date.class)){
			return new java.util.Date(((java.sql.Date) value).getTime());
		}
		return value;
	}
	
	private class ValueDetail{
		private Object value;
		private int sqlType;
		
		public ValueDetail() {
			super();
		}
		
		public ValueDetail(Object value, int sqlType) {
			this();
			this.setValue(value);
			this.setSqlType(sqlType);
		}

		public Object getValue() {
			return value;
		}
		
		public void setValue(Object value) {
			this.value = value;
		}
		
		public int getSqlType() {
			return sqlType;
		}
		
		public void setSqlType(int sqlType) {
			this.sqlType = sqlType;
		}
	}
	
	public ValueDetail tryGettingValueDetails(Class<?> clazz, Object value) {
		if(clazz.equals(int.class) || clazz.equals(Integer.class)){
			return new ValueDetail(value, Types.INTEGER);
		}
		if(clazz.equals(long.class) || clazz.equals(Long.class)){
			return new ValueDetail(value, Types.BIGINT);
		}
		if(clazz.equals(double.class) || clazz.equals(Double.class)){
			return new ValueDetail(value, Types.DOUBLE);
		}
		if(clazz.equals(float.class) || clazz.equals(Float.class)){
			return new ValueDetail(value, Types.FLOAT);
		}
		if(clazz.equals(char.class) || clazz.equals(Character.class)){
			return new ValueDetail(value, Types.CHAR);
		}
		if(clazz.equals(boolean.class) || clazz.equals(Boolean.class)){
			return new ValueDetail(value, Types.BOOLEAN);
		}
		if(clazz.equals(BigDecimal.class)){
			return new ValueDetail(value, Types.BIGINT);
		}
		if(clazz.equals(String.class)){
			return new ValueDetail(value, Types.VARCHAR);
		}
		if(clazz.equals(java.util.Date.class)){
			Object timestampValue = value==null?null:new java.sql.Timestamp(((java.util.Date) value).getTime());
//			log.debug("Converted java.util.Date to java.sql.Timestamp: ["+value+"] to ["+timestampValue+"]");
			return new ValueDetail(timestampValue, Types.TIMESTAMP);
		}
		if(clazz.equals(java.sql.Date.class)){
			Object timestampValue = value==null?null:new java.sql.Timestamp(((java.sql.Date) value).getTime());
//			log.debug("Converted java.sql.Date to java.sql.Timestamp: ["+value+"] to ["+timestampValue+"]");
			return new ValueDetail(timestampValue, Types.TIMESTAMP);
		}
		if(clazz.equals(java.sql.Timestamp.class)){
			return new ValueDetail(value, Types.TIMESTAMP);
		}
		
		return null;
	}
	
	@Override
	public void setParameter(Connection con, PreparedStatement ps, int index,
			Object value, Class<?> clazz) throws SQLException {
		ValueDetail valueDetail = tryGettingValueDetails(clazz, value);
		if(valueDetail != null){
			ps.setObject(index, valueDetail.getValue(), valueDetail.getSqlType());
		}else{
			ps.setObject(index, value);
		}
		
	}

	@Override
	public Object getValue(ResultSet rs, int index, Class<?> clazz)
			throws SQLException {
		return ensureTargetType(rs.getObject(index), clazz);
	}

	@Override
	public Object getValue(ResultSet rs, String columnName, Class<?> clazz)
			throws SQLException {
		return ensureTargetType(rs.getObject(columnName), clazz);
	}

}
