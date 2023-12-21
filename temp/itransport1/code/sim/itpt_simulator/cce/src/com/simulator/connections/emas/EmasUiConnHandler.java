package com.simulator.connections.emas;

import com.simulator.base.DatabaseImplement;
import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;


public class EmasUiConnHandler {

    private static Logger logger = Logger.getLogger("Emas");

    private static DatabaseImplement db = new DatabaseImplement();

    /**
     * Get all traffic equipments from the database
     * @return
     * @throws Exception
     */
    public static String Emas_Get_All_Pmcs_Equipments() throws Exception{
        String getAllEquipments = "";

        List<HashMap<String, Object>> getEquip = db.
                        getList("SELECT * FROM EMAS_EQUIPMENTS WHERE EQUIP_TYPE IN " +
                                        "('PMCS','NMS','LUS') ORDER BY EQUIPID ASC",
                                DatabaseImplement.DBType.ORACLE);

        for(HashMap<?, ?> getEachData:getEquip){

                if(getAllEquipments == ""){
                        getAllEquipments = (String) getEachData.get("1")+"/"+
                                                                        (String) getEachData.get("2");
                }else{
                        getAllEquipments = getAllEquipments + "," +
                                                                        (String) getEachData.get("1")+"/"+
                                                                        (String) getEachData.get("2");
                }
        }

        logger.info("Emas_Get_All_Pmcs_Equipments Success!");

        return getAllEquipments;
    }

    /**
     * Get all traffic equipments from the database
     * @return
     * @throws Exception
     */
    public static String Emas_Get_All_Traff_Equipments() throws Exception{
        String getAllEquipments = "";

        List<HashMap<String, Object>> getEquip = db.
                        getList("SELECT * FROM EMAS_EQUIPMENTS WHERE EQUIP_TYPE IN " +
                                        "('TMD','TTD','TSD','TED','TID','TIP','TIC','TEP','TTP','TSP') ORDER BY EQUIPID ASC",
                                DatabaseImplement.DBType.ORACLE);

        for(HashMap<?, ?> getEachData:getEquip){

                if(getAllEquipments == ""){
                        getAllEquipments = (String) getEachData.get("1")+"/"+
                                                                        (String) getEachData.get("2");
                }else{
                        getAllEquipments = getAllEquipments + "," +
                                                                        (String) getEachData.get("1")+"/"+
                                                                        (String) getEachData.get("2");
                }
        }

        logger.info("Emas_Get_All_Traff_Equipments Success!");

        return getAllEquipments;
    }

    /**
     * Get all video equipments from the database
     * @return
     * @throws Exception
     */
    public static String Emas_Get_All_Video_Equipments() throws Exception{
        String getAllEquipments = "";

        List<HashMap<String, Object>> getEquip = db.
                        getList("SELECT * FROM EMAS_EQUIPMENTS WHERE EQUIP_TYPE IN " +
                                        "('VIDEO') ORDER BY EQUIPID ASC",
                                DatabaseImplement.DBType.ORACLE);

        for(HashMap<?, ?> getEachData:getEquip){

                if(getAllEquipments == ""){
                        getAllEquipments = (String) getEachData.get("1")+"/"+
                                                                        (String) getEachData.get("2");
                }else{
                        getAllEquipments = getAllEquipments + "," +
                                                                        (String) getEachData.get("1")+"/"+
                                                                        (String) getEachData.get("2");
                }
        }

        logger.info("Emas_Get_All_Traff_Equipments Success!");

        return getAllEquipments;
    }

    /**
     * Get all video equipments from the database
     * @return
     * @throws Exception
     */
    public static String Emas_Get_All_Pmcs_Attr() throws Exception{
        String getAllAttr = "";

        List<HashMap<String, Object>> getEquip = db.
                        getList("SELECT * FROM EMAS_PMCS_CLASS_ATTR",
                                DatabaseImplement.DBType.ORACLE);

        for(HashMap<?, ?> getEachData:getEquip){

                if(getAllAttr == ""){
                        getAllAttr = (String) getEachData.get("1")+"/"+
                                                                        (String) getEachData.get("2");
                }else{
                        getAllAttr = getAllAttr + "," +
                                                                        (String) getEachData.get("1")+"/"+
                                                                        (String) getEachData.get("2");
                }
        }

        logger.info("Emas_Get_All_Pmcs_Attr Success!");

        return getAllAttr;
    }


    /**
     * Get all traffic measure equipments from the database
     * @return
     * @throws Exception
     */
    public static String Emas_Get_Traff_Measure_Equip() throws Exception{
        String getAllEquipments = "";

        List<HashMap<String, Object>> getEquip = db.
                        getList("SELECT * FROM EMAS_TRAFFIC_DATA ORDER BY EQI_CODE ASC",
                                DatabaseImplement.DBType.ORACLE);

        for(HashMap<?, ?> getEachData:getEquip){

                if(getAllEquipments == ""){
                        getAllEquipments = (String) getEachData.get("1")+
                                                                        (String) getEachData.get("2")+"_"+
                                                                        (String) getEachData.get("3");
                }else{
                        getAllEquipments = getAllEquipments + "," +
                                                                        (String) getEachData.get("1")+
                                                                        (String) getEachData.get("2")+"_"+
                                                                        (String) getEachData.get("3");
                }
        }

        logger.info("Emas_Get_Traff_Measure_Equip Success!");

        return getAllEquipments;
    }
}
