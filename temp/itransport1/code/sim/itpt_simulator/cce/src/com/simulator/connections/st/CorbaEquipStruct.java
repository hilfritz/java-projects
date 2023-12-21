/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.simulator.connections.st;

import itransportITPMS.*;
import java.io.IOException;
import org.omg.CORBA.Any;

/**
 *
 * @author qtp_alm
 */
public class CorbaEquipStruct {
    
    /**
     * AVMS Message Page
     * @param msgType
     * @param msg
     * @param flashing
     * @param duration
     * @return 
     */
    public static AVMSMsgPageData insert_avms_msg_page_data(String msgType, 
            String msg, boolean flashing, short duration){

        AVMSMsgPageData arg0 = new AVMSMsgPageData();
        arg0.msgType = msgType;
        arg0.msg = msg;
        arg0.flashing = flashing;
        arg0.duration = duration;
        return arg0;
    }

    /**
     * TMD Message Page
     * @param msgType
     * @param msg
     * @param flashing
     * @param duration
     * @return 
     */
    public static TMDMsgPageData insert_tmd_msg_page_data(String msgType, 
            String msg, boolean flashing, short duration){

        TMDMsgPageData arg0 = new TMDMsgPageData();
        arg0.msgType = msgType;
        arg0.msg = msg;
        arg0.flashing = flashing;
        arg0.duration = duration;
        return arg0;
    }

    /**
     * EVMS Message Page
     * @param msgType
     * @param msg
     * @param flashing
     * @param duration
     * @return 
     */
    public static EVMSMsgPageData insert_evms_msg_page_data(String msgType, 
            String msg, boolean flashing, short duration){

        EVMSMsgPageData arg0 = new EVMSMsgPageData();
        arg0.msgType = msgType;
        arg0.msg = msg;
        arg0.flashing = flashing;
        arg0.duration = duration;
        return arg0;
    }

    /**
     * VMS message data
     * @param categoryID
     * @param equipType
     * @param expresswayCode
     * @param inhibition
     * @param pagesValue
     * @return 
     */
    public static VMSMsgData insert_vms_msg_page_data( 
            String categoryID, String equipType, String expresswayCode,
            boolean inhibition,Any pagesValue){

        VMSMsgData arg0 = new VMSMsgData();
        arg0.categoryID = categoryID;
        arg0.equipType = equipType;
        arg0.expresswayCode = expresswayCode;
        arg0.inhibition = inhibition;
        arg0.pages = pagesValue;
        return arg0;
    }


    /**
     * RBI Current Message Data
     * @param msgID
     * @param channel
     * @return 
     */
    public static stRBBI_CurrMsg insert_rbbi_curr_msg(short msgID, short channel){

        stRBBI_CurrMsg arg0 = new stRBBI_CurrMsg();
        arg0.msgID = msgID;
        arg0.channel = channel;
        return arg0;
    }

    /**
     * RBIW Current Message Data
     * @param msgID
     * @param channel
     * @return 
     */
    public static stRBIW_CurrMsg insert_rbiw_curr_msg(short msgID, short channel){

        stRBIW_CurrMsg arg0 = new stRBIW_CurrMsg();
        arg0.msgID = msgID;
        arg0.channel = channel;
        return arg0;
    }
    
    /**
     * RBIS Current Message Data
     * @param msgID
     * @param channel
     * @return 
     */
//    public static stRBIS_CurrMsg insert_rbis_curr_msg(short msgID, short channel){
//        stRBIS_CurrMsg arg0 = new stRBIS_CurrMsg();
//        arg0.msgID = msgID;
//        arg0.channel = channel;
//        return arg0;
//    }

    /**
     * AVMS Current Dim Level Data
     * @param dimLevel
     * @param dimMode
     * @return 
     */
    public static stAVMS_CurrDimLvl insert_avms_curr_dimlvl(short dimLevel, 
            byte dimMode){

        stAVMS_CurrDimLvl arg0 = new stAVMS_CurrDimLvl();
        arg0.dimLevel = dimLevel;
        arg0.dimMode = dimMode;
        return arg0;
    }

