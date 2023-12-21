package itransport.oim.intf.umh;

import itransport.oim.intf.umh.corba.DupAlarmWOList;
import itransport.oim.intf.umh.corba.FTPRetry;
import itransport.oim.intf.umh.corba.SMSSend;
import itransport.oim.intf.umh.corba.UMH_ITPTPOA;
import itransport.oim.intf.umh.corba.WO;

import java.sql.SQLException;

import org.omg.CORBA.SystemException;


/**
 * <p>Title: UMH Interface - UCorbaServerUMH</p>
 * <p>Description: Wrapper class for handling the CORBA method invocations made from the CORBA client object at UMH </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050302  TMY       modified startWaiting() & added startThdWaiting() to ensure CORBA intialisation completes within startCorbaServer()
 * 5.2        20050422  TMY       set _locator as static
 * 5.2        20050422  TMY       added ULocator as argument to constructor of ORBThread
 * 5.2        20050422  TMY       log exception stack trace to file
 * 5.5        20050511  TMY       added details on initialisation failure to log
 * 5.5        20050513  TMY       suppress logging of InterruptedException when thread is notified from waiting state
 * 5.5.1      20050610  TMY       remove threaded implementation for UCorbaServerUMH
 * 5.5.1      20050610  TMY       use static class attributes for corba objects
 * 5.5.1      20050610  TMY       destroy server POA and shutdown ORB when CorbaServerUMH is stopped
 * 5.5.1      20050610  TMY       change log severity level for failing to start CorbaServerUMH to ERROR
 * 6.1.1      20051124  TMY       set wait_for_completion parameter for POA.destroy() to FALSE so that POA.destroy() does not wait for POA to be etherealized
 * 6.3.1      20060129  TMY       ensure UMH login status is true before allowing processing of data in a new thread, return false if UMH login status is false
 * 6.3.1      20060331  TMY       log number of array elts received from UMH
 */

public class UCorbaServerUMH_New extends UMH_ITPTPOA {
    private static ULogger _log = ULogger.getLogger(UCorbaServerUMH_New.class);

    public UCorbaServerUMH_New() {
    }

