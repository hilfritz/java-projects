package itransport.dissem.nea.client.dao;

import itransport.dao.DAO;
import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.dissem.nea.client.util.PasswordProcess;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLDAO<T> extends DAO<T> {
	private String DBHostname;
	private String DBPort;
	private String DBName;
	private String DBUsername;
	private String DBPassword;
	
	public MySQLDAO() throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		super(new DBLoggerImpl(MySQLDAO.class));
		this.setDBHostname(Configs.getStringProperty(NEAIntfConstant.CONST_KEY_MYSQL_HOSTNAME));
		this.setDBPort(Configs.getStringProperty(NEAIntfConstant.CONST_KEY_MYSQL_PORT));
		this.setDBName(Configs.getStringProperty(NEAIntfConstant.CONST_KEY_MYSQL_DB_NAME));
		this.setDBUsername(Configs.getStringProperty(NEAIntfConstant.CONST_KEY_MYSQL_USERNAME));
		this.setDBPassword(Configs.getStringProperty(NEAIntfConstant.CONST_KEY_MYSQL_PASSWORD));
		Class.forName("com.mysql.jdbc.Driver").newInstance();
		DriverManager.setLoginTimeout(120);
	}

	@Override
	protected Connection getConnection() {
		Connection newConnection = null;
		try {
			String connectionString = String.valueOf(String
					.valueOf((new StringBuffer("jdbc:mysql://"))
							.append(DBHostname).append(":")
							.append(DBPort).append("/")
							.append(DBName).append("?user=")
							.append(DBUsername).append("&password=")
							.append(DBPassword)));
			newConnection = DriverManager.getConnection(connectionString);
		} catch (Exception e) {
			log.error("MySQL DB server connection error", e);
			newConnection = null;
		}
		return newConnection;
	}

	protected void setDBHostname(String dBHostname) {
		DBHostname = dBHostname;
	}

	protected void setDBPort(String dBPort) {
		DBPort = dBPort;
	}

	protected void setDBName(String dBName) {
		DBName = dBName;
	}

	protected void setDBUsername(String dBUsername) {
		DBUsername = dBUsername;
	}

	protected void setDBPassword(String dBPassword) {
		DBPassword = PasswordProcess.decrypt(dBPassword);
	}	
}
