package itransport.oim.intf.umh;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

/**
 * <p>Title: UMH Interface - UFTPRequestListener</p>
 * <p>Description: Handle requests to FTP file from UMH Interface</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.2
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 3.2        20050404  TMY       Added code within RemoveRecByID() for removal of element if matching record is found in _ftpRecTracker
 * 5.2        20050421  TMY       Log exception stack trace to file
 */

public class UFTPRequestListener {
    private static ULogger _log = ULogger.getLogger(UFTPRequestListener.class);

    private static String _propFilename = "";
    private static ULocator _locator = null;
    private static UConfigs _configs = null;
    private static USocketManager _socketManager = null;
    private static UFTPRequestListener _ftpRequestListener = null;

    private int _logIndex = 0;
    private Vector _ftpRecTracker = null;
    private Timer _taskScheduler = null;

    private static final String ERRDESC_INVALID_ARGS = "Invalid argument passed to UFTPRequestListener. Correct Usage: java -cp <Classpath> umhinterface.UFTPRequestListener <Property Filename>";

    public UFTPRequestListener() {
    }

    public void handleSocketMsg(String id, String msg) {
        String delim = USocketProtocol.getDelim(msg);
        String msgType = USocketProtocol.getMsgType(msg, delim);
        String payload = USocketProtocol.getPayload(msg, delim);
        String[] payloadSubSegs = USocketProtocol.getPayloadSubSegments(msg, delim);

        if (msgType.compareToIgnoreCase(USocketProtocol.MSGTYPE_FTPFILE) == 0) {
            if ((payloadSubSegs != null) && (payloadSubSegs.length > 0)) {
                // add FTPRec to tracker
                UFTPRec ftpRec = addRecToTracker(id, payloadSubSegs);
                if (ftpRec != null) {
                    int i = 0;
                    while (i < payloadSubSegs.length) {
                        String srcFullFilePathName = UConfigs.getFTPSrcFullFolderPathName() + payloadSubSegs[i];
                        ftp(srcFullFilePathName, UConfigs.getFTPDestFullFolderPathName());
                        i++;
                    }

                    // schedule execution of timer task (to send FTPDone)
                    scheduleFTPDoneTimerTask(ftpRec);
                }
            }
        }
    }

    private static String constructStringFromArray(String[] strArray, String delim) {
        String str = "";
        if ((strArray != null) && (strArray.length > 0) && (delim != null) && (delim.length() > 0)) {
            str = strArray[0];
            int i = 1;
            while (i < strArray.length) {
                str = str + delim + strArray[i];
                i++;
            }
        }
        return str;
    }

    private void ftp(String srcFullFilePathName, String destFullFolderPathName) {
        if ((srcFullFilePathName != null) && (srcFullFilePathName.length() > 0) && (destFullFolderPathName != null) && (destFullFolderPathName.length() > 0)) {
            String id = _log.getFormattedIncidentID();
            _log.info( "", id + " " + srcFullFilePathName + " --> " + destFullFolderPathName, UConsts.ERRCODE_FTPREQLISTENER_FTP_START);
            try {
                String[] cmdArray = new String[4];
                cmdArray[0] = UConfigs.getFTPReqListenerCmdShell();
                cmdArray[1] = UConfigs.getFTPReqListenerScriptNameFTP();
                cmdArray[2] = srcFullFilePathName;
                cmdArray[3] = destFullFolderPathName;
                String cmd = constructStringFromArray(cmdArray, " ");
                int execRes = UCmdExec.execCmd(id, cmd);
                _log.info( "", id + " " + srcFullFilePathName + " --> " + destFullFolderPathName, UConsts.ERRCODE_FTPREQLISTENER_FTP_DONE);
            }
            catch (Exception ex) {
                _log.warn( "", id + " " + srcFullFilePathName + " --> " + destFullFolderPathName, UConsts.ERRCODE_FTPREQLISTENER_FTP_FAIL);

                // [20050426] TMY: log exception stack trace
                _log.exception(ex);
            }
        }
    }

