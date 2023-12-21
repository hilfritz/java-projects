package itransport.stm;

import java.sql.*;

import java.io.*;

import itransport.stm.*;

public abstract class SqlDboBean {
    private String myOracleDriver = SMconstant.ORACLE_DRIVER;
    private String myURL = SMconstant.ORACLE_URL;
    private String myusername = SMconstant.ORACLE_DBO_USERNAME;
    private String mypassword = SMconstant.ORACLE_DBO_PASSWORD;

    //Connection myConn = DriverManager.getConnection(url, "dev", "dev");

    protected Connection myConn;

    public SqlDboBean() {
    }

    public void makeConnection() throws Exception {
        Class.forName(myOracleDriver);
        myConn = DriverManager.getConnection(myURL, myusername, mypassword);
    }

    public abstract void cleanup() throws Exception;

    public void takeDown() throws Exception {
        if (myConn != null) {
            myConn.close();
            myConn = null;
        }
    }

    public void setAutoCommit(boolean commitFlag) throws Exception {
        if (myConn != null)
            myConn.setAutoCommit(commitFlag);
    }

    public void Commit() throws Exception {
        if (myConn != null)
            myConn.commit();
    }

    public void RollBack() throws Exception {
        if (myConn != null)
            myConn.rollback();
    }
}
