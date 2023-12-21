package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UEventThread_UIDupAlarmList</p>
 * <p>Description: Handle duplicate alarm messages from UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version  Date      Author    Remarks
 * ------------------------------------
 * 1.1      20050228  TMY       Removed catching & handling of SystemException for sendToOIE(), as it will be handled by CorbaClientOIE
 * 5.2      20050422  TMY       Log exception stack trace to file
 * 5.5      20050516  TMY       Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
 * 6.3.1    20060129  TMY       use common handler for all exceptions within WO()
 * 6.3.1    20060129  TMY       use new implementation of UCorbaManager & UCorbaClientOIE
 * 6.3.1    20060129  TMY       deprecate implementation within performTask()
 */

@Deprecated
public class UEventThread_UIDupAlarmList extends UEventDrivenThread {

    private ULocator _locator = null;
    private UCorbaClientOIE _clientOIE = null;
    private UMemoryBufferInDupAlarmList _dupAlarmWOListBuffer = null;

    private static final int TASKCODE_DUPALARMLIST = 1;

    public UEventThread_UIDupAlarmList(ULocator locator) {
        super();
        _locator = locator;
        _dupAlarmWOListBuffer = new UMemoryBufferInDupAlarmList();
    }

    @Override
	void performTask() {
      }

    // [20050516] TMY: Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
    private boolean sendToOIE(String id, itransport.oim.intf.umh.corba.DupAlarmWOList[] uiDupAlarmWOListArray) throws Exception {
        boolean res = false;
        if ((uiDupAlarmWOListArray != null) && (uiDupAlarmWOListArray.length > 0)) {
            getEltFromArray:
            for (int i = 0; i < uiDupAlarmWOListArray.length; i++) {
                if (!((uiDupAlarmWOListArray[i] != null) && (uiDupAlarmWOListArray[i].AlarmObj != null) && (uiDupAlarmWOListArray[i].WOIDs != null) && (uiDupAlarmWOListArray[i].WOIDs.length > 0)))
                    continue getEltFromArray;

                String contents = ULogConverter.MSGSEG_DELIM +  ULogConverter.dupAlarmWOListToText(uiDupAlarmWOListArray[i]) + ULogConverter.MSGSEG_DELIM;
                //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, contents);
                _log.debug( "", id + " " + contents, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_UOSEND_START);

                // convert to UMHIntf-OIE format
                itransport.ITPT_UMH_ITSAlarmOpen alarm = new itransport.ITPT_UMH_ITSAlarmOpen();

                alarm.Alarm_ID = uiDupAlarmWOListArray[i].AlarmObj.AlarmID;
                alarm.Alarm_Start_Time = uiDupAlarmWOListArray[i].AlarmObj.AlarmStartTime;
                alarm.Asset_Code = uiDupAlarmWOListArray[i].AlarmObj.AssetCode;
                alarm.Caller_Contact_No = uiDupAlarmWOListArray[i].AlarmObj.CallerContactNo;
                alarm.Caller_Name = uiDupAlarmWOListArray[i].AlarmObj.CallerName;
                alarm.Caller_Time = uiDupAlarmWOListArray[i].AlarmObj.CallerTime;
                alarm.Confirm_Flag = uiDupAlarmWOListArray[i].AlarmObj.ConfirmFlag;
                alarm.CSO_Name = uiDupAlarmWOListArray[i].AlarmObj.CSOName;
                alarm.Origin = uiDupAlarmWOListArray[i].AlarmObj.Origin;
                alarm.Remarks = uiDupAlarmWOListArray[i].AlarmObj.Remarks;
                alarm.Reported_By = uiDupAlarmWOListArray[i].AlarmObj.RptBy;
                alarm.Reported_Failure_Class = uiDupAlarmWOListArray[i].AlarmObj.RptFailureClass;
                alarm.Reported_Problem_Code = uiDupAlarmWOListArray[i].AlarmObj.RptProblemCode;
                alarm.Report_time = uiDupAlarmWOListArray[i].AlarmObj.RptTime;
                alarm.Work_Order_Priority = uiDupAlarmWOListArray[i].AlarmObj.WOPriority;
                alarm.WO_Desc = uiDupAlarmWOListArray[i].AlarmObj.WODesc;

                String[] dupWOIDList = uiDupAlarmWOListArray[i].WOIDs;

                // send to OIE
                // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
                try {
                    //_locator.corbaManager.corbaClientOIE.UO_Duplicate_Alarm(id, alarm, dupWOIDList);
                    UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Duplicate_Alarm(id, alarm, dupWOIDList);
                    _log.debug( "", id, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_UOSEND_DONE);
                }
                catch (Exception ex) {
                    _log.warn( ex.toString(), id + " " + contents, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_UOSEND_FAIL);
                    _log.exception(ex);
                    throw ex;
                }
            }
            res = true;
        }

        return res;
    }

    // [20050516] TMY: Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
    public synchronized boolean dupAlarmList(String id, itransport.oim.intf.umh.corba.DupAlarmWOList[] uiDupAlarmWOListArray) {
        String params = ULogConverter.dupAlarmWOListArrayToText(uiDupAlarmWOListArray);
        //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, params);
        try {
            _log.debug( "", id + " " + params, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_START);
            boolean res = sendToOIE(id, uiDupAlarmWOListArray);
            if (res)
                _log.debug( "", id, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_DONE);
            else
                _log.warn( "", id + " " + params, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_FAIL);
            return res;
        }
        // [20060129] TMY: use common handler for all exceptions
        /*
        catch (OIENotConnectedException ex) {
            _locator.logger.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_FAIL);

            // [20050422] TMY: log exception stack trace
            _locator.logger.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        catch (SystemException ex) {
            _locator.logger.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_FAIL);

            // [20050422] TMY: log exception stack trace
            _locator.logger.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        */
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_ETHD_UIDUPALARMLIST_FAIL);
            _log.exception(ex);
            if (ex instanceof SystemException) {
                new Thread(new Runnable(){
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleIntLinkFailure();
                    }
                }).start();
            }
        }
        return false;
    }
}