    public void handleFTPDone(UFTPRec ftpRec) {
        String id = _log.getFormattedIncidentID();
        String msg = ftpRec.id + USocketProtocol.MSGSUBSEG_DELIMITER;
        msg = msg + ftpRec.fileType + USocketProtocol.MSGSUBSEG_DELIMITER;
        msg = msg + ftpRec.sendTime + USocketProtocol.MSGSUBSEG_DELIMITER;
        msg = msg + ftpRec.filenames[0];
        int i = 1;
        while (i < ftpRec.filenames.length) {
            msg = msg + USocketProtocol.MSGSUBSEG_DELIMITER + ftpRec.filenames[i];
            i++;
        }
        _log.info( "", id + " " + msg, UConsts.ERRCODE_FTPREQLISTENER_HANDLE_FTPDONE_START);
        // remove tracked record from tracker
        if (removeRecByID(ftpRec.id)) {
            try {
                sendFTPDone(ftpRec.filenames);
                _log.info( "", id + " " + msg, UConsts.ERRCODE_FTPREQLISTENER_HANDLE_FTPDONE_DONE);
            }
            catch (IOException ex) {
                _log.warn( ex.toString(), id + " " + msg, UConsts.ERRCODE_FTPREQLISTENER_HANDLE_FTPDONE_FAIL);

                // [20050426] TMY: log exception stack trace
                _log.exception(ex);
            }
        }
        else {
            _log.warn( "", id + " " + msg, UConsts.ERRCODE_FTPREQLISTENER_HANDLE_FTPDONE_FAIL);
        }
    }

    private Vector getRecTracker() {
        if (_ftpRecTracker == null) {
            _ftpRecTracker = new Vector();
        }
        return _ftpRecTracker;
    }

    private Timer getTaskScheduler() {
        if (_taskScheduler == null) {
            _taskScheduler = new Timer();
        }
        return _taskScheduler;
    }

    private UFTPRec addRecToTracker(String id, String[] filenames) {
        String fmtFilenames = formatFilenames(filenames);
        _log.debug( "", id + " " + fmtFilenames, UConsts.ERRCODE_FTPREQLISTENER_ADDTOTRACKER_START);
        UFTPRec trackedFTPRec = null;
        if ((filenames != null) && (filenames.length > 0)) {
            // check whether this sequence of files already exists
            if (getFTPRecByFilenames(filenames) == null) {
                UFTPRec ftpRec = new UFTPRec();
                ftpRec.fileType = UFTPFileManager.FTPFILETYPE_UNSPEC;
                ftpRec.filenames = filenames;
                ftpRec.sendTime = System.currentTimeMillis();
                ftpRec.id = generateTrackingID(ftpRec.sendTime);
                getRecTracker().addElement(ftpRec);
                trackedFTPRec = ftpRec;
                _log.debug( "", id + " " + fmtFilenames, UConsts.ERRCODE_FTPREQLISTENER_ADDTOTRACKER_DONE);
            }
        }

        if (trackedFTPRec == null)
            _log.warn( "", id + " " + fmtFilenames, UConsts.ERRCODE_FTPREQLISTENER_ADDTOTRACKER_FAIL);
        return trackedFTPRec;
    }

    private boolean removeRecByID(String id) {
        String incidentID = _log.getFormattedIncidentID();
        _log.debug( "", incidentID + " " + id, UConsts.ERRCODE_FTPREQLISTENER_REMOVEREC_BYID_START);
        boolean res = false;
        if (getRecTracker().size() > 0) {
            int i = 0;
            while (i < _ftpRecTracker.size()) {
                UFTPRec ftpRec = (UFTPRec) _ftpRecTracker.get(i);
                if ((ftpRec != null) && (ftpRec.id.compareToIgnoreCase(id) == 0)) {
                    // [20050404] TMY: added code for removal of element if matching record is found in _ftpRecTracker
                    _ftpRecTracker.removeElementAt(i);

                    res = true;
                    _log.debug( "", incidentID + " " + id + " " + formatFilenames(ftpRec.filenames), UConsts.ERRCODE_FTPREQLISTENER_REMOVEREC_BYID_DONE);
                    break;
                }
                i++;
            }
        }

        if (!res)
            _log.warn( "", incidentID + " " + id, UConsts.ERRCODE_FTPREQLISTENER_REMOVEREC_BYID_FAIL);
        return res;
    }

