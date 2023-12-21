package itransport.oim.intf.umh;

import java.sql.SQLException;

/**
 * <p>Title: UMH Interface - UBufferManager</p>
 * <p>Description: Manager unit for controlling the persistent storage buffers owned by UMH Interface</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 3.0        20050323  TMY       load existing sms records in UMH_TELALERT_SMS upon startup
 * 3.0        20050329  TMY       added exception stack trace printing to screen for reloadDBBufferInSMS()
 * 5.2        20050421  TMY       log exception stack trace to file
 * 5.5        20050511  TMY       added startManager() & stopManager()
 * 5.5        20050511  TMY       moved reloadDBBufferInSMS() to startManager()
 * 6.1.1      20051202  TMY       modified reloadBuffer() to use new implementation of UDBBufferInSMS
 */

public class UBufferManager {

    private UDBBufferInSMS _dbBufferInSMS = null;
    private UDBBufferOutEqpStatus _dbBufferOutEqpStatus = null;
    private UDBBufferOutFTPDone _dbBufferOutFTPDone = null;
    private UDBBufferOutSMS _dbBufferOutSMS = null;

    private ULogger _log = ULogger.getLogger(this.getClass());
    
    public UBufferManager(ULocator locator) {
    }

    // [20050511] TMY: added method for performing initialisation
    // [20050511] TMY: moved reloadDBBufferInSMS() to startManager()
    public void startManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_BUFFERMGR_START_START);
        try {
            // [20050323] TMY: load existing sms records in UMH_TELALERT_SMS upon startup
            reloadDBBufferInSMS();

            _log.info( "", "", UConsts.ERRCODE_BUFFERMGR_START_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_BUFFERMGR_START_FAIL);
            throw ex;
        }
    }

    // [20050511] TMY: added method for performing shutdown preparations
    public void stopManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_BUFFERMGR_STOP_START);
        try {
            _log.info( "", "", UConsts.ERRCODE_BUFFERMGR_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_BUFFERMGR_STOP_FAIL);
            throw ex;
        }
    }


    // [20050329] TMY: added exception stack trace printing to screen
    // [20050421] TMY: log exception stack trace to file
    // [20051202] TMY: Modified method to use new implementation of UDBBufferInSMS
    public void reloadDBBufferInSMS() {
        _log.debug( "", "", UConsts.ERRCODE_BUFFERMGR_DBBUFRELOAD_INSMS_START);
        try {
            getDBBufferInSMS().reSyncCache();
            _log.debug( "", "", UConsts.ERRCODE_BUFFERMGR_DBBUFRELOAD_INSMS_DONE);
        }
        catch (SQLException ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_BUFFERMGR_DBBUFRELOAD_INSMS_FAIL,ex);
        }
    }

    public UDBBufferInSMS getDBBufferInSMS() {
        if (_dbBufferInSMS == null) {
            _dbBufferInSMS = new UDBBufferInSMS();

            // [20050323] TMY: load existing sms records in UMH_TELALERT_SMS upon startup
            reloadDBBufferInSMS();
            _log.info( "", "", UConsts.ERRCODE_BUFFERMGR_DBBUFCREATE_INSMS);
        }
        return _dbBufferInSMS;
    }

    public UDBBufferOutEqpStatus getDBBufferOutEqpStatus() {
        if (_dbBufferOutEqpStatus == null) {
            _dbBufferOutEqpStatus = new UDBBufferOutEqpStatus();
            _log.info( "", "", UConsts.ERRCODE_BUFFERMGR_DBBUFCREATE_OUTEQPSTATUS);
        }
        return _dbBufferOutEqpStatus;
    }

    public UDBBufferOutFTPDone getDBBufferOutFTPDone() {
        if (_dbBufferOutFTPDone == null) {
            _dbBufferOutFTPDone = new UDBBufferOutFTPDone();
            _log.info( "", "", UConsts.ERRCODE_BUFFERMGR_DBBUFCREATE_OUTFTPDONE);
        }
        return _dbBufferOutFTPDone;
    }

    public UDBBufferOutSMS getDBBufferOutSMS() {
        if (_dbBufferOutSMS == null) {
            _dbBufferOutSMS = new UDBBufferOutSMS();
            _log.info( "", "", UConsts.ERRCODE_BUFFERMGR_DBBUFCREATE_OUTSMS);
        }
        return _dbBufferOutSMS;
    }
}