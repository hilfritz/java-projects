package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_UOEMAlarmOpen</p>
 * <p>Description: Periodically check the EMAS open alarm send buffer for open alarms to be sent to UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 1.1      20050228  TMY     Removed SystemException catching for getData(), as it will be caught & handled in CorbaClientOIE
 * 5.2      20050426  TMY     Log exception stack trace to file
 * 5.5      20050516  TMY     Suppress displaying of CORBA method invocation unless data is available
 * 6.3.1    20060129  TMY     Use new implementation of UCorbaManager, UCorbaClientUMH, UCorbaClientOIE
 * 6.3.1    20060129  TMY     Use common handler for all exceptions within performTask() & getData()
 */

public class UPeriodicThread_UOEMAlarmOpen extends UPeriodicThread {
//    private static int[] _msgIDs = null;
//    private static ULocator _locator = null;

    public UPeriodicThread_UOEMAlarmOpen(ULocator locator) {
        super(UConfigs.getBufferMinCheckInterval());
//        _locator = locator;
    }

    @Override
	void performTask() {
        String id = _log.getFormattedIncidentID();

        // query OIE's send buffer for available data
        itransport.ITPT_UMH_ITSAlarmOpen_ListHolder uoEMAlarmOpenList = null;
        try {
            uoEMAlarmOpenList = UCorbaManager_New.getInstance().getCorbaClientOIE().
                UO_Request_Message_AlarmOpen(id, UConsts.BUFTYPE_REQOPEN_EMAS,
                                             UConfigs.getBufferMaxBatchSize());
            if ( (uoEMAlarmOpenList == null) || (uoEMAlarmOpenList.value == null) ||
                (uoEMAlarmOpenList.value.length <= 0)) {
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
        itransport.oim.intf.umh.corba.Seq_EMASAlarmOpenHolder iuEMAlarmOpenList = new itransport.oim.intf.umh.corba.Seq_EMASAlarmOpenHolder();
        iuEMAlarmOpenList.value = new itransport.oim.intf.umh.corba.GenericAlarmOpen[uoEMAlarmOpenList.value.length];

        int j = 0;
        for (int i = 0; i < uoEMAlarmOpenList.value.length; i++) {
            if (uoEMAlarmOpenList.value[i] != null) {
                // map OIE idl data format to umh idl data format
                iuEMAlarmOpenList.value[j] = new itransport.oim.intf.umh.corba.GenericAlarmOpen();
                iuEMAlarmOpenList.value[j].AlarmID = uoEMAlarmOpenList.value[i].Alarm_ID;
                iuEMAlarmOpenList.value[j].AlarmStartTime = uoEMAlarmOpenList.value[i].Alarm_Start_Time;
                iuEMAlarmOpenList.value[j].AssetCode = uoEMAlarmOpenList.value[i].Asset_Code;
                iuEMAlarmOpenList.value[j].CallerContactNo = uoEMAlarmOpenList.value[i].Caller_Contact_No;
                iuEMAlarmOpenList.value[j].CallerName = uoEMAlarmOpenList.value[i].Caller_Name;
                iuEMAlarmOpenList.value[j].CallerTime = uoEMAlarmOpenList.value[i].Caller_Time;
                iuEMAlarmOpenList.value[j].ConfirmFlag = uoEMAlarmOpenList.value[i].Confirm_Flag;
                iuEMAlarmOpenList.value[j].CSOName = uoEMAlarmOpenList.value[i].CSO_Name;
                iuEMAlarmOpenList.value[j].Origin = uoEMAlarmOpenList.value[i].Origin;
                iuEMAlarmOpenList.value[j].Remarks = uoEMAlarmOpenList.value[i].Remarks;
                iuEMAlarmOpenList.value[j].RptBy = uoEMAlarmOpenList.value[i].Reported_By;
                iuEMAlarmOpenList.value[j].RptFailureClass = uoEMAlarmOpenList.value[i].Reported_Failure_Class;
                iuEMAlarmOpenList.value[j].RptProblemCode = uoEMAlarmOpenList.value[i].Reported_Problem_Code;
                iuEMAlarmOpenList.value[j].RptTime = uoEMAlarmOpenList.value[i].Report_time;
                iuEMAlarmOpenList.value[j].WODesc = uoEMAlarmOpenList.value[i].WO_Desc;
                iuEMAlarmOpenList.value[j].WOPriority = uoEMAlarmOpenList.value[i].Work_Order_Priority;
                iuEMAlarmOpenList.value[j].RptFailureClass = uoEMAlarmOpenList.value[i].Reported_Failure_Class;

                //_msgIDs[j] = uoEMAlarmOpenList.value[i].unique_id;
                j++;
            }
        }


        // send to umh
        boolean res = false;
        try {
            res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_EMALARMOPEN(id,
                iuEMAlarmOpenList.value);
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
            int[] msgIDs = new int[uoEMAlarmOpenList.value.length];
            for (int i=0; i<uoEMAlarmOpenList.value.length; i++)
                msgIDs[i] = uoEMAlarmOpenList.value[i].unique_id;
            try {
                UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id,
                    UConsts.BUFTYPE_MSGSENT_EMAS, msgIDs);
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
        //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmOpenToText(UConsts.BUFTYPE_EMAS, UConfigs.getBufferMaxBatchSize(), null));
        String id = _locator.logger.getFormattedIncidentID();
        _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOEMALARMOPEN_START);
        try {
            umhinterface.UMH.Seq_EMASAlarmOpenHolder iuEMAlarmOpenList = getData(id);

            if ( (iuEMAlarmOpenList != null) && (iuEMAlarmOpenList.value != null) && (iuEMAlarmOpenList.value.length > 0)) {
                // Data retrieved from the send buffer at OIE
                itransport.ITPT_UMH_ITSAlarmOpen_ListHolder tempList = new itransport.ITPT_UMH_ITSAlarmOpen_ListHolder();
                tempList.value = new itransport.ITPT_UMH_ITSAlarmOpen[iuEMAlarmOpenList.value.length];
                int i = 0;
                while (i < iuEMAlarmOpenList.value.length) {
                    tempList.value[i] = new itransport.ITPT_UMH_ITSAlarmOpen();
                    tempList.value[i].Alarm_ID = iuEMAlarmOpenList.value[i].AlarmID;
                    tempList.value[i].Alarm_Start_Time = iuEMAlarmOpenList.value[i].AlarmStartTime;
                    tempList.value[i].Asset_Code = iuEMAlarmOpenList.value[i].AssetCode;
                    tempList.value[i].Caller_Contact_No = iuEMAlarmOpenList.value[i].CallerContactNo;
                    tempList.value[i].Caller_Name = iuEMAlarmOpenList.value[i].CallerName;
                    tempList.value[i].Caller_Time = iuEMAlarmOpenList.value[i].CallerTime;
                    tempList.value[i].Confirm_Flag = iuEMAlarmOpenList.value[i].ConfirmFlag;
                    tempList.value[i].CSO_Name = iuEMAlarmOpenList.value[i].CSOName;
                    tempList.value[i].Origin = iuEMAlarmOpenList.value[i].Origin;
                    tempList.value[i].Remarks = iuEMAlarmOpenList.value[i].Remarks;
                    tempList.value[i].Reported_By = iuEMAlarmOpenList.value[i].RptBy;
                    tempList.value[i].Reported_Failure_Class = iuEMAlarmOpenList.value[i].RptFailureClass;
                    tempList.value[i].Reported_Problem_Code = iuEMAlarmOpenList.value[i].RptProblemCode;
                    tempList.value[i].Report_time = iuEMAlarmOpenList.value[i].RptTime;
                    tempList.value[i].Work_Order_Priority = iuEMAlarmOpenList.value[i].WOPriority;
                    tempList.value[i].WO_Desc = iuEMAlarmOpenList.value[i].WODesc;
                    i++;
                }

                params = ULogConverter.uoReqMsgAlarmOpenToText(UConsts.BUFTYPE_REQOPEN_EMAS, UConfigs.getBufferMaxBatchSize(), tempList);
                //msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, params);
                _locator.logger.info(_clName, "", id + " " + params, UConsts.ERRCODE_PTHD_UOEMALARMOPEN_GETDATA);
                boolean res = false;
                try {
                    // [20060129] TMY: use new implementation for UCorbaManager & UCorbaClientUMH
                    //res = _locator.corbaManager.corbaClientUMH.ITPT_UMH_EMALARMOPEN(id, iuEMAlarmOpenList.value);
                    res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_EMALARMOPEN(id, iuEMAlarmOpenList.value);

                    if (res) {
                        _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOEMALARMOPEN_DONE);
                    }
                    else {
                        _locator.logger.warn(_clName, "", id + " " + params, UConsts.ERRCODE_PTHD_UOEMALARMOPEN_FAIL);
                    }
                }
                // [20060129] TMY: use common handler for all exceptions
                catch (Exception ex) {
                    _log.warn(_clName, ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_UOEMALARMOPEN_FAIL);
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
                        //_locator.corbaManager.corbaClientOIE.UO_Message_Sent(id, UConsts.BUFTYPE_EMAS, _msgIDs);
                        UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id, UConsts.BUFTYPE_MSGSENT_EMAS, _msgIDs);
                    }
                    catch (Exception ex) {
                        _log.warn(_clName, ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_UOEMALARMOPEN_FAIL);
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
                _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOEMALARMOPEN_NODATA);
        }
        catch (Exception ex) {
            _log.warn(_clName, ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_UOEMALARMOPEN_FAIL);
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
    private umhinterface.UMH.Seq_EMASAlarmOpenHolder getData(String id) throws Exception {
        itransport.ITPT_UMH_ITSAlarmOpen_ListHolder uoEMAlarmOpenList = null;
        // Query OIE for data in send buffer
        try {
            // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
            //uoEMAlarmOpenList = _locator.corbaManager.corbaClientOIE.UO_Request_Message_AlarmOpen(id, UConsts.BUFTYPE_EMAS, UConfigs.getBufferMaxBatchSize());
            uoEMAlarmOpenList = UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Request_Message_AlarmOpen(id, UConsts.BUFTYPE_REQOPEN_EMAS, UConfigs.getBufferMaxBatchSize());

            if ((uoEMAlarmOpenList != null) && (uoEMAlarmOpenList.value != null) && (uoEMAlarmOpenList.value.length > 0)) {
                _msgIDs = new int[uoEMAlarmOpenList.value.length];
                umhinterface.UMH.Seq_EMASAlarmOpenHolder iuEMAlarmOpenList = new umhinterface.UMH.Seq_EMASAlarmOpenHolder();
                iuEMAlarmOpenList.value = new umhinterface.UMH.GenericAlarmOpen[uoEMAlarmOpenList.value.length];

                int j = 0;
                for (int i = 0; i < uoEMAlarmOpenList.value.length; i++) {
                    if (uoEMAlarmOpenList.value[i] != null) {
                        // map OIE idl data format to umh idl data format
                        iuEMAlarmOpenList.value[j] = new umhinterface.UMH.GenericAlarmOpen();
                        iuEMAlarmOpenList.value[j].AlarmID = uoEMAlarmOpenList.value[i].Alarm_ID;
                        iuEMAlarmOpenList.value[j].AlarmStartTime = uoEMAlarmOpenList.value[i].Alarm_Start_Time;
                        iuEMAlarmOpenList.value[j].AssetCode = uoEMAlarmOpenList.value[i].Asset_Code;
                        iuEMAlarmOpenList.value[j].CallerContactNo = uoEMAlarmOpenList.value[i].Caller_Contact_No;
                        iuEMAlarmOpenList.value[j].CallerName = uoEMAlarmOpenList.value[i].Caller_Name;
                        iuEMAlarmOpenList.value[j].CallerTime = uoEMAlarmOpenList.value[i].Caller_Time;
                        iuEMAlarmOpenList.value[j].ConfirmFlag = uoEMAlarmOpenList.value[i].Confirm_Flag;
                        iuEMAlarmOpenList.value[j].CSOName = uoEMAlarmOpenList.value[i].CSO_Name;
                        iuEMAlarmOpenList.value[j].Origin = uoEMAlarmOpenList.value[i].Origin;
                        iuEMAlarmOpenList.value[j].Remarks = uoEMAlarmOpenList.value[i].Remarks;
                        iuEMAlarmOpenList.value[j].RptBy = uoEMAlarmOpenList.value[i].Reported_By;
                        iuEMAlarmOpenList.value[j].RptFailureClass = uoEMAlarmOpenList.value[i].Reported_Failure_Class;
                        iuEMAlarmOpenList.value[j].RptProblemCode = uoEMAlarmOpenList.value[i].Reported_Problem_Code;
                        iuEMAlarmOpenList.value[j].RptTime = uoEMAlarmOpenList.value[i].Report_time;
                        iuEMAlarmOpenList.value[j].WODesc = uoEMAlarmOpenList.value[i].WO_Desc;
                        iuEMAlarmOpenList.value[j].WOPriority = uoEMAlarmOpenList.value[i].Work_Order_Priority;
                        iuEMAlarmOpenList.value[j].RptFailureClass = uoEMAlarmOpenList.value[i].Reported_Failure_Class;

                        _msgIDs[j] = uoEMAlarmOpenList.value[i].unique_id;
                        j++;
                    }
                }
                return iuEMAlarmOpenList;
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