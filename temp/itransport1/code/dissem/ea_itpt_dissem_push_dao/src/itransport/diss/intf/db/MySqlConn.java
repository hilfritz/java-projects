package itransport.diss.intf.db;

import itransport.diss.util.ConfigReader;
import itransport.mysql.MysqlConnectionPool;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.log4j.Logger;

public class MySqlConn implements Serializable {

	private static Logger		log					= Logger.getLogger(MySqlConn.class);

	private static final long	serialVersionUID	= -4614108045305604816L;

	private static MysqlConnectionPool	connectionPool	= null;

	static {
		try {
			connectionPool = new MysqlConnectionPool(	ConfigReader.getAppconfigs().getProperty("MYSQL_USRENAME"),
														decrypt(ConfigReader.getAppconfigs().getProperty("MYSQL_PASSWORD")),
														ConfigReader.getAppconfigs().getProperty("MYSQL_PORT"),
														ConfigReader.getAppconfigs().getProperty("MYSQL_HOSTNAME"),
														ConfigReader.getAppconfigs().getProperty("MYSQL_DBNAME"),
														"Push_DB",
														100);
		} catch (Exception e) {
			log.error("Failed to load MySQL Connection Pool!", e);
			log.error("Params: " +	ConfigReader.getAppconfigs().getProperty("MYSQL_USRENAME") +
									decrypt(ConfigReader.getAppconfigs().getProperty("MYSQL_PASSWORD")) +
									ConfigReader.getAppconfigs().getProperty("MYSQL_PORT") +
									ConfigReader.getAppconfigs().getProperty("MYSQL_HOSTNAME") +
									ConfigReader.getAppconfigs().getProperty("MYSQL_DBNAME"));
		}
	}

	public static Connection getConnection() throws Exception {
		Connection conn = null;
		try {
			conn = connectionPool.getConnection();
			return conn;
		} catch (Exception e) {
			log.error("Failed to get DB Connection", e);
			throw e;
		}
	}
	
	public static void cleanDbResources(Connection conn, PreparedStatement stmt, ResultSet rs) {
		try {
			if (rs != null) {
				rs.close();
			}
		} catch (final Exception e) {
		}
		try {
			if (stmt != null) {
				stmt.close();
			}
		} catch (final Exception e) {
		}
		try {
			if (conn != null) {
				conn.close();
			}
		} catch (final Exception e) {
		}
	}
    
	public static String decrypt(String value)
    {
		final byte shift = 60;
	    final byte mode = 120;
        
	    String ret = "";
        char abc = ' ';
        try
        {
            value = value.substring(4);
            value = value.substring(0, value.length() - 2);
            byte mCode[] = value.getBytes();
            for(int i = 0; i < mCode.length; i++)
            {
                mCode[i] = (byte)((mCode[i] + shift) % mode);
                abc = (char)mCode[i];
                ret = String.valueOf(ret) + String.valueOf(abc);
            }

        }
        catch(Exception e)
        {
        	log.error("Error in decrypt value=" + value, e);
            ret = null;
        }
        return ret;
    }

}