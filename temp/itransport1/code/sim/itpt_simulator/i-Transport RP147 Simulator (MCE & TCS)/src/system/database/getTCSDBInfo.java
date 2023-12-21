/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.database;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author harvy
 */
public class getTCSDBInfo {
    
        public static String getTCSConfigIP(){

            List<String> getListData = new LinkedList<String>();
            
            try{
                dbInstance.objInitOracleConn_.setAutoCommit(false);

                Statement stmt = dbInstance.objInitOracleConn_.createStatement();
                ResultSet result = 
                stmt.executeQuery("SELECT DISTINCT NAMESERVERADDRESS "
                        + "FROM CONFIGURATIONS "
                        + "WHERE IDCONFIGS=(SELECT DISTINCT IDPROJECT "
                        + "FROM PROJECTS WHERE PROJECTNAME='TCS')");

                while (result.next()){
                      getListData.add(result.getString(1));
                }

                stmt.close();
                
                String[] allEqt = ((String[])getListData.toArray((new String[0])));
                
                return allEqt[0];
                
            }catch(Exception ex){
                ex.printStackTrace();
                throw new UnsupportedOperationException("Not supported yet.");
            }
        }
    
        public static int getTCSConfigPort(){

            List<String> getListData = new LinkedList<String>();
            
            try{
                dbInstance.objInitOracleConn_.setAutoCommit(false);

                Statement stmt = dbInstance.objInitOracleConn_.createStatement();
                ResultSet result = 
                stmt.executeQuery("SELECT DISTINCT NAMESERVERPORT "
                        + "FROM CONFIGURATIONS "
                        + "WHERE IDCONFIGS=(SELECT DISTINCT IDPROJECT "
                        + "FROM PROJECTS WHERE PROJECTNAME='TCS')");

                while (result.next()){
                      getListData.add(result.getString(1));
                }

                stmt.close();
                
                String[] allEqt = ((String[])getListData.toArray((new String[0])));
                
                return Integer.parseInt(allEqt[0]);
                
            }catch(Exception ex){
                ex.printStackTrace();
                throw new UnsupportedOperationException("Not supported yet.");
            }
        }
        
}
