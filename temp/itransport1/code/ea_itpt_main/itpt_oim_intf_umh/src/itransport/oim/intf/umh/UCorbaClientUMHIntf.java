package itransport.oim.intf.umh;

import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.InvalidName;
import org.omg.CosNaming.NamingContextPackage.NotFound;

/**
 * <p>Title: UMH Interface - UCorbaClientUMHIntf</p>
 * <p>Description: Wrapper class for making CORBA method invocation on the CORBA server object provided by UMHIntf </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050302  TMY       Modified getCorbaClient() to throw all exceptions (calling methods will handle the exception)
 * 1.1        20050302  TMY       Added logging & non-specific exception handling for init()
 * 1.1        20050302  TMY       Modified startCorbaClient() & stopCorbaClient() to throw exception to calling method
 * 3.0        20050327  TMY       Added timestamp to console logging
 * 5.2        20050422  TMY       Log exception stack trace to file
 * 5.5        20050511  TMY       Added details of initialisation failure to log
 * 5.5.1      20050610  TMY       Removed inheritance from UEventDrivenThread & corresponding inherited methods
 * 5.5.1      20050610  TMY       Ensure ORB is shutdown if it exists
 */

public class UCorbaClientUMHIntf /*extends UEventDrivenThread*/ {

	private static ULogger _log = ULogger.getLogger(UCorbaClientUMHIntf.class);

    private static ULocator _locator = null;
    private static org.omg.CORBA.ORB _orb = null;
    private static org.omg.CosNaming.NamingContextExt _rootNameContextExt = null;
    private static itransport.oim.intf.umh.corba.UMH_ITPT _corbaClient = null;
    public static boolean started = false;

    private static org.omg.CORBA.Object _ns_Obj = null;
    private static org.omg.CORBA.Object _obj = null;

    private static final String _nameServiceName = "NameService";
    private static String _fullContextName = ""; // "ITRANSPORT/ITPT/umh_itpt";
    private static String _strContextNameProject = ""; // "ITRANSPORT";
    private static String _strContextNameContext = ""; // "ITPT";
    private static String _strContextNameInterface = ""; // "umh_itpt";

    // [20050610] TMY: removed threaded implementation of UCorbaClientUMHIntf
    // task codes for non-periodic tasks
//    private static final int TASKCODE_DUPALARMLIST = 1;
//    private static final int TASKCODE_FTPRETRY = 2;
//    private static final int TASKCODE_LOGIN = 3;
    //private static final int TASKCODE_PING = 4;   // only the ping method will be used (for self-ping)
//    private static final int TASKCODE_SMS = 5;
//    private static final int TASKCODE_WO = 6;

    public UCorbaClientUMHIntf() {
    }

    public UCorbaClientUMHIntf(ULocator locator) {
        //super();
        _strContextNameProject = UConfigs.getContextNameProject();
        _strContextNameContext = UConfigs.getContextNameContextITPT();
        _strContextNameInterface = UConfigs.getContextNameIntf_UMH_UMHIntf();
        _fullContextName = _strContextNameProject + "/" + _strContextNameContext + "/" + _strContextNameInterface;
        _locator = locator;
    }

/*
    void performTask() {
        for (int i = 0; i < super._taskQueue.size(); i++) {
            Task task = (Task) _taskQueue.get(i);
            if (!task.taskCompleted) {
                switch (task.taskCode) {
                    case TASKCODE_PING:
                        try {
                            task.taskResultBoolean = _corbaClient.UMH_ITPT_PING();
                            task.taskCompleted = true;
                            _taskQueue.setElementAt(task, i);
                        }
                        catch (Exception e) {
                            task.taskResultBoolean = false;
                            task.taskCompleted = true;  // to allow self-ping task to be removed
                            task.taskException = true;
                            task.taskExceptionDesc = e.toString();
                            _taskQueue.setElementAt(task, i);

                            // [20050422] TMY: log exception stack trace
                            _log.exception(e);
                        }
                        break;
                    default:
                        break;
                }
            }
        }
    }
*/

    // [20050511] TMY: added details on initialisation failure to log
    public synchronized boolean init() throws Exception {
        String errDesc = "";
        _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_START);
        try {
            // 1. initialise the orb
            errDesc = "ORB initialisation failure";
            String[] args = new String[0];
            _orb = ORB.init(args, null);
            log("1. CorbaClientUMHIntf - initialised the orb");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_INITORB);

