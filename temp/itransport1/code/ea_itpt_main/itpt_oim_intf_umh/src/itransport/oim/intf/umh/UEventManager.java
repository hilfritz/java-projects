package itransport.oim.intf.umh;


/**
 * <p>Title: UMH Interface - UEventManager</p>
 * <p>Description: Perform tasks that need to be carried out during UMH/OIE link establishment and link teardown</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.0.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050301  TMY       Modified connectToOIE() to enforce waiting for UO_Ping() success before declaring OIE link up
 * 1.1        20050301  TMY       Modified startWaiting() to exit only when stopWaiting() is invoked
 * 1.1        20050301  TMY       Modified UMH link status to be determined by boolean AND of login status of UMH & UMHIntf
 * 3.1        20050401  TMY       Shifted starting of StaticDataManager from startUMHIntf() to successful completion of IU_Login to allow StaticDataManager to be stopped & restarted upon OIE/UMH link failure
 * 3.2        20050404  TMY       Reset status recv flag to FALSE to force UMHIntf to send EMAS & GLIDE link status to UMH upon UMH connection/reconnection
 * 3.3        20050411  TMY       Set all login (UMH, UMHIntf) & link status (OIE, UMH, EMASInt, EMASExt, EMAS, GLIDEInt, GLIDEExt, GLIDE, StgSvr) getter/setter to synchronized methods
 * 3.3        20050411  TMY       Clear BufferOutEqpStatus upon successfully notifying UMH of the SMS service & staging server status
 * 3.3        20050411  TMY       Send current status of SMS service & staging server to OIE upon UMHIntf login to UMH
 * 5.1        20050420  TMY       Reset all login (UMH, UMHIntf) & link status (OIE, UMH, EMASInt, EMASExt, EMAS, GLIDEInt, GLIDEExt, GLIDE, StgSvr) getter/setter to non-synchronized methods, to prevent deadlock
 * 5.2        20050422  TMY       log exception stack trace to file
 * 5.2        20050426  TMY       Send eqpt status & start FTPFileManager, StaticDataManager, IU & UO periodic threads only after UMH link status has been sent to OIE
 * 5.2        20050426  TMY       Created new set of waiting & waking methods for staging server status
 * 5.2        20050426  TMY       Created new thread class for implementing waiting for staging server status
 * 5.2        20050426  TMY       Use dedicated waiting method for staging server status in connectToUMH()
 * 5.2        20050427  TMY       Ensure all waiting methods are stopped before exiting connectToUMH()
 * 5.2        20050427  TMY       Clear send buffer for eqpt status & reset link status init send flag to force the sending of emas/glide link status to UMH
 * 5.5        20050511  TMY       Added startManager() & stopManager()
 * 5.5        20050511  TMY       Enclose stopping of FTPFile manager & StaticData manager in connectToUMH() within try...catch
 * 5.5        20050513  TMY       Suppress logging of InterruptedException when thread is notified/awakened
 * 5.5        20050516  TMY       Use log() instead of System.out.println() for centralised control of screen output
 * 5.5.1      20050609  TMY       Use class instance of ticker threads instead of local instance for startWaiting() & startStgSvrStatus()
 * 5.5.1      20050610  TMY       Created method for shutting down UMHIntf
 * 6.0.1      20050819  TMY       Handle clearing of eqpstatus send buffer during connection to UMH within a synchronized block
 */

public class UEventManager {
    private static ULogger _log = ULogger.getLogger(UEventManager.class);
    
    private ULocator _locator = null;

    private boolean _selfPingSuccess = false;
    private boolean _firstUOPingSuccess = false;
    private boolean _waitingSelfPing = false; // waiting for first self-ping to succeed to continue processing
    private boolean _waitingUILogin = false; // waiting for UMH_ITPT login result to continue processing
    //private boolean _waitingUOPing = false; // waiting for first UO_Ping to succeed to continue processing

    private boolean _waiting = false;
    // [20050426] TMY: synchronized object used in the waiting of staging server status
    private boolean _waitingStgSvrStatus = false;

    private boolean _oieConnected = false;
    private boolean _umhLoggedIn = false;     // flag for indicating whether UMH has logged-in to UMHIntf
    private boolean _umhIntfLoggedIn = false; // flag for indicating whether UMHIntf has logged-in to UMH

    private boolean _emasIntLinkStatus = false;
    private boolean _emasExtLinkStatus = false;
    private boolean _glideIntLinkStatus = false;
    private boolean _glideExtLinkStatus = false;
    private boolean _initEMASLinkStatusRecvFlag = false;  // indicates whether link status for ITS systems have been previously received
    private boolean _initGLIDELinkStatusRecvFlag = false;

    private boolean _stgSvrStatus = false;
    private boolean _stgSvrStatusSetFlag = false;  // indicates whether staging server status has been set (FALSE during UMHIntf startup, TRUE subsequently)

    public boolean handlingOIELinkFailure = false; // monitor to prevent triggering of handleOIELinkFailure() while OIE link is being restarted
    public boolean handlingUMHLinkFailure = false; // monitor to prevent triggering of handleUMHLinkFailure() while UMH link is being restarted

    private boolean _connectingUMH = false;  // indicates whether current point of execution is within connectToUMH()
    private boolean _connectingOIE = false;  // indicates whether current point of execution is within connectToOIE()

    //private static final long CORBASVR_RESTART_INT = 10000; // 10-sec interval between shutting down & restarting of CORBA server objects

    // [20050609] TMY: use class instance of ticker threads for implementing waiting tasks
    private UTickerThread_EventManager _tickerThread = null;
    private UStgSvrStatusTickerThread_EventManager _stgSvrStatusTickerThread = null;

