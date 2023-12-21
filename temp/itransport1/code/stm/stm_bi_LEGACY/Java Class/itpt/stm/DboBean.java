package itpt.stm;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;

import itpt.stm.SqlDboBean;

public class DboBean extends SqlDboBean 
{
    ResultSet rs = null;
    Statement stmt = null;
    PreparedStatement ps = null;
    CallableStatement cs = null;
    String sql;

    public DboBean() {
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

    public boolean RunUpdate() throws Exception {
        int ret = stmt.executeUpdate(sql);
        return (ret > 0);
    }


    public PreparedStatement getps(String sqlstatement) throws Exception {
        if (myConn != null) {
            ps = myConn.prepareStatement(sqlstatement);
            return ps;
        }
        return null;
    }

    public boolean checkCallStatement(String callstmt) throws Exception {
        if (myConn != null)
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
        if (rs != null)
            return rs.getString(inCol);
        else
            throw new Exception("ResultSet is null");
    }

    public int getIntColumn(String inCol) throws Exception 
    {
        if (rs != null)
            return rs.getInt(inCol);
        else
            throw new Exception("ResultSet is null");
    }

    public int getInt(int count) throws Exception {
        if (rs != null)
            return rs.getInt(count);
        else
            throw new Exception("ResultSet is null");
    }

    public Timestamp getTimestampColumn(String inCol) throws Exception 
    {
        return rs.getTimestamp(inCol);
    }

    public void cleanup() throws Exception 
    {
        if (stmt != null) {
            stmt.close();
            stmt = null;
        }
        if (ps != null) {
            ps.close();
            ps = null;
        }
        if (rs != null) {
            rs.close();
            rs = null;
        }
    }

    public void close() throws Exception {
        this.cleanup();
        this.takeDown();
    }


}
