package itransport.oim.intf.umh;

import itransport.oim.corba.OI_UMH;
import itransport.oim.corba.OI_UMHPOA;

import java.sql.SQLException;
import java.util.Properties;

import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CORBA.SystemException;
import org.omg.CORBA.UserException;
import org.omg.CORBA.ORBPackage.InvalidName;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.PortableServer.POAHelper;
import org.omg.PortableServer.POAManagerPackage.AdapterInactive;
import org.omg.PortableServer.POAPackage.AdapterAlreadyExists;
import org.omg.PortableServer.POAPackage.InvalidPolicy;
import org.omg.PortableServer.POAPackage.ServantAlreadyActive;
import org.omg.PortableServer.POAPackage.ServantNotActive;
import org.omg.PortableServer.POAPackage.WrongPolicy;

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

public class UCorbaServerOIE extends OI_UMHPOA /*implements Runnable*/ {
    private static ULogger _log = ULogger.getLogger(UCorbaServerOIE.class);

    public boolean started = false;

    private static org.omg.CORBA.ORB _orb = null;
    private static org.omg.PortableServer.POA _rootPOA =null;
    private static org.omg.PortableServer.POA _serverPOA = null;
    private static UCorbaServerOIE _servant = null;
    private static org.omg.CosNaming.NamingContextExt _rootNameContextExt = null;
    private static org.omg.CosNaming.NamingContext _nameContextProject = null;
    private static org.omg.CosNaming.NamingContext _nameContextContext = null;
    private static org.omg.CosNaming.NamingContext _nameContextInterface = null;

    private final String _initRefRootPOA = "RootPOA";
    private final String _serverPOAName = "OIECorbaServerPOA";
    private final String _nameServiceName = "NameService";
    private String _fullContextName = ""; // "ITRANSPORT/UMH/oi_umh";
    private String _strProjectContextName = ""; // "ITRANSPORT";
    private String _strContextContextName = ""; // "UMH";
    private String _strInterfaceContextName = ""; // "oi_umh";

    // [20050610] TMY: store ORBThread as a static reference
    // private Thread _uCorbaServerOIEThread = null;
    private static ORBThread _orbThread = null;

    // [20050422] TMY: set _locator as static
    private static ULocator _locator = null;

    // [20050511] TMY: use static string to store error description for initialisation
    private String _initErrDesc = "";

