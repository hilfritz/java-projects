package itransport.oim.intf.umh;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

/**
 * <p>Title: UMH Interface - UFTPFileManager</p>
 * <p>Description: Handle relaying of FTP requests from UMH to the FTPRequestListener application on GIS Admin Workstation, and sending the FTPDone message to UMH upon completion of the FTP process at GIS Admin Workstation</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 1.1      20050226  TMY     Modified both handleFTPDone() methods to provide a boolean return value
 * 3.2      20050406  TMY     Added id as an additional argument for handleFTPDone()
 * 3.2      20050406  TMY     Re-insert tracking record for GISAdmin-triggered file transfers & process the FTPDone notification
 * 3.3      20050414  TMY     Added filenames to log entries for handleFTPDone()
 * 5.0      20050418  TMY     Set _ftpRecTracker (vector for storing ftp records) & _taskScheduler (FTPDone scheduler) as static
 * 5.2      20050426  TMY     Log exception stack trace to file
 * 5.4      20050507  TMY     Removed safety guard for sending FTPFILE msg periodically to GISAdmin because task at GISAdmin will be invoked by task scheduler periodically
 * 5.5      20050511  TMY     Throw exception to caller when exception is encountered in startManager() & stopManager()
 * 5.5      20050511  TMY     Display field name for values in log messages
 * 6.1.1    20051202  TMY     Modify addFTPDoneToSendBuffer() to use new implementation of UDBBufferOutFTPDone
 */

public class UFTPFileManager {
    private ULogger _log = ULogger.getLogger(this.getClass());
    private ULocator _locator = null;

    private int _logIndex = 0;
    private static Vector _ftpRecTracker = null;

    private static Timer _taskScheduler = null;

    private static SimpleDateFormat _dateFormatter = null;

    private static final String FTPFILE_PREFIX_SCMS = "SCMS";
    private static final String FTPFILE_PREFIX_DAPB = "DAPB";
    private static final String FTPFILE_EXT_SCMS    = ".txt";
    private static final String FTPFILE_EXT_DAPB    = ".txt";
    private static final String FTPFILE_NAME_FORMAT = "yyyyMMdd";

    public static final int FTPFILETYPE_SCMS   = 1; // when file type is SCMS
    public static final int FTPFILETYPE_DAPB   = 2; // when file type is DAPB
    public static final int FTPFILETYPE_UNSPEC = 3; // when file type is unspecified

    public UFTPFileManager(ULocator locator) {
        _locator = locator;
        _ftpRecTracker = new Vector();
        _taskScheduler = new Timer();
        _dateFormatter = new SimpleDateFormat(FTPFILE_NAME_FORMAT);
    }

