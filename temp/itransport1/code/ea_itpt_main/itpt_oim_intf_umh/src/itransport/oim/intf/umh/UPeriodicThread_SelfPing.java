package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_SelfPing</p>
 * <p>Description: Periodically perform self-ping on the UMH Interface to check the status of the UMH name service</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050426  TMY       Log exception stack trace to file
 * 5.5        20050516  TMY       Suppress displaying of CORBA method invocation, deferring it to the actual invocation within the CORBA client object
 * 6.3.1      20060129  TMY       Use new implementation of UCorbaManager & UCorbaClientUMHIntf, assume self-ping is successful if no exception is thrown
 */

public class UPeriodicThread_SelfPing extends UPeriodicThread {
    private static int _maxFailAttempt = 0;
    private static int _failCount = 0;
    private static boolean _lastStatus = false;

//    private UCorbaServerUMH _serverUMH = null;
//    private UCorbaClientUMHIntf _clientUMHIntf = null;
    private static ULocator _locator = null;

    public UPeriodicThread_SelfPing(ULocator locator) {
        super(UConfigs.getPingSelfInterval());
        _locator = locator;
        _maxFailAttempt = UConfigs.getPingSelfFailAttempt();
    }

    // [20050516] TMY: Suppress displaying of CORBA method invocation, deferring it to the actual invocation within the CORBA client object
    @Override
	void performTask() {
        //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uiPingToText());
        String id = _log.getFormattedIncidentID();
        _log.info( "", id, UConsts.ERRCODE_PTHD_SELFPING_START);
        boolean status = false;
        try {
            // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientUMHIntf, assume self-ping is successful if no exception is thrown
            UCorbaManager_New.getInstance().refreshCorbaClientUMHIntf().UMH_ITPT_PING(id);
            status = true;
            _failCount = 0;
            _log.info( "", id, UConsts.ERRCODE_PTHD_SELFPING_DONE);

            /*
            // restart CorbaClientUMHIntf to check whether CorbaServerUMH is still alive
            if (_locator.corbaManager.stopClientUMHIntf(true)) {
                if (_locator.corbaManager.startClientUMHIntf(true))
                    status = _locator.corbaManager.corbaClientUMHIntf.UMH_ITPT_PING(id);
            }
            if (status) {
                _log.info( "", id, UConsts.ERRCODE_PTHD_SELFPING_DONE);
                _failCount = 0;

                if (!_lastStatus) {
                    // link status changed from down to up
                    _lastStatus = status;

                    _locator.eventManager.reportSelfPingStatus(!status, status);
                }
            }
            else {
                _log.warn( "", id, UConsts.ERRCODE_PTHD_SELFPING_FAIL);
                if (++_failCount >= _maxFailAttempt) {
                    // link status changed from up to down
                    _lastStatus = status;

                    // corba object reference not found. start link re-initialisation of corba object

//                    _locator.corbaManager.stopClientUMHIntf(true);
//                    _locator.corbaManager.stopServerUMH(true);
//                    _locator.corbaManager.startServerUMH(true);
//                    _locator.corbaManager.startClientUMHIntf(true);
                    _log.test( "", id + " Self-ping fails (FALSE) for " + _failCount + " times", 0);
                    _locator.eventManager.handleUMHLinkFailure();
                }
            }
            */
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id, UConsts.ERRCODE_PTHD_SELFPING_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            // handle ext link failure when no. of self-ping failure exceeds threshold
            if (ex instanceof SystemException) {
                if (++_failCount >= _maxFailAttempt) {
                    _lastStatus = false;

                    new Thread(new Runnable() {
                        @Override
						public void run() {
                            ULinkManager.getInstance().handleExtLinkFailure();
                        }
                    }
                    ).start();
                }
            }

            /*
            if (++_failCount >= _maxFailAttempt) {
                // assume exception to indicate link down
                _lastStatus = false;

                // start link re-initialisation of corba object
//                _locator.corbaManager.stopClientUMHIntf(true);
//                _locator.corbaManager.stopServerUMH(true);
//                _locator.corbaManager.startServerUMH(true);
//                _locator.corbaManager.startClientUMHIntf(true);
                _log.test( "", id + " Self-ping fails (Exception) for " + _failCount + " times", 0);
                _locator.eventManager.handleUMHLinkFailure();
            }
            */
        }

    }

    public static void resetLastStatus() {
        // reset the last self-ping status to FALSE. Used when establishing/re-establishing OIE/UMH connection
        _lastStatus = false;
    }


/*
    public void run() {
        int failCnt = 0;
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
                handleSendStatus(_clientUMHIntf.UMH_ITPT_PING());
                super._endMark = super.getCurrentTime();
                Thread.currentThread().sleep(super.getSleepTime());
            }
            catch (InterruptedException ex) {
            }
        }
    }

    void performTask() {

    }

    public synchronized boolean selfPing() {
        super._taskCompleted = false;
        while (!_taskCompleted)
            wait();
        return super._taskStatus;
    }

    private void handleSendStatus(boolean status) {
        if (status) {
            _failCount = 0;
            if (!_lastStatus) {
                // link status changed from down to up
                _lastStatus = status;
                // TODO: inform UEventThread_IULogin to login to UMH
            }
        }
        else {
            if (++_failCount >= _maxFailAttempt) {
                // link status changed from up to down
                _lastStatus = status;

                // TODO: corba object reference not found. start link re-initialisation of corba object
                _serverUMH.stopCorbaServer();
                _serverUMH.startCorbaServer();
                _clientUMHIntf.init();
            }
        }
    }
*/
}