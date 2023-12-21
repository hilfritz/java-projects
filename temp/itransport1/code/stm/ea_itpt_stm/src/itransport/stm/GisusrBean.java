package itransport.stm;

import java.sql.*;

import java.io.*;

import itransport.stm.*;

public class GisusrBean extends SqlGisDboBean {

    ResultSet rs = null;
    Statement stmt = null;
    PreparedStatement ps = null;
    CallableStatement cs = null;
    String sql;

    public GisusrBean() {
        super();
    }

    public void setSQLQuery(String mysqlquery) {
        this.sql = mysqlquery;
    }

    public String getSQLQuery() {
        return sql;
    }

    public boolean checkStatement() throws Exception {
        stmt = myConn.createStatement();
        return (stmt != null);
    }

    public boolean RunQuery() throws Exception {
        rs = stmt.executeQuery(sql);
        return (rs != null);
    }

    public PreparedStatement getps(String sqlstatement) throws Exception {

        ps = myConn.prepareStatement(sqlstatement);
        return ps;
    }

    public boolean checkCallStatement(String callstmt) throws Exception {
        cs = myConn.prepareCall(callstmt);
        return (cs != null);
    }

    public CallableStatement getcs() {
        return cs;
    }

    public ResultSet getResultSet() {
        return rs;
    }

    public boolean getNextRec() throws Exception {
        return rs.next();
    }

    public String getStrColumn(String inCol) throws Exception {
        return rs.getString(inCol);
    }

    public int getIntColumn(String inCol) throws Exception {
        return rs.getInt(inCol);
    }

    public int getInt(int count) throws Exception {
        return rs.getInt(count);
    }

    public Timestamp getTimestampColumn(String inCol) throws Exception {
        return rs.getTimestamp(inCol);
    }

    public void cleanup() throws Exception {
        stmt.close();
    }


}
