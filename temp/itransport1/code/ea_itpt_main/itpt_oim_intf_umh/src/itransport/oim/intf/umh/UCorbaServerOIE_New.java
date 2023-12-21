package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

import itransport.oim.corba.OI_UMHPOA;

/**
 * <p>Title: UMH Interface - UCorbaServerOIE</p>
 * <p>Description: Wrapper class for handling the CORBA method invocations made from the CORBA client object at OIE </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050302  TMY       modified startWaiting() & added startThdWaiting() to ensure CORBA intialisation completes within startCorbaServer()
 * 5.2        20050422  TMY       set _locator as static
 * 5.2        20050422  TMY       added ULocator as argument to constructor of ORBThread
 * 5.2        20050422  TMY       log exception stack trace to file
 * 5.5        20050511  TMY       added details on initialisation failure to log
 * 5.5        20050513  TMY       suppress logging of InterruptedException when thread is notified from waiting state
 * 5.5.1      20050610  TMY       removed threaded implementation of UCorbaServerOIE
 * 5.5.1      20050610  TMY       use static class attributes for CORBA objects
 * 5.5.1      20050610  TMY       destroy server POA and shutdown ORB when CorbaServerOIE is stopped
 * 5.5.1      20050610  TMY       change log severity level for failing to start CorbaServerOIE to ERROR
 * 5.6.1      20050819  TMY       handle OU_System_Status in a synchronized block to prevent race condition when accessing eqpstatus send buffer
 * 6.1.1      20051124  TMY       set wait_for_completion parameter for POA.destroy() to FALSE  so that POA.destroy() does not wait for POA to be etherealized
 * 6.1.1      20051202  TMY       Modify sendEqpStatusToDBBuffer() to use new implementation of UDBBufferOutEqpStatus
 */

public class UCorbaServerOIE_New extends OI_UMHPOA {

	private ULogger _log = ULogger.getLogger(UCorbaServerOIE_New.class);

    public UCorbaServerOIE_New() {
    }

    @Override
	public int OU_Shutdown() {
        // Receive instruction from OIE to shut down
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ouShutdownToText());
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_START);
        try {
            //ULocator.getInstance().eventManager.stopUMHIntf();
            ULinkManager.getInstance().stopApplication();
            _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_DONE);
            return UConsts.RES_SUCCESS;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_FAIL,ex);
            _log.exception(ex);
            return UConsts.RES_FAILURE;
        }
    }

    //
    //inform umh interface the status of EMAS, GLIDE and Stagging server (after umh link up)
    @Override
	public int OU_System_Status(java.lang.String[] system_ID_List, boolean[] status_List) {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ouSystemStatusToText(system_ID_List, status_List));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVROIE_SYSSTATUS_START);

        try {
            UStatusManager.getInstance().setEqptStatus(system_ID_List, status_List);
            _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBASVROIE_SYSSTATUS_DONE);
            return UConsts.RES_SUCCESS;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVROIE_SYSSTATUS_FAIL,ex);
            return UConsts.RES_FAILURE;
        }
    }

    @Override
	public boolean OU_Ping() {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ouPingToText());
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVROIE_PING_START);
        try {
            boolean res = UStatusManager.getInstance().getLinkStatusExt();
            _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVROIE_PING_DONE);
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVROIE_PING_FAIL,ex);
            return false;
        }
    }
    
	@Override
	public boolean OU_Shutdown_UMH() {
		String id = _log.getFormattedIncidentID();
		String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD,
				ULogConverter.ouShutDownUMHSignalToText());
		_log.info("", id + " " + msg,
				UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_UMH_START);
		try {
			long statusTime = System.currentTimeMillis();
			final itransport.oim.intf.umh.corba.ShutdownSignal[] shutdownSignalArray = new itransport.oim.intf.umh.corba.ShutdownSignal[1];
			shutdownSignalArray[0] = new itransport.oim.intf.umh.corba.ShutdownSignal();
			shutdownSignalArray[0].ShutdownDateTime = statusTime;
			shutdownSignalArray[0].Status = UConsts.POWERSIG_SHUTDOWN;
			final String eventID = id;

			try {
				UCorbaManager_New.getInstance().getCorbaClientUMH()
						.ITPT_UMH_SHUTDOWN(eventID, shutdownSignalArray);
			} catch (Exception ex) {
				_log.exception(ex);

				if (ex instanceof SystemException) {
					new Thread(new Runnable() {
						@Override
						public void run() {
							ULinkManager.getInstance().handleExtLinkFailure();
						}
					}).start();
				}
				throw ex;
			}
			_log.info("", id + " " + ULogConverter.setMsgRetValue(msg, true),
					UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_UMH_DONE);
			return true;
		} catch (Exception ex) {
			_log.warn(ex.toString(),
					id + " " + ULogConverter.setMsgRetValue(msg, false),
					UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_UMH_FAIL, ex);
			return false;
		}
	}
}