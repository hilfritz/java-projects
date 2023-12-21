/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This contains the code for the all corba sessions
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2012
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           20/09/2013      Code refactoring for all modules
 * HLT           20/5/2014       ID#0001: Insert termination of engine func.
 *
 ***************************************************************************/

package com.simulator.api;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.log4j.Logger;
import system.properties.GlobalVariable;

/**
 *
 * @author htorres
 */
public class CorbaSessions {
    
    private static boolean THREAD_1_MIN;
    private static boolean THREAD_5_MIN;
    private static boolean THREAD_10_SEC;
    
    private static long EA_CLIENT_ID;
    private static long EA_SERVER_ID;
    
    private static long EMAS_CLIENT_ID;
    private static long EMAS_SERVER_ID;
    
    private static long ST_CLIENT_ID;
    private static long ST_SERVER_ID;
    
    private static long ITPMS_CLIENT_ID;
    private static long ITPMS_SERVER_ID;
    
    private static long KPE_CLIENT_ID;
    private static long KPE_SERVER_ID;
    
    private static short ITPT_EA_MODE;
    private static short ITPT_ST_MODE;
    
    private static boolean EA_SESSION;
    private static boolean ST_SESSION;
    private static boolean KPE_SESSION;
    
    private final static Logger log = 
            Logger.getLogger(CorbaSessions.class.getName());
    
    public CorbaSessions(){
        log.info("Initializing Corba Sessions");
    }
    
    /**
     * Gets i-transport Mode
     * @return ITPT_MODE
     */
    public short getITPT_EA_MODE() {
        return ITPT_EA_MODE;
    }

    /**
     * Sets i-transport Mode
     * @param ITPT_MODE
     */
    public void setITPT_EA_MODE(short ITPT_MODE) {
        CorbaSessions.ITPT_EA_MODE = ITPT_MODE;
    }
    
    /**
     * Gets i-transport Mode
     * @return ITPT_MODE
     */
    public short getITPT_ST_MODE() {
        return ITPT_ST_MODE;
    }

    /**
     * Sets i-transport Mode
     * @param ITPT_MODE
     */
    public void setITPT_ST_MODE(short ITPT_MODE) {
        CorbaSessions.ITPT_ST_MODE = ITPT_MODE;
    }
    
    /**
     * Gets EA Client ID
     * @return EA Server ID
     */
    public long getEA_CLIENT_ID() {
        return EA_CLIENT_ID;
    }
    
    /**
     * Sets EA Client ID
     * @param EA_CLIENT_ID
     */
    public void setEA_CLIENT_ID(long EA_CLIENT_ID) {
        CorbaSessions.EA_CLIENT_ID = EA_CLIENT_ID;
    }

    /**
     * Get System Settings
     * @param settingName
     * @return Setting Value
     * @throws SQLException 
     */
    public String get_SYSTEM_SETTINGS(String settingName) throws SQLException {
        PreparedStatement updateStatement = 
                GlobalVariable.ORA_CONN.prepareStatement(
                        GlobalVariable.APP_PROPS.getValue("SYSTEM_SETTINGS"));
        
        updateStatement.setString(1,settingName);
        
        ResultSet getResult = updateStatement.executeQuery();

        while (getResult.next()) {
            return getResult.getString("SETTINGVALUE");
        }
        updateStatement.close();
        return null;
    }

    /**
     * Set System Settings
     * @param settingName
     * @param settingValue
     * @throws SQLException 
     */
    public void set_SYSTEM_SETTINGS(String settingName, String settingValue)
            throws SQLException {
        PreparedStatement updateStatement = 
            GlobalVariable.ORA_CONN.prepareStatement(
                    GlobalVariable.APP_PROPS.getValue("UPDATE_SYSTEM_SETTINGS"));
        
        updateStatement.setString(1,settingValue);
        updateStatement.setString(2,settingName);
        
        updateStatement.executeUpdate();
        updateStatement.close();
    }
    
    /**
     * Tagged equipment
     * @param equipId
     * @param tag 
     * @throws java.sql.SQLException 
     */
    public void set_EQUIP_TAGGING(String equipId, short tag) 
            throws SQLException{
        
        PreparedStatement updateStatement = 
            GlobalVariable.ORA_CONN.prepareStatement(
                    GlobalVariable.APP_PROPS.getValue("UPDATE_TAGGING"));
        
        updateStatement.setString(1,equipId);
        updateStatement.setInt(2,tag);
        
        updateStatement.executeUpdate();
        updateStatement.close();
    }
    