            // 2. get reference to root naming context
            errDesc = "Get root naming context failure";
            _ns_Obj = _orb.resolve_initial_references(_nameServiceName);
            _rootNameContextExt = NamingContextExtHelper.narrow(_ns_Obj);
            log("2. CorbaClientUMHIntf - got reference to root naming context");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_ROOTNAMECXT);

            // 3. resolve object corresponding to context name
            errDesc = "Resolve context name failure";
            _obj = _rootNameContextExt.resolve_str(_fullContextName);
            log("3. CorbaClientUMHIntf - resolved object corresponding to context name " + _fullContextName);
            _log.debug( "", _fullContextName, UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_RESOLVENAME);

            // 4. get reference to client interface
            errDesc = "Get reference to CORBA client interface failure";
            _corbaClient = itransport.oim.intf.umh.corba.UMH_ITPTHelper.narrow(_obj);
            log("4. CorbaClientUMHIntf - got reference to client interface");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_CLNTINTFREF);

            // 5. ready for CORBA method invocation
            log("5. CorbaClientUMHIntf - ready for CORBA method invocation");
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_DONE);
            return true;
        }
        catch (org.omg.CosNaming.NamingContextPackage.InvalidName ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (org.omg.CORBA.ORBPackage.InvalidName ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (CannotProceed ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (NotFound ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_FAIL);
            _log.exception(ex);
            throw ex;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), errDesc, UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_FAIL);
            _log.exception(ex);
            throw ex;
        }
    }

    private static void log(String msg) {
        _log.info(msg);
    }

    private synchronized itransport.oim.intf.umh.corba.UMH_ITPT getCorbaClient() throws Exception {
        if ((_corbaClient == null)/* && (started)*/) {
            try {
                // resolve object corresponding to context name
                org.omg.CORBA.Object obj = _rootNameContextExt.resolve_str(
                    _fullContextName);
                log(" CorbaClientUMHIntf - resolved object corresponding to context name " + _fullContextName);
                _log.debug( "", _fullContextName,
                                      UConsts.ERRCODE_CORBACLNTUMHINTF_INIT_RESOLVENAME);

                // get reference to client interface
                _corbaClient = itransport.oim.intf.umh.corba.UMH_ITPTHelper.narrow(obj);
                log(" CorbaClientUMHIntf - got reference to client interface");
            }
            catch (InvalidName ex) {
                throw ex;
            }
            catch (CannotProceed ex) {
                throw ex;
            }
            catch (NotFound ex) {
                throw ex;
            }
            catch (Exception ex) {
                throw ex;
            }
        }
        return _corbaClient;
    }


    public synchronized boolean startCorbaClient(boolean startSuspended) throws Exception {
        _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_START_START);
        try {
            started = false;
            if (init()) {
                started = true;
                //super.startThread(startSuspended);
                _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_START_DONE);
            }
            else
                _log.error( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_START_FAIL);
            return started;
        }
        catch (Exception ex) {
            started = false;
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBACLNTUMHINTF_START_FAIL);
            //super.stopThread();
            throw ex;
        }
    }

    public synchronized void stopCorbaClient() throws Exception {
        _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_STOP_START);
        try {
            if (started) {
                started = false;

//                _rootNameContextExt._release();
//                _ns_Obj._release();
//                _corbaClient._release();
//                _obj._release();

                // [20050610] TMY: ensure orb is shutdown if it exist
                if (_orb != null)
                    _orb.shutdown(true);
                _orb = null;

                //super.stopThread();
            }
            _log.debug( "", "", UConsts.ERRCODE_CORBACLNTUMHINTF_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_CORBACLNTUMHINTF_STOP_FAIL);
            throw ex;
        }
    }

    public boolean UMH_ITPT_DUP_ALARM_LIST(itransport.oim.intf.umh.corba.DupAlarmWOList[] dupAlarmWOListArray) {
        try {
            return getCorbaClient().UMH_ITPT_DUP_ALARM_LIST(dupAlarmWOListArray);
        }
        catch (Exception ex) {
            _log.exception(ex);

            return false;
        }
    }

    public boolean UMH_ITPT_FTPRETRY(itransport.oim.intf.umh.corba.FTPRetry[] ftpRetryArray) {
        try {
            return getCorbaClient().UMH_ITPT_FTPRETRY(ftpRetryArray);
        }
        catch (Exception ex) {
            _log.exception(ex);

            return false;
        }
    }

    public boolean UMH_ITPT_LOGIN(String userID, String encPwd) {
        try {
            return getCorbaClient().UMH_ITPT_LOGIN(userID, encPwd);
        }
        catch (Exception ex) {
            _log.exception(ex);

            return false;
        }
    }

    public synchronized boolean UMH_ITPT_PING(String id) {
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uiPingToText());
        _log.debug( "", id + " " + msg, UConsts.ERRCODE_CORBACLNTUMHINTF_PING_START);
        log("UMH_ITPT_PING() Self-ping start");
        try {
            boolean res = getCorbaClient().UMH_ITPT_PING();

            // [20050329] TMY: ignore return value of self-ping & set it to TRUE
            // Note: UMH_ITPT_PING() will only return FALSE when an exception occurs
            res = true;

            if (res)
                _log.debug( "", id + " " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMHINTF_PING_DONE);
            else
                _log.warn( "", id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMHINTF_PING_FAIL);
            log("UMH_ITPT_PING() Self-ping end");
            return res;

        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMHINTF_PING_FAIL);
           _log.exception(ex);
            return false;
        }

        // Run in caller thread version
//        return _corbaClient.UMH_ITPT_PING();
    }

    public boolean UMH_ITPT_SMS(itransport.oim.intf.umh.corba.SMSSend[] smsSendArray) {
        try {
            return getCorbaClient().UMH_ITPT_SMS(smsSendArray);
        }
        catch (Exception ex) {
            _log.exception(ex);

            return false;
        }
    }

    public boolean UMH_ITPT_WO(itransport.oim.intf.umh.corba.WO[] woArray) {
        try {
            return getCorbaClient().UMH_ITPT_WO(woArray);
        }
        catch (Exception ex) {
            _log.exception(ex);

            return false;
        }
    }
}