package umh.motion.common.dao;

import java.sql.Connection;

public interface GenericDao {
	public Connection getConnection();

	public void setDbFetchSize(final int dbFetchSize);
}