    // [20050507] TMY: removed safety guard for sending FTPFILE msg periodically to GISAdmin because task at GISAdmin will be invoked by task scheduler periodically
    // [20050511] TMY: throw exception to caller when exception is encountered
    public boolean startManager() throws Exception {
        String id = _log.getFormattedIncidentID();
        _log.info( "", "", UConsts.ERRCODE_FTPFILEMGR_START_START);
        boolean res = false;

        try {
            // clear tracker
            getFTPRecTracker().clear();

            // stop all timer tasks, if any
            if (_taskScheduler != null) {
                _taskScheduler.cancel();
                _taskScheduler = null;
            }

            java.util.Date curDate = new java.util.Date();

            String[] filenamesSCMS = new String[1];
            Calendar schSCMSCal = Calendar.getInstance();
            schSCMSCal.setTime(curDate);
            schSCMSCal.set(Calendar.HOUR_OF_DAY, UConfigs.getFTPFileSCMSSchHrOfDay());
            schSCMSCal.set(Calendar.MINUTE, UConfigs.getFTPFileSCMSSchMin());
            schSCMSCal.set(Calendar.SECOND, UConfigs.getFTPFileSCMSSchSec());
            schSCMSCal.set(Calendar.MILLISECOND, 0);
            java.util.Date schSCMSDate = schSCMSCal.getTime();

            filenamesSCMS[0] = getCurSCMSFilename();
            if (curDate.before(schSCMSDate)) {
                // current time is earlier than time for scheduled FTP task, schedule periodic task for execution later
                UFTPRec ftpSCMSRec = addRecToTracker(id, filenamesSCMS, FTPFILETYPE_SCMS, false);
                UTimerSchSpecs ftpSCMSSpecs = getSCMSSchSpecs();
                ftpSCMSSpecs.dayOfWeek = schSCMSCal.get(Calendar.DAY_OF_WEEK);
                ftpSCMSSpecs.msec = 0;
                ftpSCMSSpecs.delay = 0;
                // [20050507] TMY: removed safety guard for sending FTPFILE msg periodically to GISAdmin because task at GISAdmin will be invoked by task scheduler periodically
                //scheduleTimerTask_Periodic(id, ftpSCMSRec, ftpSCMSSpecs);
            }
            else {
                // time for scheduled task for the day has passed, ftp file again
                //ftpFile(id, filenamesSCMS, FTPFILETYPE_SCMS, true);
                // [20050507] TMY: removed safety guard for sending FTPFILE msg periodically to GISAdmin because task at GISAdmin will be invoked by task scheduler periodically
                ftpFile(id, filenamesSCMS, FTPFILETYPE_SCMS, false);
            }

            String[] filenamesDAPB = new String[1];
            Calendar schDAPBCal = Calendar.getInstance();
            schDAPBCal.setTime(curDate);
            schDAPBCal.set(Calendar.HOUR_OF_DAY, UConfigs.getFTPFileDAPBSchHrOfDay());
            schDAPBCal.set(Calendar.MINUTE, UConfigs.getFTPFileDAPBSchMin());
            schDAPBCal.set(Calendar.SECOND, UConfigs.getFTPFileDAPBSchSec());
            schDAPBCal.set(Calendar.MILLISECOND, 0);
            java.util.Date schDAPBDate = schDAPBCal.getTime();

            filenamesDAPB[0] = getCurDAPBFilename();
            if (curDate.before(schDAPBDate)) {
                // current time is earlier than time for scheduled FTP task, schedule periodic task for execution later
                UFTPRec ftpDAPBRec = addRecToTracker(id, filenamesDAPB, FTPFILETYPE_DAPB, false);
                UTimerSchSpecs ftpDAPBSpecs = getDAPBSchSpecs();
                ftpDAPBSpecs.dayOfWeek = schDAPBCal.get(Calendar.DAY_OF_WEEK);
                ftpDAPBSpecs.msec = 0;
                ftpDAPBSpecs.delay = 0;
                // [20050507] TMY: removed safety guard for sending FTPFILE msg periodically to GISAdmin because task at GISAdmin will be invoked by task scheduler periodically
                //scheduleTimerTask_Periodic(id, ftpDAPBRec, ftpDAPBSpecs);
            }
            else {
                // time for scheduled task for the day has passed, ftp file again
                // ftpFile(id, filenamesDAPB, FTPFILETYPE_DAPB, true);
                // [20050507] TMY: removed safety guard for sending FTPFILE msg periodically to GISAdmin because task at GISAdmin will be invoked by task scheduler periodically
                ftpFile(id, filenamesDAPB, FTPFILETYPE_DAPB, false);
            }

            res = true;
            _log.info( "", "", UConsts.ERRCODE_FTPFILEMGR_START_DONE);
        }
        catch (Exception ex) {
            res = false;
            _log.error( ex.toString(), "", UConsts.ERRCODE_FTPFILEMGR_START_FAIL);

            // [20050426] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }

        return res;
    }

    // [20050511] TMY: throw exception to caller when exception is encountered
    public void stopManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_FTPFILEMGR_STOP_START);
        try {
            getFTPRecTracker().clear();
            if (_taskScheduler != null) {
                _taskScheduler.cancel();
                _taskScheduler = null;
            }
            _log.info( "", "", UConsts.ERRCODE_FTPFILEMGR_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_FTPFILEMGR_STOP_FAIL);

            // [20050436] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }
    }

    // [20050511] TMY: display field names for values in log message
    public synchronized boolean ftpFile(String id, String[] filenames, int ftpFileType, boolean startPeriodicTimerTask) {
        // handles UMH_ITPT_FTPRetry() from UMH, and scheduled periodic tasks for SCMS/DAPB log files
        String fmtFilenames = formatFilenames(filenames);
        String extraInfo = id + " Filenames=" + fmtFilenames;
        _log.info( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_FTPFILETASK_START);

        boolean res = false;
        clearExpiredRecs(id);
        if (getFTPRecByFilenames(filenames) == null) {
            // add tracking record
            UFTPRec ftpRec = addRecToTracker(id, filenames, ftpFileType, startPeriodicTimerTask);

            if ((ftpRec != null) && (ftpRec.filenames != null) && (ftpRec.filenames.length > 0)) {
                // add timer task (one-time execution)
                scheduleTimerTask_OneTime(id, ftpRec);

                // send FTPFile message to GISAdmin
                try {
                    sendFTPFile(id, ftpRec);
                    res = true;
                }
                catch (IOException ex) {
                    _log.warn( ex.toString(), extraInfo, UConsts.ERRCODE_FTPFILEMGR_FTPFILETASK_FAIL);

                    // [20050426] TMY: log exception stack trace
                    _log.exception(ex);

                    return false;
                }
            }
        }

        if (res)
            _log.info( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_FTPFILETASK_DONE);
        else
            _log.warn( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_FTPFILETASK_FAIL);

        return res;
    }