    /**
     * EVMS Current Dim Level Data Container
     * @param dimLevel
     * @param dimMode
     * @return 
     */
    public static stEVMS_CurrDimLvl insert_evms_curr_dimlvl(short dimLevel, 
            byte dimMode){

        stEVMS_CurrDimLvl arg0 = new stEVMS_CurrDimLvl();
        arg0.dimLevel = dimLevel;
        arg0.dimMode = dimMode;
        return arg0;
    }

    /**
     * TMD Current Dim Level Data Container
     * @param dimLevel
     * @param dimMode
     * @return 
     */
    public static stTMD_CurrDimLvl insert_tmd_curr_dimlvl(short dimLevel, 
            byte dimMode){

        stTMD_CurrDimLvl arg0 = new stTMD_CurrDimLvl();
        arg0.dimLevel = dimLevel;
        arg0.dimMode = dimMode;
        return arg0;
    }

    /**
     * LUS Current Dim Level Data Container
     * @param dimLevel
     * @param dimMode
     * @return 
     */
    public static stLUS_CurrDimLvl insert_lus_curr_dimlvl(short dimLevel, 
            byte dimMode){

        stLUS_CurrDimLvl arg0 = new stLUS_CurrDimLvl();
        arg0.dimLevel = dimLevel;
        arg0.dimMode = dimMode;
        return arg0;
    }

    /**
     * CV AVMS Set Dim Level Data Container
     * @param dimLevel
     * @param dimMode
     * @return 
     */
    public static cvAVMS_SetDimLvl insert_cv_avms_set_dimlvl(short dimLevel, 
            byte dimMode){

        cvAVMS_SetDimLvl arg0 = new cvAVMS_SetDimLvl();
        arg0.dimLevel = dimLevel;
        arg0.dimMode = dimMode;
        return arg0;
    }

    /**
     * CV EVMS Set Dim Level Data Container
     * @param dimLevel
     * @param dimMode
     * @return 
     */
    public static cvEVMS_SetDimLvl insert_cv_evms_set_dimlvl(short dimLevel, 
            byte dimMode){

        cvEVMS_SetDimLvl arg0 = new cvEVMS_SetDimLvl();
        arg0.dimLevel = dimLevel;
        arg0.dimMode = dimMode;
        return arg0;
    }

    /**
     * CV TMD Set Dim Level Data Container
     * @param dimLevel
     * @param dimMode
     * @return 
     */
    public static cvTMD_SetDimLvl insert_cv_tmd_set_dimlvl(short dimLevel, 
            byte dimMode){

        cvTMD_SetDimLvl arg0 = new cvTMD_SetDimLvl();
        arg0.dimLevel = dimLevel;
        arg0.dimMode = dimMode;
        return arg0;
    }

    /**
     * CV LUS Set Dim Level Data Container
     * @param dimLevel
     * @param dimMode
     * @return 
     */
    public static cvLUS_SetDimLvl insert_cv_lus_set_dimlvl(short dimLevel, 
            byte dimMode){

        cvLUS_SetDimLvl arg0 = new cvLUS_SetDimLvl();
        arg0.dimLevel = dimLevel;
        arg0.dimMode = dimMode;
        return arg0;
    }

    /**
     * CV AVMS Load Graphic Data
     * @param slotId
     * @param bitmap
     * @return 
     * @throws IOException 
     */
    public static cvAVMS_LoadGraphic insert_cv_avms_load_graphic(short slotId,
            byte[] bitmap) throws IOException{

        cvAVMS_LoadGraphic arg0 = new cvAVMS_LoadGraphic();
        arg0.slotID = slotId;
        arg0.bitmap = bitmap;
        return arg0;
    }

    /**
     * CV EVMS Load Graphic Data
     * @param slotId
     * @param bitmap
     * @return
     * @throws IOException 
     */
    public static cvEVMS_LoadGraphic insert_cv_evms_load_graphic(short slotId,
            byte[] bitmap) throws IOException{

        cvEVMS_LoadGraphic arg0 = new cvEVMS_LoadGraphic();
        arg0.slotID = slotId;
        arg0.bitmap = bitmap;
        return arg0;
    }

