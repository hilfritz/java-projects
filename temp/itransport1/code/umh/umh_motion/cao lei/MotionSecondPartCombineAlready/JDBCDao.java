import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import java.io.*;

public class JDBCDao {
	
	private static String URL = "";
	private static String serverName = new String();
	private static String portNumber = new String();
	private static String sid = new String();
	private static String DBusername = new String();
	private static String encDbPassword = new String();
	private static String decDbPassword = new String();
	private static final String DRIVER = "oracle.jdbc.driver.OracleDriver";


	public JDBCDao() {
		GetPropertyFile();
	}
        
	public void GetPropertyFile() {
		final Properties pt = new Properties();

		try {
			pt.load(this.getClass().getResourceAsStream("/webservice.properties"));
			serverName = pt.getProperty("PTY_DBSERVERNAME");
			portNumber = pt.getProperty("PTY_DBPORTNUMBER");
			DBusername = pt.getProperty("PTY_DBUSERNAME");
			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
			sid = pt.getProperty("PTY_DBSID");
			byte[] dec;
			if (encDbPassword != null) {
				dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
				decDbPassword = new String(dec, "UTF8");
			}
			URL = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
		} catch (IOException ioe) {
			System.out.println("[WebService] Encountered IO Exception");
			ioe.printStackTrace();
		}
	}

	public Connection getCon(String username, String password) {
		Connection con = null;

		try {
			Class.forName(DRIVER);
		} catch (ClassNotFoundException e) {
			System.out.println("Driver ClassNotFound!");
			con = null;
		}
		try {
			con = DriverManager.getConnection(URL, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
			con = null;
		}
		return con;
	}

	public int checkTheAccount(String username, String password) {

		username = username.trim();
		password = password.trim();

		Connection myconn = this.getCon(username, password);
		int result = -1;
		if (myconn == null) {
			result = 0;
		} else {
			result = 1;
		}

		if (myconn != null)
			try {
				myconn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		return result;
	}

	// check the type of the account
	public int checkTheAccountType(String username) {
            
        Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
                
		username = username.trim();
		username = username.toUpperCase();
		int result = -1;
		String isContractor = "NULL";
 
		con = getCon(DBusername, decDbPassword);
		try {
			ps = con.prepareStatement("SELECT IS_CONTRACTOR FROM LABOR where laborcode='" + username + "'");

			rs = ps.executeQuery();

                        if (rs == null) {
                                result = 0;
                        }
                        
                        if (rs != null && rs.next())
                        	isContractor = rs.getString(1);

			if ("".equals(isContractor)) {
				result = 0;
			}
                        
                        if("NULL".equals(isContractor)){
                                result = 0;
                        }
			
			if (isContractor.equals("N")) {
				result = 0;
			}

			if (isContractor.equals("Y")) {
				result = 1;
			}
                    
                        
		}catch (SQLException e) {
			e.printStackTrace();
		}finally{
                     	if (rs != null)
				try {
					rs.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			if (ps != null)
				try {
					ps.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			if (con != null)
				try {
					con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
                }
            return result;
	}        
        
        
        
        public ResultSet Query(String sql) {

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		con = getCon(DBusername, decDbPassword);
		try {
			ps = con.prepareStatement(sql);
			 

			rs = ps.executeQuery();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return rs;
	}
        
        
        
}
