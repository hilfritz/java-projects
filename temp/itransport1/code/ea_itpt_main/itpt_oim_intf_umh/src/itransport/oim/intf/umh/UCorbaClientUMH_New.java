package itransport.oim.intf.umh;

import itransport.oim.intf.umh.corba.EqptStatus;
import itransport.oim.intf.umh.corba.FTPDone;
import itransport.oim.intf.umh.corba.GenericAlarmClose;
import itransport.oim.intf.umh.corba.GenericAlarmOpen;
import itransport.oim.intf.umh.corba.SMSRecv;
import itransport.oim.intf.umh.corba.ShutdownSignal;

import java.util.HashMap;

/**
 * <p>Title: UMH Interface - UCorbaClientUMH</p>
 * <p>Description: Wrapper class for making CORBA method invocation on the CORBA server object provided by UMH </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 1.1      20050228  TMY     Modified ITPT_UMH_xxx methods to call handleUMHLinkFailure() only when CORBA SystemException is encountered or when UMHIntf is not logged-in
 * 3.0      20050327  TMY     Added timestamp to console log
 * 5.2      20050422  TMY     Log exception stack trace to file
 * 5.5      20050511  TMY     Added details of initialisation failure to log
 * 5.5.1    20050610  TMY     Removed inheritance from UEventDrivenThread & corresponding inherited methods
 * 5.5.1    20050610  TMY     Ensure ORB is shutdown if it exists
 * 6.3.1    20060127  TMY     Keep track of the eqpt status that were sent to UMH, so that buffered initial status will not be negated
 * 6.3.1    20060331  TMY     Log number of array elts sent to UMH
 */

public class UCorbaClientUMH_New {
    private ULogger _log = ULogger.getLogger(UCorbaClientUMH_New.class);
    private itransport.oim.intf.umh.corba.ITPT_UMH _client = null;

    public UCorbaClientUMH_New() {
    }

    public void setClient(itransport.oim.intf.umh.corba.ITPT_UMH client) {
        _client = client;
    }

    private void handleReturnFalse() {
        new Thread(new Runnable() {
            public void run() {
                ULinkManager.getInstance().handleExtLinkRetFalse();
            }
        }
        ).start();
    }

