package itransport.oim.intf.umh;

import java.util.Vector;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UPeriodicThread_IUFTPDone</p>
 * <p>Description: Periodically check the FTPDone send buffer for data to be sent to UMH</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050304  TMY       Delete FTPDone sent by CORBA call from database unless exception is encountered
 * 5.2        20050426  TMY       Log exception stack trace to file
 * 5.5        20050516  TMY       Suppress displaying of CORBA method invocation unless data is available
 * 6.1.1      20051202  TMY       Modify performTask() to use new implementation of UDBBufferOutFTPDone
 * 6.3.1      20060129  TMY       Use new implementation of UCorbaManager & UCorbaClientUMH
 * 6.3.1      20060129  TMY       Use common handler for all exceptions within performTask()
 */

public class UPeriodicThread_IUFTPDone extends UPeriodicThread {
    private static ULocator _locator = null;

    public UPeriodicThread_IUFTPDone(ULocator locator) {
        super(UConfigs.getBufferMinCheckInterval());
        _locator = locator;
    }

    // [20050426] TMY: log exception stack trace
    // [20050516] TMY: Suppress displaying of CORBA method invocation unless data is available
    // [20051202] TMY: Modify method to use new implementation of UDBBufferOutFTPDone
    @Override
	void performTask() {
        String params = "";
        String id = _log.getFormattedIncidentID();
        _log.info( "", id, UConsts.ERRCODE_PTHD_IUFTPDONE_START);
        try {
            itransport.oim.intf.umh.corba.Seq_FTPDoneHolder iuFTPDoneList = null;
            Vector taggedRecsFTPDone = (Vector) _locator.bufferManager.getDBBufferOutFTPDone().get();
            if ((taggedRecsFTPDone != null) && (taggedRecsFTPDone.size() > 0)) {
                int taggedRecCnt = taggedRecsFTPDone.size();
                iuFTPDoneList = new itransport.oim.intf.umh.corba.Seq_FTPDoneHolder();
                iuFTPDoneList.value = new itransport.oim.intf.umh.corba.FTPDone[taggedRecCnt];
                for (int i=0; i< taggedRecCnt; i++) {
                    UTaggedRecFTPDone taggedRec = (UTaggedRecFTPDone) taggedRecsFTPDone.elementAt(i);
                    iuFTPDoneList.value[i] = new itransport.oim.intf.umh.corba.FTPDone();
                    iuFTPDoneList.value[i].MsgSentDateTime = taggedRec.ftpDone.MsgSentDateTime;
                    iuFTPDoneList.value[i].Filenames = taggedRec.ftpDone.Filenames;
                }
            }

            if (iuFTPDoneList != null) {
                params = ULogConverter.ftpDoneArrayToText(iuFTPDoneList.value);
                _log.info( "", id + " " + params, UConsts.ERRCODE_PTHD_IUFTPDONE_GETDATA);

                // [20060129] TMY: Use new implementation of UCorbaManager & UCorbaClientUMH
                // boolean res = _locator.corbaManager.corbaClientUMH.ITPT_UMH_FTPDONE(id, iuFTPDoneList.value);
                boolean res = UCorbaManager_New.getInstance().getCorbaClientUMH().ITPT_UMH_FTPDONE(id, iuFTPDoneList.value);

                if (res)
                    _log.info( "", id, UConsts.ERRCODE_PTHD_IUFTPDONE_DONE);
                else
                    _log.warn( "", id + " " + params, UConsts.ERRCODE_PTHD_IUFTPDONE_FAIL);

                // [20050304] TMY: delete FTPDone from db unless exception is encountered
                _locator.bufferManager.getDBBufferOutFTPDone().del(taggedRecsFTPDone);
            }
            else {
                _log.info( "", id, UConsts.ERRCODE_PTHD_IUFTPDONE_NODATA);
            }
        }
        // [20060129] TMY: common handler for all exceptions
        /*
        catch (UMHNotConnectedException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUFTPDONE_FAIL);
            _log.exception(ex);

            if (!_locator.eventManager.handlingUMHLinkFailure)
                _locator.eventManager.handleUMHLinkFailure();
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUFTPDONE_FAIL);
            _log.exception(ex);

            if (!_locator.eventManager.handlingUMHLinkFailure)
                _locator.eventManager.handleUMHLinkFailure();
        }
        catch (SQLException ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUFTPDONE_FAIL);
            _log.exception(ex);
        }
        */
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_PTHD_IUFTPDONE_FAIL);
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