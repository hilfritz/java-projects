package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_UOAlarmOpen</p>
 * <p>Description: Periodically check the "others" open alarm send buffer for open alarms to be sent to UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 6.3.1    20060129  TMY     Use new implementation of UCorbaManager, UCorbaClientUMH, UCorbaClientOIE
 * 6.3.1    20060129  TMY     Use common handler for all exceptions within performTask() & getData()
 */

public class UPeriodicThread_UOAlarmOpen extends UPeriodicThread {
//    private static int[] _msgIDs = null;

    public UPeriodicThread_UOAlarmOpen() {
        super(UConfigs.getBufferMinCheckInterval());
    }

    @Override
	void performTask() {
        String id = _log.getFormattedIncidentID();

        // query OIE's send buffer for available data
        itransport.ITPT_UMH_ITSAlarmOpen_ListHolder uoAlarmOpenList = null;
        try {
            uoAlarmOpenList = UCorbaManager_New.getInstance().getCorbaClientOIE().
                UO_Request_Message_AlarmOpen(id, UConsts.BUFTYPE_REQOPEN_OTHERS,
                                             UConfigs.getBufferMaxBatchSize());
            if ( (uoAlarmOpenList == null) || (uoAlarmOpenList.value == null) ||
                (uoAlarmOpenList.value.length <= 0)) {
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
        itransport.oim.intf.umh.corba.Seq_AlarmOpenHolder iuAlarmOpenList = new itransport.oim.intf.umh.corba.Seq_AlarmOpenHolder();
        iuAlarmOpenList.value = new itransport.oim.intf.umh.corba.GenericAlarmOpen[uoAlarmOpenList.value.length];
        int j = 0;
        for (int i = 0; i < uoAlarmOpenList.value.length; i++) {
            if (uoAlarmOpenList.value[i] != null) {
                // map OIE idl data format to umh idl data format
                iuAlarmOpenList.value[j] = new itransport.oim.intf.umh.corba.GenericAlarmOpen();
                iuAlarmOpenList.value[j].AlarmID = uoAlarmOpenList.value[i].Alarm_ID;
                iuAlarmOpenList.value[j].AlarmStartTime = uoAlarmOpenList.value[i].Alarm_Start_Time;
                iuAlarmOpenList.value[j].AssetCode = uoAlarmOpenList.value[i].Asset_Code;
                iuAlarmOpenList.value[j].CallerContactNo = uoAlarmOpenList.value[i].Caller_Contact_No;
                iuAlarmOpenList.value[j].CallerName = uoAlarmOpenList.value[i].Caller_Name;
                iuAlarmOpenList.value[j].CallerTime = uoAlarmOpenList.value[i].Caller_Time;
                iuAlarmOpenList.value[j].ConfirmFlag = uoAlarmOpenList.value[i].Confirm_Flag;
                iuAlarmOpenList.value[j].CSOName = uoAlarmOpenList.value[i].CSO_Name;
                iuAlarmOpenList.value[j].Origin = uoAlarmOpenList.value[i].Origin;
                iuAlarmOpenList.value[j].Remarks = uoAlarmOpenList.value[i].Remarks;
                iuAlarmOpenList.value[j].RptBy = uoAlarmOpenList.value[i].Reported_By;
                iuAlarmOpenList.value[j].RptFailureClass = uoAlarmOpenList.value[i].Reported_Failure_Class;
                iuAlarmOpenList.value[j].RptProblemCode = uoAlarmOpenList.value[i].Reported_Problem_Code;
                iuAlarmOpenList.value[j].RptTime = uoAlarmOpenList.value[i].Report_time;
                iuAlarmOpenList.value[j].WODesc = uoAlarmOpenList.value[i].WO_Desc;
                iuAlarmOpenList.value[j].WOPriority = uoAlarmOpenList.value[i].Work_Order_Priority;
                iuAlarmOpenList.value[j].RptFailureClass = uoAlarmOpenList.value[i].Reported_Failure_Class;
                j++;
            }
        }

        // send to umh
        boolean res = false;
        try {
            res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_ALARMOPEN(id,
                iuAlarmOpenList.value);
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
            int [] msgIDs = new int[uoAlarmOpenList.value.length];
            for (int i=0; i< msgIDs.length; i++)
                msgIDs[i] = uoAlarmOpenList.value[i].unique_id;
            try {
                UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id,
                    UConsts.BUFTYPE_MSGSENT_OTHERS, msgIDs);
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
    void performTask() {
        String params = "";
        String id = _log.getFormattedIncidentID();
        _log.info(_clName, "", id + " UO_Request_Message_AlarmOpen() started", 0);
        try {
            umhinterface.UMH.Seq_AlarmOpenHolder iuAlarmOpenList = getData(id);

            if ( (iuAlarmOpenList != null) && (iuAlarmOpenList.value != null) && (iuAlarmOpenList.value.length > 0)) {
                // Data retrieved from the send buffer at OIE
                itransport.ITPT_UMH_ITSAlarmOpen_ListHolder tempList = new itransport.ITPT_UMH_ITSAlarmOpen_ListHolder();
                tempList.value = new itransport.ITPT_UMH_ITSAlarmOpen[iuAlarmOpenList.value.length];
                int i = 0;
                while (i < iuAlarmOpenList.value.length) {
                    tempList.value[i] = new itransport.ITPT_UMH_ITSAlarmOpen();
                    tempList.value[i].Alarm_ID = iuAlarmOpenList.value[i].AlarmID;
                    tempList.value[i].Alarm_Start_Time = iuAlarmOpenList.value[i].AlarmStartTime;
                    tempList.value[i].Asset_Code = iuAlarmOpenList.value[i].AssetCode;
                    tempList.value[i].Caller_Contact_No = iuAlarmOpenList.value[i].CallerContactNo;
                    tempList.value[i].Caller_Name = iuAlarmOpenList.value[i].CallerName;
                    tempList.value[i].Caller_Time = iuAlarmOpenList.value[i].CallerTime;
                    tempList.value[i].Confirm_Flag = iuAlarmOpenList.value[i].ConfirmFlag;
                    tempList.value[i].CSO_Name = iuAlarmOpenList.value[i].CSOName;
                    tempList.value[i].Origin = iuAlarmOpenList.value[i].Origin;
                    tempList.value[i].Remarks = iuAlarmOpenList.value[i].Remarks;
                    tempList.value[i].Reported_By = iuAlarmOpenList.value[i].RptBy;
                    tempList.value[i].Reported_Failure_Class = iuAlarmOpenList.value[i].RptFailureClass;
                    tempList.value[i].Reported_Problem_Code = iuAlarmOpenList.value[i].RptProblemCode;
                    tempList.value[i].Report_time = iuAlarmOpenList.value[i].RptTime;
                    tempList.value[i].Work_Order_Priority = iuAlarmOpenList.value[i].WOPriority;
                    tempList.value[i].WO_Desc = iuAlarmOpenList.value[i].WODesc;
                    i++;
                }

                params = ULogConverter.uoReqMsgAlarmOpenToText(UConsts.BUFTYPE_REQOPEN_OTHERS, UConfigs.getBufferMaxBatchSize(), tempList);
                _log.info(_clName, "", id + " UO_Request_Message_AlarmOpen() completed. Data fetched. " + params, 0);
                boolean res = false;
                try {
                    // [20060129] TMY: use new implementation for UCorbaManager & UCorbaClientUMH
                    res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_ALARMOPEN(id, iuAlarmOpenList.value);

                    if (res) {
                        _log.info(_clName, "", id + " ITPT_UMH_ALARMOPEN() completed", 0);
                    }
                    else {
                        _log.warn(_clName, "", id + " ITPT_UMH_ALARMOPEN() failed" + params, 0);
                    }
                }
                // [20060129] TMY: use common handler for all exceptions
                catch (Exception ex) {
                    _log.warn(_clName, ex.toString(), id + " ITPT_UMH_ALARMOPEN() failed. " + params, 0);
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
                        // Data successfully sent to UMH, send notification to delete the data from the send buffer at OIE
                        // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
                        UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id, UConsts.BUFTYPE_MSGSENT_OTHERS, _msgIDs);
                    }
                    catch (Exception ex) {
                        _log.warn(_clName, ex.toString(), id + " UO_Message_Sent() failed. " + params, 0);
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
                _log.info(_clName, "", id + " UO_Request_Message_AlarmOpen() completed. No data fetched", 0);
        }
        catch (Exception ex) {
            _log.warn(_clName, ex.toString(), id + " UO_Request_Message_AlarmOpen() failed. " + params, 0);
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

    private umhinterface.UMH.Seq_AlarmOpenHolder getData(String id) throws Exception {
        itransport.ITPT_UMH_ITSAlarmOpen_ListHolder uoAlarmOpenList = null;
        // Query OIE for data in send buffer
        try {
            // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
            uoAlarmOpenList = UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Request_Message_AlarmOpen(id, UConsts.BUFTYPE_REQOPEN_OTHERS, UConfigs.getBufferMaxBatchSize());

            if ((uoAlarmOpenList != null) && (uoAlarmOpenList.value != null) && (uoAlarmOpenList.value.length > 0)) {
                _msgIDs = new int[uoAlarmOpenList.value.length];
                umhinterface.UMH.Seq_AlarmOpenHolder iuAlarmOpenList = new umhinterface.UMH.Seq_AlarmOpenHolder();
                iuAlarmOpenList.value = new umhinterface.UMH.GenericAlarmOpen[uoAlarmOpenList.value.length];

                int j = 0;
                for (int i = 0; i < uoAlarmOpenList.value.length; i++) {
                    if (uoAlarmOpenList.value[i] != null) {
                        // map OIE idl data format to umh idl data format
                        iuAlarmOpenList.value[j] = new umhinterface.UMH.GenericAlarmOpen();
                        iuAlarmOpenList.value[j].AlarmID = uoAlarmOpenList.value[i].Alarm_ID;
                        iuAlarmOpenList.value[j].AlarmStartTime = uoAlarmOpenList.value[i].Alarm_Start_Time;
                        iuAlarmOpenList.value[j].AssetCode = uoAlarmOpenList.value[i].Asset_Code;
                        iuAlarmOpenList.value[j].CallerContactNo = uoAlarmOpenList.value[i].Caller_Contact_No;
                        iuAlarmOpenList.value[j].CallerName = uoAlarmOpenList.value[i].Caller_Name;
                        iuAlarmOpenList.value[j].CallerTime = uoAlarmOpenList.value[i].Caller_Time;
                        iuAlarmOpenList.value[j].ConfirmFlag = uoAlarmOpenList.value[i].Confirm_Flag;
                        iuAlarmOpenList.value[j].CSOName = uoAlarmOpenList.value[i].CSO_Name;
                        iuAlarmOpenList.value[j].Origin = uoAlarmOpenList.value[i].Origin;
                        iuAlarmOpenList.value[j].Remarks = uoAlarmOpenList.value[i].Remarks;
                        iuAlarmOpenList.value[j].RptBy = uoAlarmOpenList.value[i].Reported_By;
                        iuAlarmOpenList.value[j].RptFailureClass = uoAlarmOpenList.value[i].Reported_Failure_Class;
                        iuAlarmOpenList.value[j].RptProblemCode = uoAlarmOpenList.value[i].Reported_Problem_Code;
                        iuAlarmOpenList.value[j].RptTime = uoAlarmOpenList.value[i].Report_time;
                        iuAlarmOpenList.value[j].WODesc = uoAlarmOpenList.value[i].WO_Desc;
                        iuAlarmOpenList.value[j].WOPriority = uoAlarmOpenList.value[i].Work_Order_Priority;
                        iuAlarmOpenList.value[j].RptFailureClass = uoAlarmOpenList.value[i].Reported_Failure_Class;

                        _msgIDs[j] = uoAlarmOpenList.value[i].unique_id;
                        j++;
                    }
                }
                return iuAlarmOpenList;
            }
            else {
                return null;
            }
        }
        // [20060129] TMY: use common handler for all exceptions
        catch (Exception ex) {
            throw ex;
        }
    }
*/
}