package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_UOPing</p>
 * <p>Description: Periodically ping OIE using the CORBA method UO_Ping</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author  Remarks
 * ------------------------------------
 * 5.2        20050426  TMY     Log exception stack trace to file
 * 5.5        20050516  TMY     Suppress displaying of CORBA method invocation, deferring it to the actual invocation within the CORBA client object
 * 6.3.1      20060129  TMY     Use new implementation of UCorbaManager, UCorbaClientOI
 * 6.3.1      20060129  TMY     Use common handler for all exceptions within performTask()
 *
 */

public class UPeriodicThread_UOPing extends UPeriodicThread {
    private static int _maxFailAttempt = 0;
    private static int _failCount = 0;
//    private UCorbaClientOIE _clientOIE = null;
    private static ULocator _locator = null;

    public UPeriodicThread_UOPing(ULocator locator) {
        super(UConfigs.getPingUOInterval());
        _locator = locator;
        _maxFailAttempt = UConfigs.getPingUOFailAttempt();
    }

    // [20050516] TMY: Suppress displaying of CORBA method invocation, deferring it to the actual invocation within the CORBA client object
    @Override
	void performTask() {
        //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, ULogConverter.uoPingToText());
        String id = _log.getFormattedIncidentID();
        boolean res = false;
        _log.info( "", id, UConsts.ERRCODE_PTHD_UOPING_START);
        try {
            // [20060129] TMY: use new implementation of UCorbaManager & UCorbaClientOIE
            //res = _locator.corbaManager.corbaClientOIE.UO_Ping(id);
            UCorbaManager_New.getInstance().getCorbaClientOIE().UO_Ping(id);
            res = true;
            _failCount = 0;
            _log.info( "", id, UConsts.ERRCODE_PTHD_UOPING_DONE);

            /*
            if (res) {
                _log.info( "", "", UConsts.ERRCODE_PTHD_UOPING_DONE);
                _failCount = 0;
                _locator.eventManager.reportUOPing(res);
            }
            else {
                _log.warn( "", "", UConsts.ERRCODE_PTHD_UOPING_FAIL);
                if (++_failCount >= _maxFailAttempt) {
                    _failCount = 0;
                    _locator.eventManager.reportUOPing(res);
                }
            }
            */
        }
        // [20060129] TMY: Use common handler for all exceptions
        /*
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_PTHD_UOPING_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), "", UConsts.ERRCODE_PTHD_UOPING_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        */
        catch (Exception ex) {
            if (ex instanceof SystemException) {
                _log.warn( ex.toString(), "FailCount=" + (_failCount + 1) + " " + id, UConsts.ERRCODE_PTHD_UOPING_FAIL);
                _log.exception(ex);

                if (++_failCount >= _maxFailAttempt) {
                    _failCount = 0;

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
            else {
                _log.warn( ex.toString(), id, UConsts.ERRCODE_PTHD_UOPING_FAIL);
                _log.exception(ex);
            }
        }
    }
}