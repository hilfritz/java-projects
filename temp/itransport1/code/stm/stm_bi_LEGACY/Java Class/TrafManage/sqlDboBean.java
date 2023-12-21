package TrafManage;

import java.sql.*;

import java.io.*;

public abstract class sqlDboBean {
    private String myOracleDriver = "oracle.jdbc.driver.OracleDriver";
    private String myURL = "jdbc:oracle:thin:@10.66.66.12:1521:TT0103";

    //Connection myConn = DriverManager.getConnection(url, "dev", "dev");

    protected Connection myConn;

    public sqlDboBean() {
    }

    public void makeConnection() throws Exception {
        Class.forName(myOracleDriver);
        myConn = DriverManager.getConnection(myURL, "dbo", "dbo");
    }

    public abstract void cleanup() throws Exception;

    public void takeDown() throws Exception {
        cleanup();
        myConn.close();
    }
}