    public UCorbaServerOIE(ULocator locator) {

        _strProjectContextName = UConfigs.getContextNameProject();
        _strContextContextName = UConfigs.getContextNameContextUMHIntf();
        _strInterfaceContextName = UConfigs.getContextNameIntf_OIE_UMHIntf();
        _fullContextName = _strProjectContextName + "/" + _strContextContextName + "/" + _strInterfaceContextName;

        _locator = locator;
    }

/*
    // [20050513] TMY: suppress logging of InterruptedException when thread is notified from waiting state
    private synchronized void startWaiting() {
        _log.test( "", "CorbaServerOIE startWaiting() started", 0);
        log("CorbaServerOIE startWaiting() started");
        _waiting = true;
        stopThdWaiting();
        while (_waiting) {
            try {
                wait();
            }
            catch (InterruptedException ex) {
                //_log.test( "", "CorbaServerOIE startWaiting() exception: " + ex.toString(), 0);
                //log("CorbaServerOIE startWaiting() exception: " + ex.toString());
                //_log.exception(ex);
            }
        }
        _log.test( "", "CorbaServerOIE startWaiting() ended", 0);
        log("CorbaServerOIE startWaiting() ended");
        _waiting = false;

//        try {
//            _waiting = true;
//            while (_waiting)
//                wait();
//        }
//        catch (InterruptedException ex) {
//        }
    }
*/
/*
    private synchronized void stopWaiting() {
        _log.test( "", "CorbaServerOIE stopWaiting() started", 0);
        log("CorbaServerOIE stopWaiting() started");
        if (_waiting) {
            _log.test( "", "CorbaServerOIE stopWaiting() - to notify", 0);
            log("CorbaServerOIE stopWaiting() - to notify");
            _waiting = false;
            notify();
        }
        _log.test( "", "CorbaServerOIE stopWaiting() ended", 0);
        log("CorbaServerOIE stopWaiting() ended");

//        if (_waiting) {
//            _waiting = false;
//            notify();
//        }
    }
*/
/*
    // [20050513] TMY: suppress logging of InterruptedException when thread is notified from waiting state
    private synchronized void startThdWaiting() {
        _log.test( "", "CorbaServerOIE startThdWaiting() started", 0);
        log("CorbaServerOIE startThdWaiting() started");
        if (!_waiting) {
            _log.test( "", "CorbaServerOIE startThdWaiting() started before startWaiting()", 0);
            log("CorbaServerOIE startThdWaiting() started before startWaiting()");
            _thdWaiting = true;
            while (_thdWaiting) {
                try {
                    wait();
                }
                catch (InterruptedException ex) {
                    // [20050422] TMY: log exception stack trace
                    //_log.exception(ex);
                    //_log.exception(ex);
                }
            }
        }
        _thdWaiting = false;
        _log.test( "", "CorbaServerOIE startThdWaiting() ended", 0);
        log("CorbaServerOIE startThdWaiting() ended");
    }
*/
/*
    private synchronized void stopThdWaiting() {
        _log.test( "", "CorbaServerOIE stopThdWaiting() started", 0);
        log("CorbaServerOIE stopThdWaiting() started");
        // triggered by startWaiting()
        if (_thdWaiting) {
            _thdWaiting = false;
            notify();
        }
        _log.test( "", "CorbaServerOIE stopThdWaiting() ended", 0);
        log("CorbaServerOIE stopThdWaiting() ended");
    }
*/

