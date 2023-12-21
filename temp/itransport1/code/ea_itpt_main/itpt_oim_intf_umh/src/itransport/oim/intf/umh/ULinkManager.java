package itransport.oim.intf.umh;

import java.io.IOException;
import java.sql.SQLException;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - ULinkManager</p>
 * <p>Description: Manages the setting up & shutting down of CORBA connections</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3
 */

public class ULinkManager {
    private static ULogger _log = ULogger.getLogger(ULinkManager.class);
    private static ULinkManager _instance = null; // singleton instance of LinkManager
    private boolean _extCorbaLinkStatus = false; // flag for indicating whether the corba objects for ext link are initialised, different from ext link flag in UStatusManager (true only after 2-way authentication is successful)
    private boolean _intCorbaLinkStatus = false; // flag for indicating whether the corba objects for int link are initialised, different from int link flag in UStatusManager (true only after 1st UO_Ping is successful)
    private static final Object _lockExtCorbaLinkStatus = new Object(); // lock for synchronized setting of external corba link status
    private static final Object _lockIntCorbaLinkStatus = new Object(); // lock for synchronized setting of internal corba link status
    private static final Object _lockLoginStatusUMH = new Object(); // lock for synchronized setting of result of login to UMH
    private static final Object _lockLoginStatusITPT = new Object(); // lock for synchronized setting of result of login to ITPT
    private static final Object _syncIntLink = new Object(); // synchronization object for setting up internal link
    private static final Object _syncExtLink = new Object(); // synchronization object for setting up external link
    private static final Object _syncUMHLogin = new Object(); // synchronization object for logging in to UMH
    private static final Object _syncITPTLogin = new Object(); // synchronization object for logging in to ITPT

    private boolean _handlingExtLinkException = false; // flag for indicating whether external link exception is currently being handled
    private boolean _handlingIntLinkException = false; // flag for indicating whether internal link exception is currently being handled
    private static final Object _syncHandleExtLinkException = new Object(); // synchronization object for handling external link exception
    private static final Object _syncHandleIntLinkException = new Object(); // synchronization object for handling internal link exception

    private boolean _handlingExtLinkRetFalse = false; // flag for indicating whether return value FALSE from UMH is currently being handled
    private static final Object _syncHandleExtLinkRetFalse = new Object(); // synchronization object for handling return value FALSE

    private static final Object _lockLoggingInUMH = new Object(); // lock for synchronized login to UMH
    private boolean _loggingInUMH = false; // flag for indicating whether an attempt is currently being made to login to UMH

    /**
     * Constructor
     */
    private ULinkManager() {
    }

    /**
     * Get the singleton instance for LinkManager class
     * @return singleton instance for LinkManager class
     */
    public synchronized static ULinkManager getInstance() {
        if (_instance == null)
            _instance = new ULinkManager();
        return _instance;
    }

    /**
     * Get internal corba link status
     * @return true if corba link is up (based on existence of name context), false otherwise
     */
    public boolean getLinkIntStatus() {
        synchronized(_lockIntCorbaLinkStatus) {
            return _intCorbaLinkStatus;
        }
    }

    /**
     * Get external corba link status
     * @return true if corba link is up (based on existence of name context), false otherwise
     */
    public boolean getLinkExtStatus() {
        synchronized(_lockExtCorbaLinkStatus) {
            return _extCorbaLinkStatus;
        }
    }

    /**
     * Set internal corba link status
     * @param status value to set for internal corba link status
     */
    public void setLinkIntStatus(boolean status) {
        synchronized(_lockIntCorbaLinkStatus) {
            _intCorbaLinkStatus = status;
            if (status) {
                synchronized (_syncIntLink) {
                    _syncIntLink.notifyAll();
                }
            }
            else {
                UStatusManager.getInstance().setLinkStatusInt(false);
                if (getLinkExtStatus()) {
                    // ext corba link is still up, shutdown ext corba link (implicitly set all flags related to ext link to false)
                    UCorbaManager_New.getInstance().shutdownLinkExt();
                }
                else {
                    // ensure all flags related to ext link are set to false
                    setLinkExtStatus(false);
                }
            }
        }
    }