    /**
     * CV TMD Load Graphic Data
     * @param slotId
     * @param bitmap
     * @return 
     * @throws IOException 
     */
    public static cvTMD_LoadGraphic insert_cv_tmd_load_graphic(short slotId,
            byte[] bitmap) throws IOException{

        cvTMD_LoadGraphic arg0 = new cvTMD_LoadGraphic();
        arg0.slotID = slotId;
        arg0.bitmap = bitmap;
        return arg0;
    }

    /**
     * CV AVMS Display Text Data
     * @param line1
     * @param line2
     * @param line3
     * @return 
     */
    public static cvAVMS_DispText insert_cv_avms_disp_text(String line1, 
            String line2, String line3){

        cvAVMS_DispText arg0 = new cvAVMS_DispText();
        arg0.line1 = line1;
        arg0.line2 = line2;
        arg0.line3 = line3;
        return arg0;
    }

    /**
     * CV EVMS Display Text Data
     * @param line1
     * @param line2
     * @param line3
     * @return 
     */
    public static cvEVMS_DispText insert_cv_evms_disp_text(String line1, 
            String line2, String line3){

        cvEVMS_DispText arg0 = new cvEVMS_DispText();
        arg0.line1 = line1;
        arg0.line2 = line2;
        arg0.line3 = line3;
        return arg0;
    }

    /**
     * CV TMD Display Text Data
     * @param line1
     * @param line2
     * @param line3
     * @return 
     */
    public static cvTMD_DispText insert_cv_tmd_disp_text(String line1, 
            String line2, String line3){

        cvTMD_DispText arg0 = new cvTMD_DispText();
        arg0.line1 = line1;
        arg0.line2 = line2;
        arg0.line3 = line3;
        return arg0;
    }

    /**
     * RBBI Record Message Data 
     * @param msgID
     * @param title
     * @param descText
     * @param zone
     * @param filename
     * @return 
     */
    public static cvRBBI_RecMsg insert_cv_rbbi_rec_msg(short msgID, 
            String title, String descText, short zone, String filename){

        cvRBBI_RecMsg arg0 = new cvRBBI_RecMsg();
        arg0.msgID = msgID;
        arg0.title = title;
        arg0.descText = descText;
        arg0.zone = zone;
        arg0.filename = filename;
        return arg0;
    }

    /**
     * RBBI Play Message Data 
     * @param msgs
     * @param loopMsg
     * @param loopInterval
     * @return 
     */
    public static cvRBBI_PlayMsg insert_cv_rbbi_play_msg(stRBBI_CurrMsg[] msgs,
            byte loopMsg, short loopInterval){

        cvRBBI_PlayMsg arg0 = new cvRBBI_PlayMsg();
        arg0.msgs = msgs;
        arg0.loopMsg = loopMsg;
        arg0.loopInterval = loopInterval;
        return arg0;
    }

    /**
     * RBIW Play Message Data
     * @param msgs
     * @param loopMsg
     * @param loopInterval
     * @return 
     */
    public static cvRBIW_PlayMsg insert_cv_rbiw_play_msg(stRBIW_CurrMsg[] msgs,
            byte loopMsg, short loopInterval){

        cvRBIW_PlayMsg arg0 = new cvRBIW_PlayMsg();
        arg0.msgs = msgs;
        arg0.loopMsg = loopMsg;
        arg0.loopInterval = loopInterval;
        return arg0;
    }
    
    /**
     * TSS Current Dim Level Data Container
     * @param dimLevel
     * @param dimMode
     * @return 
     */
//    public static stTSS_CurrDimLvl insert_tss_curr_dimlvl(short dimLevel, 
//            byte dimMode){
//
//        stTSS_CurrDimLvl arg0 = new stTSS_CurrDimLvl();
//        arg0.dimLevel = dimLevel;
//        arg0.dimMode = dimMode;
//        return arg0;
//    }
}
