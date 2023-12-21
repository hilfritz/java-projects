package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_UOGLAlarmOpen</p>
 * <p>Description: Periodically check the GLIDE open alarm send buffer for open alarms to be sent to UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 5.2      20050426  TMY     Log exception stack trace to file
 * 5.5      20050516  TMY     Suppress displaying of CORBA method invocation unless data is available
 * 6.3.1    20060129  TMY     Use new implementation of UCorbaManager, UCorbaClientUMH, UCorbaClientOIE
 * 6.3.1    20060129  TMY     Use common handler for all exceptions within performTask() & getData()
 */

public class UPeriodicThread_UOGLAlarmOpen extends UPeriodicThread {
//    private int _bufferType = 1;
//    private int _bufferMaxBatchSize = 0;
//    private UCorbaClientUMH _clientUMH = null;
//    private UCorbaClientOIE _clientOIE = null;
//    private static int[] _msgIDs = null;
//    private static ULocator _locator = null;

    public UPeriodicThread_UOGLAlarmOpen(ULocator locator) {
        super(UConfigs.getBufferMinCheckInterval());
//        _locator = locator;
    }

    @Override
	void performTask() {
        String id = _log.getFormattedIncidentID();

        // query OIE's send buffer for available data
        itransport.ITPT_UMH_ITSAlarmOpen_ListHolder uoGLAlarmOpenList = null;
        try {
            uoGLAlarmOpenList = UCorbaManager_New.getInstance().getCorbaClientOIE().
                UO_Request_Message_AlarmOpen(id, UConsts.BUFTYPE_REQOPEN_GLIDE,
                                             UConfigs.getBufferMaxBatchSize());
            if ((uoGLAlarmOpenList == null) || (uoGLAlarmOpenList.value == null) || (uoGLAlarmOpenList.value.length <= 0)) {
                return;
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
                }
                ).start();
            }
            return;
        }

        // convert data into itpt_umh format for sending to umh
        itransport.oim.intf.umh.corba.Seq_GLIDEAlarmOpenHolder iuGLAlarmOpenList = new itransport.oim.intf.umh.corba.Seq_GLIDEAlarmOpenHolder();
        iuGLAlarmOpenList.value = new itransport.oim.intf.umh.corba.GenericAlarmOpen[uoGLAlarmOpenList.value.length];

        int j = 0;
        for (int i = 0; i < uoGLAlarmOpenList.value.length; i++) {
            if (uoGLAlarmOpenList.value[i] != null) {
                // map OIE idl data format to umh idl data format
                iuGLAlarmOpenList.value[j] = new itransport.oim.intf.umh.corba.GenericAlarmOpen();
                iuGLAlarmOpenList.value[j].AlarmID = uoGLAlarmOpenList.value[i].Alarm_ID;
                iuGLAlarmOpenList.value[j].AlarmStartTime = uoGLAlarmOpenList.value[i].Alarm_Start_Time;
                iuGLAlarmOpenList.value[j].AssetCode = uoGLAlarmOpenList.value[i].Asset_Code;
                iuGLAlarmOpenList.value[j].CallerContactNo = uoGLAlarmOpenList.value[i].Caller_Contact_No;
                iuGLAlarmOpenList.value[j].CallerName = uoGLAlarmOpenList.value[i].Caller_Name;
                iuGLAlarmOpenList.value[j].CallerTime = uoGLAlarmOpenList.value[i].Caller_Time;
                iuGLAlarmOpenList.value[j].ConfirmFlag = uoGLAlarmOpenList.value[i].Confirm_Flag;
                iuGLAlarmOpenList.value[j].CSOName = uoGLAlarmOpenList.value[i].CSO_Name;
                iuGLAlarmOpenList.value[j].Origin = uoGLAlarmOpenList.value[i].Origin;
                iuGLAlarmOpenList.value[j].Remarks = uoGLAlarmOpenList.value[i].Remarks;
                iuGLAlarmOpenList.value[j].RptBy = uoGLAlarmOpenList.value[i].Reported_By;
                iuGLAlarmOpenList.value[j].RptFailureClass = uoGLAlarmOpenList.value[i].Reported_Failure_Class;
                iuGLAlarmOpenList.value[j].RptProblemCode = uoGLAlarmOpenList.value[i].Reported_Problem_Code;
                iuGLAlarmOpenList.value[j].RptTime = uoGLAlarmOpenList.value[i].Report_time;
                iuGLAlarmOpenList.value[j].WODesc = uoGLAlarmOpenList.value[i].WO_Desc;
                iuGLAlarmOpenList.value[j].WOPriority = uoGLAlarmOpenList.value[i].Work_Order_Priority;
                iuGLAlarmOpenList.value[j].RptFailureClass = uoGLAlarmOpenList.value[i].Reported_Failure_Class;

                //_msgIDs[j] = uoGLAlarmOpenList.value[i].unique_id;
                j++;
            }
        }

        // send to umh
        boolean res = false;
        try {
            res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_GLALARMOPEN(id,
                iuGLAlarmOpenList.value);
        }
        catch (Exception ex1) {
            _log.exception(ex1);

            if (ex1 instanceof SystemException) {
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleExtLinkFailure();
                    }
                }
                ).start();
            }
            return;
        }

        if (res) {
            // send successful, notify OIE to delete data from send buffer
            int[] msgIDs = new int[uoGLAlarmOpenList.value.length];
            for (int i=0; i< uoGLAlarmOpenList.value.length; i++)
                msgIDs[i] = uoGLAlarmOpenList.value[i].unique_id;
            try {
                UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id,
                    UConsts.BUFTYPE_MSGSENT_GLIDE, msgIDs);
            }
            catch (Exception ex2) {
                _log.exception(ex2);

                if (ex2 instanceof SystemException) {
                    new Thread(new Runnable() {
                        @Override
						public void run() {
                            ULinkManager.getInstance().handleIntLinkFailure();
                        }
                    }
                    ).start();
                }
                return;
            }
        }
    }