    public UEventManager(ULocator locator) {
        _locator = locator;
    }

    // [20050511] TMY: added method for performing initialisation
    public void startManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_EVENTMGR_START_START);
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTMGR_START_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTMGR_START_FAIL);
            throw ex;
        }
    }

    // [20050511] TMY: added method for performing shutdown preparations
    public void stopManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_EVENTMGR_STOP_START);
        try {
            _log.info( "", "", UConsts.ERRCODE_EVENTMGR_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( "", "", UConsts.ERRCODE_EVENTMGR_START_FAIL);
            throw ex;
        }
    }

    public boolean getOIEConnected() {
        return _oieConnected;
    }

    public boolean getUMHConnected() {
        return ((_umhLoggedIn) & (_umhIntfLoggedIn));
    }

    public boolean getUMHLoggedIn() {
        return _umhLoggedIn;
    }

    public boolean getUMHIntfLoggedIn() {
        return _umhIntfLoggedIn;
    }

    public boolean getEMASIntLinkStatus() {
        return _emasIntLinkStatus;
    }

    public boolean getEMASExtLinkStatus() {
        return _emasExtLinkStatus;
    }

    public boolean getEMASLinkStatus() {
        return (_emasIntLinkStatus & _emasExtLinkStatus);
    }

    public boolean getInitEMASLinkStatusFlag() {
        return _initEMASLinkStatusRecvFlag;
    }

    public boolean getGLIDEIntLinkStatus() {
        return _glideIntLinkStatus;
    }

    public boolean getGLIDEExtLinkStatus() {
        return _glideExtLinkStatus;
    }

    public boolean getGLIDELinkStatus() {
        return (_glideIntLinkStatus & _glideExtLinkStatus);
    }

    public boolean getInitGLIDELinkStatusFlag() {
        return _initGLIDELinkStatusRecvFlag;
    }

    public boolean getStgSvrStatus() {
        return _stgSvrStatus;
    }

    public void setEMASIntLinkStatus(boolean newStatus) {
        _initEMASLinkStatusRecvFlag = true;
        _emasIntLinkStatus = newStatus;
    }

    public void setEMASExtLinkStatus(boolean newStatus) {
        _initEMASLinkStatusRecvFlag = true;
        _emasExtLinkStatus = newStatus;
    }

    public void setGLIDEIntLinkStatus(boolean newStatus) {
        _initGLIDELinkStatusRecvFlag = true;
        _glideIntLinkStatus = newStatus;
    }

    public void setGLIDEExtLinkStatus(boolean newStatus) {
        _initGLIDELinkStatusRecvFlag = true;
        _glideExtLinkStatus = newStatus;
    }

    public void setStgSvrStatus(boolean newStatus) {
        _stgSvrStatusSetFlag = true;
        _stgSvrStatus = newStatus;
    }

    public synchronized boolean startUMHIntf() {
        _log.info( "", "", UConsts.ERRCODE_EVENTMGR_UMHINTF_STARTUP_START);
        // set up send buffers for FTPDone, SMS & EqpStatus
        if ((_locator.bufferManager.getDBBufferOutFTPDone() != null) && (_locator.bufferManager.getDBBufferOutSMS() != null) && (_locator.bufferManager.getDBBufferOutEqpStatus() != null)) {
            // reset Staging server status set flag (to allow staging server status to be written to send buffer, regardless of current status)
            _stgSvrStatusSetFlag = false;

            // start server socket on port 15001
            _locator.socketManager.startServerSocket(UConfigs.getSocketPortServer());

            // start periodic task for checking SMS service
            if (! startSMSServiceCheck())
                return false;

            // connect to OIE
            if (! connectToOIE(true))
                return false;

            _log.info( "", "", UConsts.ERRCODE_EVENTMGR_UMHINTF_STARTUP_DONE);
            return true;
        }
        return false;
    }

    // [20050610] TMY: provided method for shutting down UMHIntf
    public synchronized boolean stopUMHIntf() throws Exception {
        boolean res = false;
        // shutdown listening socket
        _locator.socketManager.stopServerSocket();

        // stop all periodic threads
        _locator.periodicTaskManager.stopIUEqpStatus();
        _locator.periodicTaskManager.stopIUFTPDone();
        _locator.periodicTaskManager.stopIUPing();
        _locator.periodicTaskManager.stopIUSMS();
        _locator.periodicTaskManager.stopSelfPing();
        _locator.periodicTaskManager.stopSMSDispatcher();
        _locator.periodicTaskManager.stopSMSService();
        _locator.periodicTaskManager.stopUOEMAlarmOpen();
        _locator.periodicTaskManager.stopUOGLAlarmClose();
        _locator.periodicTaskManager.stopUOGLAlarmOpen();
        _locator.periodicTaskManager.stopUOPing();

        // stop all corba clients
        _locator.corbaManager.stopClientOIE(true);
        _locator.corbaManager.stopClientUMH(true);
        _locator.corbaManager.stopClientUMHIntf(true);

        // stop all corba servers
        _locator.corbaManager.stopServerOIE(true);
        _locator.corbaManager.stopServerUMH(true);

        // stop all managers
        _locator.bufferManager.stopManager();
        _locator.corbaManager.stopManager();
        _locator.eventDrivenTaskManager.stopManager();
        _locator.ftpFileManager.stopManager();
        _locator.periodicTaskManager.stopManager();
        _locator.securityManager.stopManager();
        _locator.socketManager.stopManager();
        _locator.staticDataManager.stopManager();
        _locator.eventManager.stopManager();

        return res;
    }

    public synchronized boolean startSMSServiceCheck() {
        // start periodic task for checking SMS service
        return _locator.periodicTaskManager.startSMSService();
    }

    public synchronized boolean connectToUMH() {
        // test pre-conditions
        if (! _oieConnected) {
            _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);
            _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_OIE_NOTCONN);
            return false;
        }

        try {
            // [20050511] TMY: enclose stopping of FTPFile manager & StaticData manager in try...catch
            _connectingUMH = true;
            // terminate all scheduled timer tasks
            _locator.ftpFileManager.stopManager();
            log("FTPFileManager stopped");
            _locator.staticDataManager.stopManager();
            log("StaticDataManager stopped");

            boolean iuLoginCycleCompleted = false;
            boolean waitBeforeRetry = false; // indicate whether waiting is required before the next retry
            //Thread thd = Thread.currentThread();

            iuLoginCycle:
                while (! iuLoginCycleCompleted) {
                    _log.info( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_START);

                    // Set UMH logged-in flag to false (all CORBA calls from UMH will return false until UMH has logged in)
                    // login flags have to be reset when this cycle repeats
                    _umhLoggedIn = false;
                    _umhIntfLoggedIn = false;
                    _waitingUILogin = false;
                    _waitingSelfPing = false;

                    // Set max no. of IU_Login attempts before restarting CorbaServerUMH
                    int maxLoginAttempts = UConfigs.getAuthIUMaxConAtt();

                    _locator.corbaManager.stopClientUMH(true);
                    _locator.periodicTaskManager.stopSelfPing();
                    _locator.corbaManager.stopClientUMHIntf(true);
                    _locator.corbaManager.stopServerUMH(true);

                    if (waitBeforeRetry) {
                        // sleep before the next attempt
                        //thd.sleep(UConfigs.getEventMgrPeriodConnectToUMH());
                        startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());
                    }
                    else {
                        //startWaiting(CORBASVR_RESTART_INT);
                    }

                    // UMHIntf register with UMH name server
                    if (! _locator.corbaManager.startServerUMH(true)) {
                        waitBeforeRetry = true;
                        _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);
                        _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_RESTART_CONN);
                        continue iuLoginCycle;
                    }
                    log("EventManager - CorbaServerUMH started");

                    // UMHIntf perform self-ping
                    _selfPingSuccess = false;
                    _locator.periodicTaskManager.resetSelfPingLastStatus();
                    if (! _locator.periodicTaskManager.startSelfPing()) {
                        waitBeforeRetry = true;
                        _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);
                        _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_RESTART_CONN);
                        continue iuLoginCycle;
                    }
                    log("EventManager - Self-ping started");

                    // Wait for self-ping to succeed
                    synchronized (this) {
                        while (! _selfPingSuccess) {
                            _waitingSelfPing = true;
                            wait(UConfigs.getEventMgrPeriodConnectToUMH());
                            _waitingSelfPing = false;

                            if (! _selfPingSuccess) {
                                log("EventManager - Self ping failed");
                                // self-ping fail
                                waitBeforeRetry = false;
                                _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);
                                _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_RESTART_CONN);
                                continue iuLoginCycle;
                            }
                        }
                        log("EventManager - Self ping succeeded");
                    }

                    // Await login from UMH
                    // ...

                    // Login to UMH
                    persistCorbaServerUMHCycle:
                        while (! _umhIntfLoggedIn) {
                            if (_umhIntfLoggedIn)
                                _log.debug( "", "UMHIntf Logged-in = true", 0);
                            else
                                _log.debug( "", "UMHIntf Logged-in = false", 0);

                            // Stop & restart CorbaClientUMH
                            _locator.corbaManager.corbaClientUMH.stopCorbaClient();
                            // Search for UMH reference at UMH name server
                            if (! _locator.corbaManager.corbaClientUMH.startCorbaClient(true)) {
                                waitBeforeRetry = true;
                                _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);
                                _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_RESTART_CONN);
                                continue iuLoginCycle;
                            }

                            String incidentIDIULogin = _log.getFormattedIncidentID();
                            _log.info( "", incidentIDIULogin, UConsts.ERRCODE_EVENTMGR_CONNUMH_IULOGIN_START);
                            if (!_locator.corbaManager.corbaClientUMH.ITPT_UMH_LOGIN(incidentIDIULogin, _locator.securityManager.iuGetUserID(), _locator.securityManager.iuGetEncPwd())) {
                                //waitBeforeRetry = true;
                                _log.warn( "", incidentIDIULogin, UConsts.ERRCODE_EVENTMGR_CONNUMH_IULOGIN_FAIL);
                                _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);
                                _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_RESTART_CONN);
                                //continue iuLoginCycle;

                                // [20050215] TMY: Added max IU_Login attempts before restarting CorbaServerUMH
                                if (maxLoginAttempts-- <= 0) {
                                    _log.debug( "", "IU_Login failed. Restarting CorbaServerUMH", 0);
                                    waitBeforeRetry = true;
                                    continue iuLoginCycle; // restart CorbaServerUMH
                                }
                                else {
                                    _log.debug( "", "IU_Login failed. Attempt " + maxLoginAttempts + ".", 0);
                                    //thd.sleep(UConfigs.getEventMgrPeriodConnectToUMH());
                                    startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());
                                    _log.debug( "", "Retrying IU_Login. Attempt " + maxLoginAttempts, 0);
                                    continue persistCorbaServerUMHCycle; // allow CorbaServerUMH to persist for another cycle before attempting login again
                                }
                            }
                            else {
                                _umhIntfLoggedIn = true; // UMHIntf is ready to invoke ITPT_UMH_xxxx CORBA methods
                                _log.info( "", incidentIDIULogin, UConsts.ERRCODE_EVENTMGR_CONNUMH_IULOGIN_DONE);
                            }
                        }

                    iuLoginCycleCompleted = true;
                }
            _log.info( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_DONE);

            // Clear send buffer for FTPDone
            _locator.bufferManager.getDBBufferOutFTPDone().clear();

            // Clear send buffer for EqpStatus
            // [20050819] TMY: Handle clearing of eqpstatus send buffer during connection to UMH within a synchronized block
            synchronized(ULocator.bufferLockOutEqpStatus) {
                _locator.bufferManager.getDBBufferOutEqpStatus().clear();
            }

            log("connectToUMH() - EqptStatus send buffers cleared");

            // Wait for successful login from UMH (this wait will be skipped if UMH login occur before this instance is reached)
            synchronized (this) {
                while (! _umhLoggedIn) {
                    _waitingUILogin = true;
                    wait(); // infinite wait for UMH to login to itpt!
                    _waitingUILogin = false;
                }
            }

            // 2-way connection with UMH established

            // [20050404] TMY: reset status recv flag to FALSE to force UMHIntf to send EMAS & GLIDE link status to UMH upon UMH connection/reconnection
            _initEMASLinkStatusRecvFlag = false;  // reset flag so that EMAS/GLIDE link status can be sent to UMH, regardless of their current status
            _initGLIDELinkStatusRecvFlag = false;

            // Inform OIE of UMH link up, OIE will inform UMHIntf of the current EMAS & GLIDE link (int & ext) status
            while (! _locator.corbaManager.uoUMHLinkStatus(true, true))
                startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());

            log("connectToUMH() - informed OIE of UMH link up");

            ////////////////////////////////////////////////////////////////////
            // [20050426] TMY: Send eqpt status & start FTPFileManager, StaticDataManager, IU & UO periodic threads only after UMH link status has been sent to OIE
            boolean iuEqpStatusSendSuccess = false;
            getEqpStatusCycle:
                while (! iuEqpStatusSendSuccess) {
                    _log.info( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_SENDEQPSTATUS_START);
                    // Request equipment status update from SMS server & staging server (via fault rpt svr)
                    itransport.oim.intf.umh.corba.EqptStatus[] eqpStatusArray = new itransport.oim.intf.umh.corba.EqptStatus[2];

                    // for SMS service
                    boolean smsServerStatus = _locator.periodicTaskManager.smsServiceThread.getSMSServiceStatus();
                    eqpStatusArray[0] = new itransport.oim.intf.umh.corba.EqptStatus();
                    eqpStatusArray[0].DetDateTime = System.currentTimeMillis();
                    eqpStatusArray[0].EqptCode = UConfigs.getEqpStatusCodeSMSService();
                    eqpStatusArray[0].Status = smsServerStatus;

                    log("SMS server status obtained");

                    // [20050426] TMY: use dedicated waiting method for staging server status
                    // Wait for Fault Rpt Svr to report Staging svr status
                    //startWaiting(UConfigs.getStgSvrStatusInterval());
                    startStgSvrStatusWaiting(UConfigs.getStgSvrStatusInterval());

                    // Get status for staging server
                    boolean stagingServerStatus = getStgSvrStatus();
                    eqpStatusArray[1] = new itransport.oim.intf.umh.corba.EqptStatus();
                    eqpStatusArray[1].DetDateTime = System.currentTimeMillis();
                    eqpStatusArray[1].EqptCode = UConfigs.getEqpStatusCodeStaging();
                    eqpStatusArray[1].Status = stagingServerStatus;

                    log("Staging server status obtained");

                    // [20050819] TMY: Handle clearing of eqpstatus send buffer during connection to UMH within a synchronized block
                    synchronized(ULocator.bufferLockOutEqpStatus) {
                        // [20050427] TMY: clear send buffer for eqpt status & reset link status init send flag to force the sending of emas/glide link status to UMH
                        _locator.bufferManager.getDBBufferOutEqpStatus().clear();
                        _initEMASLinkStatusRecvFlag = false; // reset flag so that EMAS/GLIDE link status can be sent to UMH, regardless of their current status
                        _initGLIDELinkStatusRecvFlag = false;
                    }

                    // Write equipment status to send buffer for EqpStatus
                    if (!_locator.corbaManager.corbaClientUMH.ITPT_UMH_EQPSTATUS(_log.getFormattedIncidentID(), eqpStatusArray)) {
//                    if (!_locator.corbaManager.iuEqpStatus(eqpStatusArray, true)) {
                        iuEqpStatusSendSuccess = false;
                        _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_SENDEQPSTATUS_FAIL);
                        startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());
                        continue getEqpStatusCycle;
                    }
                    else {
                        iuEqpStatusSendSuccess = true;

                        // [20050411] TMY: clear BufferOutEqpStatus upon successfully notifying UMH of the SMS service & staging server status
//                        _locator.bufferManager.getDBBufferOutEqpStatus().clear();

                        // [20050411] TMY: send current status of SMS service & staging server to OIE
                        try {
                            _locator.corbaManager.corbaClientOIE.UO_SMS_Server_Status(_log.getFormattedIncidentID(), smsServerStatus);
                            _locator.corbaManager.corbaClientOIE.UO_Stagging_Server_Status(_log.getFormattedIncidentID(), stagingServerStatus);
                        }
                        catch (Exception ex1) {
                            // [20050422] TMY: log exception stack trace
                            _log.exception(ex1);

                            if (!_locator.eventManager.handlingOIELinkFailure)
                                _locator.eventManager.handleOIELinkFailure();
                        }

                        _log.info( "", "", UConsts.ERRCODE_EVENTMGR_CONNUMH_SENDEQPSTATUS_DONE);
                    }
                }

            log("EVENTMGR - starting IUPing()");
            while (! _locator.periodicTaskManager.startIUPing())
                startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());

            // Send GLIDE event logs to UMH via secure FTP
            _locator.ftpFileManager.startManager();
            log("FTPFileManager started");

            // [20050401] TMY: Shifted starting of StaticDataManager from startUMHIntf() to successful completion of IU_Login
            // (This is to allow StaticDataManager to be stopped & restarted upon OIE or UMH link failure)
            // write static data from ITPT to UMH, and read static data from UMH to ITPT 1 hr later
            _locator.staticDataManager.startManager();
            log("StaticDataManager started");

            // Start periodic threads
            log("EVENTMGR - starting startUOEMAlarmOpen()");
            while (! _locator.periodicTaskManager.startUOEMAlarmOpen())
                startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());

            log("EVENTMGR - starting startUOGLAlarmOpen()");
            while (! _locator.periodicTaskManager.startUOGLAlarmOpen())
                startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());

            log("EVENTMGR - starting startUOGLAlarmClose()");
            while (! _locator.periodicTaskManager.startUOGLAlarmClose())
                startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());

            log("EVENTMGR - starting startIUFTPDone()");
            while (! _locator.periodicTaskManager.startIUFTPDone())
                startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());

            log("EVENTMGR - starting startIUSMS()");
            while (! _locator.periodicTaskManager.startIUSMS())
                startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());

            log("EVENTMGR - starting startIUEqpStatus()");
            while (! _locator.periodicTaskManager.startIUEqpStatus())
                startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());
            ////////////////////////////////////////////////////////////////////

            _connectingUMH = false;
            return true;
        }
        catch (InterruptedException ex) {
            // [20050513] TMY: suppress logging of InterruptedException when thread is notified
            //_log.error( ex.toString(), "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);

            // [20050422] TMY: log exception stack trace
            //_log.exception(ex);
        }
        /*
        catch (SQLException ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
        catch (ClassNotFoundException ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
        */
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_EVENTMGR_CONNUMH_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

        }
        // [20050427] TMY: Ensure waiting methods are awakened before exiting connectToUMH()
        finally {
            if (isStgSvrStatusWaiting())
                stopStgSvrStatusWaiting();
            if (isWaiting())
                stopWaiting();
        }

        _connectingUMH = false;
        return false;
    }

    public synchronized boolean connectToOIE(boolean doConnectToUMH) {
        boolean res = false;

        // test pre-conditions
        if (_oieConnected) {
            _log.info( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_START);
            _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_ALREADY_CONN);
            return false;
        }

        _connectingOIE = true;
        try {
            boolean waitBeforeRetry = false;
            //Thread thd = Thread.currentThread();

            connectOIECycle:
            while (! _oieConnected) {
                _initEMASLinkStatusRecvFlag = false;  // reset flag so that EMAS/GLIDE link status can be sent to UMH, regardless of their current status
                _initGLIDELinkStatusRecvFlag = false;
                _log.info( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_START);

                _locator.periodicTaskManager.stopUOPing();
                _locator.corbaManager.stopClientOIE(true);
                _locator.corbaManager.stopServerOIE(true);
                _log.info( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_CLOSE_CONN);

                if (waitBeforeRetry) {
                    startWaiting(UConfigs.getEventMgrPeriodConnectToOIE());
                }
                else {
                    //startWaiting(CORBASVR_RESTART_INT);
                }

                // UMHIntf register with THSS name server
                //_waiting = true;
                if (!_locator.corbaManager.startServerOIE(true)) {
                    waitBeforeRetry = true;
                    _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_FAIL);
                    _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_RESTART_CONN);
                    continue connectOIECycle;
                }

                // wait for completion of startup for CorbaServerOIE
                //startWaiting();

                // Search for OIE reference at THSS name server
                //_waiting = true;
                if (!_locator.corbaManager.startClientOIE(true)) {
                    waitBeforeRetry = true;
                    _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_FAIL);
                    _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_RESTART_CONN);
                    continue connectOIECycle;
                }

                // wait for completion of startup for CorbaClientOIE
                //startWaiting();

                // [20050316] TMY: invoke UO_Ping() directly to check OIE link status
                try {
                    _firstUOPingSuccess = _locator.corbaManager.corbaClientOIE.UO_Ping(_log.getFormattedIncidentID());
                    if (!_firstUOPingSuccess) {
                        log("First UO_Ping() fail");
                        _log.debug( "", "First UO_Ping() fail", 0);
                    }
                    else {
                        log("First UO_Ping() successful");
                        _log.debug( "", "First UO_Ping() successful", 0);
                    }
                }
                catch (Exception ex2) {
                    // [20050422] TMY: log exception stack trace
                    _log.exception(ex2);

                    _firstUOPingSuccess = false;
                    waitBeforeRetry = true;
                    continue connectOIECycle;
                }

                // Start periodic task for checking OIE link
                if (!_locator.periodicTaskManager.startUOPing()) {
                    waitBeforeRetry = true;
                    _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_FAIL);
                    _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_RESTART_CONN);
                    continue connectOIECycle;
                }

