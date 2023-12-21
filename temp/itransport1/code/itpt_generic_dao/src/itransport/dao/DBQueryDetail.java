package itransport.dao;

import java.util.LinkedList;
import java.util.Queue;

public class DBQueryDetail {
	private String SQLQuery;
	private Queue<ColumnValueInfo> valueInSequence = new LinkedList<ColumnValueInfo>();
	
	public String getSQLQuery() {
		return SQLQuery;
	}
	public void setSQLQuery(String sQLQuery) {
		SQLQuery = sQLQuery;
	}
	
	public Queue<ColumnValueInfo> getValueInSequence() {
		return valueInSequence;
	}
	public void addValue(Object value, Class<?> valueType, SQLTypeMapper mapper){
		this.valueInSequence.add(new ColumnValueInfo(value, valueType, mapper));
	}
	
	public class ColumnValueInfo{
		private Object value;
		private SQLTypeMapper mapper;
		private Class<?> valueType;
		
		public ColumnValueInfo(Object value, Class<?> valueType, SQLTypeMapper mapper) {
			super();
			this.setValue(value);
			this.setMapper(mapper);
			this.setValueType(valueType);
		}
		public Object getValue() {
			return value;
		}
		public SQLTypeMapper getMapper() {
			return mapper;
		}
		protected void setValue(Object value) {
			this.value = value;
		}
		protected void setMapper(SQLTypeMapper mapper) {
			this.mapper = mapper;
		}
		public void setValueType(Class<?> valueType) {
			this.valueType = valueType;
		}
		public Class<?> getValueType() {
			return valueType;
		}
	}
}