    public synchronized void startCorbaServer() {
        _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_START_START);
        try {
            started = false;
            // [20050610] TMY: removed threaded implementation of UCorbaServerOIE
            //_uCorbaServerOIEThread = new Thread(this, _clName);
            //_uCorbaServerOIEThread.start();
            run();

            //if (!started)
            //    startWaiting();
            // [20050610] TMY: change log severity level for failing to start CorbaServerOIE to ERROR
            if (started)
                _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_START_DONE);
            else
                _log.error( "", "", UConsts.ERRCODE_CORBASVROIE_START_FAIL);
        }
        catch (Exception ex) {
            started = false;
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBASVROIE_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            if (_orbThread != null)
                _orbThread.interrupt();
            _orbThread = null;
        }
    }

    // [20051124] TMY: Set wait_for_completion parameter for POA.destroy() to FALSE
    public synchronized void stopCorbaServer() {
        _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_STOP_START);
        try {
            // deactivate POAManager (etherealise POAs = true, wait for completion = true)
            if (_serverPOA != null) {
                // [20050610] TMY: destroy server POA and shutdown ORB when CorbaServerOIE is stopped
                //_serverPOA.the_POAManager().deactivate(true, true);
                // [20051124] TMY: Set wait_for_completion parameter for POA.destroy() to FALSE
                _serverPOA.destroy(true, false);
                _serverPOA = null;
                _orb.shutdown(true);
                _orb = null;
            }
            if ( (_orbThread != null) && (_orbThread.isAlive())) {
                _orbThread.interrupt();
                _orbThread = null;
            }
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBASVROIE_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
        finally {
            started = false;
            //_uCorbaServerOIEThread = null;
        }
    }

    public void run(){
        // initialise CorbaServerOIE
        try {
            // [20050302] TMY: CorbaServerOIE thread to wait for main thread to start waiting before commencing initialisation
            //startThdWaiting();  // thread will stop waiting once main thread has started waiting
            // [20050219] TMY: added short wait before commencing intialisation to allow startWaiting() in startCorbaServer() to start before init()
            //_uCorbaServerOIEThread.sleep(_initWaitBeforeStart);
            started = init();
            //stopWaiting();
//            _locator.corbaManager.stopWaiting();  // notify CorbaManager to stop waiting (because CorbaServerOIE has been intialised)
        }
        catch (Exception ex) {
            started = false;

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            // [20050302] TMY: added stopWaiting() to prevent deadlock when exception occurs
            //stopWaiting();
//            _locator.corbaManager.stopWaiting();
        }
    }

    private boolean init() throws Exception {
        _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_START);
        try {
            // 1. initialise the orb
            _initErrDesc = "ORB initialisation failure";
            String[] args = new String[0];
            _orb = ORB.init(args, null);
            log("1. CorbaServerOIE - initialised the orb");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_INITORB);

            // 2. get reference to root poa
            _initErrDesc = "Get root POA failure";
            _rootPOA = POAHelper.narrow(_orb.resolve_initial_references(
                _initRefRootPOA));
            log("2. CorbaServerOIE - got reference to root poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_ROOTPOA);

            // 3. create policies for server poa
//            org.omg.CORBA.Policy[] policies = {
//                _rootPOA.create_lifespan_policy(org.omg.PortableServer.
//                                                LifespanPolicyValue.PERSISTENT),
//                _rootPOA.create_id_assignment_policy(org.omg.PortableServer.
//                IdAssignmentPolicyValue.
//                SYSTEM_ID)
//            };

            _initErrDesc = "Create TRANSIENT lifespan policy failure";
            org.omg.CORBA.Policy[] policies = {
                _rootPOA.create_lifespan_policy(org.omg.PortableServer.
                                                LifespanPolicyValue.TRANSIENT)
            };

            log("3. CorbaServerOIE - created policies for server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_POAPOLICY);

            // 4. create server poa
            _initErrDesc = "Create CORBA server POA failure";
            _serverPOA = _rootPOA.create_POA(_serverPOAName, _rootPOA.the_POAManager(),
                                             policies);
            log("4. CorbaServerOIE - created server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_SVRPOA);

            // 5. create servant
            _initErrDesc = "Create servant failure";
            _servant = this;
            log("5. CorbaServerOIE - created servant");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_SERVANT);
            byte[] ap_ID = _serverPOA.activate_object(_servant);

            // 6. get reference to root naming context
            _initErrDesc = "Get root naming context failure";
            org.omg.CORBA.Object obj = _orb.resolve_initial_references(_nameServiceName);
            _rootNameContextExt = NamingContextExtHelper.narrow(obj);
            log("6. CorbaServerOIE - got reference to root naming context");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_NAMECXT);

            // 7. bind servant to full context name
            /*
                   // Method 1
                   String nameContextStr1 = "ITRANSPORT";
                   NameComponent[] names1 = _rootNameContextExt.to_name(nameContextStr1);
                   _nameContextProject = _rootNameContextExt.bind_new_context(names1);
                   Log("7a. got reference to name project context");

                   String nameContextStr2 = nameContextStr1 + "/UMH";
                   NameComponent[] names2 = _rootNameContextExt.to_name(nameContextStr2);
                   _nameContextContext = _rootNameContextExt.bind_new_context(names2);
                   Log("7b. got reference to name context context");

                   String nameContextStr3 = nameContextStr2 + "/umh_oi";
                   NameComponent[] names3 = _rootNameContextExt.to_name(nameContextStr3);
                   _nameContextInterface = _rootNameContextExt.bind_new_context(names3);
                   Log("7c. got reference to name interface context");

                   UMH_OI ap = UMH_OIHelper.narrow(_serverPOA.id_to_reference(ap_ID));
                   bindObject(_rootNameContextExt, names3, ap);
                   Log("7. bound servant to full context name");

                   // Method 2
                   NameComponent[] names = _rootNameContextExt.to_name(_fullContextName);
                   OI_UMH ap = OI_UMHHelper.narrow(_serverPOA.id_to_reference(ap_ID));
                   UCorbaManager.bindObject(_rootNameContextExt, names, ap);
                   Log("7. bound servant to full context name");
             */

            // Method 3
            _initErrDesc = "Bind servant to context name failure";
            _nameContextProject = UCorbaManager.bindContext(_rootNameContextExt, "", _strProjectContextName);
            _nameContextContext = UCorbaManager.bindContext(_nameContextProject, _strProjectContextName + "/", _strContextContextName);
            NameComponent[] ns_name = {new NameComponent(_strInterfaceContextName, "")};
            _nameContextContext.rebind(ns_name,_serverPOA.servant_to_reference(_servant));
            log("7. CorbaServerOIE - bound servant to full context name: " + _fullContextName);
            _log.debug( "", _fullContextName, UConsts.ERRCODE_CORBASVROIE_INIT_BINDSVNT);

            // 8. activate server poa
            _initErrDesc = "CORBA server POA activation failure";
            _serverPOA.the_POAManager().activate();
            log("8. CorbaServerOIE - activated server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_ACTSVRPOA);

            // 9. run orb & wait for connection
            //Log("9. UMHInterface Stub for OIE is ready");
            //_orb.run();
            // [20050422] TMY: added ULocator as argument to constructor of ORBThread
            _orbThread = new ORBThread(_locator, _orb);
            _orbThread.start();
            _initErrDesc = "";  // clear error description
            log("9. CorbaServerOIE - UMHInterface server object for OIE is ready");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_RUNORB);
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_DONE);
            return true;
        }
        catch (UserException ex) {
            _log.error( ex.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_INIT_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (SystemException ex) {
            _log.error( ex.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_INIT_FAIL);
            _log.exception(ex);
            throw ex;
        }
    }

    private static void log(String msg) {
        _log.info(msg);
    }

    // [20051202] TMY: Modify method to use new implementation of UDBBufferOutEqpStatus
    private void sendEqpStatusToDBBuffer(String eqptCode, boolean status) throws SQLException {
        itransport.oim.intf.umh.corba.EqptStatus eqpStatus = new itransport.oim.intf.umh.corba.EqptStatus();
        eqpStatus.DetDateTime = System.currentTimeMillis();
        eqpStatus.EqptCode = eqptCode;
        eqpStatus.Status = status;

        _locator.bufferManager.getDBBufferOutEqpStatus().conditionalPut(eqpStatus);
    }

    public int OU_Shutdown() {
        // Receive instruction from OIE to shut down
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ouShutdownToText());
        log("OU_Shutdown() start");
        try {
            _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_START);
            _locator.eventManager.stopUMHIntf();
            _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_DONE);
            log("OU_Shutdown() end");
            return UConsts.RES_SUCCESS;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVROIE_SHUTDOWN_FAIL);
            _log.exception(ex);
            return UConsts.RES_FAILURE;
        }
    }

    //
    //inform umh interface the status of EMAS, GLIDE and Stagging server (after umh link up)
    public int OU_System_Status(java.lang.String[] system_ID_List, boolean[] status_List) {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ouSystemStatusToText(system_ID_List, status_List));
        try {
            // [20050815] TMY: Handle send buffer access in a synchronized block to prevent race condition due to execution of periodic buffer-checking thread (UPeriodicThread_IUEqpStatus)
            synchronized(_locator.bufferLockOutEqpStatus) {
                _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVROIE_SYSSTATUS_START);
                log("OU_System_Status() start");

                if ((system_ID_List != null) && (system_ID_List.length > 0) && (status_List != null) && (status_List.length > 0) && (system_ID_List.length == status_List.length)) {
                    boolean evalEMASLinkStatus = false;
                    boolean evalGLIDELinkStatus = false;

                    boolean oldEMASLinkStatus = _locator.eventManager.getEMASLinkStatus();
                    boolean oldGLIDELinkStatus = _locator.eventManager.getGLIDELinkStatus();
                    boolean initEMASLinkStatusFlag = _locator.eventManager.getInitEMASLinkStatusFlag();  // = FALSE if link status is recv for the first time
                    boolean initGLIDELinkStatusFlag = _locator.eventManager.getInitGLIDELinkStatusFlag(); // = FALSE if link status is recv for the first time
                    for (int i = 0; i < system_ID_List.length; i++) {
                        if (system_ID_List[i].compareTo(UConfigs.getEqpStatusCodeEMASIntLink()) == 0) {
                            _locator.eventManager.setEMASIntLinkStatus(status_List[i]);
                            evalEMASLinkStatus = true;
                        }
                        else if (system_ID_List[i].compareTo(UConfigs.getEqpStatusCodeEMASExtLink()) == 0) {
                            _locator.eventManager.setEMASExtLinkStatus(status_List[i]);
                            evalEMASLinkStatus = true;
                        }
                        else if (system_ID_List[i].compareTo(UConfigs.getEqpStatusCodeGLIDEIntLink()) == 0) {
                            _locator.eventManager.setGLIDEIntLinkStatus(status_List[i]);
                            evalGLIDELinkStatus = true;
                        }
                        else if (system_ID_List[i].compareTo(UConfigs.getEqpStatusCodeGLIDEExtLink()) == 0) {
                            _locator.eventManager.setGLIDEExtLinkStatus(status_List[i]);
                            evalGLIDELinkStatus = true;
                        }
                    }

                    // check whether there is a need to evaluate & send EMAS/GLIDE link status
                    // decision logic for sending is implemented in DBBufferOutEqpStatus
                    if (evalEMASLinkStatus) {
                        boolean newEMASLinkStatus = _locator.eventManager.getEMASLinkStatus();
                        if ((!initEMASLinkStatusFlag) || (newEMASLinkStatus != oldEMASLinkStatus)) {
                            sendEqpStatusToDBBuffer(UConfigs.getEqpStatusCodeEMASLink(), _locator.eventManager.getEMASLinkStatus());
                        }
                    }
                    if (evalGLIDELinkStatus) {
                        boolean newGLIDELinkStatus = _locator.eventManager.getGLIDELinkStatus();
                        if ((!initGLIDELinkStatusFlag) || (newGLIDELinkStatus != oldGLIDELinkStatus))
                            sendEqpStatusToDBBuffer(UConfigs.getEqpStatusCodeGLIDELink(), _locator.eventManager.getGLIDELinkStatus());
                    }
                    _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBASVROIE_SYSSTATUS_DONE);
                }
                else {
                    // invalid arguments
                    _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVROIE_SYSSTATUS_FAIL);
                }

                log("OU_System_Status() end");
                return UConsts.RES_SUCCESS;
            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVROIE_SYSSTATUS_FAIL);

            _log.exception(ex);
            return UConsts.RES_FAILURE;
        }
    }

    public boolean OU_Ping() {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ouPingToText());
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVROIE_PING_START);
        log("OU_Ping() start");
        try {
            boolean res = false;
            if (_locator.eventManager.getUMHConnected())
                res = true;
            _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVROIE_PING_DONE);
            log("OU_Ping() end");
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVROIE_PING_FAIL);

            _log.exception(ex);
            return false;
        }
    }
    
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

    /***************************New UCorbaServerOIE****************************/
    public UCorbaServerOIE() {
    }

    /**
     * Start up CorbaServerOIE
     * @throws Exception
     */
    public void start() throws Exception {
        _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_START_START);
        _strProjectContextName = UConfigs.getContextNameProject();
        _strContextContextName = UConfigs.getContextNameContextUMHIntf();
        _strInterfaceContextName = UConfigs.getContextNameIntf_OIE_UMHIntf();
        _fullContextName = _strProjectContextName + "/" + _strContextContextName + "/" + _strInterfaceContextName;

        Properties p = new Properties();
        p.put("ORBInitRef", UConfigs.getCORBA_ITPT_ORBInitRef());
        p.put("vbroker.se.iiop_tp.host", UConfigs.getCORBA_ITPT_IIOPTPHost());
        p.put("vbroker.agent.enableLocator", UConfigs.getCORBA_ITPT_AgentEnableLocator());
        p.put("borland.enterprise.licenseDir", UConfigs.getCORBA_ITPT_LicenseDir());
        p.put("vbroker.orb.enableBiDir", UConfigs.getCORBA_ITPT_EnableBiDir());

        // 1. initialise the orb
        try {
            _initErrDesc = "ORB initialisation failure";
            String[] args = new String[0];
            //_orb = ORB.init(args, null);
            if (_orb == null)
                _orb = ORB.init(args, p);
            log("1. CorbaServerOIE - initialised the orb");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_INITORB);
        }
        catch (Exception ex1) {
            _log.warn( ex1.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex1;
        }

        // 2. get reference to root poa
        try {
            _initErrDesc = "Get root POA failure";
            _rootPOA = POAHelper.narrow(_orb.resolve_initial_references(_initRefRootPOA));
            log("2. CorbaServerOIE - got reference to root poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_ROOTPOA);
        }
        catch (InvalidName ex2) {
            _log.warn( ex2.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex2;
        }

        // 3. create policies for server poa
        Policy[] policies = null;
        try {
            _initErrDesc = "Create TRANSIENT lifespan policy failure";
            policies = new Policy[1];
            policies[0] = _rootPOA.create_lifespan_policy(org.omg.PortableServer.LifespanPolicyValue.TRANSIENT);
            log("3. CorbaServerOIE - created policies for server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_POAPOLICY);
        }
        catch (Exception ex3) {
            _log.warn( ex3.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex3;
        }

        // 4. create server poa
        try {
            _initErrDesc = "Create CORBA server POA failure";
            _serverPOA = _rootPOA.create_POA(_serverPOAName, _rootPOA.the_POAManager(), policies);
            log("4. CorbaServerOIE - created server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_SVRPOA);
        }
        catch (InvalidPolicy ex4) {
            _log.warn( ex4.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex4;
        }
        catch (AdapterAlreadyExists ex4) {
            _log.warn( ex4.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex4;
        }

        // 5. create servant
        try {
            _initErrDesc = "Create servant failure";
            _servant = this;
            log("5. CorbaServerOIE - created servant");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_SERVANT);
            byte[] ap_ID = _serverPOA.activate_object(_servant);
        }
        catch (WrongPolicy ex5) {
            _log.warn( ex5.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex5;
        }
        catch (ServantAlreadyActive ex5) {
            _log.warn( ex5.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex5;
        }

        // 6. get reference to root naming context
        try {
            _initErrDesc = "Get root naming context failure";
            org.omg.CORBA.Object obj = _orb.resolve_initial_references(_nameServiceName);
            _rootNameContextExt = NamingContextExtHelper.narrow(obj);
            log("6. CorbaServerOIE - got reference to root naming context");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_NAMECXT);
        }
        catch (InvalidName ex6) {
            _log.warn( ex6.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex6;
        }

        // 7. bind servant to full context name
        try {
            _initErrDesc = "Bind servant to context name failure";
            String _clName = this.getClass().getName();
            _nameContextProject = UCorbaUtils.bindContext(_clName, _rootNameContextExt, "", _strProjectContextName);
            _nameContextContext = UCorbaUtils.bindContext(_clName, _nameContextProject, _strProjectContextName + "/", _strContextContextName);
            NameComponent[] ns_name = {new NameComponent(_strInterfaceContextName, "")};
            _nameContextContext.rebind(ns_name, _serverPOA.servant_to_reference(_servant));
            log("7. CorbaServerOIE - bound servant to full context name: " + _fullContextName);
            _log.debug( "", _fullContextName, UConsts.ERRCODE_CORBASVROIE_INIT_BINDSVNT);
        }
        catch (ServantNotActive ex7) {
            _log.warn( ex7.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex7;
        }
        catch (WrongPolicy ex7) {
            _log.warn( ex7.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex7;
        }
        catch (org.omg.CosNaming.NamingContextPackage.InvalidName ex7) {
            _log.warn( ex7.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex7;
        }
        catch (CannotProceed ex7) {
            _log.warn( ex7.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex7;
        }
        catch (NotFound ex7) {
            _log.warn( ex7.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex7;
        }

        // 8. activate server poa
        try {
            _initErrDesc = "CORBA server POA activation failure";
            _serverPOA.the_POAManager().activate();
            log("8. CorbaServerOIE - activated server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_ACTSVRPOA);
        }
        catch (AdapterInactive ex8) {
            _log.warn( ex8.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex8;
        }

        if (getNarrowedObjRef() != null)
            log("Resolve successful");

        // 9. run orb & wait for connection
        try {
            _initErrDesc = "ORB run failure"; // clear error description
            log("9. CorbaServerOIE - UMHInterface server object for OIE is ready");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_RUNORB);
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_INIT_DONE);
            _orb.run();
        }
        catch (Exception ex9) {
            _log.warn( ex9.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVROIE_START_FAIL);
            throw ex9;
        }
    }

    /**
     * Stop CorbaServerOIE
     * @throws Exception
     */
    public void stop() throws Exception {
        _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_STOP_START);
        try {
            // deactivate POAManager (etherealise POAs = true, wait for completion = true)
            if (_serverPOA != null)
                _serverPOA.destroy(true, true);
            _serverPOA = null;
            if (_orb != null)
                _orb.shutdown(true);
//            _orb.destroy();
            _orb = null;
            _log.debug( "", "", UConsts.ERRCODE_CORBASVROIE_STOP_DONE);
        }
        catch (Exception ex1) {
            _log.warn( ex1.toString(), "", UConsts.ERRCODE_CORBASVROIE_STOP_FAIL);
            throw ex1;
        }
        finally {
            try {
                if (_orb != null) {
                    _orb.shutdown(true);
                }
            }
            catch (Exception ex2) {
                // catch exception to ensure ORB is destroyed if shutdown fails
            }

/*
            try {
                if (_orb != null) {
                    _orb.destroy();
                }
            }
            catch (Exception ex3) {
                // catch exception to ensure ORB is set to null if destroy fails
            }
*/
            _orb = null;
        }
    }

    /**
     * Look up the object reference for CorbaServerOIE on the name server. Used for checking whether name server is up.
     * @return object reference corresponding to the context name of CorbaServerOIE, or null if object reference is not found
     */
    public org.omg.CORBA.Object resolveObjRef() {
        _strProjectContextName = UConfigs.getContextNameProject();
        _strContextContextName = UConfigs.getContextNameContextUMHIntf();
        _strInterfaceContextName = UConfigs.getContextNameIntf_OIE_UMHIntf();
        _fullContextName = _strProjectContextName + "/" + _strContextContextName + "/" + _strInterfaceContextName;
        try {
            return UCorbaUtils.resolveObjRef(_rootNameContextExt, _fullContextName);
        }
        catch (Exception ex) {
            return null;
        }
    }

    /**
     * Get the implementation of CorbaServerOIE
     * @return implementation of CorbaServerOIE
     */
    public OI_UMH getNarrowedObjRef() {
        try {
            return itransport.oim.corba.OI_UMHHelper.narrow(resolveObjRef());
        }
        catch (Exception ex) {
            return null;
        }
    }
}