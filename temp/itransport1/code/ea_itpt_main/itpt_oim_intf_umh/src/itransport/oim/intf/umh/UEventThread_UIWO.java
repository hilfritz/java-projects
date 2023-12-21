package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UEventThread_UIWO</p>
 * <p>Description: Handle work orders from UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050422  TMY       Log exception stack trace to file
 * 5.5        20050516  TMY       Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
 * 6.3.1      20060129  TMY       use common handler for all exceptions within WO()
 * 6.3.1      20060129  TMY       use new implementation of UCorbaManager & UCorbaClientOIE
 * 6.3.1      20060129  TMY       deprecate implementation within performTask()
 */

public class UEventThread_UIWO extends UEventDrivenThread {
    public static UMemoryBufferInWO _woBuffer = null;
    private static ULocator _locator = null;

    private static final int TASKCODE_WO = 1;

    public UEventThread_UIWO(ULocator locator) {
        super();
        _locator = locator;
        _woBuffer = new UMemoryBufferInWO();
    }

    // [20060129] TMY: method deprecated
    @Override
	void performTask() {
        /*
        int index = 0;
        try {
            for (int i = 0; i < super._taskQueue.size(); i++) {
                Task task = (Task)super._taskQueue.get(i);
                umhinterface.UMH.Seq_WOHolder woSeq = (umhinterface.UMH.Seq_WOHolder) _woBuffer.get(
                    i);
                if ( (!task.taskCompleted) && (!task.taskException) && (woSeq.value != null)) {
                    itransport.UMH_ITPT_WO[] uoWOs = new itransport.UMH_ITPT_WO[woSeq.value.length];

                    for (int j = 0; j < woSeq.value.length; j++) {
                        umhinterface.UMH.WO uiWO = _woBuffer.peek();
                        uoWOs[j] = new itransport.UMH_ITPT_WO();

                        uoWOs[j].Alarm_Close_Time = woSeq.value[j].AlarmCloseTime;
                        uoWOs[j].Alarm_ID = woSeq.value[j].AlarmID;
                        uoWOs[j].Caller_Contact_No = woSeq.value[j].CallerContactNo;
                        uoWOs[j].Caller_Name = woSeq.value[j].CallerName;
                        uoWOs[j].Caller_Time = woSeq.value[j].CallerTime;
                        uoWOs[j].Contractor_ID = woSeq.value[j].ContractorID;
                        uoWOs[j].CSO_Name = woSeq.value[j].CSOName;
                        uoWOs[j].Equipment_Code = woSeq.value[j].EqptCode;
                        uoWOs[j].Failure_Class = woSeq.value[j].FailureClass;
                        uoWOs[j].Fault_Onsite_Indicator = woSeq.value[j].FaultOnsiteIndicator;
                        uoWOs[j].Location_Code = woSeq.value[j].LocCode;
                        uoWOs[j].Parent_Work_Order_ID = woSeq.value[j].ParentWOID;
                        uoWOs[j].Problem_Code = woSeq.value[j].ProblemCode;
                        uoWOs[j].Problem_Occurred_Time = woSeq.value[j].ProblemOccurredTime;
                        uoWOs[j].Remarks = woSeq.value[j].Remarks;
                        uoWOs[j].Reported_Failure_Class = woSeq.value[j].RptFailureClass;
                        uoWOs[j].Reported_Problem_Code = woSeq.value[j].RptProblemCode;
                        uoWOs[j].Status = woSeq.value[j].Status;
                        uoWOs[j].Status_Time = woSeq.value[j].StatusTime;
                        uoWOs[j].Work_Order_Hierarchy = woSeq.value[j].WOHierarchy;
                        uoWOs[j].Work_Order_ID = woSeq.value[j].WOID;
                        uoWOs[j].Work_Order_Priority = woSeq.value[j].WOPriority;
                        uoWOs[j].WO_Description = woSeq.value[j].WODesc;
                    }
                    if (_locator.corbaManager.corbaClientOIE.UO_Work_Order(_locator.logger.getFormattedIncidentID(), uoWOs)) {
                        // this method can only return true
                        task.taskResultBoolean = true;
                        task.taskCompleted = true;
                        super._taskQueue.setElementAt(task, i);
                    }
                    index++;
                }
            }
        }
        catch (Exception e) {
            // [20050422] TMY: log exception stack trace
            _locator.logger.exception(e);

            for (int i = index; i < super._taskQueue.size(); i++) {
                Task task = (Task) super._taskQueue.get(i);
                if (task != null) {
                    task.taskResultBoolean = false;
                    task.taskCompleted = true; // forced removal of the failed tasks
                    task.taskException = true;
                    task.taskExceptionDesc = e.toString();
                    super._taskQueue.setElementAt(task, i);
                }
            }
        }

        _woBuffer.clear();
        */
    }

    // [20050516] TMY: Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
    public synchronized boolean WO(String id, itransport.oim.intf.umh.corba.WO[] woArray) {
        String params = ULogConverter.woArrayToText(woArray);
        try {
            _log.debug( "", id + " " + params, UConsts.ERRCODE_ETHD_UIWO_START);
            boolean res = sendToOIE(id, woArray);
            if (res)
                _log.debug( "", id, UConsts.ERRCODE_ETHD_UIWO_DONE);
            else
                _log.warn( "", id + " " + params, UConsts.ERRCODE_ETHD_UIWO_FAIL);
            return res;
        }
        // [20060129] TMY: use common handler for all exceptions
        /*
        catch (OIENotConnectedException ex) {
            _locator.logger.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_ETHD_UIWO_FAIL);

            // [20050422] TMY: log exception stack trace
            _locator.logger.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        catch (SystemException ex) {
            _locator.logger.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_ETHD_UIWO_FAIL);

            // [20050422] TMY: log exception stack trace
            _locator.logger.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        */
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_ETHD_UIWO_FAIL);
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

    private boolean sendToOIE(String id, itransport.oim.intf.umh.corba.WO[] uiWOs) throws Exception {
        boolean res = false;
        if ((uiWOs != null) && (uiWOs.length > 0)) {
            try {
                itransport.UMH_ITPT_WO[] uoWOs = new itransport.UMH_ITPT_WO[uiWOs.length];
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
                // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
                //res = _locator.corbaManager.corbaClientOIE.UO_Work_Order(id, uoWOs);
                res = UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Work_Order(id, uoWOs);
            }
            catch (Exception ex) {
                throw ex;
            }
        }
        return res;
    }
}