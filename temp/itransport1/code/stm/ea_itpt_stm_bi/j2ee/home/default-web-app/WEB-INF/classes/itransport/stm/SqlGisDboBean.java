package itransport.stm;

import java.sql.*;
import java.io.*;
import itransport.stm.*;

public abstract class SqlGisDboBean{
	private String myOracleDriver = SMconstant.ORACLE_DRIVER;
	private String myURL = SMconstant.ORACLE_URL;
	private String myusername=SMconstant.ORACLE_GISUSR_USERNAME;
    private String mypassword=SMconstant.ORACLE_GISUSR_PASSWORD;
	
	//Connection myConn = DriverManager.getConnection(url, "dev", "dev");

	protected Connection myConn;

	public SqlGisDboBean(){}

	public void makeConnection() throws Exception{
		Class.forName(myOracleDriver);
		myConn = DriverManager.getConnection(myURL, myusername, mypassword);
	}

	public abstract void cleanup() throws Exception;

	public void takeDown() throws Exception{
		cleanup();
		myConn.close();
	}
}
	
			
		