    // [20050511] TMY: display field names for values in log message
    public synchronized boolean prepFTPDone(String id, String[] filenames, int ftpFileType, boolean startPeriodicTimerTask) {
        // handles scheduled periodic tasks for SCMS/DAPB log files (sending of FTPDone)
        String fmtFilenames = formatFilenames(filenames);
        String extraInfo = id + " Filenames=" + fmtFilenames;
        _log.info( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_FTPDONE_MONITOR_START);

        boolean res = false;
        clearExpiredRecs(id);
        if (getFTPRecByFilenames(filenames) == null) {
            // add tracking record
            UFTPRec ftpRec = addRecToTracker(id, filenames, ftpFileType, startPeriodicTimerTask);

            if ((ftpRec != null) && (ftpRec.filenames != null) && (ftpRec.filenames.length > 0)) {
                // add timer task (one-time execution)
                scheduleTimerTask_OneTime(id, ftpRec);

                // send FTPFile message to GISAdmin
                try {
                    sendFTPFile(id, ftpRec);
                    res = true;
                }
                catch (IOException ex) {
                    _log.warn( ex.toString(), extraInfo, UConsts.ERRCODE_FTPFILEMGR_FTPDONE_MONITOR_FAIL);

                    // [20050426] TMY: log exception stack trace
                    _log.exception(ex);

                    return false;
                }
            }
        }

        if (res)
            _log.info( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_FTPDONE_MONITOR_DONE);
        else
            _log.warn( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_FTPDONE_MONITOR_FAIL);

        return res;
    }
//////////////////////////////////////////////////////////////////
    private synchronized Vector getFTPRecTracker() {
        if (_ftpRecTracker == null) {
            _ftpRecTracker = new Vector();
        }
        return _ftpRecTracker;
    }

    private synchronized Timer getTaskScheduler() {
        if (_taskScheduler == null)
            _taskScheduler = new Timer();
        return _taskScheduler;
    }

    private synchronized SimpleDateFormat getDateFormatter() {
        if (_dateFormatter == null)
            _dateFormatter = new SimpleDateFormat(FTPFILE_NAME_FORMAT);
        return _dateFormatter;
    }

    private static UTimerSchSpecs getSCMSSchSpecs() {
        UTimerSchSpecs specs = new UTimerSchSpecs();
        specs.dayOfWeek = UConfigs.getFTPFileSCMSSchDayOfWk();
        specs.hourOfDay = UConfigs.getFTPFileSCMSSchHrOfDay();
        specs.min = UConfigs.getFTPFileSCMSSchMin();
        specs.sec = UConfigs.getFTPFileSCMSSchSec();
        specs.period = UConfigs.getFTPFileSCMSSchPeriod();
        return specs;
    }

    private static UTimerSchSpecs getDAPBSchSpecs() {
        UTimerSchSpecs specs = new UTimerSchSpecs();
        specs.dayOfWeek = UConfigs.getFTPFileDAPBSchDayOfWk();
        specs.hourOfDay = UConfigs.getFTPFileDAPBSchHrOfDay();
        specs.min = UConfigs.getFTPFileDAPBSchMin();
        specs.sec = UConfigs.getFTPFileDAPBSchSec();
        specs.period = UConfigs.getFTPFileDAPBSchPeriod();
        return specs;
    }

    private static java.util.Date getPreviousDayDate() {
        Calendar tempCal = Calendar.getInstance();
        tempCal.setTime(new java.util.Date());
        tempCal.roll(Calendar.DATE, false);
        return tempCal.getTime();
    }

