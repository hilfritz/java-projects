package itransport.oim.intf.umh;

import itransport.oim.intf.umh.corba.DupAlarmWOList;
import itransport.oim.intf.umh.corba.FTPRetry;
import itransport.oim.intf.umh.corba.SMSSend;
import itransport.oim.intf.umh.corba.UMH_ITPTPOA;
import itransport.oim.intf.umh.corba.WO;

import org.omg.CORBA.ORB;
import org.omg.CORBA.SystemException;
import org.omg.CORBA.UserException;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POAHelper;

/**
 * <p>Title: UMH Interface - UCorbaServerUMH</p>
 * <p>Description: Wrapper class for handling the CORBA method invocations made from the CORBA client object at UMH </p>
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
 * 5.5.1      20050610  TMY       remove threaded implementation for UCorbaServerUMH
 * 5.5.1      20050610  TMY       use static class attributes for corba objects
 * 5.5.1      20050610  TMY       destroy server POA and shutdown ORB when CorbaServerUMH is stopped
 * 5.5.1      20050610  TMY       change log severity level for failing to start CorbaServerUMH to ERROR
 * 6.1.1      20051124  TMY       set wait_for_completion parameter for POA.destroy() to FALSE so that POA.destroy() does not wait for POA to be etherealized
 */

public class UCorbaServerUMH extends UMH_ITPTPOA /*implements Runnable*/ {
    private static ULogger _log = ULogger.getLogger(UCorbaServerUMH.class);

    public boolean started = false;
 
    private static org.omg.CORBA.ORB _orb = null;
    private static org.omg.PortableServer.POA _rootPOA =null;
    private static org.omg.PortableServer.POA _serverPOA = null;
    private static UCorbaServerUMH _servant = null;
    private static org.omg.CosNaming.NamingContextExt _rootNameContextExt = null;
    private static org.omg.CosNaming.NamingContext _nameContextProject = null;
    private static org.omg.CosNaming.NamingContext _nameContextContext = null;
    private static org.omg.CosNaming.NamingContext _nameContextInterface = null;

    private final String _initRefRootPOA = "RootPOA";
    private final String _serverPOAName = "UMHCorbaServerPOA";
    private final String _nameServiceName = "NameService";
    private String _fullContextName = ""; // "ITRANSPORT/ITPT/umh_itpt";
    private String _strProjectContextName = ""; // "ITRANSPORT";
    private String _strContextContextName = ""; // "ITPT";
    private String _strInterfaceContextName = ""; // "umh_itpt";

    // [20050610] TMY: store ORBThread as a static reference
    //private Thread _uCorbaServerUMHThread = null;
    private static ORBThread _orbThread = null;
    // [20050422] TMY: set _locator as static
    private static ULocator _locator = null;

    // [20050511] TMY: use a static string to store error description for initialisation failure
    private static String _initErrDesc = "";

    public UCorbaServerUMH() {
    }

    public UCorbaServerUMH(ULocator locator) {

        _locator = locator;
        _strProjectContextName = UConfigs.getContextNameProject();
        _strContextContextName = UConfigs.getContextNameContextITPT();
        _strInterfaceContextName = UConfigs.getContextNameIntf_UMH_UMHIntf();
        _fullContextName = _strProjectContextName + "/" + _strContextContextName + "/" + _strInterfaceContextName;
    }


