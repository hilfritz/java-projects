package itransport.oim.intf.umh;


/**
 * <p>Title: UMH Interface - UEventThread_UIFTPRetry</p>
 * <p>Description: Handle requests from UMH to retry FTP</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050422  TMY       Log exception stack trace to file
 * 5.5        20050516  TMY       Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
 */

public class UEventThread_UIFTPRetry extends UEventDrivenThread {
    private static ULocator _locator = null;
    private static UMemoryBufferInFTPRetry _ftpRetryBuffer = null;

    private static final int TASKCODE_FTPRETRY = 1;

    public UEventThread_UIFTPRetry(ULocator locator) {
        super();
        _locator = locator;
        _ftpRetryBuffer = new UMemoryBufferInFTPRetry();
    }

    @Override
	void performTask() {
        for (int i =0; i < super._taskQueue.size(); i++) {
            Task task = (Task) super._taskQueue.get(i);
            itransport.oim.intf.umh.corba.Seq_FTPRetryHolder ftpRetrySeq = (itransport.oim.intf.umh.corba.Seq_FTPRetryHolder) _ftpRetryBuffer.get(i);
            if ((!task.taskCompleted) && (!task.taskException) && (ftpRetrySeq.value != null)) {
                for (int j = 0; j < ftpRetrySeq.value.length; j++) {
                    if (ftpRetrySeq.value[j].Filenames != null) {
                        String id = "";
                        _locator.ftpFileManager.ftpFile(id, ftpRetrySeq.value[j].Filenames, UFTPFileManager.FTPFILETYPE_UNSPEC, false);
                    }
                }
                task.taskResultBoolean = true;
                task.taskCompleted = true;
                super._taskQueue.setElementAt(task, i);
            }
        }
        _ftpRetryBuffer.clear();
    }

    private boolean reFTP(String id, itransport.oim.intf.umh.corba.FTPRetry[] ftpRetryArray) {
        boolean res = false;
        if ((ftpRetryArray != null) && (ftpRetryArray.length > 0)) {
            getEltFromArray:
            for (int i = 0; i < ftpRetryArray.length; i++) {
                if (!((ftpRetryArray[i] != null) && (ftpRetryArray[i].Filenames != null) && (ftpRetryArray[i].Filenames.length > 0)))
                    continue getEltFromArray;
                _locator.ftpFileManager.ftpFile(id, ftpRetryArray[i].Filenames, UFTPFileManager.FTPFILETYPE_UNSPEC, false);
            }
            res = true;
        }
        return res;
    }

    // [20050516] TMY: Suppress displaying CORBA invocation, as it is already displayed in the actual invocation within the CORBA client object
    public synchronized boolean ftpRetry(String id, itransport.oim.intf.umh.corba.FTPRetry[] ftpRetryArray) {
        String params = ULogConverter.ftpRetryArrayToText(ftpRetryArray);
        //String msg = ULogConverter.composeMsg(ULogConverter.MSGDIR_CMD, params);
        try {
            _log.debug( "", id + " " + params, UConsts.ERRCODE_ETHD_UIFTPRETRY_START);
/*
            umhinterface.UMH.Seq_FTPRetryHolder ftpRetrySeq = new umhinterface.UMH.
                Seq_FTPRetryHolder(ftpRetryArray);
            _ftpRetryBuffer.addElement(ftpRetrySeq);

            int index = super.addNewTask(new Task(TASKCODE_FTPRETRY), true);
            // Bypass threaded implementation
            // Execute in caller thread //
            performTask();
            Task task = (Task) super._taskQueue.get(index);
            super.clearTaskQueue();
            //--------------------------//
//            Task task = super.startTask(index);

            boolean res = task.taskResultBoolean;
*/

            boolean res = reFTP(id, ftpRetryArray);
            if (res)
                _log.debug( "", id, UConsts.ERRCODE_ETHD_UIFTPRETRY_DONE);
            else
                _log.warn( "", id + " " + params, UConsts.ERRCODE_ETHD_UIFTPRETRY_FAIL);
            return res;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + params, UConsts.ERRCODE_ETHD_UIFTPRETRY_FAIL);

            // [20050422] TMY: log exception stack trace
            _log.exception(ex);

            return false;
        }
    }

/*
    private void sendFTPRequest(String id, String[] filenames) throws IOException {
        // TODO: retry FTP
        String formattedFilenames = "";
        if ((filenames != null)) {
            if (filenames.length > 0) {
                formattedFilenames = filenames[0];

                int i = 1;
                while (i < filenames.length) {
                    formattedFilenames = formattedFilenames + USocketProtocol.MSGSUBSEG_DELIMITER +
                        filenames[i];
                    i++;
                }
            }
        }

        String msg = USocketProtocol.MSGTYPE_FTPFILE + USocketProtocol.MSGSEG_DELIMITER1 + formattedFilenames;
        try {
            _log.debug( "", id + " " + msg, UConsts.ERRCODE_ETHD_UIFTPRETRY_FTP_START);
            _locator.socketManager.writeClientSocket(UConfigs.getITPTHostGISAdmin(),
                UConfigs.getITPTPortGISAdmin(), msg);
            _log.debug( "", id + " " + msg, UConsts.ERRCODE_ETHD_UIFTPRETRY_FTP_DONE);
        }
        catch (IOException ex) {
            _log.warn( ex.toString(), id + " " + msg, UConsts.ERRCODE_ETHD_UIFTPRETRY_FTP_FAIL);
            throw ex;
        }
    }
*/
}