    public static String getNextSCMSFilename() {
        // get the filename of the SCMS GLIDE event log for the next periodic FTP task
        String filePrefix = FTPFILE_PREFIX_SCMS;
        String fileExt = FTPFILE_EXT_SCMS;

        Calendar schCal = Calendar.getInstance();
        schCal.setTime(new java.util.Date());

        UTimerSchSpecs specs = getSCMSSchSpecs();
        specs.dayOfWeek = schCal.get(Calendar.DAY_OF_WEEK);
        specs.delay = 0;

        java.util.Date nextDate = UTimers.getNextScheduledDate(specs.dayOfWeek, specs.hourOfDay, specs.min, specs.sec, specs.msec, specs.period);
        return (filePrefix + _dateFormatter.format(nextDate) + fileExt);
    }

    private static String getCurSCMSFilename() {
        // get the filename of the SCMS GLIDE event log for current day FTP execution
        String filePrefix = FTPFILE_PREFIX_SCMS;
        String fileExt = FTPFILE_EXT_SCMS;

        Calendar schCal = Calendar.getInstance();
        schCal.setTime(new java.util.Date());
        schCal.set(Calendar.HOUR, UConfigs.getFTPFileSCMSSchHrOfDay());
        schCal.set(Calendar.MINUTE, UConfigs.getFTPFileSCMSSchMin());
        schCal.set(Calendar.SECOND, UConfigs.getFTPFileSCMSSchSec());
        schCal.set(Calendar.MILLISECOND, 0);
        schCal.roll(Calendar.DATE, false);
        return (filePrefix + _dateFormatter.format(schCal.getTime()) + fileExt);
    }

    public static String getNextDAPBFilename() {
        // get the filename of the DAPB event log file for the next scheduled FTP task
        String filePrefix = FTPFILE_PREFIX_DAPB;
        String fileExt = FTPFILE_EXT_DAPB;

        Calendar schCal = Calendar.getInstance();
        schCal.setTime(new java.util.Date());

        UTimerSchSpecs specs = getDAPBSchSpecs();
        specs.dayOfWeek = schCal.get(Calendar.DAY_OF_WEEK);

        java.util.Date nextDate = UTimers.getNextScheduledDate(specs.dayOfWeek, specs.hourOfDay, specs.min, specs.sec, specs.msec, specs.period);
        return (filePrefix + _dateFormatter.format(nextDate) + fileExt);
    }

    private static String getCurDAPBFilename() {
        // get the filename of the DAPB GLIDE event log for current day FTP execution
        String filePrefix = FTPFILE_PREFIX_DAPB;
        String fileExt = FTPFILE_EXT_DAPB;

        Calendar schCal = Calendar.getInstance();
        schCal.setTime(new java.util.Date());
        schCal.set(Calendar.HOUR, UConfigs.getFTPFileDAPBSchHrOfDay());
        schCal.set(Calendar.MINUTE, UConfigs.getFTPFileDAPBSchMin());
        schCal.set(Calendar.SECOND, UConfigs.getFTPFileDAPBSchSec());
        java.util.Date todayTaskDate = schCal.getTime();
        return (filePrefix + _dateFormatter.format(schCal.getTime()) + fileExt);
    }

    private synchronized String generateTrackingID(long curTime) {
        if (++_logIndex == Integer.MAX_VALUE - 1)
            _logIndex = 0;
        return (Long.toString(curTime) + "_" + Integer.toString(_logIndex));
    }

    private synchronized String generateTrackingID() {
        return generateTrackingID(System.currentTimeMillis());
    }