//                _firstUOPingSuccess = false;
                synchronized(this) {
                    while (! _firstUOPingSuccess) {
                        try {
                            log(System.currentTimeMillis() + " Start waiting for first UO_Ping() result");
                            _log.info( "", "Start waiting for first UO_Ping() result", 0);
                            wait(2 * UConfigs.getPingUOInterval());
                        }
                        catch (InterruptedException ex1) {
                            // [20050513] TMY: suppress logging of InterruptedException when thread is notified
                            //ex1.printStackTrace();
                            _log.debug( ex1.toString(), "First UO_Ping() fail", 0);

                            // [20050422] TMY: log exception stack trace
                            //_log.exception(ex1);
                        }

                        if (! _firstUOPingSuccess) {
                            log(System.currentTimeMillis() + " Start waiting for first UO_Ping() result (false)");
                            _log.debug( "", "End waiting for first UO_Ping() result (false)", 0);
                            waitBeforeRetry = true;
                            continue connectOIECycle;
                        }
                        log(System.currentTimeMillis() + " Start waiting for first UO_Ping() result (true)");
                        _log.info( "", "End waiting for first UO_Ping() result (true)", 0);
                    }
                }

                // Connection with OIE established
                _oieConnected = true;
                log("OIE link status = " + _oieConnected);

                _log.info( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_DONE);

                // Check whether to connect to UMH
                if (doConnectToUMH) {
                    // UMHIntf connect to UMH (loop only this part if this fails)
                    while (! connectToUMH()) {
                        log("connectToOIE() - attempt to connect to UMH unsuccessful");
                        waitBeforeRetry = true;
                        startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());
                        _log.warn( "", "", UConsts.ERRCODE_EVENTMGR_CONNOIE_RESTART_CONN);
                    }
                }

                res = true;
            }
        }
