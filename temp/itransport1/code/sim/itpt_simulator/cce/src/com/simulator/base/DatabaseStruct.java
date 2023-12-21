/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Creates database main structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           9/4/2013        Enhanced structure
 *
 ***************************************************************************/
package com.simulator.base;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * @author Harvy Torres
 *
 */
public class DatabaseStruct{

    private final String urlProp;
    private final String idProp;
    private final String pwdProp;
    private final String className;
    private final Driver dbDriver;
    private Connection dbConnection;

    /**
     * Database structure
     * @param urlProperty
     * @param idProperty
     * @param pwdProperty
     * @param dbClassName
     * @param objDriver 
     */
    public DatabaseStruct(String urlProperty,String idProperty,
                    String pwdProperty,String dbClassName, 
                    Object objDriver){
        this.urlProp = urlProperty;
        this.idProp = idProperty;
        this.pwdProp = pwdProperty;
        this.className = dbClassName;
        this.dbDriver = (Driver) objDriver;
    }

    /**
     * Initializes database connectivity
     * @throws java.lang.ClassNotFoundException
     * @throws java.sql.SQLException
     */
    public void initConnection() throws ClassNotFoundException, SQLException{

        /* Class name for the JDBC Driver */
        Class.forName(className);

        DriverManager.registerDriver(dbDriver);

        /* Initialize the Oracle Driver */
        this.dbConnection = DriverManager.getConnection(urlProp,idProp,pwdProp);
    }

    /**
     * Terminates database connectivity
     * @throws java.sql.SQLException
     */
    public void terminateConnection() throws SQLException{
        dbConnection.close();
    }
    
    /**
     * Gets the DB Connection
     * @return 
     */
    public Connection getConnection(){
        return this.dbConnection;
    }

    /**
     * Retrieve information from a table in a database
     * @param query
     * @return 
     */
    public String[] retrieveData(String query){
        /* No need to commit since it sends query */
        try {
            dbConnection.setAutoCommit(false);

            Statement objStatement = dbConnection.createStatement();

            /* Execute the statement based from the query string */
            ResultSet objResults = objStatement.executeQuery(query);

            List<String> fetchLists = new ArrayList<String>();

            /* Retrieve the data inside by adding to the list */
            while (objResults.next()) {
                    fetchLists.add(objResults.getString(1));
            }

            /* Storing inside the Array String */
            String[] arrString = (String[])fetchLists.toArray(new String[fetchLists.size()]);

            Arrays.sort(arrString);

            /* Terminates the Session */
            objStatement.close();

            return arrString;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Retrieves all information from a table in a database
     * @param query
     * @return 
     */
    public List<HashMap<String, Object>> retrieveAllData(String query) {

        /* No need to commit since it sends query */
        try {
            dbConnection.setAutoCommit(false);

            Statement objStatement = dbConnection.createStatement();

            /* Execute the statement based from the query string */
            ResultSet objResults = objStatement.executeQuery(query);

            ResultSetMetaData md = objResults.getMetaData();

            int columns = md.getColumnCount();

            ArrayList<HashMap<String, Object>> list = 
                    new ArrayList<HashMap<String, Object>>();

            /* Retrieve the data inside by adding to the list */
            while (objResults.next()) {

                HashMap<String, Object> row = 
                        new HashMap<String, Object>(columns);

                for(int i=1; i<columns; ++i){
                        row.put(String.valueOf(i), objResults.getObject(i));
                }

                list.add(row);
            }

            /* Terminates the Session */
            objStatement.close();

            return list;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Executes command such as insert, update or delete
     * @param query 
     * @throws java.sql.SQLException 
     */
    public void executeCommand(String query) throws SQLException{

        dbConnection.setAutoCommit(false);

        Statement objStatement = dbConnection.createStatement();
        
        objStatement.executeQuery(query);

        objStatement.execute("COMMIT");

        objStatement.close();

    }
}