    /**
     * Set external corba link status
     * @param status value to set for external corba link status
     */
    public void setLinkExtStatus(boolean status) {
        synchronized(_lockExtCorbaLinkStatus) {
            _extCorbaLinkStatus = status;
            if (status) {
                synchronized (_syncExtLink) {
                    _syncExtLink.notifyAll();
                }
            }
            else {
                // require 2-way authentication to be carried out again after the ext link has been shutdown
                UStatusManager.getInstance().setLoginStatusITPT(false);
                UStatusManager.getInstance().setLoginStatusUMH(false);
                UStatusManager.getInstance().setLinkStatusExt(false);
            }
        }
    }

    /**
     * Set login status to UMH
     * @param status value to set for login status to UMH
     */
    public void setLoginStatusUMH(boolean status) {
        synchronized(_lockLoginStatusUMH) {
            UStatusManager.getInstance().setLoginStatusUMH(status);
            if (status) {
                synchronized (_syncUMHLogin) {
                    _syncUMHLogin.notifyAll();
                }
            }
        }
    }

    /**
     * Set login status to ITPT
     * @param status value to set for login status to ITPT
     */
    public void setLoginStatusITPT(boolean status) {
        synchronized(_lockLoginStatusITPT) {
            UStatusManager.getInstance().setLoginStatusITPT(status);
            if (status) {
                synchronized (_syncITPTLogin) {
                    _syncITPTLogin.notifyAll();
                }
            }
        }
    }

    /**
     * Handle internal link failure due to exception encountered when calling UO_xxxx methods
     */
    public void handleIntLinkFailure() {
        synchronized(_syncHandleIntLinkException) {
            if (_handlingIntLinkException) {
                _log.warn( "", "Already handling internal link failure. Exiting...", 0);
                return;
            }
            _handlingIntLinkException = true;

            // stop all periodic threads for OIE
            ULocator.getInstance().periodicTaskManager.stopSelfPing();
            ULocator.getInstance().periodicTaskManager.stopUOEMAlarmOpen();
            ULocator.getInstance().periodicTaskManager.stopUOGLAlarmOpen();
            ULocator.getInstance().periodicTaskManager.stopUOGLAlarmClose();
            ULocator.getInstance().periodicTaskManager.stopUOAlarmOpen();
            ULocator.getInstance().periodicTaskManager.stopUOAlarmClose();

            // reconnect to OIE
            new Thread(new Runnable() {
                @Override
				public void run() {
                    connectToOIE();
                }
            }).start();


            // wait for reconnection to complete
            try {
                while (_handlingIntLinkException) {
                    _syncHandleIntLinkException.wait();
                }
            }
            catch (InterruptedException ex) {
            }
            finally {
                // ensure subsequent int link exception handling thread can proceed
                _handlingIntLinkException = false;
            }

        }
    }

    /**
     * Handle external link failure due to exception encountered when calling ITPT_UMH_xxxx methods
     */
    public void handleExtLinkFailure() {
        synchronized(_syncHandleExtLinkException) {
            // check to see whether ext link exception is currently handled by other thread
            if (_handlingExtLinkException) {
                _log.warn( "", "Already handling external link failure. Exiting...", 0);
                return;
            }

            _handlingExtLinkException = true;

            // 1. inform OIE that UMH ext link is down
            try {
                UCorbaManager_New.getInstance().getCorbaClientOIE().UO_UMH_Link_Status(
                			_log.getFormattedIncidentID(), false);
            }
            catch (Exception ex1) {
                if (ex1 instanceof SystemException) {
                    _log.warn( "", "Encountered internal link failure while handling external link failure", 0);

                    // ensure subsequent ext link exception handling thread can proceed
                    _handlingExtLinkException = false;

                    new Thread(new Runnable() {
                        @Override
						public void run() {
                            handleIntLinkFailure();
                        }
                    }).start();
                    return;
                }
            }

            // 2. reconnect to UMH (implicitly stop all periodic threads for UMH)
            new Thread(new Runnable() {
                @Override
				public void run() {
                    connectToUMH();
                }
            }).start();

            // 3. wait for reconnection to complete
            try {
                while (_handlingExtLinkException) {
                    _syncHandleExtLinkException.wait();
                }
            }
            catch (InterruptedException ex) {
            }
            finally {
                // ensure subsequent ext link exception handling thread can proceed
                _handlingExtLinkException = false;
            }
        }
    }