//        catch (InterruptedException ex) {
//        }
        catch (Exception ex) {
            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            ex.printStackTrace();
        }

        _connectingOIE = false;
        return res; // if res = false, need to check whether that is due to a UMH connection failure
    }

    // [20050316] TMY: handle boolean return value of FALSE from UMH
    public synchronized boolean handleUMHRetFalse() {
        boolean res = false;
        String id = _log.getFormattedIncidentID();
        int maxLoginAttempts = UConfigs.getAuthIUMaxConAtt();
        while (! _umhIntfLoggedIn) {
            _locator.corbaManager.stopClientUMH(true);
            _locator.corbaManager.startClientUMH(true);
            _umhIntfLoggedIn = _locator.corbaManager.corbaClientUMH.ITPT_UMH_LOGIN(id,
                _locator.securityManager.iuGetUserID(), _locator.securityManager.iuGetEncPwd());
            if (_umhIntfLoggedIn) {
                break;
            }
            else {
                while (!connectToUMH()) {
                    startWaiting(UConfigs.getEventMgrPeriodConnectToUMH());
                }
            }
        }
        res = _umhIntfLoggedIn;
        return res;
    }


    public synchronized boolean handleUMHLinkFailure() {
        boolean res = false;

        _log.debug( "", "Start handling of UMHLink failure", 0);

        // For preventing further invocation of this method while it is being executed
        handlingUMHLinkFailure = true;
        try {
            log("UMH LINK HAS FAILED!");

            // [20050228] TMY: Set _umhLoggedIn & _umhIntfLoggedIn flags to false to block CORBA method invocation between UMH & UMHIntf
            _umhLoggedIn = false;
            _umhIntfLoggedIn = false;

            // Stop periodic check task for UMH link
            if (!_locator.periodicTaskManager.stopIUPing())
                return false;
            log("UMH LINK FAILURE: STOPPED IUPING()");

            // Stop periodic sending of msgs to UMH
            if (!_locator.periodicTaskManager.stopUOEMAlarmOpen())
                return false;
            log("UMH LINK FAILURE: STOPPED UOEMALARMOPEN()");

            if (!_locator.periodicTaskManager.stopUOGLAlarmOpen())
                return false;
            log("UMH LINK FAILURE: STOPPED UOGLALARMOPEN()");

            if (!_locator.periodicTaskManager.stopUOGLAlarmClose())
                return false;
            log("UMH LINK FAILURE: STOPPED UOGLALARMCLOSE()");

            if (!_locator.periodicTaskManager.stopIUFTPDone())
                return false;
            log("UMH LINK FAILURE: STOPPED IUFTPDONE()");

            if (!_locator.periodicTaskManager.stopIUSMS())
                return false;
            log("UMH LINK FAILURE: STOPPED IUSMS()");

            if (!_locator.periodicTaskManager.stopIUEqpStatus())
                return false;
            log("UMH LINK FAILURE: STOPPED IUEQPSTATUS()");

            // Inform OIE that UMH link is down
            if (!_locator.corbaManager.uoUMHLinkStatus(false, true))
                return false;

            log("UMH LINK FAILURE: FINISHED SHUTTING DOWN THREADS");

            // Re-establish connection with UMH
            res = connectToUMH();
        }
        catch (Exception e) {
            // [20050422] TMY: log exception stack trace
            _log.exception(e);

            log("Exception in handleUMHLinkFailure: " + e.toString());
        }
        finally {
            handlingUMHLinkFailure = false;
            _log.debug( "", "Start handling of UMHLink failure", 0);
        }

        return res;
    }

    public synchronized boolean handleOIELinkFailure() {
        boolean res = false;

        _log.debug( "", "Start handling of OIELink failure", 0);
        // For preventing further invocation of this method while it is being executed
        handlingOIELinkFailure = true;
        try {
            if (!_firstUOPingSuccess) {
                // No handling required
                // OIE link failure is reported either by PeriodicThread_SMSService or PeriodicThread_UOPing during intialisation
                // This is normal as PeriodicThread_SMSService runs in the background & may be executed before the successful invocation of the first UO_Ping()
                // If OIE link failure is reported by PeriodicThread_UOPing during the first UO_Ping() attempt, the failure will be handled in the main code
                handlingOIELinkFailure = false;
                _log.debug( "", "End handling of OIELink failure (_firstUOPingSuccess = false)", 0);
                return true;
            }

            log("OIE LINK HAS FAILED!");

            // UMHIntf disconnects from UMH
            // Stop self ping thread first
            if (!_locator.periodicTaskManager.stopSelfPing())
                return false;
            log("OIE LINK FAILURE: STOPPED SELFPING()");

            if (!_locator.corbaManager.stopServerUMH(true))
                return false;
            log("OIE LINK FAILURE: STOPPED CORBASERVER_UMH");

            _umhLoggedIn = false;
            // [20050228] TMY: Set _umhIntfLoggedIn flag to false to prevent further invocation of ITPT_UMH_xxxx CORBA methods
            _umhIntfLoggedIn = false;
//            _umhConnected = false;

            // Stop periodic check task for OIE link
            if (!_locator.periodicTaskManager.stopUOPing())
                return false;
            log("OIE LINK FAILURE: STOPPED UOPING()");

            // Stop periodic check task for UMH link
            if (!_locator.periodicTaskManager.stopIUPing())
                return false;
            log("OIE LINK FAILURE: STOPPED IUPING()");

            // Stop periodic sending of msgs to UMH
            if (!_locator.periodicTaskManager.stopUOEMAlarmOpen())
                return false;
            log("OIE LINK FAILURE: STOPPED UOEMALARMOPEN()");

            if (!_locator.periodicTaskManager.stopUOGLAlarmOpen())
                return false;
            log("OIE LINK FAILURE: STOPPED UOGLALARMOPEN()");

            if (!_locator.periodicTaskManager.stopUOGLAlarmClose())
                return false;
            log("OIE LINK FAILURE: STOPPED UOGLALARMCLOSE()");

            if (!_locator.periodicTaskManager.stopIUFTPDone())
                return false;
            log("OIE LINK FAILURE: STOPPED IUFTPDONE()");

            if (!_locator.periodicTaskManager.stopIUSMS())
                return false;
            log("OIE LINK FAILURE: STOPPED IUSMS()");

            if (!_locator.periodicTaskManager.stopIUEqpStatus())
                return false;
            log("OIE LINK FAILURE: STOPPED IUEQPSTATUS()");

            // Stop corba client for calling UMH methods
            if (!_locator.corbaManager.stopClientUMH(true))
                return false;
            log("OIE LINK FAILURE: STOPPED CORBACLIENT_UMH");
//            _umhIntfLoggedIn = false;  // UMHIntf is no longer logged in to UMH

            log("OIE LINK FAILURE: FINISHED SHUTTING DOWN THREADS");

            // Re-establish connection with OIE
            _oieConnected = false;
            log("OIE link status = " + _oieConnected);

            res = connectToOIE(true);
        }
        catch (Exception e) {
            log("Exception in handleOIELinkFailure: " + e.toString());

            // [20050422] TMY: log exception stack trace
            _log.exception(e);
       }
        finally {
            handlingOIELinkFailure = false;
            _log.debug( "", "End handling of OIELink failure", 0);
        }

        return res;
    }


