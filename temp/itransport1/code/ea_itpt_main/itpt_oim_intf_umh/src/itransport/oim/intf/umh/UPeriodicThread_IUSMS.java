package itransport.oim.intf.umh;

import java.util.Vector;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_IUSMS</p>
 * <p>Description: Periodically check the SMS reply send buffer for SMS replies (from contractors) to be sent to UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050304  TMY       Delete SMS replies sent by CORBA call from database unless exception is encountered
 * 3.3        20050411  TMY       Added handling of periodic ITPT_UMH_SMS() when OIE is not connected
 * 5.2        20050426  TMY       Log exception stack trace
 * 5.5        20050516  TMY       Suppress displaying of CORBA methoid invocation unless data is available
 * 6.1.1      20051202  TMY       Modified performTask() to use new implementation of UDBBufferOutSMS
 * 6.3.1      20060129  TMY       Use new implementation of UCorbaManager & UCorbaClientUMH
 * 6.3.1      20060129  TMY       Use common handler for all exceptions within performTask()
 * 6.3.1      20060129  TMY       Get link status from UStatusManager instead of UEventManager
 */

public class UPeriodicThread_IUSMS extends UPeriodicThread {
    private static ULocator _locator = null;

    public UPeriodicThread_IUSMS(ULocator locator) {
        super(UConfigs.getBufferMinCheckInterval());
        _locator = locator;
    }

    // [20050516] TMY: Suppress displaying of CORBA method invocation unless data is available
    // [20051202] TMY: Modified method to use new implementation of UDBBufferOutSMS
    @Override
	void performTask() {
        String params = "";
        String id = _log.getFormattedIncidentID();

        // [20050411] TMY: added handling of periodic ITPT_UMH_SMS() when OIE is not connected
        // [20060129] TMY: get link status from UStatusManager instead of UEventManager
        //if (!_locator.eventManager.getOIEConnected()) {
        if (!UStatusManager.getInstance().getLinkStatusInt()) {
            _log.info( "", id, UConsts.ERRCODE_PTHD_IUSMS_OIENOTCONN);
            return;
        }

        _log.info( "", id, UConsts.ERRCODE_PTHD_IUSMS_START);
        try {
            // get current records in DBO.UMH_SEND_BUFFER_SMS, subjected to max fetch size
            Vector taggedRecsSMSRecv = (Vector) _locator.bufferManager.getDBBufferOutSMS().get();
            itransport.oim.intf.umh.corba.Seq_SMSRecvHolder iuSMSRecvList = null;
            if ((taggedRecsSMSRecv != null) && (taggedRecsSMSRecv.size() > 0)) {
                int taggedRecCnt = taggedRecsSMSRecv.size();
                iuSMSRecvList = new itransport.oim.intf.umh.corba.Seq_SMSRecvHolder();
                iuSMSRecvList.value = new itransport.oim.intf.umh.corba.SMSRecv[taggedRecCnt];
                for (int i=0; i<taggedRecCnt; i++) {
                    UTaggedRecSMSRecv taggedRec = (UTaggedRecSMSRecv) taggedRecsSMSRecv.elementAt(i);
                    iuSMSRecvList.value[i] = new itransport.oim.intf.umh.corba.SMSRecv();
                    iuSMSRecvList.value[i].RecvDateTime = taggedRec.smsRecv.RecvDateTime;
                    iuSMSRecvList.value[i].Msg = taggedRec.smsRecv.Msg;
                }
            }

            if ((iuSMSRecvList != null) && (iuSMSRecvList.value != null) && (iuSMSRecvList.value.length > 0)) {
                params = ULogConverter.smsRecvArrayToText(iuSMSRecvList.value);
                _log.info( "", id + " " + params, UConsts.ERRCODE_PTHD_IUSMS_GETDATA);

                // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientUMH
                //boolean res = _locator.corbaManager.corbaClientUMH.ITPT_UMH_SMS(id, iuSMSRecvList.value);
                boolean res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_SMS(id, iuSMSRecvList.value);

                if (res)
                    _log.info( "", id, UConsts.ERRCODE_PTHD_IUSMS_DONE);
                else
                    _log.warn( "", id + " " + params, UConsts.ERRCODE_PTHD_IUSMS_FAIL);

                // [20050304] TMY: delete sent SMS replies from db unless exception is encountered
                _locator.bufferManager.getDBBufferOutSMS().del(taggedRecsSMSRecv);
            }
            else {
                _log.info( "", id, UConsts.ERRCODE_PTHD_IUSMS_NODATA);
            }
        }
        // [20060129] TMY: common handler for all exceptions
        /*
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUSMS_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingUMHLinkFailure)
                _locator.eventManager.handleUMHLinkFailure();
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUSMS_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingUMHLinkFailure)
                _locator.eventManager.handleUMHLinkFailure();
        }
        catch (SQLException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUSMS_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);
        }
        */
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUSMS_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            if (ex instanceof SystemException) {
                new Thread(new Runnable() {
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleExtLinkFailure();
                    }
                }
                ).start();
            }
        }
    }
}