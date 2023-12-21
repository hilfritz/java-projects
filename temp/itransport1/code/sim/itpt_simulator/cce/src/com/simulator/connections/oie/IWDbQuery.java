/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.simulator.connections.oie;

import itransport.Itpt_IR;
import itransport.structIPCmd;

/**
 *
 * @author qtp_alm
 */
public class IWDbQuery {
    
    public static String insertIR(Itpt_IR irData){
        
        String dbStatment = "INSERT INTO IW_IR(INCIDENTID, DIRECTION, ROADNAME, UPPOINT, DNPOINT,"+
                "LOCATIONDETAIL,CONGSTATUS, CONGENDPOINTKM, STATE, STARTDATETIME, ENDDATETIME,"
                + "CONGSTARTDATETIME, CONGENDDATETIME, EXTINCIDENTID, LOCATIONTYPE, LOCATIONCODE,"
                + "LANEBLOCKAGE, UPNODE, DNNODE, UPNODEDESC, INCIDENTTYPE, DNNODEDESC)  VALUES('"
                +irData.irmain.IR_ID+"','"+irData.irmain.DIR+"','"+irData.irmain.ROAD_NAME+"','"+irData.irmain.UP_POINT
                +"','"+irData.irmain.DN_POINT+"','"+irData.irmain.LOC_DETAIL+"','"+irData.irmain.CONGT_STATUS
                +"','"+irData.irmain.Q_END_POINT+"','"+irData.irmain.VERI_STATE+"','"+irData.irmain.START_TIME
                +"','"+irData.irmain.END_TIME+"','"+irData.irmain.CONGT_START_TIME+"','"+irData.irmain.CONGT_END_TIME
                +"','"+irData.irmain.ELS_ID1+"','"+irData.irmain.LOC_TYPE+"','"+irData.irmain.LOC_CODE
                +"','"+irData.irmain.LANE_BLOCKAGE+"','"+irData.irmain.UP_NODE_ID
                +"','"+irData.irmain.DN_NODE_ID+"','"+irData.irmain.UP_NODE_DESC
                +"','"+irData.irmain.TYPE+"','"+irData.irmain.DN_NODE_DESC+"')";
                    
        return dbStatment;
        
    }
    
    public static String insertIP(structIPCmd ipData, long irId, int ipId, int glideFlag, String irStatus){
        
        String dbStatment = "INSERT INTO IW_IP (IR_ID, CMD_ID, SYS_ID, EQT_CTRL_TYPE, EQT_SITE_ID,"+
                "CMD_PARAMETER_LIST, EQT_OPE_STATUS, EQT_TAGGING_STATUS, CMD_STATUS, ACK, IP_ID, GLIDE_FLAG, IPSTATUS) VALUES('"
                +String.valueOf(irId)+"','"+ipData.cmd_id+"','"+ipData.sys_id+"','"+ipData.eqt_ctrl_type
                +"','"+ipData.eqt_site_id+"','"+ipData.cmd_parameter_list+"','"+ipData.eqt_ope_status
                +"','"+ipData.eqt_tagging_status+"','"+ipData.cmd_status+"','"+ipData.ack+"','"+ipId+"','"+glideFlag+"','"+irStatus+"')";
        
        return dbStatment;
        
    }
    
    public static String insertIPChannel(structIPCmd ipData, long irId, int ipId, int glideFlag){
        
        String dbStatment = "INSERT INTO IW_IP_CHANNEL (IR_ID, CMD_ID, SYS_ID, EQT_CTRL_TYPE, EQT_SITE_ID,"+
                "CMD_PARAMETER_LIST,EQT_OPE_STATUS, EQT_TAGGING_STATUS, CMD_STATUS, ACK, IP_ID, GLIDE_FLAG)  VALUES('"
                +String.valueOf(irId)+"','"+ipData.cmd_id+"','"+ipData.sys_id+"','"+ipData.eqt_ctrl_type
                +"','"+ipData.eqt_site_id+"','"+ipData.cmd_parameter_list+"','"+ipData.eqt_ope_status
                +"','"+ipData.eqt_tagging_status+"','"+ipData.cmd_status+"','"+ipData.ack+"','"+ipId+"','"+glideFlag+"')";
        
        return dbStatment;
        
    }
}