// Notification events
    public synchronized void reportSelfPingStatus(boolean oldStatus, boolean newStatus) {
        if (newStatus)
            log("Self-ping notify new status - TRUE");
        else
            log("Self-ping notify new status - FALSE");

        if (oldStatus)
            log("Self-ping notify old status - TRUE");
        else
            log("Self-ping notify old status - FALSE");

        if ((!oldStatus) && newStatus) {
            // self ping detects status change from down to up ()
            _selfPingSuccess = true;
            if (_waitingSelfPing)
                notify();
        }
    }

    public synchronized void reportUILogin(boolean status) {
        if (status) {
            // UMH_ITPT login successful
            _log.debug( "", "UMH_ITPT_LOGIN() successful", 0);
            _umhLoggedIn = true;
            if (_waitingUILogin)
                notify();
        }
    }

    public synchronized void reportUOPing(boolean status) {
        if (status) {
            // UO_Ping is successful
            _log.debug( "", "UO_Ping() successful", 0);
            if (!_firstUOPingSuccess) {
                _firstUOPingSuccess = true;
                notify();
            }
        }
        else {
            _log.debug( "", "UO_Ping() failed", 0);
            if (!_firstUOPingSuccess)
                notify();
        }
    }

    // [20050513] TMY: suppress logging of InterruptedException when thread is notified/awakened
    public synchronized void startWaiting(long maxWait) {
        if (_waiting)
            _log.debug( "", "startWaiting() start - " + maxWait + " _waiting=true", 0);
        else
            _log.debug( "", "startWaiting() start - " + maxWait + " _waiting=false", 0);
//        UTickerThread_EventManager tickerThread = null;

        if (! _waiting) {
            _waiting = true;

            // [20050609] TMY: use class instance of ticker thread instead of local instance
            //tickerThread = new UTickerThread_EventManager(this, maxWait);
            //tickerThread.start();
            if (_tickerThread == null) {
                _tickerThread = new UTickerThread_EventManager(this, maxWait);
            }
            _tickerThread.start();

            while (_waiting) {
                try {
                    wait();
                }
                catch (InterruptedException ex1) {
                    //ex1.printStackTrace();
                    //_log.debug( ex1.toString(), "startWaiting() exception encountered", 0);

                    // [20050422] TMY: log exception stack trace
                    //_log.exception(ex1);
                }
                if (! _waiting)
                    break;
            }

            // [20050609] TMY: use class instance of ticker thread instead of local instance
            //if ((tickerThread != null) && (tickerThread.isAlive()))
            //    tickerThread.interrupt();
            //tickerThread = null;
            if ((_tickerThread != null) && (_tickerThread.isAlive())) {
                _tickerThread.interrupt();
            }
            _tickerThread = null;

            _waiting = false;
        }

/*
        try {
            // Wait only if not already waiting
            if (! _waiting) {
                _waiting = true;
                tickerThread = new UTickerThread_EventManager(this, maxWait);
                tickerThread.start();

                while (_waiting) {
                    wait();
                    if (! _waiting)
                        break;
                }
            }
        }
        catch (InterruptedException ex) {
//            ex.printStackTrace();
            _log.debug( ex.toString(), "startWaiting() exception encountered", 0);
        }
        finally {
            if ((tickerThread != null) && (tickerThread.isAlive()))
                tickerThread.interrupt();
            tickerThread = null;
            _waiting = false;
        }
*/
        _log.debug( "", "startWaiting() end", 0);
    }

    public synchronized void stopWaiting() {
        // Stop waiting only if currently waiting
        _log.debug( "", "stopWaiting() start", 0);
        if (_waiting) {
            _waiting = false;
            notify();
        }
        _log.debug( "", "stopWaiting() end", 0);
    }

    public synchronized boolean isWaiting() {
        return _waiting;
    }


    // [20050426] TMY: waiting method for the arrival of staging server status
    // [20050513] TMY: suppress logging of InterruptedException when thread is notified/awakened
    public synchronized void startStgSvrStatusWaiting(long maxWait) {
        if (_waitingStgSvrStatus)
            _log.debug( "", "startStgSvrStatusWaiting() start - " + maxWait + " _waitingStgSvrStatus=true", 0);
        else
            _log.debug( "", "startStgSvrStatusWaiting() start - " + maxWait + " _waitingStgSvrStatus=false", 0);
//        UStgSvrStatusTickerThread_EventManager tickerThread = null;

        if (! _waitingStgSvrStatus) {
            _waitingStgSvrStatus = true;

            // [20050609] TMY: use class instance of staging server ticker thread instead of local instance
            //tickerThread = new UStgSvrStatusTickerThread_EventManager(this, maxWait);
            //tickerThread.start();
            if (_stgSvrStatusTickerThread == null) {
                _stgSvrStatusTickerThread = new UStgSvrStatusTickerThread_EventManager(this, maxWait);
            }
            _stgSvrStatusTickerThread.start();

            while (_waitingStgSvrStatus) {
                try {
                    wait();
                }
                catch (InterruptedException ex) {
                    //_log.debug( ex.toString(), "startStgSvrStatusWaiting() exception encountered", 0);
                    //_log.exception(ex);
                    //ex.printStackTrace();
                }
                if (! _waitingStgSvrStatus)
                    break;
            }

            // [20050609] TMY: use class instance of staging server ticker thread instead of local instance
//            if ((tickerThread != null) && (tickerThread.isAlive()))
//                tickerThread.interrupt();
//            tickerThread = null;
            if ((_stgSvrStatusTickerThread != null) && (_stgSvrStatusTickerThread.isAlive()))
                _stgSvrStatusTickerThread.interrupt();
            _stgSvrStatusTickerThread = null;

            _waitingStgSvrStatus = false;
        }
        _log.debug( "", "startStgSvrStatusWaiting() end", 0);
    }

    // [20050426] TMY: waking method for staging server status
    public synchronized void stopStgSvrStatusWaiting() {
        // Stop waiting only if currently waiting
        _log.debug( "", "stopStgSvrStatusWaiting() start", 0);
        if (_waitingStgSvrStatus) {
            _waitingStgSvrStatus = false;
            notify();
        }
        _log.debug( "", "stopStgSvrStatusWaiting() end", 0);
    }

    // [20050426] TMY: get waiting status for staging server status
    public synchronized boolean isStgSvrStatusWaiting() {
        return _waitingStgSvrStatus;
    }

    private static void log(String msg) {
        _log.info(msg);
    }
}