    /**
     * Set up pre-conditions & connect to UMH
     */
    public void connectToUMH() {
        // ensure no concurrent login is being carried out
        synchronized(_lockLoggingInUMH) {
            _loggingInUMH = false;
        }

        _log.info( "", "Setting up external link (2-way)", 0);
        // stop periodic threads for UMH
        ULocator.getInstance().periodicTaskManager.stopSelfPing();
        ULocator.getInstance().periodicTaskManager.stopUOEMAlarmOpen();
        ULocator.getInstance().periodicTaskManager.stopUOGLAlarmOpen();
        ULocator.getInstance().periodicTaskManager.stopUOGLAlarmClose();
        ULocator.getInstance().periodicTaskManager.stopUOAlarmOpen();
        ULocator.getInstance().periodicTaskManager.stopUOAlarmClose();
        ULocator.getInstance().periodicTaskManager.stopIUEqpStatus();
        ULocator.getInstance().periodicTaskManager.stopIUFTPDone();
        ULocator.getInstance().periodicTaskManager.stopIUPing();
        ULocator.getInstance().periodicTaskManager.stopIUSMS();

        try {
            ULocator.getInstance().ftpFileManager.stopManager();
        }
        catch (Exception ex6) {
            _log.exception(ex6);
        }
        try {
            ULocator.getInstance().staticDataManager.stopManager();
        }
        catch (Exception ex7) {
            _log.exception(ex7);
        }

        // 1. reset link/login status flags for ITPT & UMH
//        UStatusManager.getInstance().setLinkStatusExt(false);
//        UStatusManager.getInstance().setLoginStatusITPT(false);
//        UStatusManager.getInstance().setLoginStatusUMH(false);
        setLinkExtStatus(false);

        // 2. intialise corba objects
        new Thread(new RunnableConnUMH()).start();

        // 3. wait for corba objects to be initialised
        synchronized(_syncExtLink) {
            try {
                while (!_extCorbaLinkStatus) {
                    _syncExtLink.wait();
                }
            }
            catch (InterruptedException ex) {
            }
        }

        // 4. set-up corbaClientUMHInf
        try {
            UCorbaManager_New.getInstance().startClientUMHIntf();
        }
        catch (Exception ex1) {
            _log.exception(ex1);
            pause(UConfigs.getEventMgrPeriodConnectToUMH());
            new Thread(new Runnable() {
                @Override
				public void run() {
                    connectToUMH();
                }
            }).start();
            return;
        }

        // 5. self-ping
        try {
            UCorbaManager_New.getInstance().getCorbaClientUMHIntf().UMH_ITPT_PING(_log.getFormattedIncidentID());
        }
        catch (Exception ex2) {
            pause(UConfigs.getEventMgrPeriodConnectToUMH());
            new Thread(new Runnable() {
                @Override
				public void run() {
                    connectToUMH();
                }
            }).start();
            return;
        }

        // 6. login to UMH
        int maxLoginAtt = UConfigs.getAuthIUMaxConAtt();
        synchronized(_lockLoggingInUMH) {
            _loggingInUMH = true;
        }
        iuLoginLoop:
        do {
            try {
                // ensure login-to-UMH is not carried out if another thread is trying to reconnect to UMH
                synchronized(_lockLoggingInUMH) {
                    if (!_loggingInUMH) {
                        // another thread is currrently trying to reconnect to UMH
                        return;
                    }
                }

                // reset login status flag for itpt
                UStatusManager.getInstance().setLoginStatusITPT(false);
                // resolve client object again in case old client object reference is no longer valid (due to UMH restart)
                if (UCorbaManager_New.getInstance().refreshCorbaClientUMH().ITPT_UMH_LOGIN(_log.
                    getFormattedIncidentID(),
                    ULocator.getInstance().securityManager.iuGetUserID(),
                    ULocator.getInstance().securityManager.iuGetEncPwd()))

                    // signal successful login
                    synchronized(_lockLoggingInUMH) {
                        _loggingInUMH = false;
                    }
                    break;
            }
            catch (Exception ex3) {
                _log.exception(ex3);
            }
            pause(UConfigs.getEventMgrPeriodConnectToUMH());

            // ensure login-to-UMH is not carried out if another thread is trying to reconnect to UMH
            synchronized(_lockLoggingInUMH) {
                if (!_loggingInUMH) {
                    // another thread is currrently trying to reconnect to UMH
                    return;
                }
            }

            if (maxLoginAtt-- > 0) {
                continue iuLoginLoop;
            }
            else {
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        connectToUMH();
                    }
                }).start();
                return;
            }
        } while (true);

        // 7. wait for UMH to login
        synchronized(_syncUMHLogin) {
            try {
                while (!UStatusManager.getInstance().getLoginStatusUMH()) {
                    _syncUMHLogin.wait();
                }
            }
            catch (InterruptedException ex) {
            }
        }

        // 8. set ext link status to true in UStatusManager, i.e. 2-way authentication is successful
        UStatusManager.getInstance().setLinkStatusExt(true);

        // 9. clear eqpt status buffer, reset eqpt status container flags to collect current eqpt status
        try {
            ULocator.getInstance().bufferManager.getDBBufferOutEqpStatus().clear();
        }
        catch (SQLException ex10) {
        }
        UStatusManager.getInstance().resetInitEqptStatusSending();

        // 10. wait for staging server status msg; if msg is not received after 2 cycles, set staging server status to down
        UStatusManager.getInstance().startThreadSendStgSvrDownStatus();

        // 11. clear ftpdone buffer
        try {
            ULocator.getInstance().bufferManager.getDBBufferOutFTPDone().clear();
        }
        catch (SQLException ex5) {
        }

        // 12. notify OIE of UMH connection status
        try {
            UCorbaManager_New.getInstance().getCorbaClientOIE().UO_UMH_Link_Status(_log.
                getFormattedIncidentID(), true);
        }
        catch (Exception ex4) {
//            pause(UConfigs.getEventMgrPeriodConnectToUMH());
            pause(UConfigs.getEventMgrPeriodConnectToOIE());
            new Thread(new Runnable() {
                @Override
				public void run() {
//                    connectToUMH();
                    connectToOIE();
                }
            }).start();
            return;
        }

        // start ftp file
        try {
            ULocator.getInstance().ftpFileManager.startManager();
        }
        catch (Exception ex8) {
            _log.exception(ex8);
        }

        // start static data update
        try {
            ULocator.getInstance().staticDataManager.startManager();
        }
        catch (Exception ex9) {
            _log.exception(ex9);
        }

        // 12. start periodic threads
        ULocator.getInstance().periodicTaskManager.startSelfPing();
        ULocator.getInstance().periodicTaskManager.startUOEMAlarmOpen();
        ULocator.getInstance().periodicTaskManager.startUOGLAlarmOpen();
        ULocator.getInstance().periodicTaskManager.startUOGLAlarmClose();
        ULocator.getInstance().periodicTaskManager.startUOAlarmOpen();
        ULocator.getInstance().periodicTaskManager.startUOAlarmClose();
        ULocator.getInstance().periodicTaskManager.startIUEqpStatus();
        ULocator.getInstance().periodicTaskManager.startIUFTPDone();
        ULocator.getInstance().periodicTaskManager.startIUPing();
        ULocator.getInstance().periodicTaskManager.startIUSMS();

        _log.info( "", "External link (2-way) is up", 0);

        // notify ext link return false handling thread (if any) that ext is up again
        synchronized(_syncHandleExtLinkRetFalse) {
            // ensure that any ext link return false handling thread that is started after the ext link is up can proceed
            _handlingExtLinkRetFalse = false;

            _syncHandleExtLinkRetFalse.notifyAll();
        }

        // notify ext link exception handling thread (if any) that ext is up again
        synchronized(_syncHandleExtLinkException) {
            // ensure that any ext link exception handling thread that is started after the ext link is up can proceed
            _handlingExtLinkException = false;

            _syncHandleExtLinkException.notifyAll();
        }
    }


    /**
     * Set up pre-conditions & connect to OIE
     */
    public void connectToOIE() {
        // stop all current login-retries
        synchronized(_lockLoggingInUMH) {
            _loggingInUMH = false;
        }

        _log.info( "", "Setting up internal link", 0);

        // stop periodic threads for OIE & UMH
        ULocator.getInstance().periodicTaskManager.stopUOPing();
        ULocator.getInstance().periodicTaskManager.stopSelfPing();
        ULocator.getInstance().periodicTaskManager.stopUOEMAlarmOpen();
        ULocator.getInstance().periodicTaskManager.stopUOGLAlarmOpen();
        ULocator.getInstance().periodicTaskManager.stopUOGLAlarmClose();
        ULocator.getInstance().periodicTaskManager.stopUOAlarmOpen();
        ULocator.getInstance().periodicTaskManager.stopUOAlarmClose();
        ULocator.getInstance().periodicTaskManager.stopIUEqpStatus();
        ULocator.getInstance().periodicTaskManager.stopIUFTPDone();
        ULocator.getInstance().periodicTaskManager.stopIUPing();
        ULocator.getInstance().periodicTaskManager.stopIUSMS();

        // 1. reset link/login status flags for ITPT & UMH
//        UStatusManager.getInstance().setLinkStatusInt(false);
//        UStatusManager.getInstance().setLinkStatusExt(false);
//        UStatusManager.getInstance().setLoginStatusITPT(false);
//        UStatusManager.getInstance().setLoginStatusUMH(false);
        setLinkIntStatus(false);

        // 1. initialise corba objects
        new Thread(new RunnableConnOIE()).start();

        // 2. wait for corba objects to be initialised
        synchronized(_syncIntLink) {
            try {
                while (!_intCorbaLinkStatus) {
                    _syncIntLink.wait();
                }
            }
            catch (InterruptedException ex) {
            }
        }

        // 3. ping OIE
        try {
            UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Ping(_log.
                getFormattedIncidentID());
        }
        catch (Exception ex1) {
            _log.exception(ex1);
            pause(UConfigs.getEventMgrPeriodConnectToOIE());
            new Thread(new Runnable() {
                @Override
				public void run() {
                    connectToOIE();
                }
            }).start();
            return;
        }

        // 4. set int link status to true
        UStatusManager.getInstance().setLinkStatusInt(true);

        // start periodic threads for OIE
        ULocator.getInstance().periodicTaskManager.startUOPing();

        _log.info( "", "Internal link is up", 0);

        // 5. setup ext link
        new Thread(new Runnable() {
            @Override
			public void run() {
                connectToUMH();
            }
        }).start();


        // notify int link exception handling thread (if any) that int & ext links are up again
        synchronized(_syncHandleIntLinkException) {
            // ensure that any int link exception handling thread that is started after the int and ext links are up can proceed
            _handlingIntLinkException = false;

            _syncHandleIntLinkException.notifyAll();
        }
    }

    /**
     * Handle return value FALSE from UMH
     */
    public void handleExtLinkRetFalse() {
        synchronized(_syncHandleExtLinkRetFalse) {
            if (_handlingExtLinkRetFalse)
                return;
            _handlingExtLinkRetFalse = true;

            // attempt to re-login
            try {
                UStatusManager.getInstance().setLoginStatusITPT(false);
                if (UCorbaManager_New.getInstance().refreshCorbaClientUMH().ITPT_UMH_LOGIN(
                    _log.getFormattedIncidentID(),
                    ULocator.getInstance().securityManager.iuGetUserID(),
                    ULocator.getInstance().securityManager.iuGetEncPwd())) {
                    // ensure subsequent ext link return false handling thread can proceed
                    _handlingExtLinkRetFalse = false;
                }
            }
            catch (Exception ex) {
                _log.exception(ex);

                // reconnect to UMH if login fail
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        connectToUMH();
                    }
                }).start();
            }

            // wait for reconnection to complete
            try {
                while (_handlingExtLinkRetFalse) {
                    _syncHandleExtLinkRetFalse.wait();
                }
            }
            catch (InterruptedException ex) {
            }
            finally {
                // ensure subsequent ext link return false handling thread can proceed
                _handlingExtLinkRetFalse = false;
            }
        }
    }

    /**
     * Start UMH Interface
     */
    public void startApplication() {
        new Thread(new Runnable() {
            @Override
			public void run() {
                ULocator.getInstance().socketManager.startServerSocket(UConfigs.getSocketPortServer());
                ULocator.getInstance().periodicTaskManager.startSMSService();
                connectToOIE();
            }
        }).start();
    }

    /**
     * Stop UMH Interface
     */
    public void stopApplication() {
        // spawn a new thread to handle application shutdown
        new Thread(new Runnable() {
            @Override
			public void run() {
                // shutdown listening socket
                ULocator.getInstance().socketManager.stopServerSocket();

                // stop all periodic threads
                ULocator.getInstance().periodicTaskManager.stopIUEqpStatus();
                ULocator.getInstance().periodicTaskManager.stopIUFTPDone();
                ULocator.getInstance().periodicTaskManager.stopIUPing();
                ULocator.getInstance().periodicTaskManager.stopIUSMS();
                ULocator.getInstance().periodicTaskManager.stopSelfPing();
                ULocator.getInstance().periodicTaskManager.stopSMSDispatcher();
                ULocator.getInstance().periodicTaskManager.stopSMSService();
                ULocator.getInstance().periodicTaskManager.stopUOEMAlarmOpen();
                ULocator.getInstance().periodicTaskManager.stopUOGLAlarmClose();
                ULocator.getInstance().periodicTaskManager.stopUOGLAlarmOpen();
                ULocator.getInstance().periodicTaskManager.stopUOAlarmClose();
                ULocator.getInstance().periodicTaskManager.stopUOAlarmOpen();
                ULocator.getInstance().periodicTaskManager.stopUOPing();

                // shutdown ext/int link
                UCorbaManager_New.getInstance().shutdownLinkExt();
                UCorbaManager_New.getInstance().shutdownLinkInt();

                // stop all managers
                try {
                    ULocator.getInstance().bufferManager.stopManager();
                }
                catch (Exception ex) {
                }
                try {
                    ULocator.getInstance().corbaManager.stopManager();
                }
                catch (Exception ex1) {
                }
                try {
                    ULocator.getInstance().eventDrivenTaskManager.stopManager();
                }
                catch (Exception ex2) {
                }
                try {
                    ULocator.getInstance().ftpFileManager.stopManager();
                }
                catch (Exception ex3) {
                }
                try {
                    ULocator.getInstance().periodicTaskManager.stopManager();
                }
                catch (Exception ex4) {
                }
                try {
                    ULocator.getInstance().securityManager.stopManager();
                }
                catch (Exception ex5) {
                }
                try {
                    ULocator.getInstance().socketManager.stopManager();
                }
                catch (Exception ex6) {
                }
                try {
                    ULocator.getInstance().staticDataManager.stopManager();
                }
                catch (Exception ex7) {
                }
            }
        }).start();
    }

    /**
     * Pause the current thread for the specified amt of time
     * Do not call this method from the main thread! The application will hang if so.
     * @param duration pause duration in msec
     */
    private void pause(long duration) {
        try {
            Thread.currentThread();
			Thread.sleep(duration);
        }
        catch (InterruptedException ex) {
        }
    }

    public static void main(String[] args) {
        UConfigs configs = new UConfigs();
        try {
            configs.init(args[0]);
        }
        catch (IOException ex) {
        }

        ULinkManager mgr = ULinkManager.getInstance();
        mgr.startApplication();
    }
}

/**
 * <p>Title: UMH Interface - RunnableConnOIE </p>
 * <p>Description: Runnable class for setting up corba objects for communication between OIE and UMH Intf</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3
 */
class RunnableConnOIE implements Runnable {
    @Override
	public void run() {
        UCorbaManager_New.getInstance().setupLinkInt();
    }
}

/**
 * <p>Title: UMH Interface - RunnableConnUMH </p>
 * <p>Description: Runnable class for setting up corba objects for communication between UMH and UMH Intf</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3
 */
class RunnableConnUMH implements Runnable {
    @Override
	public void run() {
        UCorbaManager_New.getInstance().setupLinkExt();
    }
}