    private synchronized void clearExpiredRecs(String incidentID) {
        _log.debug( "", incidentID, UConsts.ERRCODE_FTPFILEMGR_CLEAR_EXPREC_START);
        try {
            if (getFTPRecTracker().size() > 0) {
                long timeout = UConfigs.getFTPDoneTHSSTimeout();

                int i = 0;
                while (i < _ftpRecTracker.size()) {
                    UFTPRec ftpRec = (UFTPRec) _ftpRecTracker.get(i);
                    if ( (System.currentTimeMillis() - ftpRec.sendTime) > timeout) {
                        _ftpRecTracker.removeElementAt(i);
                    }
                    else {
                        i++;
                    }
                }
            }
            _log.debug( "", incidentID, UConsts.ERRCODE_FTPFILEMGR_CLEAR_EXPREC_DONE);
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), incidentID, UConsts.ERRCODE_FTPFILEMGR_CLEAR_EXPREC_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);
        }
    }

    private synchronized boolean recAlreadyExists(String[] filenames) {
        boolean res = false;
        if (_ftpRecTracker.size() > 0) {
            if ( (filenames != null) && (filenames.length > 0)) {
                // construct filename sequence for current set of files to be sent
                String fmtFilenames = formatFilenames(filenames);

                int j = 0;
                while (j < _ftpRecTracker.size()) {
                    UFTPRec ftpRec = (UFTPRec) _ftpRecTracker.get(j);
                    if ((ftpRec != null) && (ftpRec.filenames != null) && (ftpRec.filenames.length > 0)) {
                        // construct filename sequence for each FTP tracking record
                        String oldFmtFilenames = formatFilenames(ftpRec.filenames);

                        if (fmtFilenames.compareToIgnoreCase(oldFmtFilenames) == 0) {
                            // FTP tracking record with the same sequence of filenames already exists
                            return true;
                        }
                    }
                    j++;
                }
            }
        }
        return res;
    }

    // [20050511] TMY: display field names for values in log message
    private synchronized UFTPRec addRecToTracker(String id, String[] filenames, int ftpFileType, boolean startPeriodicTimerTask) {
        String fmtFilenames = formatFilenames(filenames);
        String extraInfo = id + " Filenames=" + fmtFilenames;
        _log.debug( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_ADDTOTRACKER_START);
        try {
            long curTime = System.currentTimeMillis();
            UFTPRec ftpRec = new UFTPRec();
            ftpRec.id = generateTrackingID(curTime);
            ftpRec.incidentID = id;
            ftpRec.fileType = ftpFileType;
            ftpRec.startPeriodicTimerTask = startPeriodicTimerTask;
            ftpRec.sendTime = curTime;
            ftpRec.filenames = filenames;
            getFTPRecTracker().addElement(ftpRec);

            // [20050418] TMY: added logging for number of records in tracker after insertion
            _log.debug( "", "Record count in tracker after insertion = " + getFTPRecTracker().size(), 0);

            _log.debug( "", extraInfo + " RecordID=" + ftpRec.id, UConsts.ERRCODE_FTPFILEMGR_ADDTOTRACKER_DONE);
            return ftpRec;
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), extraInfo, UConsts.ERRCODE_FTPFILEMGR_ADDTOTRACKER_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            return null;
        }
    }

    // [20050511] TMY: display field names for values in log message
    private synchronized void scheduleTimerTask_OneTime(String id, UFTPRec ftpRec) {
        String fmtFilenames = formatFilenames(ftpRec.filenames);
        String extraInfo = id + " Filenames=" + fmtFilenames;
        _log.debug( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_SCH_FTPDONETASK_START);
        try {
            UTimerTask_FTP_OneTime timerTask = new UTimerTask_FTP_OneTime(_locator, ftpRec);
            getTaskScheduler().schedule(timerTask, UConfigs.getFTPDoneTHSSTimeout());
            _log.debug( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_SCH_FTPDONETASK_DONE);
        }
        catch (Exception ex) {
            _log.warn( ex.toString(), extraInfo, UConsts.ERRCODE_FTPFILEMGR_SCH_FTPDONETASK_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);
        }
    }

    // [20050511] TMY: display field names for values in log message
    private synchronized void scheduleTimerTask_Periodic(String id, UFTPRec ftpRec, UTimerSchSpecs specs) throws Exception {
        String fmtFilenames = formatFilenames(ftpRec.filenames);
        String extraInfo = id + " Filenames=" + fmtFilenames;
        _log.debug( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_SCH_FTPFILETASK_START);
        try {
            UTimerTask_FTP_Periodic timerTask = new UTimerTask_FTP_Periodic(_locator, ftpRec, specs);
            java.util.Date startDate = UTimers.getNextScheduledDate(specs.dayOfWeek,
                specs.hourOfDay, specs.min, specs.sec, specs.msec, specs.period);
            getTaskScheduler().scheduleAtFixedRate(timerTask, startDate, specs.period);
            _log.debug( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_SCH_FTPFILETASK_DONE);
        }
        catch (Exception ex) {
            _log.warn( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_SCH_FTPFILETASK_FAIL);
            throw ex;
        }
    }

    private static String formatFilenames(String[] filenames) {
        // convert filenames from string array to delimited-string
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

    // [20050511] TMY: display field names for values in log message
    private void sendFTPFile(String id, UFTPRec ftpRec) throws IOException {
        String fmtFilenames = formatFilenames(ftpRec.filenames);
        String extraInfo = id + " Filenames=" + fmtFilenames;
        _log.info( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_SEND_FTPFILE_START);
        try {
            // construct socket msg for FTPFILE & send through SocketManager
            if ( (ftpRec != null) && (ftpRec.filenames != null) && (ftpRec.filenames.length > 0)) {
                if (fmtFilenames.length() > 0) {
                    String msg = "";
                    msg = USocketProtocol.MSGTYPE_FTPFILE + USocketProtocol.MSGSEG_DELIMITER1 + fmtFilenames;
                    _locator.socketManager.writeClientSocket(id, UConfigs.getITPTHostGISAdmin(), UConfigs.getITPTPortGISAdmin(), msg);
                    _log.info( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_SEND_FTPFILE_DONE);
                }
            }
        }
        catch (IOException ex) {
            _log.warn( ex.toString(), extraInfo, UConsts.ERRCODE_FTPFILEMGR_SEND_FTPFILE_FAIL);
            throw ex;
        }
    }

    // [20050511] TMY: display field names for values in log message
    private synchronized boolean removeRecByID(String incidentID, String id) {
        String extraInfo = incidentID + " RecordID=" + id;
        _log.debug( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_REMOVEREC_BYID_START);
        boolean res = false;
        if (_ftpRecTracker.size() > 0) {
            int i = 0;
            while (i < _ftpRecTracker.size()) {
                UFTPRec ftpRec = (UFTPRec) _ftpRecTracker.get(i);
                if ((ftpRec.id).compareTo(id) == 0) {
                    _ftpRecTracker.removeElementAt(i);

                    // [20050418] TMY: added logging for number of records in tracker after deletion
                    _log.debug( "", "Record count in tracker after deletion = " + _ftpRecTracker.size(), 0);

                    res = true;
                    _log.debug( "", extraInfo + " Filename=" + formatFilenames(ftpRec.filenames), UConsts.ERRCODE_FTPFILEMGR_REMOVEREC_BYID_DONE);
                    break;
                }
                i++;
            }
        }

        if (!res)
            _log.warn( "", incidentID + " Record not found. RecordID=" + id, UConsts.ERRCODE_FTPFILEMGR_REMOVEREC_BYID_FAIL);

        return res;
    }

    // [20050511] TMY: display field names for values in log message
    // [20051202] TMY: Modify method touse new implementation of UDBBufferOutFTPDone
    private synchronized void addFTPDoneToSendBuffer(String id, String[] filenames) throws SQLException {
        String fmtFilenames = formatFilenames(filenames);
        String extraInfo = id + " Filenames=" + fmtFilenames;
        _log.info( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_BUFFER_FTPDONE_START);
        try {
            itransport.oim.intf.umh.corba.FTPDone ftpDone = new itransport.oim.intf.umh.corba.FTPDone();
            ftpDone.Filenames = filenames;
            ftpDone.MsgSentDateTime = System.currentTimeMillis();

            _locator.bufferManager.getDBBufferOutFTPDone().conditionalPut(ftpDone);
            _log.info( "", extraInfo, UConsts.ERRCODE_FTPFILEMGR_BUFFER_FTPDONE_DONE);
        }
        catch (SQLException ex) {
            _log.warn( ex.toString(), extraInfo, UConsts.ERRCODE_FTPFILEMGR_BUFFER_FTPDONE_FAIL);
            throw ex;
        }
    }

    private synchronized UFTPRec getFTPRecByFilenames(String[] filenames) {
        UFTPRec ftpRec = null;
        if (getFTPRecTracker().size() > 0) {
            String fmtFilenames = formatFilenames(filenames);
            int i = 0;
            while (i < _ftpRecTracker.size()) {
                UFTPRec ftpTrackedRec = (UFTPRec) _ftpRecTracker.get(i);
                if ((ftpTrackedRec != null) && (ftpTrackedRec.filenames != null)) {
                    if (fmtFilenames.compareToIgnoreCase(formatFilenames(ftpTrackedRec.filenames)) == 0) {
                        ftpRec = ftpTrackedRec;
                        break;
                    }
                }
                i++;
            }
        }
        return ftpRec;
    }

    private synchronized UFTPRec getFTPRecByID(String id) {
        UFTPRec ftpRec = null;
        if (getFTPRecTracker().size() > 0) {
            int i = 0;
            while (i < _ftpRecTracker.size()) {
                UFTPRec ftpTrackedRec = (UFTPRec) _ftpRecTracker.get(i);
                if ((ftpTrackedRec != null) && (ftpTrackedRec.filenames != null)) {
                    if (id.compareToIgnoreCase(ftpTrackedRec.id) == 0) {
                        ftpRec = ftpTrackedRec;
                        break;
                    }
                }
                i++;
            }
        }
        return ftpRec;
    }

    // [20050406] TMY: Added id as an additional argument for handleFTPDone()
    public boolean handleFTPDone(String id, String[] filenames) {
        // invoked by EventDrivenTaskManager
        boolean res = false;
        UFTPRec ftpRec = getFTPRecByFilenames(filenames);
        if (ftpRec != null) {
            res = handleFTPDone(ftpRec, false, ftpRec.startPeriodicTimerTask);
        }
        else {
            // FTP tracking record for this sequence of files has already been removed or does not exist
            // [20050406] TMY: re-insert tracking record for this sequence of files & process the FTPDone notification
            ftpRec = addRecToTracker(id, filenames, FTPFILETYPE_UNSPEC, false);
            if (ftpRec != null)
                res = handleFTPDone(ftpRec, false, ftpRec.startPeriodicTimerTask);
        }
        return res;
    }

    // [20050414] TMY: added filenames to log entries
    // [20050426] TMY: log exception stack trace
    // [20050511] TMY: display field names for values in log message
    public boolean handleFTPDone(UFTPRec ftpRec, boolean verifyRecExist, boolean startPeriodicTimerTask) {
        // to be invoked only by TimerTask_FTP_OneTime
        boolean handle = false;
        boolean success = false;
        UFTPRec trackedFTPRec = null;

        String ftpRecFilenames = "";
        if ((ftpRec != null) && (ftpRec.filenames != null) && (ftpRec.filenames.length > 0)) {
            for (int i = 0; i < ftpRec.filenames.length; i++)
                ftpRecFilenames = ftpRecFilenames + " " + ftpRec.filenames[i];
        }

        _log.info( "", ftpRec.incidentID + " Filename=" + ftpRecFilenames, UConsts.ERRCODE_FTPFILEMGR_HANDLEFTPDONE_START);
        try {
            if (verifyRecExist) {
                trackedFTPRec = getFTPRecByFilenames(ftpRec.filenames);
                if (trackedFTPRec != null)
                    handle = true;
            }
            else {
                trackedFTPRec = ftpRec;
                handle = true;
            }

            if (handle) {
                // FTP tracked record exist
                // add to send buffer for FTPDone
                addFTPDoneToSendBuffer(trackedFTPRec.incidentID, trackedFTPRec.filenames);

                // remove from FTP tracker
                success = removeRecByID(trackedFTPRec.incidentID, trackedFTPRec.id);

                // check if this FTP is triggered by the starting up of UMHIntf, start periodic timer task for FTPFile if so
                if (success && startPeriodicTimerTask) {
                    String[] filenames = new String[1];
                    UFTPRec newFTPRec = null;
                    UTimerSchSpecs specs = null;
                    Calendar curCal = Calendar.getInstance();
                    curCal.setTime(new java.util.Date());
                    switch (trackedFTPRec.fileType) {
                        case FTPFILETYPE_SCMS:
                            // set periodic timer task to FTP SCMS GLIDE event log file
                            filenames[0] = getNextSCMSFilename();
                            newFTPRec = addRecToTracker(_log.getFormattedIncidentID(), filenames, FTPFILETYPE_SCMS, false);

                            specs = getSCMSSchSpecs();
                            specs.dayOfWeek = curCal.get(Calendar.DAY_OF_WEEK);
                            specs.msec = 0;
                            specs.delay = 0;
                            // [20050507] TMY: disabled periodic sending of FTPFILE msg to GISAdmin because task at GISAdmin will be invoked by task scheduler periodically
                            //scheduleTimerTask_Periodic(newFTPRec.incidentID, newFTPRec, specs);
                            break;
                        case FTPFILETYPE_DAPB:
                            // set periodic timer task to FTP DAPB GLIDE event log file
                            filenames[0] = getNextDAPBFilename();
                            newFTPRec = addRecToTracker(_log.getFormattedIncidentID(), filenames, FTPFILETYPE_DAPB, false);

                            specs = getDAPBSchSpecs();
                            specs.dayOfWeek = curCal.get(Calendar.DAY_OF_WEEK);
                            specs.msec = 0;
                            specs.delay = 0;
                            // [20050507] TMY: disabled periodic sending of FTPFILE msg to GISAdmin because task at GISAdmin will be invoked by task scheduler periodically
                            //scheduleTimerTask_Periodic(newFTPRec.incidentID, newFTPRec, specs);
                            break;
                        default:
                            success = false;
                            break;
                    }
                }
                if (success)
                    _log.info( "", ftpRec.incidentID + " Filename=" + ftpRecFilenames, UConsts.ERRCODE_FTPFILEMGR_HANDLEFTPDONE_DONE);
                else {
                    _log.warn( "", ftpRec.incidentID + " Filename=" + ftpRecFilenames + " Record not found. RecordID=" + ftpRec.id, UConsts.ERRCODE_FTPFILEMGR_HANDLEFTPDONE_FAIL);
                    _locator.bufferManager.getDBBufferOutFTPDone().glideLogAlert(ftpRecFilenames);
                }
            }
            else {
                _log.warn( "", ftpRec.incidentID + " Filename=" + ftpRecFilenames + " Record not found. RecordID=" + ftpRec.id, UConsts.ERRCODE_FTPFILEMGR_HANDLEFTPDONE_FAIL);
                _locator.bufferManager.getDBBufferOutFTPDone().glideLogAlert(ftpRecFilenames);
            }
        }
        catch (SQLException ex) {
            success = false;
            _log.warn( ex.toString(), ftpRec.incidentID, UConsts.ERRCODE_FTPFILEMGR_HANDLEFTPDONE_FAIL);
            _log.exception(ex);
        }
        catch (Exception ex) {
            success = false;
            _log.warn( ex.toString(), ftpRec.incidentID, UConsts.ERRCODE_FTPFILEMGR_HANDLEFTPDONE_FAIL);
            _log.exception(ex);
        }
        return success;
    }

}

