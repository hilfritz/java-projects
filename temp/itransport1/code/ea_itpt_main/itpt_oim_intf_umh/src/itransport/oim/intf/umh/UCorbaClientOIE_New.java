package itransport.oim.intf.umh;

import itransport.ITPT_UMH_GLAlarmClose_ListHolder;
import itransport.ITPT_UMH_ITSAlarmOpen;
import itransport.ITPT_UMH_ITSAlarmOpen_ListHolder;
import itransport.UMH_ITPT_WO;

/**
 * <p>Title: UMH Interface - UCorbaClientOIE</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3
 */
public class UCorbaClientOIE_New {

    private ULogger _log = ULogger.getLogger(UCorbaClientOIE_New.class);

    private itransport.umh.corba.UMH_OI _client = null;

    public UCorbaClientOIE_New() {
    }

    public void setClient(itransport.umh.corba.UMH_OI client) {
        _client = client;
    }

    //inform OIE the link between UMH and UMH interface is up/down
    public synchronized boolean UO_UMH_Link_Status(String id, boolean status) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoUMHLinkStatusToText(status));
        _log.info("UO_UMH_Link_Status() start. Status=" + status);
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_START);
        //true--up, false--down

        boolean res = false;
        try {
            res = (_client.UO_UMH_Link_Status(status) == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_UMH_Link_Status() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res),
                                     UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_UMHLINKSTATUS_FAIL,ex);
            throw ex;
        }
    }

    //inform OIE the status of SMS server (currently not used)
    public boolean UO_SMS_Server_Status(String id, boolean status) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoSMSServerStatusToText(status));
        _log.info("UO_SMS_Server_Status() start. Status=" + status);
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_START);
        //true--up, false--down

        boolean res = false;
        try {
            res = (_client.UO_SMS_Server_Status(status) == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_SMS_Server_Status() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_SMSSVRSTATUS_FAIL,ex);
            throw ex;
        }
    }

    public boolean UO_Stagging_Server_Status(String id, boolean status) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoStagingServerStatusToText(status));
        _log.info("UO_Stagging_Server_Status() start. Status=" + status);
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_START);
        //true--up, false--down

        boolean res= false;
        try {
            res = (_client.UO_Stagging_Server_Status(status) == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_Stagging_Server_Status() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STGSVRSTATUS_FAIL,ex);
            throw ex;
        }
    }

    public boolean UO_Power_Status(String id, long statusTime, int status) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoPowerStatusToText(statusTime, status));
        String strStatus = (status == 1) ? "AC Mode" : ((status == 2) ? "UPS Mode" : ((status == 3) ? "Shutdown" : "Unknown"));
        _log.info("UO_Power_Status() start. Status=" + strStatus + "(" + status + ")");
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_START);
        //1--AC Mode, 2--UPS Mode, 3--Shutdown

        boolean res = false;
        try {
            res = (_client.UO_Power_Status(status) == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_Power_Status() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PWRSTATUS_FAIL,ex);
            throw ex;
        }
    }

    //request alarms from OIE, Buffer_Type-->0 for EMAS alarms, 1 for GLIDE alarms
    public ITPT_UMH_ITSAlarmOpen_ListHolder UO_Request_Message_AlarmOpen(String id, int bufferType, int bufferMaxBatchSize) throws Exception {
        ITPT_UMH_ITSAlarmOpen_ListHolder alarmList = new ITPT_UMH_ITSAlarmOpen_ListHolder();
        String strBufferType = "";
        switch(bufferType) {
            case 0: {strBufferType = "EMAS"; break;}
            case 1: {strBufferType = "GLIDE"; break;}
            case 2: {strBufferType = "Others"; break;}
            default: {strBufferType = "Unknown"; break;}
        }
        _log.info("UO_Request_Message_AlarmOpen() start. BufferType=" + strBufferType + " BufferMaxBatchSize=" + bufferMaxBatchSize);
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmOpenToText(bufferType, bufferMaxBatchSize, alarmList));
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_START);

        try {
            alarmList.value = new ITPT_UMH_ITSAlarmOpen[bufferMaxBatchSize];
            if (_client.UO_Request_Message_AlarmOpen(bufferType, bufferMaxBatchSize, alarmList) ==
                UConsts.RES_SUCCESS) {
                msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmOpenToText(bufferType, bufferMaxBatchSize, alarmList));
                StringBuffer strBuf = new StringBuffer();
                strBuf.append(id + " ");
                strBuf.append(ULogConverter.setMsgRetValue(msg, true));
                if ((alarmList != null) && (alarmList.value != null) && (alarmList.value.length > 0)) {
                    _log.info("UO_Request_Message_AlarmOpen() end. " + alarmList.value.length + " records fetched.");
                    strBuf.append(" " + alarmList.value.length + " records fetched.");
                   _log.info( "", strBuf.toString(), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_DONE);
                }
                else {
                    _log.info("UO_Request_Message_AlarmOpen() end. No data fetched.");
                    strBuf.append(" No data fetched.");
                   _log.info( "", strBuf.toString(), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_DONE);
                }
                return alarmList;
            }
            else {
                _log.info("UO_Request_Message_AlarmOpen() fail");
               _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_FAIL);
                return null;
            }
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMOPEN_FAIL,ex);
            throw ex;
        }
    }

    //request closed alarms from OIE, Buffer_Type-->always 1 for GLIDE alarms
    public ITPT_UMH_GLAlarmClose_ListHolder UO_Request_Message_AlarmClosed(String id, int bufferType, int bufferMaxBatchSize) throws Exception {
        ITPT_UMH_GLAlarmClose_ListHolder alarmList = new ITPT_UMH_GLAlarmClose_ListHolder();
        String strBufferType = "";
        switch(bufferType) {
            case 1: {strBufferType = "GLIDE"; break;}
            case 2: {strBufferType = "Others"; break;}
            default: {strBufferType = "Unknown"; break;}
        }
        _log.info("UO_Request_Message_AlarmClosed() start. BufferType=" + strBufferType + " BufferMaxBatchSize=" + bufferMaxBatchSize);
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmCloseToText(bufferType, bufferMaxBatchSize, alarmList));
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_START);

        try {
            if (_client.UO_Request_Message_AlarmClosed(bufferType, bufferMaxBatchSize,
                alarmList) == UConsts.RES_SUCCESS) {
                msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmCloseToText(bufferType, bufferMaxBatchSize, alarmList));
                StringBuffer strBuf = new StringBuffer();
                strBuf.append(id + " ");
                strBuf.append(ULogConverter.setMsgRetValue(msg, true));
                if ((alarmList != null) && (alarmList.value != null) && (alarmList.value.length > 0)) {
                    _log.info("UO_Request_Message_AlarmClosed() end. " + alarmList.value.length + " records fetched.");
                    strBuf.append(" " + alarmList.value.length + " records fetched.");
                   _log.info( "", strBuf.toString(), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_DONE);
                }
                else {
                    _log.info("UO_Request_Message_AlarmClosed() end. No data fetched.");
                    strBuf.append(" No data fetched.");
                   _log.info( "", strBuf.toString(), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_DONE);
                }
                return alarmList;
            }
            else {
                _log.info("UO_Request_Message_AlarmClosed() fail");
               _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_FAIL);
                return null;
            }
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_REQMSGALARMCLOSE_FAIL,ex);
            throw ex;
        }
    }

    //inform OIE after Msg successfully sent to UMH. Buffer_Type-->0 for EMAS alarms, 1 for GLIDE alarm open, 2 for GLIDE alarm close
    public boolean UO_Message_Sent(String id, int bufferType, int[] msgIDList) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        strBuf.append(msgIDList[0]);
        for (int i=1; i<msgIDList.length; i++)
            strBuf.append(", " + msgIDList[i]);
        String strBufferType = "";
        switch(bufferType) {
            case 0: {strBufferType = "EM_Open"; break;}
            case 1: {strBufferType = "GL_Open"; break;}
            case 2: {strBufferType = "GL_Close"; break;}
            case 3: {strBufferType = "Others_Open"; break;}
            case 4: {strBufferType = "Others_Close"; break;}
            default: {strBufferType = "Unknown"; break;}
        }
        _log.info("UO_Message_Sent() start. BufferType=" + strBufferType + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoMessageSentToText(bufferType, msgIDList));
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_START);

        boolean res = false;
        try {
            res = (_client.UO_Message_Sent(bufferType, msgIDList) == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_Message_Sent() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_MSGSENT_FAIL,ex);
            throw ex;
        }
    }

    public boolean UO_Duplicate_Alarm(String id, ITPT_UMH_ITSAlarmOpen alarm, java.lang.String[] dupWOIDList) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        strBuf.append(dupWOIDList[0]);
        for (int i=1; i<dupWOIDList.length; i++)
            strBuf.append(", " + dupWOIDList[i]);
        _log.info("UO_Duplicate_Alarm() start. AlarmID=" + alarm.Alarm_ID + " WOIDs=" + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoDupAlarmToText(alarm, dupWOIDList));
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_DUPALARM_START);

        boolean res = false;
        try {
            res = (_client.UO_Duplicate_Alarm(alarm, dupWOIDList) == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_Duplicate_Alarm() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTOIE_DUPALARM_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_DUPALARM_FAIL,ex);
            throw ex;
        }
    }

    public boolean UO_Work_Order(String id, UMH_ITPT_WO[] wos) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        strBuf.append(wos[0]);
        for (int i=1; i<wos.length; i++)
            strBuf.append(", " + wos[i]);
        _log.info("UO_Work_Order() start. WOIDs=" + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoWOToText(wos));
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_WO_START);

        boolean res = false;
        try {
            res = (_client.UO_Work_Order(wos) == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_Work_Order() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTOIE_WO_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_WO_FAIL,ex);
            throw ex;
        }
    }

    public boolean UO_Ping(String id) throws Exception {
        _log.info("UO_Ping() start");
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoPingToText());
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_PING_START);

        boolean res = false;
        try {
            res = _client.UO_Ping();
            _log.info("UO_Ping() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTOIE_PING_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_PING_FAIL,ex);
            throw ex;
        }
    }

    public boolean UO_Static_Data_Changed(String id) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoStaticDataChanged());
       _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_START);
        _log.info("UO_Static_Data_Changed() start");
        boolean res = false;
        try {
            res = (_client.UO_Static_Data_Changed() == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_Static_Data_Changed() end");
           _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_DONE);
            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTOIE_STATICDATA_CHANGED_FAIL,ex);
            throw ex;
        }
    }
    
    public boolean UO_SMS_Request(String SMSNumber, String SMSContent) {
    	_log.info("UO_SMS_Request() start");
    	
        boolean res = false;
        try {
            res = (_client.UO_SMS_Request(SMSNumber, SMSContent) == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_SMS_Request() end");  
        }
        catch (Exception ex) {
           _log.exception(ex);
            return false;
        }
        
    	return res;
    }
    
    public boolean UO_SMS_Link_Status() {
    	_log.info("UO_SMS_Link_Status() start");
    	
        boolean res = false;
        try {
            res = (_client.UO_SMS_Link_Status() == UConsts.RES_SUCCESS) ? true : false;
            _log.info("UO_SMS_Link_Status() end");  
        }
        catch (Exception ex) {
           _log.exception(ex);
            return false;
        }
        
    	return res;
    }
}