    public boolean ITPT_UMH_EMALARMOPEN(String id, GenericAlarmOpen[] emAlarmOpenArray) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        strBuf.append(emAlarmOpenArray[0].AlarmID);
        for (int i=1; i<emAlarmOpenArray.length; i++)
            strBuf.append(", " + emAlarmOpenArray[i].AlarmID);
        _log.info("ITPT_UMH_EMALARMOPEN() start. AlarmIDs=" + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.emAlarmOpenArrayToText(emAlarmOpenArray));
        int recCnt = (emAlarmOpenArray != null) ? emAlarmOpenArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_START);
        boolean res = false;
        try {
            res = (_client.ITPT_UMH_EMALARMOPEN(emAlarmOpenArray)) ? true : false;
            _log.info("ITPT_UMH_EMALARMOPEN() end. Ret=" + res);
            if (res) {
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_DONE);
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_FAIL);
                // handle return value false;
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EMALARMOPEN_FAIL,ex);
            throw ex;
        }
    }

    public boolean ITPT_UMH_GLALARMOPEN(String id, GenericAlarmOpen[] glAlarmOpenArray) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        strBuf.append(glAlarmOpenArray[0].AlarmID);
        for (int i=1; i<glAlarmOpenArray.length; i++)
            strBuf.append(", " + glAlarmOpenArray[i].AlarmID);
        _log.info("ITPT_UMH_GLALARMOPEN() start. AlarmIDs=" + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.glAlarmOpenArrayToText(glAlarmOpenArray));
        int recCnt = (glAlarmOpenArray != null) ? glAlarmOpenArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_START);
        boolean res = false;
        try {
            res = (_client.ITPT_UMH_GLALARMOPEN(glAlarmOpenArray)) ? true : false;
            _log.info("ITPT_UMH_GLALARMOPEN() end. Ret=" + res);
            if (res) {
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_DONE);
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_FAIL);
                // handle return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMOPEN_FAIL,ex);
            throw ex;
        }
    }

    public boolean ITPT_UMH_GLALARMCLOSE(String id, GenericAlarmClose[] glAlarmCloseArray) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        for (int i=0; i<glAlarmCloseArray.length; i++) {
            StringBuffer woIDs = new StringBuffer();
            woIDs.append("AlarmCloseTime=" + glAlarmCloseArray[i].AlarmCloseTime);
            woIDs.append(", WOIDs=" + glAlarmCloseArray[i].WOIDs[0]);
            for (int j=1; j<glAlarmCloseArray[i].WOIDs.length; j++)
                woIDs.append(", " + glAlarmCloseArray[i].WOIDs[j]);
            strBuf.append("{" + woIDs + "}; ");
        }
        _log.info("ITPT_UMH_GLALARMCLOSE() start. " + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.glAlarmCloseArrayToText(glAlarmCloseArray));
        int recCnt = (glAlarmCloseArray != null) ? glAlarmCloseArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_START);

        boolean res = false;
        try {
            res = (_client.ITPT_UMH_GLALARMCLOSE(glAlarmCloseArray)) ? true : false;
            _log.info("ITPT_UMH_GLALARMCLOSE() end. Ret=" + res);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_FAIL);
                // handle return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_GLALARMCLOSE_FAIL,ex);
            throw ex;
        }
    }

    public synchronized boolean ITPT_UMH_ALARMOPEN(String id, GenericAlarmOpen[] alarmOpenArray) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        strBuf.append(alarmOpenArray[0].AlarmID);
        for (int i=1; i<alarmOpenArray.length; i++)
            strBuf.append(", " + alarmOpenArray[i].AlarmID);
        _log.info("ITPT_UMH_ALARMOPEN() start. AlarmIDs=" + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.othersAlarmOpenArrayToText(alarmOpenArray));
        int recCnt = (alarmOpenArray != null) ? alarmOpenArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, 0);
        boolean res = false;
        try {
            res = (_client.ITPT_UMH_ALARMOPEN(alarmOpenArray)) ? true : false;
            _log.info("ITPT_UMH_ALARMOPEN() end. Ret=" + res);
            if (res) {
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), 0);
            }
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), 0);
                // handle return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), 0,ex);
            throw ex;
        }
    }

    public boolean ITPT_UMH_ALARMCLOSE(String id, GenericAlarmClose[] alarmCloseArray) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        for (int i=0; i<alarmCloseArray.length; i++) {
            StringBuffer woIDs = new StringBuffer();
            woIDs.append("AlarmCloseTime=" + alarmCloseArray[i].AlarmCloseTime);
            woIDs.append(", WOIDs=" + alarmCloseArray[i].WOIDs[0]);
            for (int j=1; j<alarmCloseArray[i].WOIDs.length; j++)
                woIDs.append(", " + alarmCloseArray[i].WOIDs[j]);
            strBuf.append("{" + woIDs + "}; ");
        }
        _log.info("ITPT_UMH_ALARMCLOSE() start. " + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.othersAlarmCloseArrayToText(alarmCloseArray));
        int recCnt = (alarmCloseArray != null) ? alarmCloseArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, 0);

        boolean res = false;
        try {
            res = (_client.ITPT_UMH_ALARMCLOSE(alarmCloseArray)) ? true : false;
            _log.info("ITPT_UMH_ALARMCLOSE() end. Ret=" + res);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), 0);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), 0);
                // handle return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), 0,ex);
            throw ex;
        }
    }

    public synchronized boolean ITPT_UMH_FTPDONE(String id, FTPDone[] ftpDoneArray) throws Exception {
        _log.info("ITPT_UMH_FTPDONE() start");
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ftpDoneArrayToText(ftpDoneArray));
        int recCnt = (ftpDoneArray != null) ? ftpDoneArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_START);
        boolean res = false;
        try {
            res = _client.ITPT_UMH_FTPDONE(ftpDoneArray);
            _log.info("ITPT_UMH_FTPDONE() end. Ret=" + res);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_FAIL);
                // handle return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_FTPDONE_FAIL,ex);
            throw ex;
        }
    }

    public boolean ITPT_UMH_SMS(String id, SMSRecv[] smsRecvArray) throws Exception {
        _log.info("ITPT_UMH_SMS() start.");
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.smsRecvArrayToText(smsRecvArray));
        int recCnt = (smsRecvArray != null) ? smsRecvArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_SMS_START);
        boolean res = false;
        try {
            res = _client.ITPT_UMH_SMS(smsRecvArray);
            _log.info("ITPT_UMH_SMS() end. Ret=" + res);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_SMS_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_SMS_FAIL);
                // handle return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SMS_FAIL,ex);
            throw ex;
        }
    }

    public boolean ITPT_UMH_SHUTDOWN(String id, ShutdownSignal[] shutdownSignalArray) throws Exception {
        _log.info("ITPT_UMH_SHUTDOWN() start");
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.shutdownArrayToText(shutdownSignalArray));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_START);
        boolean res = false;
        try {
            res = _client.ITPT_UMH_SHUTDOWN(shutdownSignalArray);
            _log.info("ITPT_UMH_SHUTDOWN() end. Ret=" + res);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_FAIL);
                // handle return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_SHUTDOWN_FAIL,ex);
            throw ex;
        }
    }

    public boolean ITPT_UMH_PING(String id) throws Exception {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.iuPingToText());
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_PING_START);
        _log.info("ITPT_UMH_PING() start");
        boolean res = false;
        try {
            res  =_client.ITPT_UMH_PING();
            _log.info("ITPT_UMH_PING() end. Ret=" + res);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_PING_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_PING_FAIL);
                // return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_PING_FAIL,ex);
            throw ex;
        }
    }

    public synchronized boolean ITPT_UMH_EQPSTATUS(String id, EqptStatus[] eqptStatusArray) throws Exception {
        StringBuffer strBuf = new StringBuffer();
        for (int i=0; i<eqptStatusArray.length; i++)
            strBuf.append("{EqptCode=" + eqptStatusArray[i].EqptCode + ", Status=" + eqptStatusArray[i].Status + "} ");
        _log.info("ITPT_UMH_EQPSTATUS() start. EqpStatus=" + strBuf.toString());
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.eqpStatusArrayToText(eqptStatusArray));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_START);
        boolean res = false;
        try {
            res = _client.ITPT_UMH_EQPSTATUS(eqptStatusArray);

            // [20060127] TMY: keep track of the eqpt status that were sent to UMH
            HashMap map = new HashMap();
            for (int i=0; i<eqptStatusArray.length; i++) {
                map.put(eqptStatusArray[i].EqptCode, Boolean.valueOf(eqptStatusArray[i].Status));
            }
            UStatusManager.getInstance().setLastSentStatus(map);

            _log.info("ITPT_UMH_EQPSTATUS() end. Ret=" + res);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_DONE);
            else {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_FAIL);
                // handle return value false
                handleReturnFalse();
            }
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_EQPSTATUS_FAIL,ex);
            throw ex;
        }
    }

    public boolean ITPT_UMH_LOGIN(String id, java.lang.String userID, java.lang.String encPwd) throws Exception {
        _log.info("ITPT_UMH_LOGIN() start. UserID=" + userID + " encPwd=" + encPwd);
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.iuLoginToText(userID, encPwd));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMH_LOGIN_START);
        boolean res = false;
        try {
            res = _client.ITPT_UMH_LOGIN(userID, encPwd);
            _log.info("ITPT_UMH_LOGIN() end. Ret=" + res);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_LOGIN_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBACLNTUMH_LOGIN_FAIL);
            // update the login status for itpt
            ULinkManager.getInstance().setLoginStatusITPT(res);
            return res;
        }
        catch (Exception ex) {
        	 handleReturnFalse();
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMH_LOGIN_FAIL,ex);
            throw ex;
        }
    }
}