    /**
     * Update label 
     * @param labeltypeid
     * @param labeltype
     * @param displayseq
     * @param labelcategory
     * @throws java.sql.SQLException 
     */
    public void set_LABEL_UPDATE(Short labeltypeid,String labeltype,
            Short displayseq,Short labelcategory)throws SQLException{
        PreparedStatement deleteStatement = 
            GlobalVariable.ORA_CONN.prepareStatement(
                    GlobalVariable.APP_PROPS.getValue("DELETE_LABEL"));
        deleteStatement.executeUpdate();
                
        PreparedStatement updateStatement = 
            GlobalVariable.ORA_CONN.prepareStatement(
                    GlobalVariable.APP_PROPS.getValue("INSERT_LABEL"));
        
        updateStatement.setShort(1,labeltypeid);
        updateStatement.setString(2,labeltype);
        updateStatement.setShort(2,displayseq);
        updateStatement.setShort(2,labelcategory);
        updateStatement.executeUpdate();
        updateStatement.close();
    }
    
    /**
     * Deletes the VMS Category
     * @param categoryId 
     * @throws java.sql.SQLException 
     */
    public void set_VMS_CAT_DELETE(Short categoryId) throws SQLException{
        PreparedStatement deleteStatement = 
            GlobalVariable.ORA_CONN.prepareStatement(
                    GlobalVariable.APP_PROPS.getValue("DELETE_VMS_CATEGORY"));
        deleteStatement.executeUpdate();
        deleteStatement.close();
    }
    
    /**
     * Updates the VMS Category
     * @param categoryId
     * @param categoryName 
     * @throws java.sql.SQLException 
     */
    public void set_VMS_CAT_UPDATE(Short categoryId,String categoryName) 
            throws SQLException{
        PreparedStatement deleteStatement = 
            GlobalVariable.ORA_CONN.prepareStatement(
                    GlobalVariable.APP_PROPS.getValue("DELETE_VMS_CATEGORY"));
        deleteStatement.executeUpdate();
                
        PreparedStatement updateStatement = 
            GlobalVariable.ORA_CONN.prepareStatement(
                    GlobalVariable.APP_PROPS.getValue("INSERT_VMS_CATEGORY"));
        
        updateStatement.setString(1,String.valueOf(categoryId));
        updateStatement.setString(2,categoryName);
        updateStatement.executeUpdate();
        updateStatement.close();
    }
    
    /**
     * Inserts the VMS Category
     * @param categoryId
     * @param categoryName 
     * @throws java.sql.SQLException 
     */
    public void set_VMS_CAT_INSERT(Short categoryId,String categoryName) 
            throws SQLException{
        PreparedStatement updateStatement = 
            GlobalVariable.ORA_CONN.prepareStatement(
                    GlobalVariable.APP_PROPS.getValue("INSERT_VMS_CATEGORY"));
        
        updateStatement.setString(1,String.valueOf(categoryId));
        updateStatement.setString(2,categoryName);
        updateStatement.executeUpdate();
        updateStatement.close();
    }
    

    /**
     * Gets EA Server ID
     * @return EA Server ID
     */
    public long getEA_SERVER_ID() {
        return EA_SERVER_ID;
    }

    /**
     * Sets EA Server ID
     * @param EA_SERVER_ID 
     */
    public void setEA_SERVER_ID(long EA_SERVER_ID) {
        CorbaSessions.EA_SERVER_ID = EA_SERVER_ID;
    }

    /**
     * Check if thread is running
     * @return Status
     */
    public boolean isTHREAD_1_MIN() {
        return THREAD_1_MIN;
    }
    
    /**
     * Set thread flag
     * @param THREAD_1_MIN
     */
    public void setTHREAD_1_MIN(boolean THREAD_1_MIN) {
        CorbaSessions.THREAD_1_MIN = THREAD_1_MIN;
    }
    
    /**
     * Check if thread is running
     * @return Status
     */
    public boolean isTHREAD_5_MIN() {
        return THREAD_5_MIN;
    }

