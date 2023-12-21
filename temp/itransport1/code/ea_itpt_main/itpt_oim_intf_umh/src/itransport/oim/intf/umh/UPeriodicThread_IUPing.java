package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_IUPing</p>
 * <p>Description: Periodically ping UMH using the CORBA method ITPT_UMH_PING</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050426  TMY       Log exception stack trace
 * 5.2        20050426  TMY       Set performTask() to call handleSendStatus() with argument TRUE, unless exception is encountered
 * 5.5        20050516  TMY       Suppress displaying of CORBA method invocation, deferring it to the actual invocation within the CORBA client object
 * 6.3.1      20060129  TMY       Use new implementation of UCorbaManager & UCorbaClientUMH
 * 6.3.1      20060129  TMY       Use new implementation for handling ext link failure in handleSendStatus()
 */

public class UPeriodicThread_IUPing extends UPeriodicThread {
    private static int _maxFailAttempt = 0;
    private static int _failCount = 0;
    private static boolean _lastStatus = false;
    private static ULocator _locator = null;

    public UPeriodicThread_IUPing(ULocator locator) {
        super(UConfigs.getPingIUInterval());
        _maxFailAttempt = UConfigs.getPingIUFailAttempt();
        _locator = locator;
    }

    //[20050516] TMY: Suppress displaying of CORBA method invocation, deferring it to the actual invocation within the CORBA client object
    @Override
	void performTask() {
        //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.iuPingToText());
        String id = _log.getFormattedIncidentID();
        _log.info( "", id, UConsts.ERRCODE_PTHD_IUPING_START);
        try {
            // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientUMH
            //boolean res = _locator.corbaManager.corbaClientUMH.ITPT_UMH_PING(id);
            boolean res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_PING(id);

            if (res)
                _log.info( "", id, UConsts.ERRCODE_PTHD_IUPING_DONE);
            else
                _log.warn( "", id, UConsts.ERRCODE_PTHD_IUPING_FAIL);

            // [20050426] TMY: always pass TRUE to handleSendStatus() unless exception is encountered
            handleSendStatus(true);
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), "FailCount=" + (_failCount + 1) + " " + id, UConsts.ERRCODE_PTHD_IUPING_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            handleSendStatus(false);
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id, UConsts.ERRCODE_PTHD_IUPING_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);
        }
    }

    private void handleSendStatus(boolean status) {
        if (status) {
            _failCount = 0;
            if (!_lastStatus) {
                // link status changed from down to up
                _lastStatus = status;
                // _locator.corbaManager.corbaClientOIE.UO_UMH_Link_Status(status);

                // Note: UMH link staus (down to up) is handled within connectToUMH() in eventManager
            }
        }
        else {
            if (++_failCount >= _maxFailAttempt) {
                // link status changed from up to down
                _failCount = 0;
                _lastStatus = status;
                // _locator.corbaManager.corbaClientOIE.UO_UMH_Link_Status(status);

                // [20060129] TMY: use new implementation for handling ext link failure
                // Handle UMH link down
                //if (!_locator.eventManager.handlingUMHLinkFailure)
                //    _locator.eventManager.handleUMHLinkFailure();
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleExtLinkFailure();
                    }
                }).start();
            }
        }
    }
}