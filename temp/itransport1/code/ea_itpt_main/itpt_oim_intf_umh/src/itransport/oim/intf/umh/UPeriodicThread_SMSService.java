package itransport.oim.intf.umh;

import java.io.InputStream;
import java.net.URL;
import java.sql.SQLException;
import java.util.HashMap;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_SMSService</p>
 * <p>Description: Periodically check the status of the SMS service (TelAlert)</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 1.1      20050226  TMY     Modified handleSMSStatus() to accept old & new status as arguments, instead of just new status previously
 * 1.1      20050226  TMY     Added setSMSServiceStatus() to allow setting of SMS svc status by SMSDispatcher thread when it fails to exec telalertc successfully
 * 1.1      20050228  TMY     Added OIENotConnectedException catching for checkSMSStatus()
 * 5.2      20050426  TMY     Log exception stack trace to file
 * 5.3      20050429  TMY     Use SMS status check counter to determine whether at least 2 consecutive telalert checks have been performed
 * 5.3      20050429  TMY     Clear DBO.UMH_TELALERT_SMS & its associated memory buffer upon SMS server recovery, & only when old status is detected through telalert, & not acquired through initialisation
 * 5.5      20050516  TMY     Include event ID in log msg if exception occurs within performTask()
 * 5.5      20050516  TMY     Display SMS service check status in log msg for checkSMSStatus()
 * 5.5.1    20050609  TMY     Use class instance of UCmdExec instead of local instance
 * 5.6.1    20050819  TMY     Handle accessing of eqpstatus send buffer within a synchronized block
 * 6.1.1    20051202  TMY     Remove redundant code in checkSMSStatus() to improve readability
 * 6.1.1    20051202  TMY     Modify handleSMSStatus() to use new implementation of UDBBufferInSMS & UDBBufferOutEqpStatus
 * 6.3.1    20060129  TMY     Use new implementation of UCorbaManager & UCorbaClientOIE
 * 6.3.1    20060129  TMY     Send current detected status to OIE regardless of previous status
 */

public class UPeriodicThread_SMSService extends UPeriodicThread {
    private static ULocator _locator = null;
    private static int countForSMSCheck = 0;

    public UPeriodicThread_SMSService(ULocator locator) {
        super(UConfigs.getSMSCheckStatusInterval());
        _locator = locator;
    }

    // [20050426] TMY: log exception stack trace
    // [20050516] TMY: Include event ID in log msg if exception occurs within performTask()
    @Override
	void performTask() {
        String id = _log.getFormattedIncidentID();
        try {
            // [20060129] TMY: ensure int link is up before proceeding
            if (UStatusManager.getInstance().getLinkStatusInt()) {
                // [20050226] TMY: Provide new handleSMSStatus() with old and new status info
            	
            	boolean newStatus = true;
            	if(!UConfigs.isSendQuickDisabled()) {
            		newStatus = checkSMSStatus(id);
            	} else {
            		newStatus = checkMoobiCastSMSStatus();
            	}
            	if (!newStatus) {
                    if (countForSMSCheck >= 3) {
                        countForSMSCheck = 0;
                        _log.info("SMS Service have failed the check for 3 times");
                    }
                    else {
                        ++countForSMSCheck;
                        newStatus = true;
                        _log.info("SMS Service have failed the check for " + UPeriodicThread_SMSService.countForSMSCheck + " times");
                    }
                } else {
                	countForSMSCheck = 0;
                }
                handleSMSStatus(id, newStatus);
            }
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id, UConsts.ERRCODE_PTHD_SMSSVC_FAIL);
            _log.exception(ex);

            if (ex instanceof SystemException) {
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleIntLinkFailure();
                    }
                }
                ).start();
                return;
            }
        }
    }

    public synchronized void handleSMSStatus(String id, boolean newStatus) {
        if (!newStatus) {
            ULocator.getInstance().periodicTaskManager.stopSMSDispatcher();
            try {
                ULocator.getInstance().bufferManager.getDBBufferInSMS().clear();
            }
            catch (SQLException ex) {
                _log.exception(ex);
            }
        }

        // update eqpt status in UStatusManager
        HashMap map = new HashMap();
        map.put(UConfigs.getEqpStatusCodeSMSService(), Boolean.valueOf(newStatus));
        UStatusManager.getInstance().setEqptStatus(map);

        if (newStatus)
            ULocator.getInstance().periodicTaskManager.startSMSDispatcher();

        // notify OIE of sms status
        try {
            UCorbaManager_New.getInstance().getCorbaClientOIE().UO_SMS_Server_Status(id, newStatus);
        }
        catch (Exception ex1) {
            if (ex1 instanceof SystemException) {
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleIntLinkFailure();
                    }
                }
                ).start();
                return;
            }
        }
    }


    // [20050426] TMY: log exception stack trace
    // [20050516] TMY: Display SMS service check status in log msg for checkSMSStatus()
    // [20051202] TMY: Remove redundant code to improve readability
    // [20110216] OAL: Replace TelAlert with QuickSend 
    private synchronized boolean checkSMSStatus(String id) {
    	
		String testUrl = UConfigs.getSendQuick_testConnectionUrl();
    	try { 
	    	URL url = new URL(testUrl);
	    	InputStream is = url.openStream();
	    	is.close();
	    	return true;
    	} catch (Exception ex) {
          _log.warn( ex.toString(), id + " " + testUrl, UConsts.ERRCODE_PTHD_SMSSVC_FAIL);
            _log.exception(ex);
            return false;    		
    	}
    }
    
    private synchronized boolean checkMoobiCastSMSStatus() {
    	if (UCorbaManager_New.getInstance().getCorbaClientOIE().UO_SMS_Link_Status()) 
			return true;
    	else 
    		return false;
    }

    public synchronized boolean getSMSServiceStatus() {
        return checkSMSStatus(_log.getFormattedIncidentID());
    }
}