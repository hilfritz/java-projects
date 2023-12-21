package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_UOAlarmClose</p>
 * <p>Description: Periodically check the closed alarm send buffer for closed alarms to be sent to UMH</p>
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

public class UPeriodicThread_UOAlarmClose extends UPeriodicThread {
//    private static int[] _msgIDs = null;

    public UPeriodicThread_UOAlarmClose() {
        super(UConfigs.getBufferMinCheckInterval());
    }

    @Override
	void performTask() {
        String id = _log.getFormattedIncidentID();

        // Query OIE for data in send buffer
        itransport.ITPT_UMH_GLAlarmClose_ListHolder uoAlarmCloseList = null;
        try {
            uoAlarmCloseList = UCorbaManager_New.getInstance().getCorbaClientOIE().
                UO_Request_Message_AlarmClosed(id, UConsts.BUFTYPE_REQCLOSE_OTHERS,
                                               UConfigs.getBufferMaxBatchSize());
            if ( (uoAlarmCloseList == null) || (uoAlarmCloseList.value == null) ||
                (uoAlarmCloseList.value.length <= 0)) {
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

        // convert data into itpt_umh format
        itransport.oim.intf.umh.corba.Seq_AlarmCloseHolder iuAlarmCloseList = new itransport.oim.intf.umh.corba.Seq_AlarmCloseHolder();
        iuAlarmCloseList.value = new itransport.oim.intf.umh.corba.GenericAlarmClose[uoAlarmCloseList.value.length];

        int j = 0;
        for (int i = 0; i < uoAlarmCloseList.value.length; i++) {
            if (uoAlarmCloseList.value[i] != null) {
                // map OIE idl data format to umh idl data format
                iuAlarmCloseList.value[j] = new itransport.oim.intf.umh.corba.GenericAlarmClose();
                iuAlarmCloseList.value[j].AlarmCloseTime = uoAlarmCloseList.value[i].Alarm_Cose_Time;
                iuAlarmCloseList.value[j].WOIDs = new String[uoAlarmCloseList.value[i].Work_Order_ID.length];
                int m = 0;
                for (int k = 0; k < uoAlarmCloseList.value[i].Work_Order_ID.length; k++) {
                    if (uoAlarmCloseList.value[i].Work_Order_ID[k] != null) {
                        iuAlarmCloseList.value[j].WOIDs[m] = uoAlarmCloseList.value[i].Work_Order_ID[k];
                        m++;
                    }
                }

                //_msgIDs[j] = uoAlarmCloseList.value[i].unique_id;
                j++;
            }
        }

        // send to umh
        boolean res = false;
        try {
            res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_ALARMCLOSE(id,
                iuAlarmCloseList.value);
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
            int[] msgIDs = new int[uoAlarmCloseList.value.length];
            for (int i=0; i<msgIDs.length; i++)
                msgIDs[i] = uoAlarmCloseList.value[i].unique_id;
            try {
                UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id,
                    UConsts.BUFTYPE_MSGSENT_OTHERS_CLOSE, msgIDs);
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
        String id = _log.getFormattedIncidentID();
        _log.info(_clName, "", id + " UO_Request_Message_AlarmClosed() started", 0);
        try {
            umhinterface.UMH.Seq_AlarmCloseHolder iuAlarmCloseList = getData(id);

            if ((iuAlarmCloseList != null) && (iuAlarmCloseList.value != null) && (iuAlarmCloseList.value.length > 0)) {
                itransport.ITPT_UMH_GLAlarmClose_ListHolder tempList = new itransport.ITPT_UMH_GLAlarmClose_ListHolder();
                tempList.value = new itransport.ITPT_UMH_GLAlarmClose[iuAlarmCloseList.value.length];
                int i = 0;
                while (i < iuAlarmCloseList.value.length) {
                    tempList.value[i] = new itransport.ITPT_UMH_GLAlarmClose();
                    tempList.value[i].Alarm_Cose_Time = iuAlarmCloseList.value[i].AlarmCloseTime;
                    int j = 0;
                    while (j < iuAlarmCloseList.value[i].WOIDs.length) {
                        tempList.value[i].Work_Order_ID = new String[iuAlarmCloseList.value[i].WOIDs.length];
                        tempList.value[i].Work_Order_ID[j] = iuAlarmCloseList.value[i].WOIDs[j];
                        j++;
                    }
                    tempList.value[i].unique_id = _msgIDs[i];
                    i++;
                }

                params = ULogConverter.uoReqMsgAlarmCloseToText(UConsts.BUFTYPE_REQCLOSE_OTHERS, UConfigs.getBufferMaxBatchSize(), tempList);
                _log.info(_clName, "", id + " UO_Request_Message_AlarmClosed() completed. Data fetched " + params, 0);
                boolean res = false;
                try {
                    // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientUMH
                    res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_ALARMCLOSE(id, iuAlarmCloseList.value);

                    if (res) {
                        _log.info(_clName, "", id + " ITPT_UMH_ALARMCLOSE() completed", 0);
                    }
                    else {
                        _log.warn(_clName, "", id + " ITPT_UMH_ALARMCLOSE() failed. " + params, 0);
                    }
                }
                // [20060129] TMY: use common handler for all exceptions
                catch (Exception ex) {
                    _log.warn(_clName, ex.toString(), id + " ITPT_UMH_ALARMCLOSE() failed. " + params, 0);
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
                        UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id, UConsts.BUFTYPE_MSGSENT_OTHERS_CLOSE, _msgIDs);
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
                _log.info(_clName, "", id + " UO_Request_Message_AlarmClosed() completed. No data fetched", 0);
        }
        catch (Exception ex) {
            _log.warn(_clName, ex.toString(), id + " UO_Request_Message_AlarmClosed() failed. " + params, 0);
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
    private umhinterface.UMH.Seq_AlarmCloseHolder getData(String id) throws Exception {
        // Query OIE for data in send buffer
        itransport.ITPT_UMH_GLAlarmClose_ListHolder uoAlarmCloseList = UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Request_Message_AlarmClosed(id, UConsts.BUFTYPE_REQCLOSE_OTHERS, UConfigs.getBufferMaxBatchSize());
        if ((uoAlarmCloseList != null) && (uoAlarmCloseList.value != null) && (uoAlarmCloseList.value.length > 0)) {
            _msgIDs = new int[uoAlarmCloseList.value.length];
            umhinterface.UMH.Seq_AlarmCloseHolder iuAlarmCloseList = new umhinterface.UMH.Seq_AlarmCloseHolder();
            iuAlarmCloseList.value = new umhinterface.UMH.GenericAlarmClose[uoAlarmCloseList.value.length];

            int j = 0;
            for (int i = 0; i < uoAlarmCloseList.value.length; i++) {
                if (uoAlarmCloseList.value[i] != null) {
                    // map OIE idl data format to umh idl data format
                    iuAlarmCloseList.value[j] = new umhinterface.UMH.GenericAlarmClose();
                    iuAlarmCloseList.value[j].AlarmCloseTime = uoAlarmCloseList.value[i].Alarm_Cose_Time;
                    iuAlarmCloseList.value[j].WOIDs = new String[uoAlarmCloseList.value[i].Work_Order_ID.length];
                    int m = 0;
                    for (int k = 0; k < uoAlarmCloseList.value[i].Work_Order_ID.length; k++) {
                        if (uoAlarmCloseList.value[i].Work_Order_ID[k] != null) {
                            iuAlarmCloseList.value[j].WOIDs[m] = uoAlarmCloseList.value[i].Work_Order_ID[k];
                            m++;
                        }
                    }

                    _msgIDs[j] = uoAlarmCloseList.value[i].unique_id;
                    j++;
                }
            }
            return iuAlarmCloseList;
        }
        else {
            return null;
        }
    }
*/
}