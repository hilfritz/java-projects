package itransport.oim.intf.umh;

import java.util.Vector;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_IUEqpStatus</p>
 * <p>Description: Periodically check the equipment status send buffer for data to be sent to UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050304  TMY       Delete eqpt status sent by CORBA call from database unless exception is encountered
 * 3.3        20050411  TMY       Set getData() as a synchronized method
 * 5.2        20050426  TMY       Log exception stack trace to file
 * 5.5        20050516  TMY       Suppress displaying of CORBA method invocation unless data is available
 * 6.0.1      20050819  TMY       Handle accessing of eqpstatus send buffer within a synchronized block
 * 6.1.1      20051202  TMY       Modify performTask() to use new implementation of UDBBufferOutEqpStatus
 * 6.3.1      20060129  TMY       Use new implementation of UCorbaManager & UCorbaClientUMH
 * 6.3.1      20060129  TMY       Use common handler for all exceptions within performTask()
 */

public class UPeriodicThread_IUEqpStatus extends UPeriodicThread {
    private static ULocator _locator = null;

    public UPeriodicThread_IUEqpStatus(ULocator locator) {
        super(UConfigs.getBufferMinCheckInterval());
        _locator = locator;
    }

    // [20050426] TMY: log exception stack trace
    // [20050516] TMY: Suppress displaying of CORBA method invocation unless data is available
    // [20051202] TMY: Modify method to use new implementation of UDBBufferOutEqpStatus
    @Override
	void performTask() {
        String params = "";
        String id = _log.getFormattedIncidentID();
        try {
            // [20050819] TMY: Handle accessing of eqpstatus send buffer within a synchronized block
            synchronized(ULocator.bufferLockOutEqpStatus) {
                _log.info( "", id, UConsts.ERRCODE_PTHD_IUEQPSTATUS_START);

                itransport.oim.intf.umh.corba.Seq_EqptStatusHolder iuEqpStatusList = null;
                Vector taggedRecsEqpStatus = (Vector) _locator.bufferManager.getDBBufferOutEqpStatus().get();
                if ((taggedRecsEqpStatus != null) && (taggedRecsEqpStatus.size() > 0)) {
                    int taggedRecCnt = taggedRecsEqpStatus.size();
                    iuEqpStatusList = new itransport.oim.intf.umh.corba.Seq_EqptStatusHolder();
                    iuEqpStatusList.value = new itransport.oim.intf.umh.corba.EqptStatus[taggedRecCnt];

                    for (int i=0; i<taggedRecCnt; i++) {
                        UTaggedRecEqpStatus taggedRec = (UTaggedRecEqpStatus) taggedRecsEqpStatus.elementAt(i);
                        iuEqpStatusList.value[i] = new itransport.oim.intf.umh.corba.EqptStatus();
                        iuEqpStatusList.value[i].DetDateTime = taggedRec.eqpStatus.DetDateTime;
                        iuEqpStatusList.value[i].EqptCode = taggedRec.eqpStatus.EqptCode;
                        iuEqpStatusList.value[i].Status = taggedRec.eqpStatus.Status;
                    }
                }

                if ((iuEqpStatusList != null) && (iuEqpStatusList.value != null) && (iuEqpStatusList.value.length > 0)) {
                    params = ULogConverter.eqpStatusArrayToText(iuEqpStatusList.value);
                    _log.info( "", id + " " + params, UConsts.ERRCODE_PTHD_IUEQPSTATUS_GETDATA);

                    // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientUMH
                    //boolean res = _locator.corbaManager.corbaClientUMH.ITPT_UMH_EQPSTATUS(id, iuEqpStatusList.value);
                    boolean res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_EQPSTATUS(id, iuEqpStatusList.value);

                    if (res)
                        _log.info( "", id, UConsts.ERRCODE_PTHD_IUEQPSTATUS_DONE);
                    else
                        _log.warn( "", id + " " + params, UConsts.ERRCODE_PTHD_IUEQPSTATUS_FAIL);

                        // [20050304] TMY: delete sent eqpt status from db unless exception is encountered
                    _locator.bufferManager.getDBBufferOutEqpStatus().del(taggedRecsEqpStatus);
                }
                else {
                    _log.info( "", id, UConsts.ERRCODE_PTHD_IUEQPSTATUS_NODATA);
                }
            }
        }
        // [20060129] TMY: common handler for all exceptions
        /*
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUEQPSTATUS_FAIL);
            _log.exception(ex);

            if (! _locator.eventManager.handlingUMHLinkFailure)
                _locator.eventManager.handleUMHLinkFailure();
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUEQPSTATUS_FAIL);
            _log.exception(ex);

            if (! _locator.eventManager.handlingUMHLinkFailure)
                _locator.eventManager.handleUMHLinkFailure();
        }
        catch (SQLException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUEQPSTATUS_FAIL);
            _log.exception(ex);
        }
        */
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUEQPSTATUS_FAIL);
            _log.exception(ex);

            if (ex instanceof SystemException) {
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleExtLinkFailure();
                    }
                }
                ).start();
            }
        }
    }
}