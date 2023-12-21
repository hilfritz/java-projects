package TrafManage;

import java.sql.*;

import java.io.*;

import TrafManage.*;

public class smDboBean extends sqlDboBean {

    String siteID;
    ResultSet myResultSet = null;
    Statement stmt = null;
    PreparedStatement ps = null;
    String myPhaseSQLQuery;

    public smDboBean() {
        super();
    }

    public PreparedStatement getps(String sqlstatement) throws Exception {

        ps = myConn.prepareStatement(sqlstatement);
        return ps;
    }

    public boolean getNextPhase() throws Exception {
        return myResultSet.next();
    }

    public String getColumn(String inCol) throws Exception {
        return myResultSet.getString(inCol);
    }

    public int getIntColumn(String inCol) throws Exception {
        return myResultSet.getInt(inCol);
    }

    public Timestamp getTimestampColumn(String inCol) throws Exception {
        return myResultSet.getTimestamp(inCol);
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