class UFTPRec {
    public String id = ""; // ID for tracking this FTP record
    public String incidentID = ""; // ID provided by logger for logging traceability
    public long sendTime = 0;
    public int fileType = 0;  // only used for the FTP instance during UMHIntf startup
    public boolean startPeriodicTimerTask = false; // indicate whether to start the periodic FTPFile task after the handling of FTPDone for this FTPRec
    public String[] filenames = null;
}

abstract class UTimerTask_FTP extends TimerTask {
    protected ULocator _locator = null;
    protected UFTPRec _ftpRec = null;
    protected UTimerSchSpecs _specs = null;

    public UTimerTask_FTP(ULocator locator, UFTPRec ftpRec, UTimerSchSpecs specs) {
        _locator = locator;
        _ftpRec = ftpRec;
        _specs = specs;
    }

    public String getRecID() {
        if (_ftpRec != null) {
            return _ftpRec.id;
        }
        else
            return "";
    }
}

class UTimerTask_FTP_OneTime extends UTimerTask_FTP {
    // for executing the sending of FTPDone if one is not received when the task is triggered
    public UTimerTask_FTP_OneTime(ULocator locator, UFTPRec ftpRec) {
        super(locator, ftpRec, null);
    }

    @Override
	public void run() {
        if ((super._ftpRec != null) && (super._ftpRec.filenames != null) && (super._ftpRec.filenames.length > 0)) {
            _locator.ftpFileManager.handleFTPDone(super._ftpRec, true, super._ftpRec.startPeriodicTimerTask);
        }
    }
}

