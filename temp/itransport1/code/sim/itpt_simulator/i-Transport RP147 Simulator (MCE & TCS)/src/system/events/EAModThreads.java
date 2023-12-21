/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.events;

import itransportEA.*;
import java.util.Random;
import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import system.database.dbInstance;
import system.database.getEADBInfo;

/**
 *
 * @author harvy
 */
public class EAModThreads {
    
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");
    
    public static void set_VMS_Msg_Update(final RemoteCtrlData getData, 
            final String execID, final String commID){
      new Thread(new Runnable() {
          @Override
        public void run() {

            Console.writeLogInfo(getData.equipID);
              
            Any anyRemotePage = ORB.init().create_any();
            
            Random random = new Random();
            
            VMSMsgData vmsMsgData = new VMSMsgData();
            
            EAMsgPageData eaMsgData = EAMsgPageDataHelper.extract(getData.cmdvalue);
            
            EAMsgPageDataHelper.insert(anyRemotePage, eaMsgData);
            
            try {

                if (getData.equipID.trim().contains("RVMS")||getData.equipID.trim().contains("CVMS")){
                    
                    vmsMsgData.categoryID = Short.parseShort(String.valueOf(random.nextInt((11))));
                    vmsMsgData.corridorCode = getData.equipID.substring(5, 7);
                    vmsMsgData.equipType = getData.equipType;
                    vmsMsgData.inhibition = Byte.parseByte(String.valueOf(random.nextInt(1)));
                    vmsMsgData.equipID = getData.equipID;
                    vmsMsgData.lastUpdateTime = (new java.util.Date().getTime());
                    vmsMsgData.page = anyRemotePage;

                    dbInstance.InsertOracleData(getEADBInfo.insertEAMsgPage(vmsMsgData));
                    
                }else if (getData.equipID.trim().contains("VMS1")||getData.equipID.trim().contains("VMS2")){

                    vmsMsgData.categoryID = Short.parseShort(String.valueOf(random.nextInt((11))));
                    vmsMsgData.corridorCode = getData.equipID.substring(3, 4);
                    vmsMsgData.equipType = getData.equipType;
                    vmsMsgData.inhibition = Byte.parseByte(String.valueOf(random.nextInt(1)));
                    vmsMsgData.equipID = getData.equipID;
                    vmsMsgData.lastUpdateTime = (new java.util.Date().getTime());
                    vmsMsgData.page = anyRemotePage;
                    
                    dbInstance.InsertOracleData(getEADBInfo.insertPGSMsgPage(vmsMsgData));

                }
                
                dbInstance.InsertOracleData(getEADBInfo.insertVMSMessage(vmsMsgData));
                                
                EAClientAPI.send_RemoteCtrl_Resp(execID, commID, 0);
                EAClientAPI.send_VMSMessage_Update(getData.equipType, getData.equipID, vmsMsgData);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
      }).start();
    }
    
    
    public static void set_Equipment_Status_Update(final RemoteCtrlData getData, 
            final String execID, final String commID){
      new Thread(new Runnable() {
          @Override
        public void run() {
            try {
                DimLvl dimStruct = null;
                               
                dimStruct = DimLvlHelper.extract(getData.cmdvalue);

                EquipStatusData equipDimLevel = new EquipStatusData();

                equipDimLevel.detTime = (new java.util.Date().getTime());
                equipDimLevel.equipID = getData.equipID;
                equipDimLevel.equipType = getData.equipType;

                if (getData.equipID.trim().contains("RVMS")||getData.equipID.trim().contains("CVMS")){
                        equipDimLevel.statusCode = "dimLevel";
                }else if (getData.equipID.trim().contains("VMS1")||getData.equipID.trim().contains("VMS2")){
                        equipDimLevel.statusCode = "brightLevel";
                }

                equipDimLevel.statusValue = dimStruct.dimLevel;

                EquipStatusData equipDimMode = new EquipStatusData();

                equipDimMode.detTime = (new java.util.Date().getTime());
                equipDimMode.equipID = getData.equipID;
                equipDimMode.equipType = getData.equipType;
                equipDimMode.statusCode = "dimMode";
                equipDimMode.statusValue = dimStruct.dimMode;

                java.util.List<EquipStatusData> lstEquipmentStatus = new java.util.LinkedList<EquipStatusData>();

                lstEquipmentStatus.add(equipDimLevel);
                lstEquipmentStatus.add(equipDimMode);

                EquipStatusData[] getEquipStatusRecords = ((itransportEA.EquipStatusData[])
                                            lstEquipmentStatus.toArray(
                                            (new itransportEA.EquipStatusData[0])));

                EAClientAPI.send_RemoteCtrl_Resp( execID, commID, 0);
                EAClientAPI.send_Equip_Status(getEquipStatusRecords);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
      }).start();
    }
    
}