     @Override
	public boolean UMH_ITPT_DUP_ALARM_LIST(DupAlarmWOList[] dupAlarmWOListArray) {
        final String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.dupAlarmWOListArrayToText(dupAlarmWOListArray));
        int recCnt = (dupAlarmWOListArray != null) ? dupAlarmWOListArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBASVRUMH_DUPALARM_START);

        try {
            // [20060129] TMY: check UMH login status, return false if not logged in yet, else process duplicate alarm list in a new thread
            boolean res = UStatusManager.getInstance().getLoginStatusUMH();
            if (res) {
                final DupAlarmWOList[] uiDupAlarmWOListArray = dupAlarmWOListArray;
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        try {
                            for (int i = 0; i < uiDupAlarmWOListArray.length; i++) {
                                itransport.ITPT_UMH_ITSAlarmOpen alarm = new itransport.
                                    ITPT_UMH_ITSAlarmOpen();

                                alarm.Alarm_ID = uiDupAlarmWOListArray[i].AlarmObj.AlarmID;
                                alarm.Alarm_Start_Time = uiDupAlarmWOListArray[i].AlarmObj.
                                    AlarmStartTime;
                                alarm.Asset_Code = uiDupAlarmWOListArray[i].AlarmObj.AssetCode;
                                alarm.Caller_Contact_No = uiDupAlarmWOListArray[i].AlarmObj.
                                    CallerContactNo;
                                alarm.Caller_Name = uiDupAlarmWOListArray[i].AlarmObj.CallerName;
                                alarm.Caller_Time = uiDupAlarmWOListArray[i].AlarmObj.CallerTime;
                                alarm.Confirm_Flag = uiDupAlarmWOListArray[i].AlarmObj.ConfirmFlag;
                                alarm.CSO_Name = uiDupAlarmWOListArray[i].AlarmObj.CSOName;
                                alarm.Origin = uiDupAlarmWOListArray[i].AlarmObj.Origin;
                                alarm.Remarks = uiDupAlarmWOListArray[i].AlarmObj.Remarks;
                                alarm.Reported_By = uiDupAlarmWOListArray[i].AlarmObj.RptBy;
                                alarm.Reported_Failure_Class = uiDupAlarmWOListArray[i].AlarmObj.
                                    RptFailureClass;
                                alarm.Reported_Problem_Code = uiDupAlarmWOListArray[i].AlarmObj.
                                    RptProblemCode;
                                alarm.Report_time = uiDupAlarmWOListArray[i].AlarmObj.RptTime;
                                alarm.Work_Order_Priority = uiDupAlarmWOListArray[i].AlarmObj.
                                    WOPriority;
                                alarm.WO_Desc = uiDupAlarmWOListArray[i].AlarmObj.WODesc;

                                String[] dupWOIDList = uiDupAlarmWOListArray[i].WOIDs;

                                UCorbaManager_New.getInstance().getCorbaClientOIE().
                                    UO_Duplicate_Alarm(
                                    id,
                                    alarm, dupWOIDList);
                            }
                        }
                        catch (Exception ex) {
                            _log.exception(ex);

                            if (ex instanceof SystemException) {
                                new Thread(new Runnable() {
                                    @Override
									public void run() {
                                        ULinkManager.getInstance().handleIntLinkFailure();
                                    }
                                }).start();
                            }
                            return;
                        }
                    }
                }).start();
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_DUPALARM_DONE);
            }
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_DUPALARM_FAIL);

            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_DUPALARM_FAIL,ex);
            return false;
        }
    }

    @Override
	public boolean UMH_ITPT_WO(WO[] woArray) {
        final String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.woArrayToText(woArray));
        int recCnt = (woArray != null) ? woArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBASVRUMH_WO_START);
        try {
            // [20060129] TMY: check UMH login status, return false if not logged in yet, else process work order list in a new thread
            boolean res = UStatusManager.getInstance().getLoginStatusUMH();
            if (res) {
                final WO[] uiWOs = woArray;
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        try {
                            itransport.UMH_ITPT_WO[] uoWOs = new itransport.UMH_ITPT_WO[uiWOs.
                                length];
                            for (int j = 0; j < uiWOs.length; j++) {
                                uoWOs[j] = new itransport.UMH_ITPT_WO();

                                uoWOs[j].Alarm_Close_Time = uiWOs[j].AlarmCloseTime;
                                uoWOs[j].Alarm_ID = uiWOs[j].AlarmID;
                                uoWOs[j].Caller_Contact_No = uiWOs[j].CallerContactNo;
                                uoWOs[j].Caller_Name = uiWOs[j].CallerName;
                                uoWOs[j].Caller_Time = uiWOs[j].CallerTime;
                                uoWOs[j].Contractor_ID = uiWOs[j].ContractorID;
                                uoWOs[j].CSO_Name = uiWOs[j].CSOName;
                                uoWOs[j].Equipment_Code = uiWOs[j].EqptCode;
                                uoWOs[j].Failure_Class = uiWOs[j].FailureClass;
                                uoWOs[j].Fault_Onsite_Indicator = uiWOs[j].FaultOnsiteIndicator;
                                uoWOs[j].Location_Code = uiWOs[j].LocCode;
                                uoWOs[j].Parent_Work_Order_ID = uiWOs[j].ParentWOID;
                                uoWOs[j].Problem_Code = uiWOs[j].ProblemCode;
                                uoWOs[j].Problem_Occurred_Time = uiWOs[j].ProblemOccurredTime;
                                uoWOs[j].Remarks = uiWOs[j].Remarks;
                                uoWOs[j].Reported_Failure_Class = uiWOs[j].RptFailureClass;
                                uoWOs[j].Reported_Problem_Code = uiWOs[j].RptProblemCode;
                                uoWOs[j].Status = uiWOs[j].Status;
                                uoWOs[j].Status_Time = uiWOs[j].StatusTime;
                                uoWOs[j].Work_Order_Hierarchy = uiWOs[j].WOHierarchy;
                                uoWOs[j].Work_Order_ID = uiWOs[j].WOID;
                                uoWOs[j].Work_Order_Priority = uiWOs[j].WOPriority;
                                uoWOs[j].WO_Description = uiWOs[j].WODesc;
                            }

                            UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Work_Order(id,
                                uoWOs);
                        }
                        catch (Exception ex) {
                            _log.exception(ex);

                            if (ex instanceof SystemException) {
                                new Thread(new Runnable() {
                                    @Override
									public void run() {
                                        ULinkManager.getInstance().handleIntLinkFailure();
                                    }
                                }).start();
                            }
                            return;
                        }
                    }
                }).start();
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_WO_DONE);
            }
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_WO_FAIL);

            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_WO_FAIL,ex);
            return false;
        }
    }

    @Override
	public boolean UMH_ITPT_FTPRETRY(FTPRetry[] ftpRetryArray) {
        final String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ftpRetryArrayToText(ftpRetryArray));
        int recCnt = (ftpRetryArray != null) ? ftpRetryArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_START);
        try {
            // [20060129] TMY: check UMH login status, return false if not logged in yet, else process FTP request in a new thread
            boolean res = UStatusManager.getInstance().getLoginStatusUMH();
            if (res) {
                final FTPRetry[] uiFTPRetryArray = ftpRetryArray;
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        if ( (uiFTPRetryArray != null) && (uiFTPRetryArray.length > 0)) {
                            for (int i = 0; i < uiFTPRetryArray.length; i++) {
                                if ( (uiFTPRetryArray[i] != null) && (uiFTPRetryArray[i].Filenames != null) &&
                                    (uiFTPRetryArray[i].Filenames.length > 0))
                                    ULocator.getInstance().ftpFileManager.ftpFile(id,
                                        uiFTPRetryArray[i].Filenames,
                                        UFTPFileManager.FTPFILETYPE_UNSPEC, false);
                            }
                        }
                    }
                }).start();
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_DONE);
            }
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_FAIL);

            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_FAIL,ex);
            return false;
        }
    }

    @Override
	public boolean UMH_ITPT_SMS(SMSSend[] smsSendArray) {
        final String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.smsSendArrayToText(smsSendArray));
        int recCnt = (smsSendArray != null) ? smsSendArray.length : 0;
        _log.info( "", id + " RecCnt=" + recCnt + " " + msg, UConsts.ERRCODE_CORBASVRUMH_SMS_START);
        try {
            // [20060129] TMY: check UMH login status, return false if not logged in yet, else process SMS request in a new thread
            boolean res = UStatusManager.getInstance().getLoginStatusUMH();
            if (res) {
                final SMSSend[] uiSMSSendArray = smsSendArray;
                new Thread(new Runnable(){
                    @Override
					public void run() {
                        if ( (uiSMSSendArray != null) && (uiSMSSendArray.length > 0)) {
                            try {
                                int rowsInserted = ULocator.getInstance().bufferManager.getDBBufferInSMS().put(uiSMSSendArray);
                                if (rowsInserted > 0) {
                                    // SMS record(s) successfully inserted into DBO.UMH_TELALERT_SMS
                                    _log.debug( "", id + " SMS request inserted into DBO.UMH_TELALERT_SMS. Rows inserted=" + rowsInserted, 0);
                                }
                                else {
                                    _log.warn( "", id + " SMS request insertion into DBO.UMH_TELALERT_SMS failed. Rows inserted=" + rowsInserted, 0);
                                }
                            }
                            catch (SQLException ex) {
                                _log.warn( ex.toString(), id + " SMS request insertion into DBO.UMH_TELALERT_SMS failed.", 0);
                                _log.exception(ex);
                            }
                        }
                    }
                }).start();
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_SMS_DONE);
            }
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_SMS_FAIL);

            return res;
        }
        catch (Exception ex) {
           _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_SMS_FAIL,ex);
            return false;
        }
    }

    @Override
	public boolean UMH_ITPT_PING() {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uiPingToText());
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVRUMH_PING_START);
        try {
            _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBASVRUMH_PING_DONE);
            return true;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_PING_FAIL,ex);
            return false;
        }
    }

    @Override
	public boolean UMH_ITPT_LOGIN(java.lang.String userID, java.lang.String encPwd) {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uiLoginToText(userID, encPwd));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVRUMH_LOGIN_START);
        try {
            boolean res = ULocator.getInstance().securityManager.uiValidateLogin(id, userID, encPwd);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_LOGIN_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_LOGIN_FAIL);

            // update the login status for UMH
            ULinkManager.getInstance().setLoginStatusUMH(res);
            return res;
        }
        catch (Exception ex) {
            _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_LOGIN_FAIL,ex);
            return false;
        }
    }
}