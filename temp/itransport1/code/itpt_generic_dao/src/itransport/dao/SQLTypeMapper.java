package itransport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public abstract class SQLTypeMapper {
	public abstract void setParameter(Connection con, PreparedStatement ps,
			int index, Object value, Class<?> clazz) throws SQLException;
	public abstract Object getValue(ResultSet rs, int index, Class<?> clazz)
			throws SQLException;
	public abstract Object getValue(ResultSet rs, String columnName, Class<?> clazz)
			throws SQLException;
}