class UTimerTask_FTP_Periodic extends UTimerTask_FTP {
    // for executing the periodic sending of FTPFile (SCMS, DAPB)
    public UTimerTask_FTP_Periodic(ULocator locator, UFTPRec ftpRec, UTimerSchSpecs specs) {
        super(locator, ftpRec, specs);
    }

    public void setFTPRec(UFTPRec newFTPRec) {
        _ftpRec = newFTPRec;
    }

    @Override
	public void run() {
        // FTP the specified file in _ftpRec
        //_locator.ftpFileManager.ftpFile(super._ftpRec.incidentID, super._ftpRec.filenames, UFTPFileManager.FTPFILETYPE_UNSPEC, false);

        // queue task to send FTPDone to UMH
        _locator.ftpFileManager.prepFTPDone(super._ftpRec.incidentID, super._ftpRec.filenames, UFTPFileManager.FTPFILETYPE_UNSPEC, false);
        // update the filename in _ftpRec for the next scheduled task execution
        super._ftpRec.filenames = new String[1];
        switch (super._ftpRec.fileType) {
            case (UFTPFileManager.FTPFILETYPE_SCMS):
                super._ftpRec.filenames[0] = UFTPFileManager.getNextSCMSFilename();
                break;
            case (UFTPFileManager.FTPFILETYPE_DAPB):
                super._ftpRec.filenames[0] = UFTPFileManager.getNextDAPBFilename();
                break;
        }
    }
}