    public synchronized void startCorbaServer() {
        _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_START_START);
        try {
            started = false;
            // [20050610] TMY: removed threaded implementation of UCorbaServerUMH
            //_uCorbaServerUMHThread = new Thread(this, _clName);
            //_uCorbaServerUMHThread.start();
            run();

            //if (started) {
            //    _log.test( "", "Before waiting: CorbaServerUMH started=true", 0);
            //}
            //else {
            //    _log.test( "", "Before waiting: CorbaServerUMH started=false", 0);
            //}

            //if (!started)
            //    startWaiting();
            //started = true;
            // [20050610] TMY: change log severity level for failing to start CorbaServerUMH to ERROR
            if (started) {
            //    _log.test( "", "After waiting: CorbaServerUMH started=true", 0);
                _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_START_DONE);
            }
            else {
            //    _log.test( "", "After waiting: CorbaServerUMH started=false", 0);
                _log.error( "", "", UConsts.ERRCODE_CORBASVRUMH_START_FAIL);
            }
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBASVRUMH_START_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
    }

    // [20051124] TMY: Set wait_for_completion parameter for POA.destroy() to FALSE
    public synchronized void stopCorbaServer() {
        _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_STOP_START);
        try {
            // deactivate POAManager (etherealise POAs = true, wait for completion = true)
            if (_serverPOA != null) {
                // [20050610] TMY: destroy server POA and shutdown ORB when CorbaServerUMH is stopped
                //_serverPOA.the_POAManager().deactivate(true, true);
                // [20051124] TMY: Set wait_for_completion parameter for POA.destroy() to FALSE
                _serverPOA.destroy(true, false);
                _serverPOA = null;
                _orb.shutdown(true);
                _orb = null;
            }
            if ((_orbThread != null) && (_orbThread.isAlive())) {
                _orbThread.interrupt();
                _orbThread = null;
            }
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBASVRUMH_STOP_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
        }
        finally {
            started = false;
            //_uCorbaServerUMHThread = null;
        }
    }

    public void run() {
        try {
            // [20050302] TMY: CorbaServerOIE thread to wait for main thread to start waiting before commencing initialisation
            //startThdWaiting();  // thread will stop waiting once main thread has started waiting
            // 20050219: added short wait before commencing intialisation to allow startWaiting() in startCorbaServer() to start before init()
            //_uCorbaServerUMHThread.sleep(_initWaitBeforeStart);
            //started = init();
            //stopWaiting();

            started = init();
        }
        catch (Exception ex) {
            started = false;

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            // [20050302] TMY: added stopWaiting() to prevent deadlock when exception occurs
            //stopWaiting();
        }
    }

    // [20050511] TMY: added details on initialisation failure to log
    private boolean init() throws Exception {
        _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_START);
        try {
            // 1. initialise the orb
            _initErrDesc = "ORB initialisation failure";
            String[] args = new String[0];
            _orb = ORB.init(args, null);
            log("1. CorbaServerUMH - initialised the orb");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_INITORB);

            // 2. get reference to root poa
            _initErrDesc = "Get root POA failure";
            _rootPOA = POAHelper.narrow(_orb.resolve_initial_references(_initRefRootPOA));
            log("2. CorbaServerUMH - got reference to root poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_ROOTPOA);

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

            log("3. CorbaServerUMH - created policies for server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_POAPOLICY);

            // 4. create server poa
            _initErrDesc = "Create CORBA server POA failure";
            _serverPOA = _rootPOA.create_POA(_serverPOAName, _rootPOA.the_POAManager(), policies);
            log("4. CorbaServerUMH - created server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_SVRPOA);

            // 5. create servant
            _initErrDesc = "Create servant failure";
            _servant = this;
            log("5. CorbaServerUMH - created servant");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_SERVANT);
            byte[] ap_ID = _serverPOA.activate_object(_servant);

            // 6. get reference to root naming context
            _initErrDesc = "Get root naming context failure";
            org.omg.CORBA.Object obj = _orb.resolve_initial_references(_nameServiceName);
            _rootNameContextExt = NamingContextExtHelper.narrow(obj);
            log("6. CorbaServerUMH - got reference to root naming context");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_NAMECXT);

            // 7. bind servant to full context name
            /*
                     // Method 1
                     String nameContextStr1 = "ITRANSPORT";
                     NameComponent[] names1 = _rootNameContextExt.to_name(nameContextStr1);
                     _nameContextProject = _rootNameContextExt.bind_new_context(names1);
                     Log("7a. got reference to name context 1");

                     String nameContextStr2 = nameContextStr1 + "/UMH";
                     NameComponent[] names2 = _rootNameContextExt.to_name(nameContextStr2);
                     _nameContextContext = _rootNameContextExt.bind_new_context(names2);
                     Log("7b. got reference to name context 2");

                     String nameContextStr3 = nameContextStr2 + "/umh_oi";
                     NameComponent[] names3 = _rootNameContextExt.to_name(nameContextStr3);
                     _nameContextInterface = _rootNameContextExt.bind_new_context(names3);
                     Log("7c. got reference to name context 3");

                     UMH_OI ap = UMH_OIHelper.narrow(_serverPOA.id_to_reference(ap_ID));
                     bindObject(_rootNameContextExt, names3, ap);
                     Log("7. bound servant to full context name");

                     // Method 2
                     NameComponent[] names = _rootNameContextExt.to_name(_fullContextName);
                     UMH_ITPT ap = UMH_ITPTHelper.narrow(_serverPOA.id_to_reference(ap_ID));
                     UCorbaManager.bindObject(_rootNameContextExt, names, ap);
                     Log("7. bound servant to full context name");
             */

            // Method 3
            _initErrDesc = "Bind servant to context name failure";
            _nameContextProject = UCorbaManager.bindContext(_rootNameContextExt, "", _strProjectContextName);
            _nameContextContext = UCorbaManager.bindContext(_nameContextProject, _strProjectContextName + "/", _strContextContextName);
            NameComponent[] ns_name = {new NameComponent(_strInterfaceContextName,"")};
            _nameContextContext.rebind(ns_name,_serverPOA.servant_to_reference(_servant));
            log("7. CorbaServerUMH - bound servant to full context name: " + _fullContextName);
            _log.debug( "", _fullContextName, UConsts.ERRCODE_CORBASVRUMH_INIT_BINDSVNT);

            // 8. activate server poa
            _initErrDesc = "Activate CORBA server POA failure";
            _serverPOA.the_POAManager().activate();
            log("8. CorbaServerUMH - activated server poa");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_ACTSVRPOA);

            // 9. run orb & wait for connection
            //Log("9. OIE Server Stub is ready");
            //_orb.run();
            // [20050422] TMY: added ULocator as argument to constructor of ORBThread
            _orbThread = new ORBThread(_locator, _orb);
            _orbThread.start();
            _initErrDesc = "";
            log("9. CorbaServerUMH - UMHInterface server object for UMH is ready");
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_RUNORB);
            _log.debug( "", "", UConsts.ERRCODE_CORBASVRUMH_INIT_DONE);
            return true;
        }
        catch (UserException ex) {
            _log.error( ex.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVRUMH_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
        catch (SystemException ex) {
            _log.error( ex.toString(), _initErrDesc, UConsts.ERRCODE_CORBASVRUMH_INIT_FAIL);
            log(ex.toString());
            throw ex;
        }
    }

    private static void log(String msg) {
        _log.info(msg);
    }

    public boolean UMH_ITPT_DUP_ALARM_LIST(DupAlarmWOList[] dupAlarmWOListArray) {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.dupAlarmWOListArrayToText(dupAlarmWOListArray));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVRUMH_DUPALARM_START);
        log("UMH_ITPT_DUP_ALARM_LIST() start");
        try {
            if (!_locator.eventManager.getUMHLoggedIn()) {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_DUPALARM_DONE);
                return false;
            }
            boolean res = _locator.eventDrivenTaskManager.uiDupAlarmListThread.dupAlarmList(id, dupAlarmWOListArray);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_DUPALARM_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_DUPALARM_FAIL);
            log("UMH_ITPT_DUP_ALARM_LIST() end");
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_DUPALARM_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
            return false;
        }
    }

    public boolean UMH_ITPT_WO(WO[] woArray) {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.woArrayToText(woArray));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVRUMH_WO_START);
        log("UMH_ITPT_WO() start");
        try {
            if (!_locator.eventManager.getUMHLoggedIn()) {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_WO_DONE);
                return false;
            }
            boolean res = _locator.eventDrivenTaskManager.uiWOThread.WO(id, woArray);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_WO_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_WO_FAIL);
            log("UMH_ITPT_WO() end");
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_WO_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
            return false;
        }
    }

    public boolean UMH_ITPT_FTPRETRY(FTPRetry[] ftpRetryArray) {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.ftpRetryArrayToText(ftpRetryArray));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_START);
        log("UMH_ITPT_FTPRETRY() start");
        try {
            if (!_locator.eventManager.getUMHLoggedIn()) {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_DONE);
                return false;
            }
            boolean res = _locator.eventDrivenTaskManager.uiFTPRetryThread.ftpRetry(id, ftpRetryArray);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_FAIL);
            log("UMH_ITPT_FTPRETRY() end");
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_FTPRETRY_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
           return false;
        }
    }

    public boolean UMH_ITPT_SMS(SMSSend[] smsSendArray) {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.smsSendArrayToText(smsSendArray));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVRUMH_SMS_START);
        log("UMH_ITPT_SMS() start");
        try {
            if (!_locator.eventManager.getUMHLoggedIn()) {
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_SMS_DONE);
                return false;
            }
            boolean res = _locator.eventDrivenTaskManager.uiSMSThread.smsSend(id, smsSendArray);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_SMS_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_SMS_FAIL);
            log("UMH_ITPT_SMS() end");
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_SMS_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
            return false;
        }
    }

    public boolean UMH_ITPT_PING() {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uiPingToText());
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVRUMH_PING_START);
        log("UMH_ITPT_PING() start");
        try {
            if (!_locator.eventManager.getUMHLoggedIn()) {
                _log.warn( "", ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_PING_DONE);
                return false;
            }
            _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBASVRUMH_PING_DONE);
            log("UMH_ITPT_PING() end");
            return true;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_PING_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
            return false;
        }
    }

    public boolean UMH_ITPT_LOGIN(java.lang.String userID, java.lang.String encPwd) {
        String id = _log.getFormattedIncidentID();
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uiLoginToText(userID, encPwd));
        _log.info( "", id + " " + msg, UConsts.ERRCODE_CORBASVRUMH_LOGIN_START);
        log("UMH_ITPT_LOGIN() start. UserID=" + userID + "  encPwd=" + encPwd);
        try {
            boolean res = _locator.securityManager.uiValidateLogin(id, userID, encPwd);
            if (res)
                _log.info( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_LOGIN_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, res), UConsts.ERRCODE_CORBASVRUMH_LOGIN_FAIL);
            _locator.eventManager.reportUILogin(res);
            log("UMH_ITPT_LOGIN() end. UserID=" + userID + "  encPwd=" + encPwd);
            return res;
        }
        catch (Exception ex) {
            _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBASVRUMH_LOGIN_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
            return false;
        }
    }
}