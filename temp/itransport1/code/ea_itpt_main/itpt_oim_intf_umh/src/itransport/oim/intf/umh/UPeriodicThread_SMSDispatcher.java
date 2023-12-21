package itransport.oim.intf.umh;

import java.io.InputStream;
import java.net.URL;
import java.net.URLEncoder;

/**
 * <p>Title: UMH Interface - UPeriodicThread_SMSDispatcher</p>
 * <p>Description: Periodically check the SMS receive buffer for SMS requests (from UMH) to be sent to the specified recipients via TelAlert</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 1.1      20050226  TMY     Notify SMSServiceThread of SMS service down if telalertc invocation fails
 * 5.2      20050426  TMY     Log exception stack trace to file
 * 5.5      20050516  TMY     Added method for logging content of sms record fetched from recv buffer
 * 5.5      20050516  TMY     Suppress displaying of sms record unless data is available
 * 6.1.1    20051202  TMY     Modify performTask() to use new implementation of UDBBufferInSMS
 * 6.3.1    20060129  TMY     Use new implementation of handleSMSStatus() within UPeriodicThread_SMSService when SMS service is detected to be down
 * 6.3.1    20060129  TMY     Use common handler for all exceptions
 */

public class UPeriodicThread_SMSDispatcher extends UPeriodicThread {
    private static ULocator _locator = null;
 
    public UPeriodicThread_SMSDispatcher(ULocator locator) {
        super(UConfigs.getSMSDispatchInterval());
        _locator = locator;
    }

