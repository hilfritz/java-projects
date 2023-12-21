package TrafManage;

import java.sql.*;

import java.io.*;

import TrafManage.*;

public class PhaseBean extends sqlBean {

    String siteID;
    ResultSet myResultSet = null;
    Statement stmt = null;
    String myPhaseSQLQuery;

    public PhaseBean() {
        super();
    }

    public boolean getNextPhase() throws Exception {
        return myResultSet.next();
    }

    public String getColumn(String inCol) throws Exception {
        return myResultSet.getString(inCol);
    }

    public boolean getPhase() throws Exception {
        String myQuery = myPhaseSQLQuery;
        stmt = myConn.createStatement();
        myResultSet = stmt.executeQuery(myQuery);
        return (myResultSet != null);
    }

    public void cleanup() throws Exception {
        stmt.close();
    }

    public void setsiteID(String siteID) {
        this.siteID = siteID;
    }

    public void setmyPhaseSQLQuery(String mysqlquery) {
        this.myPhaseSQLQuery = mysqlquery;
    }

    public String getsiteID() {
        return siteID;
    }

    public String getmyPhaseSQLQuery() {
        return myPhaseSQLQuery;
    }
}
