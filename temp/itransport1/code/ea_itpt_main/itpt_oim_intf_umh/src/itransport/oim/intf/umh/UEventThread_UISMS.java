package itransport.oim.intf.umh;

import java.util.Vector;

/**
 * <p>Title: UMH Interface - UEventThread_UISMS</p>
 * <p>Description: Handle requests from UMH to send out SMS</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050422  TMY       Log exception stack trace to file
 * 5.5        20050516  TMY       Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
 * 6.1.1      20051202  TMY       Modify method to use new implementation of UDBBufferInSMS
 */

public class UEventThread_UISMS extends UEventDrivenThread {
    public static Vector _inSMSBuffer = null;
    private static ULocator _locator = null;

    private static final int TASKCODE_SMS = 1;

    public UEventThread_UISMS(ULocator locator) {
        super();
        _locator = locator;
        _inSMSBuffer = new Vector();
    }

    @Override
	void performTask() {
    }

    // [20050516] TMY: Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
    // [20051202] TMY: Modify method to use new implementation of UDBBufferInSMS
    public synchronized boolean smsSend(String id, itransport.oim.intf.umh.corba.SMSSend[] smsSendArray) {
        String params = ULogConverter.smsSendArrayToText(smsSendArray);
        try {
            _log.debug( "", id + " " + params, UConsts.ERRCODE_ETHD_UISMS_START);
            boolean res = false;
            if ((smsSendArray != null) && (smsSendArray.length > 0)) {
                if (_locator.bufferManager.getDBBufferInSMS().put(smsSendArray) >= smsSendArray.length) {
                    // SMS record(s) successfully inserted into DBO.UMH_TELALERT_SMS
                    res = true;
                }
            }

            if (res)
                _log.debug( "", id, UConsts.ERRCODE_ETHD_UISMS_DONE);
            else
                _log.warn( "", id + " " + params, UConsts.ERRCODE_ETHD_UISMS_FAIL);
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_ETHD_UISMS_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }
}