    private UFTPRec getFTPRecByFilenames(String[] filenames) {
        UFTPRec ftpRec = null;
        if ((getRecTracker().size() > 0) && (filenames != null) && (filenames.length > 0)) {
            String fmtFilenames = formatFilenames(filenames);

            int i = 0;
            while (i < _ftpRecTracker.size()) {
                UFTPRec trackedFTPRec = (UFTPRec) _ftpRecTracker.get(i);
                if ((trackedFTPRec != null) && (trackedFTPRec.filenames != null) && (trackedFTPRec.filenames.length > 0) && (fmtFilenames.compareToIgnoreCase(formatFilenames(trackedFTPRec.filenames)) == 0)) {
                    ftpRec = trackedFTPRec;
                    break;
                }
                i++;
            }
        }
        return ftpRec;
    }

    private String formatFilenames(String[] filenames) {
        String fmtFilenames = "";
        if ((filenames != null) && (filenames.length > 0)) {
            fmtFilenames = filenames[0];
            int i = 1;
            while (i < filenames.length) {
                fmtFilenames = fmtFilenames + USocketProtocol.MSGSUBSEG_DELIMITER + filenames[i];
                i++;
            }
        }
        return fmtFilenames;
    }

    private synchronized String generateTrackingID(long curTime) {
        if (++_logIndex == Integer.MAX_VALUE - 1)
            _logIndex = 0;
        return (Long.toString(curTime) + "_" + Integer.toString(_logIndex));
    }

    private synchronized String generateTrackingID() {
        return generateTrackingID(System.currentTimeMillis());
    }

    private void sendFTPDone(String[] filenames) throws IOException {
        String fmtFilenames = formatFilenames(filenames);
        String id = _log.getFormattedIncidentID();
        _log.info( "", id + " " + fmtFilenames, UConsts.ERRCODE_FTPREQLISTENER_SEND_FTPDONE_START);
        try {
            if ( (filenames != null) && (filenames.length > 0)) {
                String msg = USocketProtocol.MSGTYPE_FTPDONE + USocketProtocol.MSGSEG_DELIMITER1 +
                    formatFilenames(filenames);
                SendText sender = new SendText(_locator, UConfigs.getITPTHostTHSS(),
                                               UConfigs.getITPTPortTHSS());
                sender.send(msg);
                _log.info( "", id + " " + fmtFilenames,
                                     UConsts.ERRCODE_FTPREQLISTENER_SEND_FTPDONE_DONE);
            }
        }
        catch (IOException ex) {
            _log.warn( ex.toString(), id + " " + fmtFilenames, UConsts.ERRCODE_FTPREQLISTENER_SEND_FTPDONE_FAIL);
            throw ex;
        }
    }

    private void scheduleFTPDoneTimerTask(UFTPRec ftpRec) {
        String fmtFilenames = formatFilenames(ftpRec.filenames);
        String id = _log.getFormattedIncidentID();
        _log.debug( "", id + " " + fmtFilenames, UConsts.ERRCODE_FTPREQLISTENER_SCH_FTPDONETASK_START);
        try {
            UTimerTask_FTPDone task = new UTimerTask_FTPDone(_locator, ftpRec);
            getTaskScheduler().schedule(task, UConfigs.getFTPDoneGISAdminTimeout());
            _log.debug( "", id + " " + fmtFilenames,
                                  UConsts.ERRCODE_FTPREQLISTENER_SCH_FTPDONETASK_DONE);
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), id + " " + fmtFilenames, UConsts.ERRCODE_FTPREQLISTENER_SCH_FTPDONETASK_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);
        }
    }
}


class UTimerTask_FTPDone extends TimerTask {
    private UFTPRec _ftpRec = null;
    private ULocator _locator = null;

    public UTimerTask_FTPDone(ULocator locator, UFTPRec ftpRec) {
        _locator = locator;
        _ftpRec = ftpRec;
    }

    @Override
	public void run() {
        _locator.ftpRequestListener.handleFTPDone(_ftpRec);
    }
}