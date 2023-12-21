package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_UOGLAlarmClose</p>
 * <p>Description: Periodically check the GLIDE closed alarm send buffer for closed alarms to be sent to UMH</p>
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

public class UPeriodicThread_UOGLAlarmClose extends UPeriodicThread {
//    private int _bufferType = 1;
//    private int _bufferMaxBatchSize = 0;
//    private UCorbaClientUMH _clientUMH = null;
//    private UCorbaClientOIE _clientOIE = null;
//    private static int[] _msgIDs = null;
//    private static ULocator _locator = null;

    public UPeriodicThread_UOGLAlarmClose(ULocator locator) {
        super(UConfigs.getBufferMinCheckInterval());
//        _locator = locator;
    }


    @Override
	void performTask() {
        String id = _log.getFormattedIncidentID();

        // query OIE's send buffer for available data
        itransport.ITPT_UMH_GLAlarmClose_ListHolder uoGLAlarmCloseList = null;
        try {
            uoGLAlarmCloseList = UCorbaManager_New.getInstance().getCorbaClientOIE().
                UO_Request_Message_AlarmClosed(id, UConsts.BUFTYPE_REQCLOSE_GLIDE,
                                               UConfigs.getBufferMaxBatchSize());
            if ( (uoGLAlarmCloseList == null) || (uoGLAlarmCloseList.value == null) ||
                (uoGLAlarmCloseList.value.length <= 0)) {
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
        itransport.oim.intf.umh.corba.Seq_GLIDEAlarmCloseHolder iuGLAlarmCloseList = new itransport.oim.intf.umh.corba.Seq_GLIDEAlarmCloseHolder();
        iuGLAlarmCloseList.value = new itransport.oim.intf.umh.corba.GenericAlarmClose[uoGLAlarmCloseList.value.length];
        int j = 0;
        for (int i = 0; i < uoGLAlarmCloseList.value.length; i++) {
            if (uoGLAlarmCloseList.value[i] != null) {
                // map OIE idl data format to umh idl data format
                iuGLAlarmCloseList.value[j] = new itransport.oim.intf.umh.corba.GenericAlarmClose();
                iuGLAlarmCloseList.value[j].AlarmCloseTime = uoGLAlarmCloseList.value[i].Alarm_Cose_Time;
                iuGLAlarmCloseList.value[j].WOIDs = new String[uoGLAlarmCloseList.value[i].Work_Order_ID.length];
                int m = 0;
                for (int k = 0; k < uoGLAlarmCloseList.value[i].Work_Order_ID.length; k++) {
                    if (uoGLAlarmCloseList.value[i].Work_Order_ID[k] != null) {
                        iuGLAlarmCloseList.value[j].WOIDs[m] = uoGLAlarmCloseList.value[i].Work_Order_ID[k];
                        m++;
                    }
                }

                //_msgIDs[j] = uoGLAlarmCloseList.value[i].unique_id;
                j++;
            }
        }

        // send to umh
        boolean res = false;
        try {
            res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_GLALARMCLOSE(id,
                iuGLAlarmCloseList.value);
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
            int[] msgIDs = new int[uoGLAlarmCloseList.value.length];
            for (int i=0; i<msgIDs.length; i++)
                msgIDs[i] = uoGLAlarmCloseList.value[i].unique_id;
            try {
                UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id,
                    UConsts.BUFTYPE_MSGSENT_GLIDE_CLOSE, msgIDs);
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
        //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoReqMsgAlarmCloseToText(UConsts.BUFTYPE_GLIDE, UConfigs.getBufferMaxBatchSize(), null));
        String id = _locator.logger.getFormattedIncidentID();
        _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOGLALARMCLOSE_START);
        try {
            umhinterface.UMH.Seq_GLIDEAlarmCloseHolder iuGLAlarmCloseList = getData(id);

            if ((iuGLAlarmCloseList != null) && (iuGLAlarmCloseList.value != null) && (iuGLAlarmCloseList.value.length > 0)) {
                itransport.ITPT_UMH_GLAlarmClose_ListHolder tempList = new itransport.ITPT_UMH_GLAlarmClose_ListHolder();
                tempList.value = new itransport.ITPT_UMH_GLAlarmClose[iuGLAlarmCloseList.value.length];
                int i = 0;
                while (i < iuGLAlarmCloseList.value.length) {
                    tempList.value[i] = new itransport.ITPT_UMH_GLAlarmClose();
                    tempList.value[i].Alarm_Cose_Time = iuGLAlarmCloseList.value[i].AlarmCloseTime;
                    int j = 0;
                    while (j < iuGLAlarmCloseList.value[i].WOIDs.length) {
                        tempList.value[i].Work_Order_ID = new String[iuGLAlarmCloseList.value[i].WOIDs.length];
                        tempList.value[i].Work_Order_ID[j] = iuGLAlarmCloseList.value[i].WOIDs[j];
                        j++;
                    }
                    i++;
                }

                params = ULogConverter.uoReqMsgAlarmCloseToText(UConsts.BUFTYPE_REQOPEN_GLIDE, UConfigs.getBufferMaxBatchSize(), tempList);
                //msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, params);
                _locator.logger.info(_clName, "", id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMCLOSE_GETDATA);
                boolean res = false;
                try {
                    // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientUMH
                    //res = _locator.corbaManager.corbaClientUMH.ITPT_UMH_GLALARMCLOSE(id, iuGLAlarmCloseList.value);
                    UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_GLALARMCLOSE(id, iuGLAlarmCloseList.value);

                    if (res) {
                        _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOGLALARMCLOSE_DONE);
                    }
                    else {
                        _locator.logger.warn(_clName, "", id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMCLOSE_FAIL);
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
                        //_locator.corbaManager.corbaClientOIE.UO_Message_Sent(id, UConsts.BUFTYPE_GLIDE_CLOSE, _msgIDs);
                        UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Message_Sent(id, UConsts.BUFTYPE_MSGSENT_GLIDE_CLOSE, _msgIDs);
                    }
                   catch (Exception ex) {
                       _log.warn(_clName, ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMCLOSE_FAIL);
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
                _locator.logger.info(_clName, "", id, UConsts.ERRCODE_PTHD_UOGLALARMCLOSE_NODATA);
        }
        catch (Exception ex) {
            _log.warn(_clName, ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_UOGLALARMCLOSE_FAIL);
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
    private umhinterface.UMH.Seq_GLIDEAlarmCloseHolder getData(String id) throws Exception {
        // Query OIE for data in send buffer
        //itransport.ITPT_UMH_GLAlarmClose_ListHolder uoGLAlarmCloseList = _locator.corbaManager.corbaClientOIE.UO_Request_Message_AlarmClosed(id, UConsts.BUFTYPE_REQOPEN_GLIDE, UConfigs.getBufferMaxBatchSize());
        itransport.ITPT_UMH_GLAlarmClose_ListHolder uoGLAlarmCloseList = UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Request_Message_AlarmClosed(id, UConsts.BUFTYPE_REQCLOSE_GLIDE, UConfigs.getBufferMaxBatchSize());
        if ((uoGLAlarmCloseList != null) && (uoGLAlarmCloseList.value != null) && (uoGLAlarmCloseList.value.length > 0)) {
            _msgIDs = new int[uoGLAlarmCloseList.value.length];
            umhinterface.UMH.Seq_GLIDEAlarmCloseHolder iuGLAlarmCloseList = new umhinterface.UMH.Seq_GLIDEAlarmCloseHolder();
            iuGLAlarmCloseList.value = new umhinterface.UMH.GenericAlarmClose[uoGLAlarmCloseList.value.length];

            int j = 0;
            for (int i = 0; i < uoGLAlarmCloseList.value.length; i++) {
                if (uoGLAlarmCloseList.value[i] != null) {
                    // map OIE idl data format to umh idl data format
                    iuGLAlarmCloseList.value[j] = new umhinterface.UMH.GenericAlarmClose();
                    iuGLAlarmCloseList.value[j].AlarmCloseTime = uoGLAlarmCloseList.value[i].Alarm_Cose_Time;
                    iuGLAlarmCloseList.value[j].WOIDs = new String[uoGLAlarmCloseList.value[i].Work_Order_ID.length];
                    int m = 0;
                    for (int k = 0; k < uoGLAlarmCloseList.value[i].Work_Order_ID.length; k++) {
                        if (uoGLAlarmCloseList.value[i].Work_Order_ID[k] != null) {
                            iuGLAlarmCloseList.value[j].WOIDs[m] = uoGLAlarmCloseList.value[i].Work_Order_ID[k];
                            m++;
                        }
                    }

                    _msgIDs[j] = uoGLAlarmCloseList.value[i].unique_id;
                    j++;
                }
            }
            return iuGLAlarmCloseList;
        }
        else {
            return null;
        }
    }
 */
}