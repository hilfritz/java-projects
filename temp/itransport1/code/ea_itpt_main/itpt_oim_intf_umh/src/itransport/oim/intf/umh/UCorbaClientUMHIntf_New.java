package itransport.oim.intf.umh;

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

public class UCorbaClientUMHIntf_New {

	private ULogger _log = ULogger.getLogger(UCorbaClientUMHIntf_New.class);

    private itransport.oim.intf.umh.corba.UMH_ITPT _client = null;
    
    public UCorbaClientUMHIntf_New() {
    }

    public void setClient(itransport.oim.intf.umh.corba.UMH_ITPT client) {
        _client = client;
    }

    public boolean UMH_ITPT_DUP_ALARM_LIST(itransport.oim.intf.umh.corba.DupAlarmWOList[] dupAlarmWOListArray) {
        return false;
    }

    public boolean UMH_ITPT_FTPRETRY(itransport.oim.intf.umh.corba.FTPRetry[] ftpRetryArray) {
        return false;
    }

    public boolean UMH_ITPT_LOGIN(String userID, String encPwd) {
        return false;
    }

    public synchronized boolean UMH_ITPT_PING(String id) throws Exception {
        _log.info("UMH_ITPT_PING() Self-ping start");
        String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uiPingToText());
        _log.info( "", id + " SelfPing " + msg, UConsts.ERRCODE_CORBACLNTUMHINTF_PING_START);
        try {
            boolean res = _client.UMH_ITPT_PING();

            // [20050329] TMY: ignore return value of self-ping & set it to TRUE
            // Note: UMH_ITPT_PING() will only return FALSE when an exception occurs
            res = true;
            _log.info("UMH_ITPT_PING() Self-ping end. Ret=" + res);
            _log.info( "", id + " SelfPing " + ULogConverter.setMsgRetValue(msg, true), UConsts.ERRCODE_CORBACLNTUMHINTF_PING_DONE);
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + ULogConverter.setMsgRetValue(msg, false), UConsts.ERRCODE_CORBACLNTUMHINTF_PING_FAIL,ex);
            // [20050422] TMY: log exception stack trace
            _log.exception(ex);
            throw ex;
        }
    }

    public boolean UMH_ITPT_SMS(itransport.oim.intf.umh.corba.SMSSend[] smsSendArray) {
        return false;
    }

    public boolean UMH_ITPT_WO(itransport.oim.intf.umh.corba.WO[] woArray) {
        return false;
    }
}