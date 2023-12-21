/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Creates database sub structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           9/4/2013        Enhanced structure
 *
 ***************************************************************************/

package com.simulator.base;

import system.properties.DatabaseProperties;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import oracle.jdbc.OracleDriver;
import org.apache.log4j.Logger;

/**
 * @author Harvy Torres Torres
 * @version 0.1
 * @history
 *
 */
public class DatabaseImplement {

    private static DatabaseStruct oracleConn = null;

    private static DatabaseStruct mysqlConn = null;

    private static final Logger log =
                    Logger.getLogger(DatabaseImplement.class.getName());

    public enum DBType {ALL, ORACLE, MYSQL};
    
    /**
     * Initialize Oracle and MySQL DB Instance 
     */
    public DatabaseImplement(){
        log.info("Starting all databases...");
    }
    
    public void initDatabase() throws ClassNotFoundException, SQLException{
        initOracle();
        
        initMySql();
    }

    /**
     * Establish Oracle Connection
     * @throws java.lang.ClassNotFoundException
     * @throws java.sql.SQLException
     */
    public void initOracle() 
            throws ClassNotFoundException, SQLException{
        oracleConn = new DatabaseStruct(
                        DatabaseProperties.getDbOracleUrlValue(),
                        DatabaseProperties.getDbOracleUserIdValue(),
                        DatabaseProperties.getDbOracleUserPwdValue(),
                        "oracle.jdbc.driver.OracleDriver", new OracleDriver());

        oracleConn.initConnection();

        log.info("Oracle Connection Established...");
        
        log.debug("Oracle Connection Details: "+oracleConn.toString());
    }

    /**
     * Establish MySQL Connection
     * @throws java.lang.ClassNotFoundException
     * @throws java.sql.SQLException
     */
    public void initMySql() throws ClassNotFoundException, SQLException{
        mysqlConn = new DatabaseStruct(
                        DatabaseProperties.getDbMySqlUrlValue(),
                        DatabaseProperties.getDbMySqlUserIdValue(),
                        DatabaseProperties.getDbMySqlUserPwdValue(),
                        "com.mysql.jdbc.Driver", new OracleDriver());

        mysqlConn.initConnection();

        log.info("MySQL Connection Established...");
                                            
        log.debug("MySQL Connection Details: "+mysqlConn.toString());
    }
    
    /**
     * Gets Oracle Connection
     * @return Connection
     */
    public Connection getOracleConnection(){
        return oracleConn.getConnection();
    }
    
    /**
     * Gets MySql Connection
     * @return Connection
     */
    public Connection getMySqlConnection(){
        return mysqlConn.getConnection();
    }
    
    /**
     * Terminates Oracle connection
     * @throws java.sql.SQLException
     */
    public void terminateOracleConnection() throws SQLException{
        oracleConn.terminateConnection();
    }

    /**
     * Terminates MySQL connection
     * @throws java.sql.SQLException
     */
    public void terminateMySQLConnection() throws SQLException{
        mysqlConn.terminateConnection();
    }
    
    /**
     * Gets query either in MySQL or Oracle
     * @param query
     * @param getType
     * @return 
     */
    public String[] getData(String query, DBType getType) {
        if(getType == DBType.ORACLE){
            return oracleConn.retrieveData(query);
        }else{
            return mysqlConn.retrieveData(query);
        }
    }

    public List<HashMap<String, Object>> getList(String query,DBType getType) {
        if(getType == DBType.ORACLE){
            return oracleConn.retrieveAllData(query);
        }else{
            return mysqlConn.retrieveAllData(query);
        }
    }

    public void execQuery(String query, DBType getType) throws SQLException{
        if(getType == DBType.ORACLE){
            oracleConn.executeCommand(query);
        }else{
            mysqlConn.executeCommand(query);
        }
    }

}