// [20050426] TMY: thread class for implementing waiting for staging server status
class UStgSvrStatusTickerThread_EventManager extends Thread {
    private UEventManager _eventMgr = null;
    private long _delay = 1;

    public UStgSvrStatusTickerThread_EventManager(UEventManager eventMgr, long delay) {
        _eventMgr = eventMgr;
        _delay = delay;
    }

    // [20050513] TMY: suppress logging of InterruptedException when thread is awakened
    public void run() {
        try {
            Thread.currentThread().sleep(_delay);
        }
        catch (InterruptedException ex) {
            //ULogger.exception(ex);
            //ex.printStackTrace();
        }
        _eventMgr.stopStgSvrStatusWaiting();
    }
}

class UTickerThread_EventManager extends Thread {
    private UEventManager _eventMgr = null;
    //private int _waitCaller = 0;
    private long _delay = 1;

    public UTickerThread_EventManager(UEventManager eventMgr, long delay) {
        _eventMgr = eventMgr;
        _delay = delay;
    }

    // [20050513] TMY: suppress logging of InterruptedException when thread is awakened
    public void run() {
        try {
            Thread.currentThread().sleep(_delay);
        }
        catch (InterruptedException ex) {
            // [20050422] TMY: log exception stack trace
            //ULogger.exception(ex);
            //ex.printStackTrace();
        }
        _eventMgr.stopWaiting();
    }
}

class OIENotConnectedException extends Exception {
    public OIENotConnectedException() {
        super(UConsts.EX_MSG_OIE_NOT_CONNECTED);
    }
}

class UMHNotConnectedException extends Exception {
    public UMHNotConnectedException() {
        super(UConsts.EX_MSG_UMH_NOT_CONNECTED);
    }
}