/*
    // [20050516] TMY: Suppress displaying of CORBA method invocation unless data is available
    void performTask() {
        String params = "";
        //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmOpenToText(UConsts.BUFTYPE_GLIDE, UConfigs.getBufferMaxBatchSize(), null));
        String id = _locator.logger.getFormattedIncidentID();
        _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOGLALARMOPEN_START);
        try {
            umhinterface.UMH.Seq_GLIDEAlarmOpenHolder iuGLAlarmOpenList = getData(id);

            if ((iuGLAlarmOpenList != null) && (iuGLAlarmOpenList.value != null) && (iuGLAlarmOpenList.value.length > 0)) {
                itransport.ITPT_UMH_ITSAlarmOpen_ListHolder tempList = new itransport.ITPT_UMH_ITSAlarmOpen_ListHolder();
                tempList.value = new itransport.ITPT_UMH_ITSAlarmOpen[iuGLAlarmOpenList.value.length];
                int i = 0;
                while (i < iuGLAlarmOpenList.value.length) {
                    tempList.value[i] = new itransport.ITPT_UMH_ITSAlarmOpen();
                    tempList.value[i].Alarm_ID = iuGLAlarmOpenList.value[i].AlarmID;
                    tempList.value[i].Alarm_Start_Time = iuGLAlarmOpenList.value[i].AlarmStartTime;
                    tempList.value[i].Asset_Code = iuGLAlarmOpenList.value[i].AssetCode;
                    tempList.value[i].Caller_Contact_No = iuGLAlarmOpenList.value[i].CallerContactNo;
                    tempList.value[i].Caller_Name = iuGLAlarmOpenList.value[i].CallerName;
                    tempList.value[i].Caller_Time = iuGLAlarmOpenList.value[i].CallerTime;
                    tempList.value[i].Confirm_Flag = iuGLAlarmOpenList.value[i].ConfirmFlag;
                    tempList.value[i].CSO_Name = iuGLAlarmOpenList.value[i].CSOName;
                    tempList.value[i].Origin = iuGLAlarmOpenList.value[i].Origin;
                    tempList.value[i].Remarks = iuGLAlarmOpenList.value[i].Remarks;
                    tempList.value[i].Reported_By = iuGLAlarmOpenList.value[i].RptBy;
                    tempList.value[i].Reported_Failure_Class = iuGLAlarmOpenList.value[i].RptFailureClass;
                    tempList.value[i].Reported_Problem_Code = iuGLAlarmOpenList.value[i].RptProblemCode;
                    tempList.value[i].Report_time = iuGLAlarmOpenList.value[i].RptTime;
                    tempList.value[i].Work_Order_Priority = iuGLAlarmOpenList.value[i].WOPriority;
                    tempList.value[i].WO_Desc = iuGLAlarmOpenList.value[i].WODesc;
                    i++;
                }

                params = ULogConverter.uoReqMsgAlarmOpenToText(UConsts.BUFTYPE_REQOPEN_GLIDE, UConfigs.getBufferMaxBatchSize(), tempList);
                //msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, params);
                _locator.logger.info(_clName, "", id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMOPEN_GETDATA);
                boolean res = false;
                try {
                    // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientUMH
                    // res = _locator.corbaManager.corbaClientUMH.ITPT_UMH_GLALARMOPEN(id, iuGLAlarmOpenList.value);
                    res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_GLALARMOPEN(id, iuGLAlarmOpenList.value);

                    if (res) {
                        _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOGLALARMOPEN_DONE);
                    }
                    else {
                        _locator.logger.warn(_clName, "", id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMOPEN_FAIL);
                    }
                }
                // [20060129] TMY: use common handler for all exceptions
               catch (Exception ex) {
                   _log.warn(_clName, ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMCLOSE_FAIL);
                   _log.exception(ex);

                   if (ex instanceof SystemException) {
                       new Thread(new Runnable() {
                           public void run() {
                               ULinkManager.getInstance().handleExtLinkFailure();
                           }
                       }
                       ).start();
                       return;
                   }
               }


                if (res) {
                    try {
                        // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
                        //_locator.corbaManager.corbaClientOIE.UO_Message_Sent(id, UConsts.BUFTYPE_GLIDE, _msgIDs);
                        UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id, UConsts.BUFTYPE_MSGSENT_GLIDE, _msgIDs);
                    }
                    catch (Exception ex) {
                        _log.warn(_clName, ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMOPEN_FAIL);
                        _log.exception(ex);

                        if (ex instanceof SystemException) {
                            new Thread(new Runnable() {
                                public void run() {
                                    ULinkManager.getInstance().handleIntLinkFailure();
                                }
                            }
                            ).start();
                            return;
                        }
                    }
                }
            }
            else
                _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOGLALARMOPEN_NODATA);
        }
        catch (Exception ex) {
            _log.warn(_clName, ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMOPEN_FAIL);
            _log.exception(ex);

            if (ex instanceof SystemException) {
                new Thread(new Runnable() {
                    public void run() {
                        ULinkManager.getInstance().handleIntLinkFailure();
                    }
                }
                ).start();
                return;
            }
        }
    }
*/
/*
    private umhinterface.UMH.Seq_GLIDEAlarmOpenHolder getData(String id) throws Exception {
        // Query OIE for data in send buffer
        //itransport.ITPT_UMH_ITSAlarmOpen_ListHolder uoGLAlarmOpenList = _locator.corbaManager.corbaClientOIE.UO_Request_Message_AlarmOpen(id, UConsts.BUFTYPE_REQOPEN_GLIDE, UConfigs.getBufferMaxBatchSize());

        itransport.ITPT_UMH_ITSAlarmOpen_ListHolder uoGLAlarmOpenList = UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Request_Message_AlarmOpen(id, UConsts.BUFTYPE_REQOPEN_GLIDE, UConfigs.getBufferMaxBatchSize());
        if ((uoGLAlarmOpenList != null) && (uoGLAlarmOpenList.value != null) && (uoGLAlarmOpenList.value.length > 0)) {
            _msgIDs = new int[uoGLAlarmOpenList.value.length];
            umhinterface.UMH.Seq_GLIDEAlarmOpenHolder iuGLAlarmOpenList = new umhinterface.UMH.Seq_GLIDEAlarmOpenHolder();
            iuGLAlarmOpenList.value = new umhinterface.UMH.GenericAlarmOpen[uoGLAlarmOpenList.value.length];

            int j = 0;
            for (int i = 0; i < uoGLAlarmOpenList.value.length; i++) {
                if (uoGLAlarmOpenList.value[i] != null) {
                    // map OIE idl data format to umh idl data format
                    iuGLAlarmOpenList.value[j] = new umhinterface.UMH.
                        GenericAlarmOpen();
                    iuGLAlarmOpenList.value[j].AlarmID = uoGLAlarmOpenList.
                        value[i].Alarm_ID;
                    iuGLAlarmOpenList.value[j].AlarmStartTime =
                        uoGLAlarmOpenList.value[i].Alarm_Start_Time;
                    iuGLAlarmOpenList.value[j].AssetCode = uoGLAlarmOpenList.
                        value[i].Asset_Code;
                    iuGLAlarmOpenList.value[j].CallerContactNo =
                        uoGLAlarmOpenList.value[i].Caller_Contact_No;
                    iuGLAlarmOpenList.value[j].CallerName = uoGLAlarmOpenList.
                        value[i].Caller_Name;
                    iuGLAlarmOpenList.value[j].CallerTime = uoGLAlarmOpenList.
                        value[i].Caller_Time;
                    iuGLAlarmOpenList.value[j].ConfirmFlag = uoGLAlarmOpenList.
                        value[i].Confirm_Flag;
                    iuGLAlarmOpenList.value[j].CSOName = uoGLAlarmOpenList.
                        value[i].CSO_Name;
                    iuGLAlarmOpenList.value[j].Origin = uoGLAlarmOpenList.value[
                        i].Origin;
                    iuGLAlarmOpenList.value[j].Remarks = uoGLAlarmOpenList.
                        value[i].Remarks;
                    iuGLAlarmOpenList.value[j].RptBy = uoGLAlarmOpenList.value[
                        i].Reported_By;
                    iuGLAlarmOpenList.value[j].RptFailureClass =
                        uoGLAlarmOpenList.value[i].Reported_Failure_Class;
                    iuGLAlarmOpenList.value[j].RptProblemCode =
                        uoGLAlarmOpenList.value[i].Reported_Problem_Code;
                    iuGLAlarmOpenList.value[j].RptTime = uoGLAlarmOpenList.
                        value[i].Report_time;
                    iuGLAlarmOpenList.value[j].WODesc = uoGLAlarmOpenList.value[
                        i].WO_Desc;
                    iuGLAlarmOpenList.value[j].WOPriority = uoGLAlarmOpenList.
                        value[i].Work_Order_Priority;
                    iuGLAlarmOpenList.value[j].RptFailureClass =
                        uoGLAlarmOpenList.value[i].Reported_Failure_Class;

                    _msgIDs[j] = uoGLAlarmOpenList.value[i].unique_id;
                    j++;
                }
            }
            return iuGLAlarmOpenList;
        }
        else {
            return null;
        }
    }
*/
/*
    public void run() {
        while (super._ready) {
            try {
                try {
                    if (super._pause) {
                        synchronized (this) {
                            wait();
                        }
                    }
                }
                catch (InterruptedException ex1) {
                }

                super._startMark = super.getCurrentTime();

                umhinterface.UMH.Seq_GLIDEAlarmOpenHolder iuGLAlarmOpenList =
                    getData();
                if (iuGLAlarmOpenList != null) {
                    reportSendStatus(_clientUMH.ITPT_UMH_GLALARMOPEN(
                        iuGLAlarmOpenList.value));
                }
                super._endMark = super.getCurrentTime();
                Thread.currentThread().sleep(super.getSleepTime());
            }
            catch (InterruptedException ex) {
            }
        }
    }

    private umhinterface.UMH.Seq_GLIDEAlarmOpenHolder getData() {
        // Query OIE for data in send buffer
        itransport.ITPT_UMH_ITSAlarmOpen_ListHolder uoGLAlarmOpenList = _clientOIE.UO_Request_Message_AlarmOpen(_bufferType, _bufferMaxBatchSize);
        if (uoGLAlarmOpenList != null) {
            _msgIDs = new int[uoGLAlarmOpenList.value.length];
            umhinterface.UMH.Seq_GLIDEAlarmOpenHolder iuGLAlarmOpenList = new umhinterface.UMH.Seq_GLIDEAlarmOpenHolder();
            iuGLAlarmOpenList.value = new umhinterface.UMH.GenericAlarmOpen[uoGLAlarmOpenList.value.length];

            int j = 0;
            for (int i = 0; i < uoGLAlarmOpenList.value.length; i++) {
                if (uoGLAlarmOpenList.value[i] != null) {
                    // map OIE idl data format to umh idl data format
                    iuGLAlarmOpenList.value[j] = new umhinterface.UMH.
                        GenericAlarmOpen();
                    iuGLAlarmOpenList.value[j].AlarmID = uoGLAlarmOpenList.
                        value[i].Alarm_ID;
                    iuGLAlarmOpenList.value[j].AlarmStartTime =
                        uoGLAlarmOpenList.value[i].Alarm_Start_Time;
                    iuGLAlarmOpenList.value[j].AssetCode = uoGLAlarmOpenList.
                        value[i].Asset_Code;
                    iuGLAlarmOpenList.value[j].CallerContactNo =
                        uoGLAlarmOpenList.value[i].Caller_Contact_No;
                    iuGLAlarmOpenList.value[j].CallerName = uoGLAlarmOpenList.
                        value[i].Caller_Name;
                    iuGLAlarmOpenList.value[j].CallerTime = uoGLAlarmOpenList.
                        value[i].Caller_Time;
                    iuGLAlarmOpenList.value[j].ConfirmFlag = uoGLAlarmOpenList.
                        value[i].Confirm_Flag;
                    iuGLAlarmOpenList.value[j].CSOName = uoGLAlarmOpenList.
                        value[i].CSO_Name;
                    iuGLAlarmOpenList.value[j].Origin = uoGLAlarmOpenList.value[
                        i].Origin;
                    iuGLAlarmOpenList.value[j].Remarks = uoGLAlarmOpenList.
                        value[i].Remarks;
                    iuGLAlarmOpenList.value[j].RptBy = uoGLAlarmOpenList.value[
                        i].Reported_By;
                    iuGLAlarmOpenList.value[j].RptFailureClass =
                        uoGLAlarmOpenList.value[i].Reported_Failure_Class;
                    iuGLAlarmOpenList.value[j].RptProblemCode =
                        uoGLAlarmOpenList.value[i].Reported_Problem_Code;
                    iuGLAlarmOpenList.value[j].RptTime = uoGLAlarmOpenList.
                        value[i].Report_time;
                    iuGLAlarmOpenList.value[j].WODesc = uoGLAlarmOpenList.value[
                        i].WO_Desc;
                    iuGLAlarmOpenList.value[j].WOPriority = uoGLAlarmOpenList.
                        value[i].Work_Order_Priority;
                    iuGLAlarmOpenList.value[j].RptFailureClass =
                        uoGLAlarmOpenList.value[i].Reported_Failure_Class;

                    _msgIDs[j] = uoGLAlarmOpenList.value[i].unique_id;
                    j++;
                }
            }
            return iuGLAlarmOpenList;
        }
        else {
            return null;
        }
    }

    private void reportSendStatus(boolean status) {
        if (status)
            _clientOIE.UO_Message_Sent(_bufferType, _msgIDs);
    }
*/
}