    // [20050426] TMY: log exception stack trace
    // [20050516] TMY: Suppress displaying of sms record unless data is available
    // [20051202] TMY: Modify method to use new implementation of UDBBufferInSMS
    @Override
	void performTask() {
        final String id = _log.getFormattedIncidentID();
        String msg = "";
        try {
            _log.info( "", id, UConsts.ERRCODE_PTHD_SMSDISPATCHER_START);
            // Check whether SMS records exist in the recieve buffer
            UTaggedRecSMS taggedRecSMS = (UTaggedRecSMS) _locator.bufferManager.getDBBufferInSMS().getObjFromCache();
            if (taggedRecSMS != null) {
                // construct text string from database record
                msg = taggedRecSMSToText(taggedRecSMS);

                _log.info( "", id + " " + msg, UConsts.ERRCODE_PTHD_SMSDISPATCHER_GETDATA);
                
                // if sendquick is still alive
                if(!UConfigs.isSendQuickDisabled()) {
	                int execRes = sendSMS(id, taggedRecSMS.message, taggedRecSMS.phoneNo);
	                if (execRes == UConsts.RES_SUCCESS) {
	                    // SMS sent successfully to TelAlert, remove from receive buffer
	                    _log.info( "", id, UConsts.ERRCODE_PTHD_SMSDISPATCHER_SEND_DONE);
	
	                    int rowsDeleted = _locator.bufferManager.getDBBufferInSMS().del(taggedRecSMS);
	                    if (rowsDeleted > 0)
	                        _log.info( "", id + " Deleted row count=" + rowsDeleted, UConsts.ERRCODE_PTHD_SMSDISPATCHER_DELDATA_DONE);
	                    else
	                        _log.warn( "", id + " Deleted row count=" + rowsDeleted + " " + msg, UConsts.ERRCODE_PTHD_SMSDISPATCHER_DELDATA_FAIL);
	                }
	                else {
	                    // SMS send failure, notify PeriodicThread_SMSService to stop this thread
	                    _log.warn( "", id + " " + msg, UConsts.ERRCODE_PTHD_SMSDISPATCHER_SEND_FAIL);
	                    new Thread(new Runnable() {
	                        @Override
							public void run() {
	                            ULocator.getInstance().periodicTaskManager.smsServiceThread.handleSMSStatus(id, false);
	                        }
	                    }).start();
	                    return;
	
	                    //_locator.periodicTaskManager.stopSMSDispatcher();
	                }
                }
                
                if (UConfigs.isSendQuickDisabled() || UConfigs.isITPTNumber(taggedRecSMS.phoneNo)) {
                	String sendingMSG = UConfigs.getMoobiCastSMSPrefix() + " " + taggedRecSMS.message;
                	
                	if (UCorbaManager_New.getInstance().getCorbaClientOIE().UO_SMS_Request(taggedRecSMS.phoneNo, sendingMSG)) {
	                    _log.info( "", id, UConsts.ERRCODE_PTHD_SMSDISPATCHER_SEND_DONE);
	
	                    int rowsDeleted = _locator.bufferManager.getDBBufferInSMS().del(taggedRecSMS);
	                    if (rowsDeleted > 0)
	                        _log.info( "", id + " Deleted row count=" + rowsDeleted, UConsts.ERRCODE_PTHD_SMSDISPATCHER_DELDATA_DONE);
	                    else
	                        _log.warn( "", id + " Deleted row count=" + rowsDeleted + " " + msg, UConsts.ERRCODE_PTHD_SMSDISPATCHER_DELDATA_FAIL);
                	} else {
                		// SMS send failure, notify PeriodicThread_SMSService to stop this thread
                		if (UConfigs.isSendQuickDisabled()) {
							// Update SMS link status when SendQuick is disabled and MoobiCast is used
    	                    _log.warn( "", id + " " + msg, UConsts.ERRCODE_PTHD_SMSDISPATCHER_SEND_FAIL);
    	                    new Thread(new Runnable() {
    	                        @Override
    							public void run() {
    	                            ULocator.getInstance().periodicTaskManager.smsServiceThread.handleSMSStatus(id, false);
    	                        }
    	                    }).start();
    	                    return;
						}
                	}
                }
                
                _log.info( "", id, UConsts.ERRCODE_PTHD_SMSDISPATCHER_DONE);
            }
            else
                _log.info( "", id, UConsts.ERRCODE_PTHD_SMSDISPATCHER_NODATA);
        }
        // [20060129] TMY: use common handler for all exceptions
        /*
        catch (SQLException ex) {
            _log.warn( ex.toString(), id + " " + msg, UConsts.ERRCODE_PTHD_SMSDISPATCHER_FAIL);
            _log.exception(ex);
        }
        */
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + msg, UConsts.ERRCODE_PTHD_SMSDISPATCHER_FAIL);
            _log.exception(ex);
        }
    }

    private int sendSMS(String id, String message, String phoneNo) throws Exception {
		
    	// Build the request URL
    	StringBuffer sendUrl = new StringBuffer(UConfigs.getSendQuick_sendSmsUrl());
    	sendUrl.append("?tar_num=").append(URLEncoder.encode(phoneNo, "UTF8"));
    	sendUrl.append("&tar_msg=").append(URLEncoder.encode(message, "UTF8"));
    	sendUrl.append("&tar_mode=\"Unicode\"");
		
		
    	try { 
            _log.info( "", id + " " + sendUrl, UConsts.ERRCODE_PTHD_SMSDISPATCHER_SEND_EXEC_START);
	    	URL url = new URL(sendUrl.toString());
	    	InputStream is = url.openStream();
	    	is.close();
          _log.info( "", id + " " + sendUrl, UConsts.ERRCODE_PTHD_SMSDISPATCHER_SEND_EXEC_DONE);
	    	return UConsts.RES_SUCCESS;

    	} catch (Exception ex) {
          _log.warn( ex.toString(), id + " " + sendUrl, UConsts.ERRCODE_PTHD_SMSDISPATCHER_SEND_EXEC_FAIL);
            _log.exception(ex);
            return UConsts.RES_FAILURE;    		
    	}
    }

    private static String taggedRecSMSToText(UTaggedRecSMS rec) {
        StringBuffer strBuf = new StringBuffer();
        strBuf.append(ULogConverter.MSGSEG_DELIM);
        strBuf.append("UniqueID=" + rec.id);
        strBuf.append(ULogConverter.PARAMSEG_DELIM);
        strBuf.append("Message=" + rec.message);
        strBuf.append(ULogConverter.PARAMSEG_DELIM);
        strBuf.append("PhoneNo=" + rec.phoneNo);
        strBuf.append(ULogConverter.MSGSEG_DELIM);
        return strBuf.toString();
    }
 }