    /**
     * Set thread flag
     * @param THREAD_5_MIN
     */
    public void setTHREAD_5_MIN(boolean THREAD_5_MIN) {
        CorbaSessions.THREAD_5_MIN = THREAD_5_MIN;
    }
    
    /**
     * Check if thread is running
     * @return Status
     */
    public boolean isTHREAD_10_SEC() {
        return THREAD_10_SEC;
    }

    /**
     * Set thread flag
     * @param THREAD_10_SEC
     */
    public void setTHREAD_10_SEC(boolean THREAD_10_SEC) {
        CorbaSessions.THREAD_10_SEC = THREAD_10_SEC;
    }
    
    /**
     * Checks EA Session
     * @return Session Status
     */
    public boolean isEA_SESSION() {
        return EA_SESSION;
    }
    
    /**
     * Checks ST Session
     * @return Session Status
     */
    public boolean isST_SESSION() {
        return ST_SESSION;
    }
    
    /**
     * Checks KPE Session
     * @return Session Status
     */
    public boolean isKPE_SESSION() {
        return KPE_SESSION;
    }

    /**
     * Set EA Session
     * @param EA_SESSION 
     */
    public void setEA_SESSION(boolean EA_SESSION) {
        CorbaSessions.EA_SESSION = EA_SESSION;
        
        // ID#0001
        if(!EA_SESSION){
            com.simulator.connections.ea.Corba.terminateEngine();
        }
    }
    
    /**
     * Set ST Session
     * @param ST_SESSION 
     */
    public void setST_SESSION(boolean ST_SESSION) {
        CorbaSessions.ST_SESSION = ST_SESSION;
                
        // ID#0001
        if(!ST_SESSION){
            com.simulator.connections.st.Corba.terminateEngine();
        }
    }
        
    /**
     * Set KPE Session
     * @param KPE_SESSION 
     */
    public void setKPE_SESSION(boolean KPE_SESSION) {
        CorbaSessions.KPE_SESSION = KPE_SESSION;
                
        // ID#0001
        if(!ST_SESSION){
            com.simulator.connections.kpe.Corba.terminateEngine();
        }
    }
    public long getEMAS_CLIENT_ID() {
        return EMAS_CLIENT_ID;
    }

    public void setEMAS_CLIENT_ID(long EMAS_CLIENT_ID) {
        CorbaSessions.EMAS_CLIENT_ID = EMAS_CLIENT_ID;
    }

    public long getEMAS_SERVER_ID() {
        return EMAS_SERVER_ID;
    }

    public void setEMAS_SERVER_ID(long EMAS_SERVER_ID) {
        CorbaSessions.EMAS_SERVER_ID = EMAS_SERVER_ID;
    }

    /**
     * GetST client id
     * @return 
     */
    public long getST_CLIENT_ID() {
        return ST_CLIENT_ID;
    }

    public void setST_CLIENT_ID(long ST_CLIENT_ID) {
        CorbaSessions.ST_CLIENT_ID = ST_CLIENT_ID;
    }

    public long getST_SERVER_ID() {
        return ST_SERVER_ID;
    }

    public void setST_SERVER_ID(long ST_SERVER_ID) {
        CorbaSessions.ST_SERVER_ID = ST_SERVER_ID;
    }

    public long getITPMS_CLIENT_ID() {
        return ITPMS_CLIENT_ID;
    }

    public void setITPMS_CLIENT_ID(long ITPMS_CLIENT_ID) {
        CorbaSessions.ITPMS_CLIENT_ID = ITPMS_CLIENT_ID;
    }

    public long getITPMS_SERVER_ID() {
        return ITPMS_SERVER_ID;
    }

    public void setITPMS_SERVER_ID(long ITPMS_SERVER_ID) {
        CorbaSessions.ITPMS_SERVER_ID = ITPMS_SERVER_ID;
    }

    public long getKPE_CLIENT_ID() {
        return KPE_CLIENT_ID;
    }

    public void setKPE_CLIENT_ID(long KPE_CLIENT_ID) {
        CorbaSessions.KPE_CLIENT_ID = KPE_CLIENT_ID;
    }

    public long getKPE_SERVER_ID() {
        return KPE_SERVER_ID;
    }

    public void setKPE_SERVER_ID(long KPE_SERVER_ID) {
        CorbaSessions.KPE_SERVER_ID = KPE_SERVER_ID;
    }

}
